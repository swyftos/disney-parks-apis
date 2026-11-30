package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LifecycleV2DataStoreCache {
    private static final String SELF_LOG_TAG = "LifecycleV2DataStoreCache";
    private final long closeTimestampMillis;
    private final NamedCollection dataStore;
    private long lastClosePersistedValue;

    LifecycleV2DataStoreCache(NamedCollection namedCollection) {
        this.dataStore = namedCollection;
        if (namedCollection == null) {
            Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s DataStore was provided, the functionality is limited", Log.UNEXPECTED_EMPTY_VALUE);
            this.closeTimestampMillis = 0L;
        } else {
            migrateTimestampsSecToMillis();
            long j = namedCollection.getLong("v2AppCloseTimestampMillis", 0L);
            this.closeTimestampMillis = j > 0 ? j + AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME : j;
        }
    }

    void setLastKnownTimestamp(long j) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection == null || j - this.lastClosePersistedValue < AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME) {
            return;
        }
        namedCollection.setLong("v2AppCloseTimestampMillis", j);
        this.lastClosePersistedValue = j;
    }

    long getCloseTimestampMillis() {
        return this.closeTimestampMillis;
    }

    void setAppStartTimestamp(long j) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection != null) {
            namedCollection.setLong("v2AppStartTimestampMillis", j);
        }
    }

    long getAppStartTimestampMillis() {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection != null) {
            return namedCollection.getLong("v2AppStartTimestampMillis", 0L);
        }
        return 0L;
    }

    void setAppPauseTimestamp(long j) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection != null) {
            namedCollection.setLong("v2AppPauseTimestampMillis", j);
        }
    }

    long getAppPauseTimestampMillis() {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection != null) {
            return namedCollection.getLong("v2AppPauseTimestampMillis", 0L);
        }
        return 0L;
    }

    private void migrateTimestampsSecToMillis() {
        migrateDataStoreKey("v2AppStartTimestamp", "v2AppStartTimestampMillis");
        migrateDataStoreKey("v2AppPauseTimestamp", "v2AppPauseTimestampMillis");
        migrateDataStoreKey("v2AppCloseTimestamp", "v2AppCloseTimestampMillis");
    }

    private void migrateDataStoreKey(String str, String str2) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection != null && namedCollection.contains(str)) {
            long j = this.dataStore.getLong(str, 0L);
            if (j > 0) {
                this.dataStore.setLong(str2, TimeUnit.SECONDS.toMillis(j));
                Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Migrated persisted '%s' to '%s'.", str, str2);
            }
            this.dataStore.remove(str);
        }
    }
}
