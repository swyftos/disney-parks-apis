package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.EventUtils;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class MessagingExtension extends Extension {
    private static final String SELF_TAG = "MessagingExtension";
    final ContentCardRulesEngine contentCardRulesEngine;
    final EdgePersonalizationResponseHandler edgePersonalizationResponseHandler;
    private boolean initialMessageFetchComplete;
    final LaunchRulesEngine messagingRulesEngine;
    private SerialWorkDispatcher<Event> serialWorkDispatcher;
    static final Object completionHandlersMutex = new Object();
    static List<CompletionHandler> completionHandlers = new ArrayList();

    @Override // com.adobe.marketing.mobile.Extension
    protected void onUnregistered() {
    }

    MessagingExtension(ExtensionApi extensionApi) {
        this(extensionApi, null, null, null);
    }

    MessagingExtension(ExtensionApi extensionApi, LaunchRulesEngine launchRulesEngine, ContentCardRulesEngine contentCardRulesEngine, EdgePersonalizationResponseHandler edgePersonalizationResponseHandler) {
        super(extensionApi);
        this.initialMessageFetchComplete = false;
        launchRulesEngine = launchRulesEngine == null ? new LaunchRulesEngine("com.adobe.messaging.rulesengine", extensionApi) : launchRulesEngine;
        this.messagingRulesEngine = launchRulesEngine;
        contentCardRulesEngine = contentCardRulesEngine == null ? new ContentCardRulesEngine("com.adobe.messagingContentCard.rulesengine", extensionApi) : contentCardRulesEngine;
        this.contentCardRulesEngine = contentCardRulesEngine;
        this.edgePersonalizationResponseHandler = edgePersonalizationResponseHandler == null ? new EdgePersonalizationResponseHandler(this, extensionApi, launchRulesEngine, contentCardRulesEngine) : edgePersonalizationResponseHandler;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.messaging";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return MessagingConstants.LOG_TAG;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Messaging.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        super.onRegistered();
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processEvent(event);
            }
        });
        getApi().registerEventListener(EventType.MESSAGING, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processEvent(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE, "personalization:decisions", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processEvent(event);
            }
        });
        getApi().registerEventListener(EventType.WILDCARD, EventSource.WILDCARD, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleWildcardEvents(event);
            }
        });
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRuleEngineResponseEvents(event);
            }
        });
        getApi().registerEventListener(EventType.MESSAGING, EventSource.CONTENT_COMPLETE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processEvent(event);
            }
        });
        getApi().registerEventListener(EventType.MESSAGING, "com.adobe.eventSource.eventHistoryWrite", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.processEvent(event);
            }
        });
        getApi().registerEventListener(EventType.SYSTEM, EventSource.DEBUG, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleDebugEvent(event);
            }
        });
        if (this.serialWorkDispatcher == null) {
            this.serialWorkDispatcher = new SerialWorkDispatcher<>("MessagingEvents", new SerialWorkDispatcher.WorkHandler() { // from class: com.adobe.marketing.mobile.messaging.MessagingExtension$$ExternalSyntheticLambda4
                public final boolean doWork(Object obj) {
                    return MessagingExtension.$r8$lambda$ThJ0iZQNN9CTiA5lGpTRg7n3AWM(this.f$0, (Event) obj);
                }
            });
        }
        this.edgePersonalizationResponseHandler.setSerialWorkDispatcher(this.serialWorkDispatcher);
        this.serialWorkDispatcher.start();
    }

    public static /* synthetic */ boolean $r8$lambda$ThJ0iZQNN9CTiA5lGpTRg7n3AWM(MessagingExtension messagingExtension, Event event) {
        messagingExtension.getClass();
        if (InternalMessagingUtils.isGetPropositionsEvent(event)) {
            messagingExtension.edgePersonalizationResponseHandler.retrieveInMemoryPropositions(InternalMessagingUtils.getSurfaces(event), event);
            return true;
        }
        if (event.getType().equals(EventType.EDGE)) {
            return !messagingExtension.edgePersonalizationResponseHandler.getRequestedSurfacesForEventId().containsKey(event.getUniqueIdentifier());
        }
        return true;
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (!hasValidSharedState("com.adobe.module.configuration", event)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Event processing is paused - waiting for valid Configuration", new Object[0]);
            return false;
        }
        if (!hasValidXdmSharedState("com.adobe.edge.identity", event)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Event processing is paused - waiting for valid XDM shared state from Edge Identity extension.", new Object[0]);
            return false;
        }
        if (!this.initialMessageFetchComplete) {
            this.edgePersonalizationResponseHandler.fetchPropositions(event, null);
            this.initialMessageFetchComplete = true;
        }
        return true;
    }

    void handleDebugEvent(Event event) {
        if (EventType.RULES_ENGINE.equals(EventUtils.getDebugEventType(event)) && EventSource.RESPONSE_CONTENT.equals(EventUtils.getDebugEventSource(event))) {
            if (!InternalMessagingUtils.isSchemaConsequence(event) || MapUtils.isNullOrEmpty(event.getEventData())) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "handleDebugEvent - Ignoring rule consequence event. Either consequence is not of type 'schema' or 'eventData' is nil.", new Object[0]);
                return;
            }
            PropositionItem propositionItemFromSchemaConsequenceEvent = PropositionItem.fromSchemaConsequenceEvent(event);
            if (propositionItemFromSchemaConsequenceEvent == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "handleDebugEvent -  Ignoring rule consequence event, could not create propositionItem", new Object[0]);
            } else {
                if (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[propositionItemFromSchemaConsequenceEvent.getSchema().ordinal()] != 1) {
                    return;
                }
                this.edgePersonalizationResponseHandler.createInAppMessage(propositionItemFromSchemaConsequenceEvent);
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.MessagingExtension$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType;

        static {
            int[] iArr = new int[SchemaType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType = iArr;
            try {
                iArr[SchemaType.INAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    void handleWildcardEvents(Event event) {
        String name = event.getName();
        if (!StringUtils.isNullOrEmpty(name) && name.equals("Rule Consequence Event (Spoof)")) {
            if (!InternalMessagingUtils.isSchemaConsequence(event)) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "handleWildcardEvents - Ignoring rule consequence event(spoof), consequence is not of type 'schema'", new Object[0]);
                return;
            } else {
                this.edgePersonalizationResponseHandler.createInAppMessage(PropositionItem.fromSchemaConsequenceEvent(event));
                return;
            }
        }
        this.messagingRulesEngine.processEvent(event);
        this.edgePersonalizationResponseHandler.updateQualifiedContentCardsForEvent(event);
    }

    void handleRuleEngineResponseEvents(Event event) {
        PropositionItem propositionItemFromSchemaConsequenceEvent = PropositionItem.fromSchemaConsequenceEvent(event);
        if (propositionItemFromSchemaConsequenceEvent == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "handleSchemaConsequence -  Ignoring rule consequence event, propositionItem is null", new Object[0]);
        } else {
            if (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[propositionItemFromSchemaConsequenceEvent.getSchema().ordinal()] != 1) {
                return;
            }
            this.edgePersonalizationResponseHandler.createInAppMessage(propositionItemFromSchemaConsequenceEvent);
        }
    }

    void processEvent(Event event) {
        if (!eventIsValid(event)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Event or EventData is null, ignoring the event.", new Object[0]);
            return;
        }
        if (InternalMessagingUtils.isRefreshMessagesEvent(event)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Processing manual request to refresh In-App Message definitions from the remote.", new Object[0]);
            this.edgePersonalizationResponseHandler.fetchPropositions(event, null);
            return;
        }
        if (InternalMessagingUtils.isUpdatePropositionsEvent(event)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Processing request to retrieve propositions from the remote.", new Object[0]);
            this.edgePersonalizationResponseHandler.fetchPropositions(event, InternalMessagingUtils.getSurfaces(event));
            return;
        }
        if (InternalMessagingUtils.isGetPropositionsEvent(event)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Processing request to get cached proposition content.", new Object[0]);
            this.serialWorkDispatcher.offer(event);
            return;
        }
        if (InternalMessagingUtils.isTrackingPropositionsEvent(event)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Processing request to track propositions.", new Object[0]);
            trackMessages(event);
            return;
        }
        if (InternalMessagingUtils.isGenericIdentityRequestEvent(event)) {
            handlePushToken(event);
            return;
        }
        if (InternalMessagingUtils.isMessagingRequestContentEvent(event)) {
            String strOptString = DataReader.optString(getSharedState("com.adobe.module.configuration", event), "messaging.eventDataset", "");
            if (StringUtils.isNullOrEmpty(strOptString)) {
                InternalMessagingUtils.sendTrackingResponseEvent(PushTrackingStatus.NO_DATASET_CONFIGURED, getApi(), event);
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track push notification interaction, experience event dataset id is empty. Check the messaging launch extension to add the experience event dataset.", new Object[0]);
                return;
            } else {
                handleTrackingInfo(event, strOptString);
                return;
            }
        }
        if (InternalMessagingUtils.isEdgePersonalizationDecisionEvent(event)) {
            this.edgePersonalizationResponseHandler.handleEdgePersonalizationNotification(event);
        } else if (InternalMessagingUtils.isPersonalizationRequestCompleteEvent(event)) {
            this.edgePersonalizationResponseHandler.handleProcessCompletedEvent(event);
        } else if (InternalMessagingUtils.isEventHistoryDisqualifyEvent(event)) {
            this.edgePersonalizationResponseHandler.handleEventHistoryDisqualifyEvent(event);
        }
    }

    void trackMessages(Event event) {
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "propositioninteraction", new HashMap());
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot track proposition item, proposition interaction XDM is not available.", new Object[0]);
        } else {
            sendPropositionInteraction(mapOptTypedMap);
        }
    }

    void handlePushToken(Event event) {
        String strOptString = DataReader.optString(event.getEventData(), "pushidentifier", (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to sync push token, token is null or empty.", new Object[0]);
            return;
        }
        String sharedStateEcid = InternalMessagingUtils.getSharedStateEcid(getXDMSharedState("com.adobe.edge.identity", event));
        if (StringUtils.isNullOrEmpty(sharedStateEcid)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to sync the push token. ECID is unavailable for the user.", new Object[0]);
            return;
        }
        Map<String, Object> profileEventData = getProfileEventData(strOptString, sharedStateEcid);
        if (profileEventData == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("pushidentifier", strOptString);
        getApi().createSharedState(map, event);
        InternalMessagingUtils.sendEvent("Push notification profile edge event", EventType.EDGE, EventSource.REQUEST_CONTENT, profileEventData, getApi(), event);
    }

    private void handleTrackingInfo(Event event, String str) {
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null) {
            InternalMessagingUtils.sendTrackingResponseEvent(PushTrackingStatus.UNKNOWN_ERROR, getApi(), event);
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track push notification interaction, eventData is null.", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(eventData, "eventType", "");
        String strOptString2 = DataReader.optString(eventData, "messageId", "");
        boolean zOptBoolean = DataReader.optBoolean(eventData, "applicationOpened", false);
        String strOptString3 = DataReader.optString(eventData, PushTemplateConstants.TrackingKeys.ACTION_ID, (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            InternalMessagingUtils.sendTrackingResponseEvent(PushTrackingStatus.UNKNOWN_ERROR, getApi(), event);
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track push notification interaction, eventType is either null or empty.", new Object[0]);
            return;
        }
        if (StringUtils.isNullOrEmpty(strOptString2)) {
            InternalMessagingUtils.sendTrackingResponseEvent(PushTrackingStatus.INVALID_MESSAGE_ID, getApi(), event);
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track push notification interaction, messageId is either null or empty.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("datasetId", str);
        map.put("collect", map2);
        Map<String, Object> xdmData = getXdmData(strOptString, strOptString2, strOptString3);
        addApplicationData(zOptBoolean, xdmData);
        addXDMData(eventData, xdmData);
        HashMap map3 = new HashMap();
        map3.put("xdm", xdmData);
        map3.put("meta", map);
        InternalMessagingUtils.sendTrackingResponseEvent(PushTrackingStatus.TRACKING_INITIATED, getApi(), event);
        InternalMessagingUtils.sendEvent("Push tracking edge event", EventType.EDGE, EventSource.REQUEST_CONTENT, map3, getApi(), event);
    }

    public void sendPropositionInteraction(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("xdm", map);
        InternalMessagingUtils.sendEvent("Messaging interaction event", EventType.EDGE, EventSource.REQUEST_CONTENT, map2, getApi(), null);
    }

    public static void addCompletionHandler(CompletionHandler completionHandler) {
        synchronized (completionHandlersMutex) {
            completionHandlers.add(completionHandler);
        }
    }

    CompletionHandler completionHandlerForOriginatingEventId(String str) {
        synchronized (completionHandlersMutex) {
            try {
                for (CompletionHandler completionHandler : new ArrayList(completionHandlers)) {
                    if (completionHandler.originatingEventId.equals(str)) {
                        completionHandlers.remove(completionHandler);
                        return completionHandler;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    CompletionHandler completionHandlerForEdgeRequestEventId(String str) {
        synchronized (completionHandlersMutex) {
            try {
                for (CompletionHandler completionHandler : new ArrayList(completionHandlers)) {
                    if (completionHandler.edgeRequestEventId.equals(str)) {
                        completionHandlers.remove(completionHandler);
                        return completionHandler;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Map<String, Object> getProfileEventData(String str, String str2) {
        if (str2 == null) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to sync push token, ECID is null.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put("code", "ECID");
        HashMap map2 = new HashMap();
        map2.put("namespace", map);
        map2.put("id", str2);
        ArrayList arrayList = new ArrayList();
        HashMap map3 = new HashMap();
        map3.put("identity", map2);
        map3.put("appID", ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName());
        map3.put("token", str);
        map3.put("platform", "fcm");
        map3.put("denylisted", Boolean.FALSE);
        arrayList.add(map3);
        HashMap map4 = new HashMap();
        map4.put("pushNotificationDetails", arrayList);
        HashMap map5 = new HashMap();
        map5.put("data", map4);
        return map5;
    }

    private Map<String, Object> getXdmData(String str, String str2, String str3) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        if (str3 != null) {
            map3.put("actionID", str3);
            map2.put("customAction", map3);
        }
        map2.put("pushProvider", "fcm");
        map2.put("pushProviderMessageID", str2);
        map.put("eventType", str);
        map.put("pushNotificationTracking", map2);
        return map;
    }

    private void addApplicationData(boolean z, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("value", Integer.valueOf(z ? 1 : 0));
        map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.LAUNCHES, map3);
        map.put("application", map2);
    }

    private void addXDMData(Map<String, Object> map, Map<String, Object> map2) {
        String strOptString = DataReader.optString(map, "adobe_xdm", "");
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to send Adobe data with the tracking data, Adobe XDM data is null.", new Object[0]);
            return;
        }
        try {
            Map map3 = JSONUtils.toMap(new JSONObject(strOptString));
            if (map3 == null) {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to send Adobe data with the tracking data, Adobe XDM data conversion to map failed.", new Object[0]);
                return;
            }
            Map<? extends String, ? extends Object> map4 = (map3.containsKey("cjm") && (map3.get("cjm") instanceof Map)) ? (Map) map3.get("cjm") : null;
            if (map3.containsKey("mixins") && (map3.get("mixins") instanceof Map)) {
                map4 = (Map) map3.get("mixins");
            }
            if (map4 == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to send cjm xdm data with the tracking, Missing XDM data.", new Object[0]);
                return;
            }
            map2.putAll(map4);
            if (map4.containsKey("_experience") && (map4.get("_experience") instanceof Map)) {
                Map map5 = (Map) map4.get("_experience");
                if (map5.containsKey("customerJourneyManagement") && (map5.get("customerJourneyManagement") instanceof Map)) {
                    Map map6 = (Map) map5.get("customerJourneyManagement");
                    map6.putAll(JSONUtils.toMap(new JSONObject("{\n   \"messageProfile\":{\n      \"channel\":{\n         \"_id\":\"https://ns.adobe.com/xdm/channels/push\"\n      }\n   },\n   \"pushChannelContext\":{\n      \"platform\":\"fcm\"\n   }\n}")));
                    map5.put("customerJourneyManagement", map6);
                    map2.put("_experience", map5);
                    return;
                }
                return;
            }
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to send CJM XDM data with the tracking, required keys are missing.", new Object[0]);
        } catch (ClassCastException | JSONException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to send Adobe data with the tracking data, Adobe data is malformed : %s", e.getMessage());
        }
    }

    private boolean hasValidSharedState(String str, Event event) {
        Map<String, Object> value;
        SharedStateResult sharedState = getApi().getSharedState(str, event, false, SharedStateResolution.LAST_SET);
        return (sharedState == null || (value = sharedState.getValue()) == null || value.isEmpty()) ? false : true;
    }

    private boolean hasValidXdmSharedState(String str, Event event) {
        Map<String, Object> value;
        SharedStateResult xDMSharedState = getApi().getXDMSharedState(str, event, false, SharedStateResolution.LAST_SET);
        return (xDMSharedState == null || (value = xDMSharedState.getValue()) == null || value.isEmpty()) ? false : true;
    }

    private Map<String, Object> getSharedState(String str, Event event) {
        SharedStateResult sharedState = getApi().getSharedState(str, event, false, SharedStateResolution.LAST_SET);
        if (sharedState == null) {
            return null;
        }
        return sharedState.getValue();
    }

    private Map<String, Object> getXDMSharedState(String str, Event event) {
        SharedStateResult xDMSharedState = getApi().getXDMSharedState(str, event, false, SharedStateResolution.LAST_SET);
        if (xDMSharedState == null) {
            return null;
        }
        return xDMSharedState.getValue();
    }

    private boolean eventIsValid(Event event) {
        return (event == null || event.getEventData() == null) ? false : true;
    }

    SerialWorkDispatcher<Event> getSerialWorkDispatcher() {
        return this.serialWorkDispatcher;
    }

    void setSerialWorkDispatcher(SerialWorkDispatcher<Event> serialWorkDispatcher) {
        this.serialWorkDispatcher = serialWorkDispatcher;
    }
}
