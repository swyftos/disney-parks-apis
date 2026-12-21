package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleSession {
    private static final String SELF_LOG_TAG = "LifecycleSession";
    private final NamedCollection dataStore;
    private boolean lifecycleHasRun;

    LifecycleSession(NamedCollection namedCollection) {
        this.dataStore = namedCollection;
    }

    SessionInfo start(long j, long j2, Map<String, String> map) {
        if (this.lifecycleHasRun) {
            return null;
        }
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to start session, %s (persisted data)", Log.UNEXPECTED_NULL_VALUE);
            return null;
        }
        this.lifecycleHasRun = true;
        long j3 = namedCollection.getLong("SessionStart", 0L);
        long j4 = this.dataStore.getLong(MigrationConstants.V5.Lifecycle.PAUSE_DATE, 0L);
        boolean z = !this.dataStore.getBoolean(MigrationConstants.V5.Lifecycle.SUCCESFUL_CLOSE, true);
        if (j4 > 0) {
            long j5 = j - j4;
            if (j5 < j2 && j3 > 0) {
                this.dataStore.setLong("SessionStart", j3 + j5);
                this.dataStore.setBoolean(MigrationConstants.V5.Lifecycle.SUCCESFUL_CLOSE, false);
                this.dataStore.remove(MigrationConstants.V5.Lifecycle.PAUSE_DATE);
                return null;
            }
        }
        this.dataStore.setLong("SessionStart", j);
        this.dataStore.remove(MigrationConstants.V5.Lifecycle.PAUSE_DATE);
        this.dataStore.setBoolean(MigrationConstants.V5.Lifecycle.SUCCESFUL_CLOSE, false);
        this.dataStore.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES, this.dataStore.getInt(MigrationConstants.V5.Lifecycle.LAUNCHES, 0) + 1);
        this.dataStore.setString("OsVersion", map.get(AnalyticsConstants.EventDataKeys.Lifecycle.OPERATING_SYSTEM));
        this.dataStore.setString("AppId", map.get(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID));
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "New lifecycle session started", new Object[0]);
        return new SessionInfo(j3, j4, z);
    }

    void pause(long j) {
        NamedCollection namedCollection = this.dataStore;
        if (namedCollection == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to pause session, %s (persisted data)", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        namedCollection.setBoolean(MigrationConstants.V5.Lifecycle.SUCCESFUL_CLOSE, true);
        this.dataStore.setLong(MigrationConstants.V5.Lifecycle.PAUSE_DATE, j);
        Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Lifecycle session paused", new Object[0]);
        this.lifecycleHasRun = false;
    }

    Map<String, String> getSessionData(long j, long j2, SessionInfo sessionInfo) {
        HashMap map = new HashMap();
        if (this.dataStore == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s (data store), Failed to get session length data", Log.UNEXPECTED_NULL_VALUE);
            return map;
        }
        if (sessionInfo == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s (previous session info), Failed to get session length data", Log.UNEXPECTED_NULL_VALUE);
            return map;
        }
        long pauseTimestampInSeconds = j - sessionInfo.getPauseTimestampInSeconds();
        long pauseTimestampInSeconds2 = sessionInfo.getPauseTimestampInSeconds() - sessionInfo.getStartTimestampInSeconds();
        if (pauseTimestampInSeconds < j2) {
            return map;
        }
        if (pauseTimestampInSeconds2 > 0 && pauseTimestampInSeconds2 < LifecycleConstants.MAX_SESSION_LENGTH_SECONDS) {
            map.put(AnalyticsConstants.EventDataKeys.Lifecycle.PREVIOUS_SESSION_LENGTH, Long.toString(pauseTimestampInSeconds2));
            return map;
        }
        map.put(AnalyticsConstants.EventDataKeys.Lifecycle.IGNORED_SESSION_LENGTH, Long.toString(pauseTimestampInSeconds2));
        return map;
    }

    static class SessionInfo {
        private final boolean isCrash;
        private final long pauseTimestampInSeconds;
        private final long startTimestampInSeconds;

        SessionInfo(long j, long j2, boolean z) {
            this.startTimestampInSeconds = j;
            this.pauseTimestampInSeconds = j2;
            this.isCrash = z;
        }

        long getStartTimestampInSeconds() {
            return this.startTimestampInSeconds;
        }

        long getPauseTimestampInSeconds() {
            return this.pauseTimestampInSeconds;
        }

        boolean isCrash() {
            return this.isCrash;
        }
    }
}
