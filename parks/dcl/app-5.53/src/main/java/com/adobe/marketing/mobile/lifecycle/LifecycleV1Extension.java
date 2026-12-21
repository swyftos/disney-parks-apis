package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleV1Extension {
    private static final String SELF_LOG_TAG = "LifecycleV1Extension";
    private final NamedCollection dataStore;
    private final ExtensionApi extensionApi;
    private final LifecycleState lifecycleState;

    LifecycleV1Extension(NamedCollection namedCollection, DeviceInforming deviceInforming, ExtensionApi extensionApi) {
        this.dataStore = namedCollection;
        this.extensionApi = extensionApi;
        this.lifecycleState = new LifecycleState(namedCollection, deviceInforming);
    }

    void start(Event event, Map<String, Object> map, boolean z) {
        NamedCollection namedCollection;
        long timestampInSeconds = event.getTimestampInSeconds();
        LifecycleSession.SessionInfo sessionInfoStart = this.lifecycleState.start(timestampInSeconds, DataReader.optStringMap(event.getEventData(), CoreConstants.EventDataKeys.Lifecycle.ADDITIONAL_CONTEXT_DATA, (Map) null), getAdvertisingIdentifier(event), getSessionTimeoutLength(map), z);
        if (sessionInfoStart == null && (namedCollection = this.dataStore) != null) {
            updateLifecycleSharedState(event, namedCollection.getLong("SessionStart", 0L), this.lifecycleState.getContextData());
            return;
        }
        updateLifecycleSharedState(event, timestampInSeconds, this.lifecycleState.getContextData());
        if (sessionInfoStart != null) {
            dispatchSessionStart(timestampInSeconds, sessionInfoStart.getStartTimestampInSeconds(), sessionInfoStart.getPauseTimestampInSeconds(), event);
        }
    }

    void pause(Event event) {
        this.lifecycleState.pause(event);
    }

    void onRegistered() {
        updateLifecycleSharedState(null, 0L, this.lifecycleState.computeBootData());
    }

    private String getAdvertisingIdentifier(Event event) {
        SharedStateResult sharedState = this.extensionApi.getSharedState("com.adobe.module.identity", event, false, SharedStateResolution.ANY);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            return null;
        }
        return DataReader.optString(sharedState.getValue(), "advertisingidentifier", (String) null);
    }

    private long getSessionTimeoutLength(Map<String, Object> map) {
        return DataReader.optLong(map, AnalyticsConstants.EventDataKeys.Configuration.LIFECYCLE_SESSION_TIMEOUT, 300L);
    }

    private void updateLifecycleSharedState(Event event, long j, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.MAX_SESSION_LENGTH, Long.valueOf(LifecycleConstants.MAX_SESSION_LENGTH_SECONDS));
        map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, map);
        map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.SESSION_START_TIMESTAMP, Long.valueOf(TimeUnit.SECONDS.toMillis(j)));
        this.extensionApi.createSharedState(map2, event);
    }

    private void dispatchSessionStart(long j, long j2, long j3, Event event) {
        HashMap map = new HashMap();
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.LIFECYCLE_CONTEXT_DATA, this.lifecycleState.getContextData());
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.SESSION_EVENT, "start");
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.MAX_SESSION_LENGTH, Long.valueOf(LifecycleConstants.MAX_SESSION_LENGTH_SECONDS));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.SESSION_START_TIMESTAMP, Long.valueOf(timeUnit.toMillis(j)));
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_SESSION_START_TIMESTAMP, Long.valueOf(timeUnit.toMillis(j2)));
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_SESSION_PAUSE_TIMESTAMP, Long.valueOf(timeUnit.toMillis(j3)));
        this.extensionApi.dispatch(new Event.Builder("LifecycleStart", EventType.LIFECYCLE, EventSource.RESPONSE_CONTENT).setEventData(map).chainToParentEvent(event).build());
    }
}
