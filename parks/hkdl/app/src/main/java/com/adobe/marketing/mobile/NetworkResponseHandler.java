package com.adobe.marketing.mobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.t;
import ed.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class NetworkResponseHandler {
    private final v c;
    private final EdgeStateCallback d;
    private final Object b = new Object();
    private final ConcurrentMap<String, List<Event>> a = new ConcurrentHashMap();
    private long e = k();

    NetworkResponseHandler(v vVar, EdgeStateCallback edgeStateCallback) {
        this.d = edgeStateCallback;
        this.c = vVar;
    }

    private void a(Map<String, Object> map, String str, String str2) {
        map.put("requestId", str);
        if (m.a(str2)) {
            return;
        }
        map.put("requestEventId", str2);
    }

    private void d(JSONArray jSONArray, boolean z, String str) {
        JSONObject jSONObject;
        Map<String, Object> mapE;
        if (td.g.b(jSONArray)) {
            t.e("Edge", "NetworkResponseHandler", "Received null/empty errors array, nothing to handle", new Object[0]);
            return;
        }
        int length = jSONArray.length();
        t.e("Edge", "NetworkResponseHandler", "Processing %d error(s) for request id: %s", Integer.valueOf(length), str);
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
                try {
                    mapE = td.g.e(jSONObject);
                } catch (JSONException e) {
                    e = e;
                    t.e("Edge", "NetworkResponseHandler", "Event error with index %d was not processed due to JSONException: %s", Integer.valueOf(i), e.getLocalizedMessage());
                    mapE = null;
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject = null;
            }
            if (!td.h.a(mapE)) {
                String strG = g(td.b.o(td.b.v(Object.class, mapE, "report", null), "eventIndex", 0), str);
                l(jSONObject, z, str);
                q(mapE);
                a(mapE, str, strG);
                f(mapE, strG, true, null);
            }
        }
    }

    private void e(Map<String, Object> map, String str, String str2, String str3) {
        a(map, str, str2);
        f(map, str2, false, str3);
    }

    private void f(Map<String, Object> map, String str, boolean z, String str2) {
        if (td.h.a(map)) {
            return;
        }
        String str3 = z ? "com.adobe.eventSource.errorResponseContent" : "com.adobe.eventSource.responseContent";
        if (m.a(str2)) {
            str2 = str3;
        }
        Event eventA = new Event.Builder(z ? "AEP Error Response" : "AEP Response Event Handle", "com.adobe.eventType.edge", str2).d(map).e(str).a();
        if (eventA.r() == null) {
            t.a("Edge", "NetworkResponseHandler", "dispatchResponse - Parent Event is null, dispatching response event without chained parent.", new Object[0]);
        }
        MobileCore.d(eventA);
    }

    private String g(int i, String str) {
        List<String> listH = h(str);
        if (i < 0 || i >= listH.size()) {
            return null;
        }
        return listH.get(i);
    }

    private void i(EdgeEventHandle edgeEventHandle) {
        EdgeStateCallback edgeStateCallback;
        if (edgeEventHandle == null || m.a(edgeEventHandle.c()) || !"locationHint:result".equals(edgeEventHandle.c())) {
            return;
        }
        for (Map<String, Object> map : edgeEventHandle.b()) {
            if ("EdgeNetwork".equals(td.b.q(map, "scope", null))) {
                try {
                    String strE = td.b.e(map, "hint");
                    int iD = td.b.d(map, "ttlSeconds");
                    if (m.a(strE) || (edgeStateCallback = this.d) == null) {
                        return;
                    }
                    edgeStateCallback.a(strE, iD);
                    return;
                } catch (td.c e) {
                    t.f("Edge", "NetworkResponseHandler", "Failed to parse 'locationHint:result' for scope 'EdgeNetwork': %s", e.getLocalizedMessage());
                    return;
                }
            }
        }
    }

    private void j(EdgeEventHandle edgeEventHandle) {
        if (edgeEventHandle == null || m.a(edgeEventHandle.c()) || !"state:store".equals(edgeEventHandle.c())) {
            return;
        }
        new StoreResponsePayloadManager(this.c).d(edgeEventHandle.b());
    }

    private long k() {
        v vVar = this.c;
        if (vVar == null) {
            return 0L;
        }
        return vVar.getLong("resetIdentitiesDate", 0L);
    }

    private void l(JSONObject jSONObject, boolean z, String str) {
        String string;
        try {
            string = jSONObject == null ? jSONObject.toString(2) : JSONObjectInstrumentation.toString(jSONObject, 2);
        } catch (JSONException unused) {
            string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        }
        if (z) {
            t.b("Edge", "NetworkResponseHandler", String.format("Received event error for request id (%s), error details:\n %s", str, string), new Object[0]);
        } else {
            t.f("Edge", "NetworkResponseHandler", String.format("Received event error for request id (%s), error details:\n %s", str, string), new Object[0]);
        }
    }

    private void m(JSONArray jSONArray, String str, boolean z) {
        JSONObject jSONObject;
        if (td.g.b(jSONArray)) {
            t.e("Edge", "NetworkResponseHandler", "Received null/empty event handle array, nothing to handle", new Object[0]);
            return;
        }
        int length = jSONArray.length();
        t.e("Edge", "NetworkResponseHandler", "Processing %d event handle(s) for request id: %s", Integer.valueOf(length), str);
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
            } catch (JSONException e) {
                t.e("Edge", "NetworkResponseHandler", "Event handle with index %d was not processed due to JSONException: %s", Integer.valueOf(i), e.getLocalizedMessage());
                jSONObject = null;
            }
            if (jSONObject != null) {
                EdgeEventHandle edgeEventHandle = new EdgeEventHandle(jSONObject);
                if (z) {
                    t.a("Edge", "NetworkResponseHandler", "Identities were reset recently, ignoring state:store payload for request with id: " + str, new Object[0]);
                } else if ("state:store".equals(edgeEventHandle.c())) {
                    j(edgeEventHandle);
                } else if ("locationHint:result".equals(edgeEventHandle.c())) {
                    i(edgeEventHandle);
                }
                String strG = g(edgeEventHandle.a(), str);
                e(edgeEventHandle.d(), str, strG, edgeEventHandle.c());
                CompletionCallbacksManager.b().a(strG, edgeEventHandle);
            }
        }
    }

    private void q(Map<String, Object> map) {
        Map map2;
        try {
            map2 = (Map) map.get("report");
        } catch (ClassCastException unused) {
            t.a("Edge", "NetworkResponseHandler", "Failed to cast 'report' to Map<String, Object>", new Object[0]);
            map2 = null;
        }
        if (map2 != null) {
            map2.remove("eventIndex");
            if (map2.isEmpty()) {
                map.remove("report");
            }
        }
    }

    private boolean s(Event event) {
        return td.b.l(td.b.v(Object.class, event.o(), "request", null), "sendCompletion", false);
    }

    private boolean u(String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.b) {
            try {
                List<Event> list = this.a.get(str);
                if (list != null && !list.isEmpty()) {
                    return list.get(0).u() < this.e;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b(String str, Event event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        c(str, arrayList);
    }

    void c(String str, List<Event> list) {
        if (m.a(str) || list == null || list.isEmpty() || this.a.put(str, list) == null) {
            return;
        }
        t.f("Edge", "NetworkResponseHandler", "Name collision for requestId (%s), events list is overwritten.", str);
    }

    List<String> h(String str) {
        if (m.a(str)) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.b) {
            try {
                List<Event> list = this.a.get(str);
                if (list == null) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Event> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().x());
                }
                if (list.isEmpty()) {
                    return Collections.EMPTY_LIST;
                }
                return new ArrayList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n(String str) {
        List<Event> listR = r(str);
        if (listR != null) {
            for (Event event : listR) {
                CompletionCallbacksManager.b().d(event.x());
                if (s(event)) {
                    HashMap map = new HashMap();
                    a(map, str, null);
                    MobileCore.d(new Event.Builder("AEP Response Complete", "com.adobe.eventType.edge", "com.adobe.eventSource.contentComplete").d(map).c(event).a());
                }
            }
        }
    }

    void o(String str, String str2) {
        if (str == null) {
            t.a("Edge", "NetworkResponseHandler", "Received null error response content, request id (%s)", str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            t.a("Edge", "NetworkResponseHandler", "Processing server error response: %s", JSONObjectInstrumentation.toString(jSONObject, 2));
            if (jSONObject.has("errors")) {
                try {
                    d(jSONObject.getJSONArray("errors"), true, str2);
                } catch (JSONException unused) {
                }
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                d(jSONArray, true, str2);
            }
        } catch (JSONException e) {
            t.f("Edge", "NetworkResponseHandler", "The conversion to JSONObject failed for server response: (%s), request id (%s) with error: %s", str, str2, e.getLocalizedMessage());
        }
    }

    void p(String str, String str2) {
        if (str == null) {
            t.a("Edge", "NetworkResponseHandler", "Received null response content for request id (%s)", str2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            t.a("Edge", "NetworkResponseHandler", "Received server response:\n%s", JSONObjectInstrumentation.toString(jSONObject, 2));
            try {
                if (!td.g.c(jSONObject)) {
                    m(jSONObject.getJSONArray("handle"), str2, u(str2));
                }
            } catch (JSONException unused) {
            }
            try {
                if (!td.g.c(jSONObject)) {
                    d(jSONObject.getJSONArray("errors"), true, str2);
                }
            } catch (JSONException unused2) {
            }
            try {
                if (td.g.c(jSONObject)) {
                    return;
                }
                d(jSONObject.getJSONArray("warnings"), false, str2);
            } catch (JSONException unused3) {
            }
        } catch (JSONException e) {
            t.f("Edge", "NetworkResponseHandler", "The conversion to JSONObject failed for server response: (%s), request id (%s) with error: %s", str, str2, e.getLocalizedMessage());
        }
    }

    List<Event> r(String str) {
        List<Event> listRemove;
        if (m.a(str)) {
            return null;
        }
        synchronized (this.b) {
            listRemove = this.a.remove(str);
        }
        return listRemove;
    }

    void t(long j) {
        synchronized (this.b) {
            try {
                this.e = j;
                v vVar = this.c;
                if (vVar != null) {
                    vVar.setLong("resetIdentitiesDate", j);
                } else {
                    t.a("Edge", "NetworkResponseHandler", "Failed to set last reset date, data store is null.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
