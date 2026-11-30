package com.adobe.marketing.mobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.t;
import ed.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class StoreResponsePayloadManager {
    private final v a;

    StoreResponsePayloadManager(v vVar) {
        this.a = vVar;
    }

    void a() {
        v vVar = this.a;
        if (vVar == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot delete the store payloads, dataStore is null.", new Object[0]);
        } else {
            vVar.remove("storePayloads");
        }
    }

    void b(ArrayList<String> arrayList) {
        v vVar = this.a;
        if (vVar == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot delete stores, dataStore is null.", new Object[0]);
            return;
        }
        if (arrayList == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot delete stores, keys is null.", new Object[0]);
            return;
        }
        Map<String, String> mapC = vVar.c("storePayloads");
        if (mapC == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot delete stores, data store is null.", new Object[0]);
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            mapC.remove(it.next());
        }
        this.a.b("storePayloads", mapC);
    }

    Map<String, StoreResponsePayload> c() {
        v vVar = this.a;
        if (vVar == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot get active stores, dataStore is null.", new Object[0]);
            return null;
        }
        Map<String, String> mapC = vVar.c("storePayloads");
        if (mapC == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot get active stores, serializedPayloads is null.", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = mapC.values().iterator();
        while (it.hasNext()) {
            try {
                StoreResponsePayload storeResponsePayloadA = StoreResponsePayload.a(new JSONObject(it.next()));
                if (storeResponsePayloadA != null) {
                    if (storeResponsePayloadA.d()) {
                        arrayList.add(storeResponsePayloadA.b());
                    } else {
                        map.put(storeResponsePayloadA.b(), storeResponsePayloadA);
                    }
                }
            } catch (JSONException e) {
                t.a("Edge", "StoreResponsePayloadManager", "Failed to convert JSON object to StoreResponsePayload: %s", e.getLocalizedMessage());
            }
        }
        b(arrayList);
        return map;
    }

    void d(List<Map<String, Object>> list) {
        v vVar = this.a;
        if (vVar == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot save stores, dataStore is null.", new Object[0]);
            return;
        }
        if (list == null) {
            t.a("Edge", "StoreResponsePayloadManager", "Cannot save stores, responsePayloads is null.", new Object[0]);
            return;
        }
        Map<String, String> mapC = vVar.c("storePayloads");
        if (mapC == null) {
            mapC = new HashMap<>();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Map<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            StoreResponsePayload storeResponsePayloadA = StoreResponsePayload.a(new JSONObject(it.next()));
            if (storeResponsePayloadA != null) {
                if (storeResponsePayloadA.c().intValue() <= 0) {
                    arrayList.add(storeResponsePayloadA.b());
                } else {
                    String strB = storeResponsePayloadA.b();
                    JSONObject jSONObjectE = storeResponsePayloadA.e();
                    mapC.put(strB, jSONObjectE == null ? jSONObjectE.toString() : JSONObjectInstrumentation.toString(jSONObjectE));
                }
            }
        }
        this.a.b("storePayloads", mapC);
        b(arrayList);
    }
}
