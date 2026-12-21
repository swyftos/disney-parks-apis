package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleV2Extension {
    private static final String SELF_LOG_TAG = "LifecycleV2Extension";
    private final long BACKDATE_TIMESTAMP_OFFSET_MILLIS;
    private final NamedCollection dataStore;
    private final LifecycleV2DataStoreCache dataStoreCache;
    private final DeviceInforming deviceInfoService;
    private final ExtensionApi extensionApi;
    private final LifecycleV2StateManager stateManager;
    private final LifecycleV2MetricsBuilder xdmMetricsBuilder;

    private boolean isCloseUnknown(long j, long j2) {
        return j <= 0 || j > j2;
    }

    LifecycleV2Extension(NamedCollection namedCollection, DeviceInforming deviceInforming, ExtensionApi extensionApi) {
        this(namedCollection, deviceInforming, null, extensionApi);
    }

    LifecycleV2Extension(NamedCollection namedCollection, DeviceInforming deviceInforming, LifecycleV2MetricsBuilder lifecycleV2MetricsBuilder, ExtensionApi extensionApi) {
        this.BACKDATE_TIMESTAMP_OFFSET_MILLIS = 1000L;
        this.dataStore = namedCollection;
        this.deviceInfoService = deviceInforming;
        this.extensionApi = extensionApi;
        this.stateManager = new LifecycleV2StateManager();
        this.dataStoreCache = new LifecycleV2DataStoreCache(namedCollection);
        this.xdmMetricsBuilder = lifecycleV2MetricsBuilder == null ? new LifecycleV2MetricsBuilder(deviceInforming) : lifecycleV2MetricsBuilder;
    }

    void start(final Event event, final boolean z) {
        this.stateManager.updateState(LifecycleV2StateManager.State.START, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleV2Extension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                LifecycleV2Extension.m362$r8$lambda$aKS8x89N6uKjSstoWnhIgawNmA(this.f$0, z, event, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$aKS8x89N6uKjSstoWnhIg-awNmA, reason: not valid java name */
    public static /* synthetic */ void m362$r8$lambda$aKS8x89N6uKjSstoWnhIgawNmA(LifecycleV2Extension lifecycleV2Extension, boolean z, Event event, Boolean bool) {
        lifecycleV2Extension.getClass();
        if (bool.booleanValue()) {
            if (!z && lifecycleV2Extension.isCloseUnknown(lifecycleV2Extension.dataStoreCache.getAppStartTimestampMillis(), lifecycleV2Extension.dataStoreCache.getAppPauseTimestampMillis())) {
                lifecycleV2Extension.dispatchApplicationClose(lifecycleV2Extension.xdmMetricsBuilder.buildAppCloseXDMData(lifecycleV2Extension.dataStoreCache.getAppStartTimestampMillis(), lifecycleV2Extension.dataStoreCache.getCloseTimestampMillis(), event.getTimestamp() - 1000, true), event);
            }
            long timestamp = event.getTimestamp();
            lifecycleV2Extension.dataStoreCache.setAppStartTimestamp(timestamp);
            lifecycleV2Extension.dispatchApplicationLaunch(lifecycleV2Extension.xdmMetricsBuilder.buildAppLaunchXDMData(timestamp, z, lifecycleV2Extension.isUpgrade()), DataReader.optStringMap(event.getEventData(), CoreConstants.EventDataKeys.Lifecycle.ADDITIONAL_CONTEXT_DATA, (Map) null), event);
            lifecycleV2Extension.persistAppVersion();
        }
    }

    void pause(final Event event) {
        this.stateManager.updateState(LifecycleV2StateManager.State.PAUSE, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleV2Extension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                LifecycleV2Extension.$r8$lambda$tsom6XlFuI78ESd0KSThIJMq5tk(this.f$0, event, (Boolean) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$tsom6XlFuI78ESd0KSThIJMq5tk(LifecycleV2Extension lifecycleV2Extension, Event event, Boolean bool) {
        lifecycleV2Extension.getClass();
        if (bool.booleanValue()) {
            long timestamp = event.getTimestamp();
            lifecycleV2Extension.dataStoreCache.setAppPauseTimestamp(timestamp);
            lifecycleV2Extension.dispatchApplicationClose(lifecycleV2Extension.xdmMetricsBuilder.buildAppCloseXDMData(lifecycleV2Extension.dataStoreCache.getAppStartTimestampMillis(), timestamp, timestamp, false), event);
        }
    }

    void updateLastKnownTimestamp(Event event) {
        this.dataStoreCache.setLastKnownTimestamp(event.getTimestamp());
    }

    private boolean isUpgrade() {
        NamedCollection namedCollection = this.dataStore;
        String string = namedCollection != null ? namedCollection.getString("v2LastAppVersion", "") : "";
        return (this.deviceInfoService == null || StringUtils.isNullOrEmpty(string) || string.equalsIgnoreCase(LifecycleUtil.getV2AppVersion(this.deviceInfoService))) ? false : true;
    }

    private void persistAppVersion() {
        DeviceInforming deviceInforming;
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection == null || (deviceInforming = this.deviceInfoService) == null) {
            return;
        }
        namedCollection.setString("v2LastAppVersion", LifecycleUtil.getV2AppVersion(deviceInforming));
    }

    private void dispatchApplicationLaunch(Map<String, Object> map, Map<String, String> map2, Event event) {
        if (map == null || map.isEmpty()) {
            Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Not dispatching application launch event as xdm data was null", new Object[0]);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("xdm", map);
        if (map2 != null && !map2.isEmpty()) {
            map3.put("data", map2);
        }
        this.extensionApi.dispatch(new Event.Builder("Application Launch (Foreground)", EventType.LIFECYCLE, EventSource.APPLICATION_LAUNCH).setEventData(map3).chainToParentEvent(event).build());
    }

    private void dispatchApplicationClose(Map<String, Object> map, Event event) {
        if (map == null || map.isEmpty()) {
            Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Not dispatching application close event as xdm data was null", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("xdm", map);
        this.extensionApi.dispatch(new Event.Builder("Application Close (Background)", EventType.LIFECYCLE, EventSource.APPLICATION_CLOSE).setEventData(map2).chainToParentEvent(event).build());
    }
}
