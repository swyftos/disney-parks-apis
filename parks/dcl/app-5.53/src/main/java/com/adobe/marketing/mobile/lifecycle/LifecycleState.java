package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleState {
    private static final String SELF_LOG_TAG = "LifecycleState";
    private final DeviceInforming deviceInfoService;
    private final LifecycleSession lifecycleSession;
    private final NamedCollection namedCollection;
    private final Map<String, String> lifecycleContextData = new HashMap();
    private final Map<String, String> previousSessionLifecycleContextData = new HashMap();

    LifecycleState(NamedCollection namedCollection, DeviceInforming deviceInforming) {
        this.namedCollection = namedCollection;
        this.deviceInfoService = deviceInforming;
        this.lifecycleSession = new LifecycleSession(namedCollection);
    }

    Map<String, String> computeBootData() {
        HashMap map = new HashMap();
        Map<String, String> contextData = getContextData();
        if (contextData != null) {
            map.putAll(contextData);
        }
        map.putAll(new LifecycleMetricsBuilder(this.deviceInfoService, this.namedCollection, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())).addCoreData().addGenericData().build());
        return map;
    }

    LifecycleSession.SessionInfo start(long j, Map<String, String> map, String str, long j2, boolean z) {
        String string;
        NamedCollection namedCollection = this.namedCollection;
        String string2 = "";
        if (namedCollection != null) {
            string2 = namedCollection.getString("OsVersion", "");
            string = this.namedCollection.getString("AppId", "");
        } else {
            string = "";
        }
        LifecycleMetricsBuilder lifecycleMetricsBuilder = new LifecycleMetricsBuilder(this.deviceInfoService, this.namedCollection, j);
        Map<String, String> mapBuild = lifecycleMetricsBuilder.addCoreData().addGenericData().build();
        if (!z) {
            checkForApplicationUpgrade(mapBuild.get(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID));
        }
        LifecycleSession.SessionInfo sessionInfoStart = this.lifecycleSession.start(j, j2, mapBuild);
        if (sessionInfoStart == null) {
            return null;
        }
        this.lifecycleContextData.clear();
        HashMap map2 = new HashMap();
        if (z) {
            lifecycleMetricsBuilder.addInstallData().addGenericData().addCoreData();
            map2.putAll(lifecycleMetricsBuilder.build());
        } else {
            lifecycleMetricsBuilder.addLaunchData().addUpgradeData(isUpgrade()).addCrashData(sessionInfoStart.isCrash()).addGenericData().addCoreData();
            map2.putAll(lifecycleMetricsBuilder.build());
            map2.putAll(this.lifecycleSession.getSessionData(j, j2, sessionInfoStart));
            if (!StringUtils.isNullOrEmpty(string2)) {
                map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_OS_VERSION, string2);
            }
            if (!StringUtils.isNullOrEmpty(string)) {
                map2.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_APP_ID, string);
            }
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (!StringUtils.isNullOrEmpty(str)) {
            map2.put("advertisingidentifier", str);
        }
        this.lifecycleContextData.putAll(map2);
        persistLifecycleContextData(j);
        return sessionInfoStart;
    }

    void pause(Event event) {
        this.lifecycleSession.pause(event.getTimestampInSeconds());
    }

    void checkForApplicationUpgrade(String str) {
        Map<String, String> contextData;
        if (!isUpgrade() || (contextData = getContextData()) == null || contextData.isEmpty()) {
            return;
        }
        contextData.put(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID, str);
        if (this.lifecycleContextData.isEmpty()) {
            this.previousSessionLifecycleContextData.put(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID, str);
            NamedCollection namedCollection = this.namedCollection;
            if (namedCollection != null) {
                namedCollection.setMap("LifecycleData", contextData);
                return;
            }
            return;
        }
        this.lifecycleContextData.putAll(contextData);
    }

    Map<String, String> getContextData() {
        if (!this.lifecycleContextData.isEmpty()) {
            return this.lifecycleContextData;
        }
        if (!this.previousSessionLifecycleContextData.isEmpty()) {
            return this.previousSessionLifecycleContextData;
        }
        this.previousSessionLifecycleContextData.putAll(getPersistedContextData());
        return this.previousSessionLifecycleContextData;
    }

    void updateContextData(Map<String, String> map) {
        this.lifecycleContextData.putAll(map);
    }

    void updatePreviousSessionLifecycleContextData(Map<String, String> map) {
        this.previousSessionLifecycleContextData.putAll(map);
    }

    Map<String, String> getPersistedContextData() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to read lifecycle data from persistence %s (DataStore)", Log.UNEXPECTED_NULL_VALUE);
            return new HashMap();
        }
        Map<String, String> map = namedCollection.getMap("LifecycleData");
        return map != null ? map : new HashMap();
    }

    private boolean isUpgrade() {
        NamedCollection namedCollection = this.namedCollection;
        String string = namedCollection != null ? namedCollection.getString(MigrationConstants.V5.Lifecycle.LAST_VERSION, "") : "";
        return (this.deviceInfoService == null || StringUtils.isNullOrEmpty(string) || string.equalsIgnoreCase(this.deviceInfoService.getApplicationVersion())) ? false : true;
    }

    private void persistLifecycleContextData(long j) {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to update lifecycle data, %s (DataStore)", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        namedCollection.setMap("LifecycleData", this.lifecycleContextData);
        this.namedCollection.setLong(MigrationConstants.V5.Lifecycle.LAST_USED_DATE, j);
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming != null) {
            this.namedCollection.setString(MigrationConstants.V5.Lifecycle.LAST_VERSION, deviceInforming.getApplicationVersion());
        }
    }
}
