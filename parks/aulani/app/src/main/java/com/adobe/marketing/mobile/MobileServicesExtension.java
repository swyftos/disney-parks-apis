package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesExtension extends Extension {
    protected ExecutorService executor;
    private List<String> messageEventDependencies;
    private List<String> messageEventSoftDependencies;
    private MobileServicesMessagesDataBuilder mobileServicesMessagesDataBuilder;
    private Map<String, String> sharedData;
    protected ConcurrentLinkedQueue<MobileServicesUnprocessedEvent> unprocessedEvents;

    @Override // com.adobe.marketing.mobile.Extension
    protected void onUnregistered() {
    }

    protected MobileServicesExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        LegacyConfig.setContext(App.getAppContext());
        this.executor = Executors.newSingleThreadExecutor();
        this.mobileServicesMessagesDataBuilder = new MobileServicesMessagesDataBuilder(this);
        this.unprocessedEvents = new ConcurrentLinkedQueue<>();
        ArrayList arrayList = new ArrayList();
        this.messageEventDependencies = arrayList;
        arrayList.add("com.adobe.module.configuration");
        this.messageEventDependencies.add("com.adobe.module.lifecycle");
        this.messageEventDependencies.add("com.adobe.module.analytics");
        this.messageEventDependencies.add("com.adobe.module.identity");
        ArrayList arrayList2 = new ArrayList();
        this.messageEventSoftDependencies = arrayList2;
        arrayList2.add("com.adobe.module.userProfile");
        ExtensionErrorCallback<ExtensionError> extensionErrorCallback = new ExtensionErrorCallback<ExtensionError>() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.1
            public void error(ExtensionError extensionError) {
                Log.warning("Mobile Services Extension", "Failed to register listener", new Object[0]);
            }
        };
        getApi().registerEventListener(EventType.GENERIC_TRACK.getName(), EventSource.REQUEST_CONTENT.getName(), MobileServicesAnalyticsRequestListener.class, extensionErrorCallback);
        getApi().registerEventListener(EventType.RULES_ENGINE.getName(), EventSource.RESPONSE_CONTENT.getName(), MobileServicesRulesResponseContentListener.class, extensionErrorCallback);
        getApi().registerEventListener(EventType.HUB.getName(), EventSource.SHARED_STATE.getName(), MobileServicesHubSharedStateListener.class, extensionErrorCallback);
        getApi().registerEventListener("mobileservices", EventSource.REQUEST_CONTENT.getName(), MobileServicesRequestListener.class, extensionErrorCallback);
        getApi().registerEventListener(EventType.LIFECYCLE.getName(), EventSource.RESPONSE_CONTENT.getName(), MobileServicesLifecycleResponseListener.class, extensionErrorCallback);
        getApi().registerEventListener(EventType.GENERIC_DATA.getName(), EventSource.OS.getName(), MobileServicesGenericDataOSListener.class, extensionErrorCallback);
        getApi().registerEventListener(EventType.GENERIC_LIFECYLE.getName(), EventSource.REQUEST_CONTENT.getName(), MobileServicesLifecycleRequestListener.class, extensionErrorCallback);
        this.sharedData = new HashMap();
        LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.2
            @Override // java.lang.Runnable
            public void run() {
                LegacyAcquisition.init();
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "Mobile Services";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return "1.1.5";
    }

    protected static void collectV3ReferrerData(String str) {
        MobileCore.dispatchEvent(new Event.Builder("MobileServices_Ugid", "mobileservices", EventSource.REQUEST_CONTENT.getName()).setEventData(new HashMap<String, Object>(str) { // from class: com.adobe.marketing.mobile.MobileServicesExtension.3
            final /* synthetic */ String val$guid;

            {
                this.val$guid = str;
                put("guid", str);
            }
        }).build(), null);
    }

    protected static void collectAcquisitionData(Map<String, Object> map, Map<String, Object> map2) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        if (map2 == null || map2.size() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            if (entry.getValue() != null) {
                map4.put(entry.getKey(), entry.getValue().toString());
            }
        }
        if (map != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                if (entry2.getValue() != null) {
                    map3.put(entry2.getKey(), entry2.getValue().toString());
                }
            }
        }
        MobileCore.dispatchEvent(new Event.Builder("MobileServices_Acquisition_Request", "mobileservices", EventSource.REQUEST_CONTENT.getName()).setEventData(new HashMap<String, Object>(map3, map4) { // from class: com.adobe.marketing.mobile.MobileServicesExtension.4
            final /* synthetic */ Map val$dataToShareStringMap;
            final /* synthetic */ Map val$dataToTrackStringMap;

            {
                this.val$dataToTrackStringMap = map3;
                this.val$dataToShareStringMap = map4;
                put("acquisitiondata", map3);
                put("persisteddata", map4);
            }
        }).build(), null);
    }

    protected static void trackInternalAction(String str, Map<String, String> map) {
        EventData eventData = new EventData();
        eventData.putString("action", str);
        eventData.putStringMap("contextdata", map);
        eventData.putBoolean(AnalyticsConstants.EventDataKeys.Analytics.TRACK_INTERNAL, true);
        MobileCore.dispatchEvent(new Event.Builder("MobileServices_Analytics_Track", EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT).setData(eventData).build(), null);
    }

    void processEvents() {
        while (!this.unprocessedEvents.isEmpty()) {
            MobileServicesUnprocessedEvent mobileServicesUnprocessedEventPeek = this.unprocessedEvents.peek();
            if (!mobileServicesUnprocessedEventPeek.isReadyToProcess()) {
                return;
            }
            Map<String, EventData> sharedState = mobileServicesUnprocessedEventPeek.getSharedState();
            EventSource eventSource = mobileServicesUnprocessedEventPeek.getEvent().getEventSource();
            EventType eventType = mobileServicesUnprocessedEventPeek.getEvent().getEventType();
            updateConfig(getApi().getSharedEventState("com.adobe.module.configuration", mobileServicesUnprocessedEventPeek.getEvent(), null));
            if ((eventType == EventType.ANALYTICS || eventType == EventType.GENERIC_TRACK) && eventSource == EventSource.REQUEST_CONTENT) {
                this.mobileServicesMessagesDataBuilder.process(mobileServicesUnprocessedEventPeek.getEvent(), sharedState, this.sharedData);
            }
            if (eventType == EventType.LIFECYCLE && eventSource == EventSource.RESPONSE_CONTENT) {
                this.mobileServicesMessagesDataBuilder.process(mobileServicesUnprocessedEventPeek.getEvent(), sharedState, this.sharedData);
                LegacyAcquisition.start(null);
            }
            if (eventType.getName().equals("mobileservices") && eventSource == EventSource.REQUEST_CONTENT) {
                String strOptString = sharedState.get("com.adobe.module.identity").optString("advertisingidentifier", (String) null);
                String strOptString2 = mobileServicesUnprocessedEventPeek.getEvent().getData().optString("guid", (String) null);
                LegacyAcquisition.start(null);
                LegacyReferrerHandler.handleV3Acquisition(strOptString2, strOptString);
            }
            if (eventType == EventType.GENERIC_DATA && eventSource == EventSource.OS) {
                LegacyAcquisition.start(mobileServicesUnprocessedEventPeek.getEvent().getEventData());
            }
            this.unprocessedEvents.poll();
        }
    }

    protected void handleAnalyticsEvent(final Event event) {
        this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.5
            @Override // java.lang.Runnable
            public void run() {
                MobileServicesExtension.this.unprocessedEvents.add(new MobileServicesUnprocessedEvent(MobileServicesExtension.this.getApi(), event, MobileServicesExtension.this.messageEventDependencies, MobileServicesExtension.this.messageEventSoftDependencies));
                MobileServicesExtension.this.processEvents();
            }
        });
    }

    void handleLifecycleResponseEvent(final Event event) {
        this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.6
            @Override // java.lang.Runnable
            public void run() {
                if (event.getData().optString(AnalyticsConstants.EventDataKeys.Lifecycle.SESSION_EVENT, "").equals("start")) {
                    LegacyMobileConfig.getInstance().downloadRemoteConfigs();
                }
                MobileServicesExtension.this.unprocessedEvents.add(new MobileServicesUnprocessedEvent(MobileServicesExtension.this.getApi(), event, MobileServicesExtension.this.messageEventDependencies, MobileServicesExtension.this.messageEventSoftDependencies));
                MobileServicesExtension.this.processEvents();
            }
        });
    }

    void handleLifecycleRequestEvent(final Event event) {
        this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.7
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = event.getData().optString("action", "");
                if ("start".equals(strOptString)) {
                    LegacyAcquisition.onResumeActivity(App.getCurrentActivity());
                } else if ("pause".equals(strOptString)) {
                    LegacyAcquisition.onPauseActivity();
                }
            }
        });
    }

    void processGenericOSEvent(final Event event) {
        this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.8
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add("com.adobe.module.configuration");
                MobileServicesExtension.this.unprocessedEvents.add(new MobileServicesUnprocessedEvent(MobileServicesExtension.this.getApi(), event, arrayList, null));
                MobileServicesExtension.this.processEvents();
            }
        });
    }

    protected void handleSharedStateEvent(Event event) {
        String strOptString = event.getData().optString("stateowner", "");
        if (strOptString.equals("com.adobe.module.configuration")) {
            Map sharedEventState = getApi().getSharedEventState("com.adobe.module.configuration", event, null);
            if (sharedEventState != null) {
                updateConfig(sharedEventState);
            }
        } else if (strOptString.equals("com.adobe.module.identity")) {
            MobileServicesState.getSharedInstance().updateIdentitySharedState(getApi().getSharedEventState("com.adobe.module.identity", event, null));
        } else if (strOptString.equals("com.adobe.module.analytics")) {
            MobileServicesState.getSharedInstance().updateAnalyticsSharedState(getApi().getSharedEventState("com.adobe.module.analytics", event, null));
        }
        this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.9
            @Override // java.lang.Runnable
            public void run() {
                MobileServicesExtension.this.processEvents();
            }
        });
    }

    protected void handleMobileServicesEvent(final Event event) {
        if (event.getData().optString("guid", (String) null) != null) {
            this.executor.execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServicesExtension.10
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("com.adobe.module.configuration");
                    arrayList.add("com.adobe.module.identity");
                    MobileServicesExtension.this.unprocessedEvents.add(new MobileServicesUnprocessedEvent(MobileServicesExtension.this.getApi(), event, arrayList, null));
                    MobileServicesExtension.this.processEvents();
                }
            });
            return;
        }
        Map<? extends String, ? extends String> mapOptStringMap = event.getData().optStringMap("persisteddata", (Map) null);
        Map mapOptStringMap2 = event.getData().optStringMap("acquisitiondata", (Map) null);
        if (mapOptStringMap != null && mapOptStringMap.size() > 0) {
            this.sharedData.putAll(mapOptStringMap);
        }
        if (mapOptStringMap2 == null || mapOptStringMap2.size() <= 0) {
            return;
        }
        MobileCore.dispatchEvent(new Event.Builder("MobileServices_Acquisition_Response", EventType.ACQUISITION.getName(), EventSource.RESPONSE_CONTENT.getName()).setEventData(new HashMap<String, Object>(mapOptStringMap2) { // from class: com.adobe.marketing.mobile.MobileServicesExtension.11
            final /* synthetic */ Map val$acquisitionData;

            {
                this.val$acquisitionData = mapOptStringMap2;
                put("contextdata", mapOptStringMap2);
            }
        }).build(), null);
    }

    protected void checkV4Messages(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        LegacyMessages.checkForInAppMessage(map, map2, map3);
    }

    protected Map<String, String> getSharedData() {
        return this.sharedData;
    }

    private void updateConfig(Map<String, Object> map) {
        String string;
        if (map == null) {
            return;
        }
        MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(String.valueOf(map.get("global.privacy")));
        String string2 = map.get("mobile.messagesUrl") != null ? map.get("mobile.messagesUrl").toString() : null;
        String string3 = map.get("mobile.acquisitionAppId") != null ? map.get("mobile.acquisitionAppId").toString() : null;
        int iIntValue = MobileServicesConstants.ACQUISITION_TIMEOUT_DEFAULT.intValue();
        if (map.get("mobile.acquisitionTimeout") != null) {
            iIntValue = Integer.valueOf(map.get("mobile.acquisitionTimeout").toString()).intValue();
        }
        int i = iIntValue;
        if (map.get("mobile.acquisitionServer") == null) {
            string = "c00.adobe.com";
        } else {
            string = map.get("mobile.acquisitionServer").toString();
        }
        LegacyMobileConfig.getInstance().updateConfig(string, string2, mobilePrivacyStatusFromString, string3, i);
    }
}
