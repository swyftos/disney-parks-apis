package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class TargetState {
    private static final String CLASS_NAME = "TargetState";
    private static final List<String> LOADED_MBOX_ACCEPTED_KEYS = Arrays.asList("name", "metrics");
    private final NamedCollection dataStore;
    private String edgeHost;
    private String sessionId;
    private long sessionTimestampInSeconds;
    private String thirdPartyId;
    private String tntId;
    private final Map<String, JSONObject> prefetchedMbox = new HashMap();
    private final Map<String, JSONObject> loadedMbox = new HashMap();
    private final List<JSONObject> notifications = new ArrayList();
    private Map<String, Object> storedConfigurationSharedState = null;

    TargetState(NamedCollection namedCollection) {
        this.tntId = "";
        this.thirdPartyId = "";
        this.edgeHost = "";
        this.sessionId = "";
        this.sessionTimestampInSeconds = 0L;
        this.dataStore = namedCollection;
        if (namedCollection != null) {
            this.tntId = namedCollection.getString(MigrationConstants.V5.Target.TNT_ID, "");
            this.thirdPartyId = namedCollection.getString(MigrationConstants.V5.Target.THIRD_PARTY_ID, "");
            this.edgeHost = namedCollection.getString(MigrationConstants.V5.Target.EDGE_HOST, "");
            this.sessionId = namedCollection.getString(MigrationConstants.V5.Target.SESSION_ID, "");
            this.sessionTimestampInSeconds = namedCollection.getLong("SESSION_TIMESTAMP", 0L);
            return;
        }
        Log.warning("Target", CLASS_NAME, "Unable to initialize TargetState, datastore is null", new Object[0]);
    }

    void updateConfigurationSharedState(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            return;
        }
        String strOptString = DataReader.optString(map, "target.clientCode", "");
        if (this.storedConfigurationSharedState != null && !strOptString.equals(getClientCode())) {
            updateEdgeHost(null);
        }
        this.storedConfigurationSharedState = map;
    }

    MobilePrivacyStatus getMobilePrivacyStatus() {
        return MobilePrivacyStatus.fromString(DataReader.optString(this.storedConfigurationSharedState, "global.privacy", MobilePrivacyStatus.UNKNOWN.getValue()));
    }

    int getSessionTimeout() {
        return DataReader.optInt(this.storedConfigurationSharedState, "target.sessionTimeout", 1800);
    }

    String getClientCode() {
        return DataReader.optString(this.storedConfigurationSharedState, "target.clientCode", "");
    }

    long getEnvironmentId() {
        return DataReader.optLong(this.storedConfigurationSharedState, "target.environmentId", 0L);
    }

    String getPropertyToken() {
        return DataReader.optString(this.storedConfigurationSharedState, "target.propertyToken", "");
    }

    String getTargetServer() {
        return DataReader.optString(this.storedConfigurationSharedState, "target.server", "");
    }

    int getNetworkTimeout() {
        return DataReader.optInt(this.storedConfigurationSharedState, "target.timeout", 2);
    }

    String getSessionId() {
        if (StringUtils.isNullOrEmpty(this.sessionId) || isSessionExpired()) {
            String string = UUID.randomUUID().toString();
            this.sessionId = string;
            NamedCollection namedCollection = this.dataStore;
            if (namedCollection != null) {
                namedCollection.setString(MigrationConstants.V5.Target.SESSION_ID, string);
            }
            updateSessionTimestamp(false);
        }
        return this.sessionId;
    }

    String getEdgeHost() {
        NamedCollection namedCollection;
        if (isSessionExpired()) {
            Log.debug("Target", CLASS_NAME, "getEdgeHost - Resetting edge host to null as session id expired.", new Object[0]);
            updateEdgeHost(null);
        } else if (StringUtils.isNullOrEmpty(this.edgeHost) && (namedCollection = this.dataStore) != null) {
            this.edgeHost = namedCollection.getString(MigrationConstants.V5.Target.EDGE_HOST, null);
        }
        return this.edgeHost;
    }

    String getTntId() {
        return this.tntId;
    }

    String getThirdPartyId() {
        return this.thirdPartyId;
    }

    Map<String, Object> getStoredConfigurationSharedState() {
        return this.storedConfigurationSharedState;
    }

    boolean isPreviewEnabled() {
        return DataReader.optBoolean(this.storedConfigurationSharedState, "target.previewEnabled", true);
    }

    void updateSessionTimestamp(boolean z) {
        if (z) {
            this.sessionTimestampInSeconds = 0L;
            if (this.dataStore != null) {
                Log.trace("Target", CLASS_NAME, "updateSessionTimestamp - Attempting to remove the session timestamp", new Object[0]);
                this.dataStore.remove("SESSION_TIMESTAMP");
                return;
            }
            return;
        }
        this.sessionTimestampInSeconds = TimeUtils.getUnixTimeInSeconds();
        if (this.dataStore != null) {
            Log.trace("Target", CLASS_NAME, "updateSessionTimestamp - Attempting to update the session timestamp", new Object[0]);
            this.dataStore.setLong("SESSION_TIMESTAMP", this.sessionTimestampInSeconds);
        }
    }

    void updateSessionId(String str) {
        this.sessionId = str;
        if (this.dataStore != null) {
            if (StringUtils.isNullOrEmpty(str)) {
                Log.trace("Target", CLASS_NAME, "updateSessionId - Attempting to remove the session id", new Object[0]);
                this.dataStore.remove(MigrationConstants.V5.Target.SESSION_ID);
            } else {
                Log.trace("Target", CLASS_NAME, "updateSessionId - Attempting to update the session id", new Object[0]);
                this.dataStore.setString(MigrationConstants.V5.Target.SESSION_ID, str);
            }
        }
    }

    void updateTntId(String str) {
        this.tntId = str;
        if (this.dataStore != null) {
            if (StringUtils.isNullOrEmpty(str)) {
                Log.debug("Target", CLASS_NAME, "setTntIdInternal - Removed tntId from the data store, provided tntId value is null or empty.", new Object[0]);
                this.dataStore.remove(MigrationConstants.V5.Target.TNT_ID);
                return;
            } else {
                Log.debug("Target", "setTntIdInternal - Persisted new tntId (%s) in the data store.", str, new Object[0]);
                this.dataStore.setString(MigrationConstants.V5.Target.TNT_ID, str);
                return;
            }
        }
        Log.debug("Target", "setTntIdInternal - Failed to persist tntID, %s", "Data store is not available.", new Object[0]);
    }

    void updateThirdPartyId(String str) {
        this.thirdPartyId = str;
        if (this.dataStore != null) {
            if (StringUtils.isNullOrEmpty(str)) {
                Log.debug("Target", CLASS_NAME, "setThirdPartyId - Removed thirdPartyId from the data store, provided thirdPartyId value is null or empty.", new Object[0]);
                this.dataStore.remove(MigrationConstants.V5.Target.THIRD_PARTY_ID);
                return;
            } else {
                Log.debug("Target", "setThirdPartyId - Persisted new thirdPartyId (%s) in the data store.", this.thirdPartyId, new Object[0]);
                this.dataStore.setString(MigrationConstants.V5.Target.THIRD_PARTY_ID, this.thirdPartyId);
                return;
            }
        }
        Log.debug("Target", "setTntIsetThirdPartyIddInternal - Failed to persist thirdPartyId, %s", "Data store is not available.", new Object[0]);
    }

    void updateEdgeHost(String str) {
        String str2 = this.edgeHost;
        if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
            Log.debug("Target", CLASS_NAME, "updateEdgeHost - Data store is not updated as the provided edge host is same as the existing edgeHost", new Object[0]);
            return;
        }
        this.edgeHost = str;
        if (this.dataStore != null) {
            if (StringUtils.isNullOrEmpty(str)) {
                this.dataStore.remove(MigrationConstants.V5.Target.EDGE_HOST);
            } else {
                this.dataStore.setString(MigrationConstants.V5.Target.EDGE_HOST, this.edgeHost);
            }
        }
    }

    void resetSession() {
        updateSessionId("");
        updateSessionTimestamp(true);
    }

    Map<String, Object> generateSharedState() {
        HashMap map = new HashMap();
        if (!StringUtils.isNullOrEmpty(this.tntId)) {
            map.put(MobileIdentitiesProvider.SharedStateKeys.Target.TNT_ID, this.tntId);
        }
        if (!StringUtils.isNullOrEmpty(this.thirdPartyId)) {
            map.put(MobileIdentitiesProvider.SharedStateKeys.Target.THIRD_PARTY_ID, this.thirdPartyId);
        }
        return map;
    }

    void mergePrefetchedMboxJson(Map<String, JSONObject> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            return;
        }
        this.prefetchedMbox.putAll(map);
    }

    Map<String, JSONObject> getPrefetchedMbox() {
        return this.prefetchedMbox;
    }

    void clearPrefetchedMboxes() {
        this.prefetchedMbox.clear();
    }

    void saveLoadedMbox(Map<String, JSONObject> map) {
        String string;
        if (TargetUtils.isNullOrEmpty(map)) {
            return;
        }
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            String key = entry.getKey();
            JSONObject value = entry.getValue();
            if (!StringUtils.isNullOrEmpty(key) && !this.prefetchedMbox.containsKey(key) && value != null) {
                try {
                    if (value instanceof JSONObject) {
                        JSONObject jSONObject = value;
                        string = JSONObjectInstrumentation.toString(value);
                    } else {
                        string = value.toString();
                    }
                    JSONObject jSONObject2 = new JSONObject(string);
                    Iterator<String> itKeys = value.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!LOADED_MBOX_ACCEPTED_KEYS.contains(next)) {
                            jSONObject2.remove(next);
                        }
                    }
                    this.loadedMbox.put(key, jSONObject2);
                } catch (JSONException unused) {
                }
            }
        }
    }

    void removeDuplicateLoadedMboxes() {
        for (String str : this.prefetchedMbox.keySet()) {
            if (str != null) {
                this.loadedMbox.remove(str);
            }
        }
    }

    Map<String, JSONObject> getLoadedMbox() {
        return this.loadedMbox;
    }

    void clearNotifications() {
        this.notifications.clear();
    }

    void addNotification(JSONObject jSONObject) {
        if (JSONUtils.isNullOrEmpty(jSONObject)) {
            return;
        }
        this.notifications.add(jSONObject);
    }

    List<JSONObject> getNotifications() {
        return this.notifications;
    }

    private boolean isSessionExpired() {
        long unixTimeInSeconds = TimeUtils.getUnixTimeInSeconds();
        long j = this.sessionTimestampInSeconds;
        return j > 0 && unixTimeInSeconds - j > ((long) getSessionTimeout());
    }
}
