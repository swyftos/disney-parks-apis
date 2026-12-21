package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class StoreResponsePayloadManager {
    private static final String LOG_SOURCE = "StoreResponsePayloadManager";
    private final NamedCollection namedCollection;

    StoreResponsePayloadManager(NamedCollection namedCollection) {
        this.namedCollection = namedCollection;
    }

    Map<String, StoreResponsePayload> getActiveStores() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot get active stores, dataStore is null.", new Object[0]);
            return null;
        }
        Map<String, String> map = namedCollection.getMap("storePayloads");
        if (map == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot get active stores, serializedPayloads is null.", new Object[0]);
            return null;
        }
        HashMap map2 = new HashMap();
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = map.values().iterator();
        while (it.hasNext()) {
            try {
                StoreResponsePayload storeResponsePayloadFromJsonObject = StoreResponsePayload.fromJsonObject(new JSONObject(it.next()));
                if (storeResponsePayloadFromJsonObject != null) {
                    if (storeResponsePayloadFromJsonObject.isExpired()) {
                        arrayList.add(storeResponsePayloadFromJsonObject.getKey());
                    } else {
                        map2.put(storeResponsePayloadFromJsonObject.getKey(), storeResponsePayloadFromJsonObject);
                    }
                }
            } catch (JSONException e) {
                Log.debug("Edge", LOG_SOURCE, "Failed to convert JSON object to StoreResponsePayload: %s", e.getLocalizedMessage());
            }
        }
        deleteStoreResponses(arrayList);
        return map2;
    }

    void saveStorePayloads(List<Map<String, Object>> list) {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot save stores, dataStore is null.", new Object[0]);
            return;
        }
        if (list == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot save stores, responsePayloads is null.", new Object[0]);
            return;
        }
        Map<String, String> map = namedCollection.getMap("storePayloads");
        if (map == null) {
            map = new HashMap<>();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            StoreResponsePayload storeResponsePayloadFromJsonObject = StoreResponsePayload.fromJsonObject(new JSONObject(it.next()));
            if (storeResponsePayloadFromJsonObject != null) {
                if (storeResponsePayloadFromJsonObject.getMaxAge().intValue() <= 0) {
                    arrayList.add(storeResponsePayloadFromJsonObject.getKey());
                } else {
                    String key = storeResponsePayloadFromJsonObject.getKey();
                    JSONObject jsonObject = storeResponsePayloadFromJsonObject.toJsonObject();
                    map.put(key, jsonObject == null ? jsonObject.toString() : JSONObjectInstrumentation.toString(jsonObject));
                }
            }
        }
        this.namedCollection.setMap("storePayloads", map);
        deleteStoreResponses(arrayList);
    }

    void deleteStoreResponses(ArrayList<String> arrayList) {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot delete stores, dataStore is null.", new Object[0]);
            return;
        }
        if (arrayList == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot delete stores, keys is null.", new Object[0]);
            return;
        }
        Map<String, String> map = namedCollection.getMap("storePayloads");
        if (map == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot delete stores, data store is null.", new Object[0]);
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        this.namedCollection.setMap("storePayloads", map);
    }

    void deleteAllStorePayloads() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.debug("Edge", LOG_SOURCE, "Cannot delete the store payloads, dataStore is null.", new Object[0]);
        } else {
            namedCollection.remove("storePayloads");
        }
    }
}
