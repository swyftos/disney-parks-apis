package com.adobe.marketing.mobile.userprofile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class ProfileData {
    private static final String CLASS_NAME = "PersistentProfileData";
    private static final String EMPTY_JSON = "{}";
    private static final String KEY_USER_PROFILE = "user_profile";
    private static final String USER_PROFILE_DATASTORE_NAME = "ADBUserProfile";
    private Map<String, Object> data = new HashMap();
    private final NamedCollection namedCollection;

    ProfileData() throws MissingPlatformServicesException {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(USER_PROFILE_DATASTORE_NAME);
        this.namedCollection = namedCollection;
        if (namedCollection == null) {
            throw new MissingPlatformServicesException("Failed to create a NamedCollection service with the collection name [ADBUserProfile]");
        }
    }

    ProfileData(NamedCollection namedCollection) {
        this.namedCollection = namedCollection;
    }

    boolean loadPersistenceData() {
        String string = this.namedCollection.getString(KEY_USER_PROFILE, EMPTY_JSON);
        if (string == null) {
            return true;
        }
        try {
            this.data = JSONUtils.convertJsonObjectToNestedMap(new JSONObject(string));
            return true;
        } catch (JSONException e) {
            Log.error("UserProfile", CLASS_NAME, "Could not load persistent profile data: %s", e);
            return false;
        }
    }

    boolean persist() {
        String string;
        try {
            if (this.namedCollection == null) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.data);
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            this.namedCollection.setString(KEY_USER_PROFILE, string);
            Log.trace("UserProfile", CLASS_NAME, "Profile Data is persisted : %s", string);
            return true;
        } catch (Exception e) {
            Log.error("UserProfile", CLASS_NAME, "Profile Data is not persisted : %s", e);
            return false;
        }
    }

    void delete(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.data.remove(it.next());
        }
    }

    Object get(String str) {
        return this.data.get(str);
    }

    Map<String, Object> getMap(String str) {
        try {
            return DataReader.getTypedMap(Object.class, this.data, str);
        } catch (DataReaderException unused) {
            return null;
        }
    }

    void updateOrDelete(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            updateOrDelete(entry.getKey(), entry.getValue());
        }
    }

    private void updateOrDelete(String str, Object obj) {
        if (obj == null) {
            this.data.remove(str);
        } else {
            this.data.put(str, obj);
        }
    }

    Map<String, Object> getMap() {
        return Collections.unmodifiableMap(this.data);
    }
}
