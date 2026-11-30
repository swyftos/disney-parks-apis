package com.go.disney.disneycruise.chat.data.remote.smack;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.couchbase.lite.internal.core.C4Replicator;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.SmackManagersHandler;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupInitializer;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ExecutorService;
import javax.inject.Inject;
import org.jivesoftware.smack.ConnectionListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.sasl.SASLErrorException;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class ChatSyncManager implements ConnectionListener, LifecycleObserver, ReconnectionManager.ReconnectionListener {
    private final ChatConnectionStatus chatConnectionStatus;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ExecutorService executorService;
    private final MessageRetrySystem messageRetrySystem;
    private final MinorDeactivationManager minorDeactivationManager;
    private final ReconnectionManager reconnectionManager;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final SmackManagersHandler smackManagersHandler;
    private final UserDataValues userDataValues;
    private final XMPPConnectionHelper xmppConnectionHelper;
    private static final String DEBUG_TAG = "smack-" + ChatSyncManager.class.getSimpleName();
    private static final Object BLOCKER = new Object();
    private boolean chatErrorAlreadyTracked = false;
    private volatile long currentConnectionThreadId = 0;

    @Inject
    public ChatSyncManager(UserDataValues userDataValues, XMPPConnectionHelper xmppConnectionHelper, final ShipConnectivityLiveData shipConnectivityLiveData, SmackManagersHandler smackManagersHandler, ChatConnectionStatus chatConnectionStatus, MinorDeactivationManager minorDeactivationManager, MessageRetrySystem messageRetrySystem, ReconnectionManager reconnectionManager, ExecutorService executorService, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.userDataValues = userDataValues;
        this.xmppConnectionHelper = xmppConnectionHelper;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.smackManagersHandler = smackManagersHandler;
        this.chatConnectionStatus = chatConnectionStatus;
        this.minorDeactivationManager = minorDeactivationManager;
        this.messageRetrySystem = messageRetrySystem;
        this.reconnectionManager = reconnectionManager;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.executorService = executorService;
        reconnectionManager.setReconnectionListener(this);
        chatConnectionStatus.setConnectionStatus(2);
        final Observer observer = new Observer() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.processShipConnectivityChange((Boolean) obj);
            }
        };
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0(shipConnectivityLiveData, observer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ShipConnectivityLiveData shipConnectivityLiveData, Observer observer) {
        shipConnectivityLiveData.observeForever(observer);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processShipConnectivityChange(final Boolean isConnectedToTheShip) {
        LogInstrumentation.d(DEBUG_TAG, "ship connectivity changed, is connected to the ship = " + isConnectedToTheShip);
        if (isConnectedToTheShip == null) {
            return;
        }
        if (isConnectedToTheShip.booleanValue()) {
            execute();
        } else {
            this.reconnectionManager.pause();
            this.executorService.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.closeOFConnection();
                }
            });
        }
    }

    public void execute() {
        this.executorService.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$execute$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$1() {
        synchronized (BLOCKER) {
            try {
                String str = DEBUG_TAG;
                LogInstrumentation.d(str, "execute");
                LogInstrumentation.d(str, String.format("current thread name: %1s id: %2d", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
                if (this.userDataValues.isUserAuthenticated() && !this.userDataValues.isUserDeactivated()) {
                    if (this.chatConnectionStatus.getConnectionStatus() == null || (4 != this.chatConnectionStatus.getConnectionStatus().intValue() && this.chatConnectionStatus.getConnectionStatus().intValue() != 0)) {
                        if (this.xmppConnectionHelper.isConnectionHealthy()) {
                            this.chatConnectionStatus.setConnectionStatus(1);
                            this.chatMetricsAnalytics.trackUnsentRecords();
                            LogInstrumentation.d(str, "already connected and authenticated, ignoring this one.");
                            this.messageRetrySystem.sentFailedNonInteractableMessages();
                            return;
                        }
                        this.chatConnectionStatus.setConnectionStatus(4);
                        setChatErrorAlreadyTracked(false);
                        connectToOF();
                        return;
                    }
                    LogInstrumentation.d(str, "a connection already in progress, ignoring this one.");
                    return;
                }
                LogInstrumentation.d(str, "user not authenticated or deactivated.");
                this.chatConnectionStatus.setConnectionStatus(2);
                this.reconnectionManager.pause();
                closeOFConnection();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void initManagers(final XMPPTCPConnection connection) {
        LogInstrumentation.d(DEBUG_TAG, "initManagers");
        this.messageRetrySystem.setXMPPTCPConnection(connection);
        this.smackManagersHandler.setXmppTcpConnection(connection);
    }

    private void connectToOF() {
        String str = DEBUG_TAG;
        LogInstrumentation.d(str, "connectToOF");
        LogInstrumentation.d(str, String.format("current thread name: %1s id: %2d", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
        new WorkgroupInitializer().initialize();
        try {
            this.currentConnectionThreadId = Thread.currentThread().getId();
            this.xmppConnectionHelper.connectToOF(this);
        } catch (Exception e) {
            if (notInSameThreadThanCurrentConnection(Thread.currentThread().getId())) {
                LogInstrumentation.d(DEBUG_TAG, "ignoring ERROR on connectToOF because current conn is in another thread.");
                return;
            }
            LogInstrumentation.e(DEBUG_TAG, "error trying to connect to OF: " + e.toString());
            trackExceptionErrors(e, "openFireConnectionError");
            connectionClosedOnError(e);
        }
    }

    public boolean isOFConnected() {
        if (this.chatConnectionStatus.getConnectionStatus() != null && (4 == this.chatConnectionStatus.getConnectionStatus().intValue() || this.chatConnectionStatus.getConnectionStatus().intValue() == 0)) {
            LogInstrumentation.d(DEBUG_TAG, "a connection already in progress, ignoring this one.");
            return true;
        }
        return this.xmppConnectionHelper.isConnectionHealthy();
    }

    public void closeOFConnection() {
        String str = DEBUG_TAG;
        LogInstrumentation.d(str, "closeOFConnection");
        LogInstrumentation.d(str, String.format("current thread name: %1s id: %2d", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
        connectionClosed();
        this.xmppConnectionHelper.instantDisconnect();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    void onAppForegrounded() {
        LogInstrumentation.d(DEBUG_TAG, "App in foreground");
        this.chatConnectionStatus.setAppInForeground(true);
        execute();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onAppBackgrounded() {
        LogInstrumentation.d(DEBUG_TAG, "App in background");
        this.chatConnectionStatus.setAppInForeground(false);
    }

    private boolean notInSameThreadThanCurrentConnection(long threadId) {
        return this.currentConnectionThreadId != threadId;
    }

    @Override // org.jivesoftware.smack.ConnectionListener
    public void connected(XMPPConnection connection) {
        String str = DEBUG_TAG;
        LogInstrumentation.d(str, "connected");
        if (notInSameThreadThanCurrentConnection(Thread.currentThread().getId())) {
            LogInstrumentation.d(str, "ignoring CONNECTED because current conn is in another thread.");
            return;
        }
        this.chatConnectionStatus.setConnectionStatus(0);
        this.messageRetrySystem.updateSendingMessagesStatusToFailed();
        this.chatMetricsAnalytics.trackUnsentRecords();
    }

    @Override // org.jivesoftware.smack.ConnectionListener
    public void authenticated(XMPPConnection connection, boolean resumed) {
        synchronized (BLOCKER) {
            try {
                if (notInSameThreadThanCurrentConnection(Thread.currentThread().getId())) {
                    LogInstrumentation.d(DEBUG_TAG, "ignoring AUTHENTICATED because current conn is in another thread.");
                    return;
                }
                String str = DEBUG_TAG;
                LogInstrumentation.d(str, "on authenticated, checking if conn is healthy.");
                LogInstrumentation.d(str, String.format("current thread name: %1s id: %2d", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
                if (!this.xmppConnectionHelper.isConnectionHealthy()) {
                    NoPingAnswerException noPingAnswerException = new NoPingAnswerException();
                    LogInstrumentation.d(str, noPingAnswerException.getMessage());
                    connectionClosedOnError(noPingAnswerException);
                    return;
                }
                this.chatConnectionStatus.setConnectionStatus(1);
                try {
                    initManagers((XMPPTCPConnection) connection);
                    this.smackManagersHandler.setOnline(connection);
                    this.messageRetrySystem.sentFailedNonInteractableMessages();
                    connection.sendStanza(new Presence(Presence.Type.available));
                    this.reconnectionManager.pause();
                    this.chatMetricsAnalytics.trackUnsentRecords();
                    this.chatMetricsAnalytics.trackUserConnectedToOF();
                } catch (Exception e) {
                    this.chatConnectionStatus.setConnectionStatus(3);
                    LogInstrumentation.e(DEBUG_TAG, "setChatOnline ERROR");
                    trackExceptionErrors(e, "authenticationError");
                    this.chatMetricsAnalytics.trackOFConnectionErrorEvent(e.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.jivesoftware.smack.ConnectionListener
    public void connectionClosed() {
        LogInstrumentation.d(DEBUG_TAG, "connectionClosed");
        this.chatConnectionStatus.setConnectionStatus(2);
        this.messageRetrySystem.onConnectionClose();
        this.smackManagersHandler.shutdownManagers();
        this.reconnectionManager.pause();
    }

    @Override // org.jivesoftware.smack.ConnectionListener
    public void connectionClosedOnError(Exception e) {
        if (!this.shipConnectivityLiveData.isConnected() || !this.userDataValues.isUserAuthenticated() || this.userDataValues.isUserDeactivated()) {
            LogInstrumentation.d(DEBUG_TAG, "connectionClosedOnError BUT redirecting to connectionClose.");
            connectionClosed();
            return;
        }
        LogInstrumentation.d(DEBUG_TAG, "connectionClosedOnError");
        this.chatConnectionStatus.setConnectionStatus(3);
        this.messageRetrySystem.onConnectionClose();
        this.smackManagersHandler.shutdownManagers();
        this.minorDeactivationManager.connectionClosedOnError(e);
        this.reconnectionManager.start();
        trackToNewRelic(e);
    }

    private void trackToNewRelic(final Exception e) {
        if (e instanceof SASLErrorException) {
            String string = ((SASLErrorException) e).getSASLFailure().getSASLError().toString();
            if ("account-disabled".equals(string)) {
                this.chatMetricsAnalytics.trackOFConnectionCustomEvent("unauthorized", e.getMessage());
                return;
            } else if ("not-authorized".equals(string)) {
                this.chatMetricsAnalytics.trackOFConnectionCustomEvent(C4Replicator.REPLICATOR_AUTH_PASSWORD, e.getMessage());
                return;
            } else {
                this.chatMetricsAnalytics.trackOFConnectionErrorEvent(e.getMessage());
                return;
            }
        }
        this.chatMetricsAnalytics.trackOFConnectionErrorEvent(e.getMessage());
    }

    public void trackExceptionErrors(Exception e, String eventName) {
        e.printStackTrace();
        this.chatMetricsAnalytics.recordHandledException(e);
        if (this.chatErrorAlreadyTracked) {
            return;
        }
        setChatErrorAlreadyTracked(true);
        this.chatMetricsAnalytics.trackUserNotConnectedToOF(this.userDataValues, e.getMessage(), eventName);
    }

    public void setChatErrorAlreadyTracked(boolean chatErrorAlreadyTracked) {
        this.chatErrorAlreadyTracked = chatErrorAlreadyTracked;
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.ReconnectionManager.ReconnectionListener
    public void reconnect() {
        execute();
    }
}
