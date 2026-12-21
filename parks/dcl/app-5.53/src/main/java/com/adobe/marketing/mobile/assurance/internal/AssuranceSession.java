package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssuranceSession implements AssuranceWebViewSocketHandler {
    private static final String CONNECTION_URL_FORMAT = "wss://connect%s.griffon.adobe.com/client/v1?sessionId=%s&token=%s&orgId=%s&clientId=%s";
    private static final String LOG_TAG = "AssuranceSession";
    private static final long SOCKET_RECONNECT_TIME_DELAY = TimeUnit.SECONDS.toMillis(5);
    private final AssuranceConstants.AssuranceEnvironment assuranceEnvironment;
    private final AssuranceSessionPresentationManager assuranceSessionPresentationManager;
    private final AssuranceStateManager assuranceStateManager;
    final AssuranceSessionStatusListener authorizingPresentationDelegate;
    private final SessionAuthorizingPresentationType authorizingPresentationType;
    private final AssuranceConnectionDataStore connectionDataStore;
    private boolean didClearBootEvents;
    private final InboundEventQueueWorker inboundEventQueueWorker;
    final InboundEventQueueWorker.InboundQueueEventListener inboundQueueEventListener;
    private boolean isAttemptingToReconnect;
    private final OutboundEventQueueWorker outboundEventQueueWorker;
    private final String pin;
    private final AssurancePluginManager pluginManager;
    private final String sessionId;
    private final Set<AssuranceSessionStatusListener> sessionStatusListeners;
    private final AssuranceWebViewSocket socket;
    private final Handler socketReconnectHandler;
    private final HandlerThread socketReconnectThread;

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocketHandler
    public void onSocketError(AssuranceWebViewSocket assuranceWebViewSocket) {
    }

    AssuranceSession(AssuranceStateManager assuranceStateManager, String str, String str2, AssuranceConstants.AssuranceEnvironment assuranceEnvironment, AssuranceConnectionDataStore assuranceConnectionDataStore, List<AssurancePlugin> list, List<AssuranceEvent> list2, SessionAuthorizingPresentationType sessionAuthorizingPresentationType, AssuranceSessionStatusListener assuranceSessionStatusListener) {
        HandlerThread handlerThread = new HandlerThread("com.adobe.assurance.mobile.socketreconnectworker");
        this.socketReconnectThread = handlerThread;
        InboundEventQueueWorker.InboundQueueEventListener inboundQueueEventListener = new InboundEventQueueWorker.InboundQueueEventListener() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceSession.1
            @Override // com.adobe.marketing.mobile.assurance.internal.InboundEventQueueWorker.InboundQueueEventListener
            public void onInboundEvent(AssuranceEvent assuranceEvent) {
                if (AssuranceConstants.ControlType.START_EVENT_FORWARDING.equals(assuranceEvent.getControlType())) {
                    AssuranceSession.this.onStartForwardingEvent();
                } else {
                    AssuranceSession.this.pluginManager.onAssuranceEvent(assuranceEvent);
                }
            }
        };
        this.inboundQueueEventListener = inboundQueueEventListener;
        this.isAttemptingToReconnect = false;
        this.didClearBootEvents = false;
        this.assuranceStateManager = assuranceStateManager;
        this.assuranceEnvironment = assuranceEnvironment;
        this.sessionId = str;
        this.pin = str2;
        this.sessionStatusListeners = new HashSet();
        this.connectionDataStore = assuranceConnectionDataStore;
        this.authorizingPresentationType = sessionAuthorizingPresentationType;
        this.assuranceSessionPresentationManager = new AssuranceSessionPresentationManager(sessionAuthorizingPresentationType);
        this.authorizingPresentationDelegate = assuranceSessionStatusListener;
        registerStatusListener(assuranceSessionStatusListener);
        this.pluginManager = new AssurancePluginManager(this);
        handlerThread.start();
        this.socketReconnectHandler = new Handler(handlerThread.getLooper());
        AssuranceWebViewSocket assuranceWebViewSocket = new AssuranceWebViewSocket(this);
        this.socket = assuranceWebViewSocket;
        this.outboundEventQueueWorker = new OutboundEventQueueWorker(Executors.newSingleThreadExecutor(), assuranceWebViewSocket, new AssuranceClientInfo());
        this.inboundEventQueueWorker = new InboundEventQueueWorker(inboundQueueEventListener);
        if (list2 != null) {
            Iterator it = new ArrayList(list2).iterator();
            while (it.hasNext()) {
                queueOutboundEvent((AssuranceEvent) it.next());
            }
        } else {
            this.didClearBootEvents = true;
        }
        if (list != null) {
            Iterator<AssurancePlugin> it2 = list.iterator();
            while (it2.hasNext()) {
                addPlugin(it2.next());
            }
        }
    }

    void connect() {
        String uRLFormatForEnvironment = AssuranceUtil.getURLFormatForEnvironment(this.assuranceEnvironment);
        String orgId = this.assuranceStateManager.getOrgId(true);
        if (StringUtils.isNullOrEmpty(orgId)) {
            String storedConnectionURL = this.connectionDataStore.getStoredConnectionURL();
            if (storedConnectionURL == null) {
                Log.debug("Assurance", LOG_TAG, "Cannot connect. No orgId from Configuration state or stored url.", new Object[0]);
                return;
            } else {
                orgId = Uri.parse(storedConnectionURL).getQueryParameter("orgId");
                Log.debug("Assurance", LOG_TAG, "Using orgId from stored reconnection url.", new Object[0]);
            }
        }
        String str = String.format(CONNECTION_URL_FORMAT, uRLFormatForEnvironment, this.sessionId, this.pin, orgId, this.assuranceStateManager.getClientId());
        Log.debug("Assurance", LOG_TAG, "Connecting to session with URL: " + str, new Object[0]);
        this.socket.connect(str);
    }

    void disconnect() {
        AssuranceWebViewSocket assuranceWebViewSocket = this.socket;
        if (assuranceWebViewSocket != null && assuranceWebViewSocket.getState() != AssuranceWebViewSocket.SocketReadyState.CLOSED) {
            this.socket.disconnect();
        }
        clearSessionData();
        this.pluginManager.onSessionTerminated();
    }

    void queueOutboundEvent(AssuranceEvent assuranceEvent) {
        if (assuranceEvent == null) {
            Log.warning("Assurance", LOG_TAG, "Assurance cannot send event, event cannot be null.", new Object[0]);
        } else {
            if (this.outboundEventQueueWorker.offer(assuranceEvent)) {
                return;
            }
            Log.error("Assurance", LOG_TAG, "Assurance cannot send event, problem queuing event in outBoundEventQueue", new Object[0]);
        }
    }

    void addPlugin(AssurancePlugin assurancePlugin) {
        this.pluginManager.addPlugin(assurancePlugin);
    }

    void logLocalUI(AssuranceConstants.UILogColorVisibility uILogColorVisibility, String str) {
        this.assuranceSessionPresentationManager.logLocalUI(uILogColorVisibility, str);
    }

    AssuranceConstants.AssuranceEnvironment getAssuranceEnvironment() {
        return this.assuranceEnvironment;
    }

    String getSessionId() {
        return this.sessionId;
    }

    SessionAuthorizingPresentationType getAuthorizingPresentationType() {
        return this.authorizingPresentationType;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocketHandler
    public void onSocketConnected(AssuranceWebViewSocket assuranceWebViewSocket) {
        Log.debug("Assurance", LOG_TAG, "Websocket connected.", new Object[0]);
        this.isAttemptingToReconnect = false;
        this.connectionDataStore.saveConnectionURL(assuranceWebViewSocket.getConnectionURL());
        this.inboundEventQueueWorker.start();
        if (this.outboundEventQueueWorker.start()) {
            return;
        }
        this.outboundEventQueueWorker.sendClientInfoEvent();
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocketHandler
    public void onSocketDataReceived(AssuranceWebViewSocket assuranceWebViewSocket, String str) {
        try {
            if (this.inboundEventQueueWorker.offer(new AssuranceEvent(str))) {
                return;
            }
            Log.warning("Assurance", LOG_TAG, "Cannnot process the inbound Assurance event from server, problem queuing event in inboundEventsQueue", new Object[0]);
        } catch (UnsupportedCharsetException e) {
            Log.warning("Assurance", LOG_TAG, String.format("Unable to marshal inbound event due to encoding. Error - %s", e.getLocalizedMessage()), new Object[0]);
        } catch (JSONException e2) {
            Log.warning("Assurance", LOG_TAG, String.format("Unable to marshal inbound event due to json format. Error - %s", e2.getLocalizedMessage()), new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocketHandler
    public void onSocketDisconnected(AssuranceWebViewSocket assuranceWebViewSocket, String str, int i, boolean z) {
        if (i == 1000) {
            clearSessionData();
            this.assuranceSessionPresentationManager.onSessionDisconnected(i);
            this.pluginManager.onSessionTerminated();
            notifyTerminationAndRemoveStatusListeners(null);
            return;
        }
        if (i != 4400) {
            switch (i) {
                case AssuranceConstants.SocketCloseCode.ORG_MISMATCH /* 4900 */:
                case AssuranceConstants.SocketCloseCode.CONNECTION_LIMIT /* 4901 */:
                case AssuranceConstants.SocketCloseCode.EVENT_LIMIT /* 4902 */:
                case AssuranceConstants.SocketCloseCode.SESSION_DELETED /* 4903 */:
                    break;
                default:
                    Log.warning("Assurance", LOG_TAG, String.format("Abnornmal closure of websocket. Reason - %s and closeCode - %s", str, Integer.valueOf(i)), new Object[0]);
                    if (!this.isAttemptingToReconnect) {
                        this.outboundEventQueueWorker.block();
                        this.pluginManager.onSessionDisconnected(i);
                        notifySessionDisconnection(AssuranceConstants.SocketCloseCode.toAssuranceConnectionError(i));
                        if (!this.assuranceSessionPresentationManager.isAuthorizingPresentationActive()) {
                            this.isAttemptingToReconnect = true;
                            this.assuranceSessionPresentationManager.onSessionReconnecting();
                            Log.warning("Assurance", LOG_TAG, "Assurance disconnected, attempting to reconnect..", new Object[0]);
                        }
                    }
                    this.socketReconnectHandler.postDelayed(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceSession$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.connect();
                        }
                    }, this.isAttemptingToReconnect ? SOCKET_RECONNECT_TIME_DELAY : 0L);
                    break;
            }
            return;
        }
        clearSessionData();
        this.assuranceSessionPresentationManager.onSessionDisconnected(i);
        this.pluginManager.onSessionDisconnected(i);
        this.pluginManager.onSessionTerminated();
        notifyTerminationAndRemoveStatusListeners(AssuranceConstants.SocketCloseCode.toAssuranceConnectionError(i));
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceWebViewSocketHandler
    public void onSocketStateChange(AssuranceWebViewSocket assuranceWebViewSocket, AssuranceWebViewSocket.SocketReadyState socketReadyState) {
        this.assuranceSessionPresentationManager.onSessionStateChange(socketReadyState);
    }

    void onActivityResumed(Activity activity) {
        this.assuranceSessionPresentationManager.onActivityResumed(activity);
    }

    void registerStatusListener(AssuranceSessionStatusListener assuranceSessionStatusListener) {
        if (assuranceSessionStatusListener != null) {
            this.sessionStatusListeners.add(assuranceSessionStatusListener);
        }
    }

    void unregisterStatusListener(AssuranceSessionStatusListener assuranceSessionStatusListener) {
        if (assuranceSessionStatusListener != null) {
            this.sessionStatusListeners.remove(assuranceSessionStatusListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStartForwardingEvent() {
        this.outboundEventQueueWorker.unblock();
        this.assuranceSessionPresentationManager.onSessionConnected();
        notifySessionConnection();
        if (this.didClearBootEvents) {
            Iterator<AssuranceEvent> it = this.assuranceStateManager.getAllExtensionStateData().iterator();
            while (it.hasNext()) {
                queueOutboundEvent(it.next());
            }
        }
        this.pluginManager.onSessionConnected();
    }

    private void notifySessionConnection() {
        for (AssuranceSessionStatusListener assuranceSessionStatusListener : this.sessionStatusListeners) {
            if (assuranceSessionStatusListener != null) {
                assuranceSessionStatusListener.onSessionConnected();
            }
        }
    }

    private void notifySessionDisconnection(AssuranceConstants.AssuranceConnectionError assuranceConnectionError) {
        for (AssuranceSessionStatusListener assuranceSessionStatusListener : this.sessionStatusListeners) {
            if (assuranceSessionStatusListener != null) {
                assuranceSessionStatusListener.onSessionDisconnected(assuranceConnectionError);
            }
        }
    }

    private void notifyTerminationAndRemoveStatusListeners(AssuranceConstants.AssuranceConnectionError assuranceConnectionError) {
        notifySessionDisconnection(assuranceConnectionError);
        this.sessionStatusListeners.clear();
    }

    private void clearSessionData() {
        this.outboundEventQueueWorker.stop();
        this.inboundEventQueueWorker.stop();
        this.socketReconnectThread.quit();
        this.didClearBootEvents = true;
        this.connectionDataStore.saveConnectionURL(null);
        this.assuranceStateManager.clearAssuranceSharedState();
    }
}
