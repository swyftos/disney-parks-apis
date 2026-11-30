package com.adobe.marketing.mobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ed.l;
import ed.t;
import ed.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import oc.Datastream;
import oc.SDKConfig;
import org.json.JSONException;
import org.json.JSONObject;
import td.m;
import td.p;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class EdgeHitProcessor implements l {
    static EdgeNetworkService f;
    private static final Pattern g = Pattern.compile("^\\/[/.a-zA-Z0-9-~_]+$");
    private final NetworkResponseHandler a;
    private final v b;
    private final EdgeSharedStateCallback c;
    private final EdgeStateCallback d;
    private final ConcurrentHashMap<String, Integer> e = new ConcurrentHashMap<>();

    EdgeHitProcessor(NetworkResponseHandler networkResponseHandler, EdgeNetworkService edgeNetworkService, v vVar, EdgeSharedStateCallback edgeSharedStateCallback, EdgeStateCallback edgeStateCallback) {
        this.a = networkResponseHandler;
        f = edgeNetworkService;
        this.b = vVar;
        this.c = edgeSharedStateCallback;
        this.d = edgeStateCallback;
    }

    private String d(Event event) {
        String strQ = td.b.q(td.b.v(Object.class, event.o(), "request", null), "path", null);
        if (m.a(strQ)) {
            return null;
        }
        if (h(strQ)) {
            return strQ;
        }
        t.b("Edge", "EdgeHitProcessor", "Dropping the overwrite path value: (%s), since it contains invalid characters or is empty or null.", strQ);
        return null;
    }

    private EdgeEndpoint e(EdgeNetworkService.RequestType requestType, Map<String, Object> map, Map<String, Object> map2) {
        String strQ = td.b.q(map, "edge.environment", null);
        String strQ2 = td.b.q(map, "edge.domain", null);
        EdgeStateCallback edgeStateCallback = this.d;
        return new EdgeEndpoint(requestType, strQ, strQ2, td.b.q(map2, "path", null), edgeStateCallback != null ? edgeStateCallback.c() : null);
    }

    private Map<String, String> f() {
        HashMap map = new HashMap();
        EdgeSharedStateCallback edgeSharedStateCallback = this.c;
        if (edgeSharedStateCallback == null) {
            t.a("Edge", "EdgeHitProcessor", "Unexpected null sharedStateCallback, unable to fetch Assurance shared state.", new Object[0]);
            return map;
        }
        SharedStateResult sharedStateResultA = edgeSharedStateCallback.a("com.adobe.assurance", null);
        if (sharedStateResultA != null && sharedStateResultA.a() == SharedStateStatus.SET) {
            String strQ = td.b.q(sharedStateResultA.b(), "integrationid", null);
            if (!m.a(strQ)) {
                map.put("X-Adobe-AEP-Validation-Token", strQ);
            }
        }
        return map;
    }

    private Map<String, Object> g(Event event) {
        HashMap map = new HashMap();
        String strD = d(event);
        if (!m.a(strD)) {
            t.e("Edge", "EdgeHitProcessor", "Got custom path:(%s) for event:(%s), which will overwrite the default interaction request path.", strD, event.x());
            map.put("path", strD);
        }
        return map;
    }

    private boolean h(String str) {
        if (str.contains("//")) {
            return false;
        }
        return g.matcher(str).find();
    }

    private boolean i(String str) {
        if (!p.a(str)) {
            t.a("Edge", "EdgeHitProcessor", "Request invalid, URL is malformed, '%s'.", str);
            return false;
        }
        if (str.startsWith("https")) {
            return true;
        }
        t.a("Edge", "EdgeHitProcessor", "Request invalid, URL scheme must be 'https', '%s'.", str);
        return false;
    }

    private String j(Map<String, Object> map, RequestBuilder requestBuilder, String str) {
        String strQ = td.b.q(map, "datastreamIdOverride", null);
        if (!m.a(strQ)) {
            requestBuilder.b(new SDKConfig(new Datastream(str)));
        }
        Map<String, Object> mapV = td.b.v(Object.class, map, "datastreamConfigOverride", null);
        if (!td.h.a(mapV)) {
            requestBuilder.a(mapV);
        }
        return m.a(strQ) ? str : strQ;
    }

    private boolean k(String str, EdgeDataEntity edgeDataEntity, RequestBuilder requestBuilder) {
        EdgeStateCallback edgeStateCallback = this.d;
        if (edgeStateCallback != null) {
            requestBuilder.c(edgeStateCallback.b());
        }
        Map<String, Object> mapB = edgeDataEntity.b();
        String strJ = j(EventUtils.a(edgeDataEntity.c()), requestBuilder, td.b.q(mapB, "edge.configId", null));
        if (m.a(strJ)) {
            t.a("Edge", "EdgeHitProcessor", "Cannot process Experience Event hit as the Edge Network configuration ID is null or empty, dropping current event (%s).", edgeDataEntity.c().x());
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(edgeDataEntity.c());
        JSONObject jSONObjectH = requestBuilder.h(arrayList);
        if (jSONObjectH == null) {
            t.f("Edge", "EdgeHitProcessor", "Failed to build the request payload, dropping current event (%s).", edgeDataEntity.c().x());
            return true;
        }
        EdgeHit edgeHit = new EdgeHit(strJ, jSONObjectH, e(EdgeNetworkService.RequestType.INTERACT, mapB, g(edgeDataEntity.c())));
        this.a.c(edgeHit.d(), arrayList);
        return m(str, edgeHit, f());
    }

    private boolean l(String str, EdgeDataEntity edgeDataEntity, RequestBuilder requestBuilder) {
        JSONObject jSONObjectG = requestBuilder.g(edgeDataEntity.c());
        if (jSONObjectG == null) {
            t.a("Edge", "EdgeHitProcessor", "Failed to build the consent payload, dropping current event (%s).", edgeDataEntity.c().x());
            return true;
        }
        Map<String, Object> mapB = edgeDataEntity.b();
        String strQ = td.b.q(mapB, "edge.configId", null);
        if (m.a(strQ)) {
            t.a("Edge", "EdgeHitProcessor", "Cannot process Update Consent hit as the Edge Network configuration ID is null or empty, dropping current event (%s).", edgeDataEntity.c().x());
            return true;
        }
        EdgeHit edgeHit = new EdgeHit(strQ, jSONObjectG, e(EdgeNetworkService.RequestType.CONSENT, mapB, null));
        this.a.b(edgeHit.d(), edgeDataEntity.c());
        return m(str, edgeHit, f());
    }

    @Override // ed.l
    public int a(ed.d dVar) {
        Integer num = this.e.get(dVar.c());
        if (num != null) {
            return num.intValue();
        }
        return 5;
    }

    @Override // ed.l
    public void b(ed.d dVar, ed.m mVar) {
        EdgeDataEntity edgeDataEntityA = EdgeDataEntity.a(dVar);
        boolean zL = true;
        if (edgeDataEntityA == null) {
            t.a("Edge", "EdgeHitProcessor", "Unable to deserialize DataEntity to EdgeDataEntity. Dropping the hit.", new Object[0]);
            mVar.a(true);
            return;
        }
        RequestBuilder requestBuilder = new RequestBuilder(this.b);
        requestBuilder.c(edgeDataEntityA.d());
        requestBuilder.e("\u0000", "\n");
        if (EventUtils.c(edgeDataEntityA.c())) {
            zL = k(dVar.c(), edgeDataEntityA, requestBuilder);
        } else if (EventUtils.e(edgeDataEntityA.c())) {
            zL = l(dVar.c(), edgeDataEntityA, requestBuilder);
        } else if (EventUtils.d(edgeDataEntityA.c())) {
            new StoreResponsePayloadManager(this.b).a();
        }
        mVar.a(zL);
    }

    boolean m(String str, final EdgeHit edgeHit, Map<String, String> map) {
        if (edgeHit == null || edgeHit.c() == null || edgeHit.c().length() == 0) {
            t.f("Edge", "EdgeHitProcessor", "Request body was null/empty, dropping this request", new Object[0]);
            return true;
        }
        EdgeNetworkService.ResponseCallback responseCallback = new EdgeNetworkService.ResponseCallback() { // from class: com.adobe.marketing.mobile.EdgeHitProcessor.1
            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void a(String str2) {
                EdgeHitProcessor.this.a.p(str2, edgeHit.d());
            }

            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void onComplete() {
                EdgeHitProcessor.this.a.n(edgeHit.d());
            }

            @Override // com.adobe.marketing.mobile.EdgeNetworkService.ResponseCallback
            public void onError(String str2) {
                EdgeHitProcessor.this.a.o(str2, edgeHit.d());
            }
        };
        String strB = f.b(edgeHit.b(), edgeHit.a(), edgeHit.d());
        if (!i(strB)) {
            t.f("Edge", "EdgeHitProcessor", "Unable to send network request for entity (%s) as URL is malformed or scheme is not 'https', '%s'.", str, strB);
            return true;
        }
        try {
            String strD = edgeHit.d();
            JSONObject jSONObjectC = edgeHit.c();
            t.a("Edge", "EdgeHitProcessor", "Sending network request with id (%s) to URL '%s' with body:\n%s", strD, strB, jSONObjectC == null ? jSONObjectC.toString(2) : JSONObjectInstrumentation.toString(jSONObjectC, 2));
        } catch (JSONException e) {
            t.a("Edge", "EdgeHitProcessor", "Sending network request with id (%s) to URL '%s'\nError parsing JSON request: %s", edgeHit.d(), strB, e.getLocalizedMessage());
        }
        EdgeNetworkService edgeNetworkService = f;
        JSONObject jSONObjectC2 = edgeHit.c();
        RetryResult retryResultF = edgeNetworkService.f(strB, jSONObjectC2 == null ? jSONObjectC2.toString() : JSONObjectInstrumentation.toString(jSONObjectC2), map, responseCallback);
        if (retryResultF == null || retryResultF.b() == EdgeNetworkService.Retry.NO) {
            if (str != null) {
                this.e.remove(str);
            }
            return true;
        }
        if (str != null && retryResultF.a() != 5) {
            this.e.put(str, Integer.valueOf(retryResultF.a()));
        }
        return false;
    }
}
