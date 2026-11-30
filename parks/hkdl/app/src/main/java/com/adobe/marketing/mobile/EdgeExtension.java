package com.adobe.marketing.mobile;

import ed.f0;
import ed.k0;
import ed.n;
import ed.t;
import ed.v;
import java.util.HashMap;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeExtension extends Extension {
    private final String b;
    private final Object c;
    private NetworkResponseHandler d;
    private v e;
    private final n f;
    private final EdgeSharedStateCallback g;
    final EdgeState h;

    private class EdgeExtensionStateCallback implements EdgeStateCallback {
        private EdgeExtensionStateCallback() {
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public void a(String str, int i) {
            EdgeState edgeState = EdgeExtension.this.h;
            if (edgeState != null) {
                edgeState.f(str, i);
            }
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public Map<String, Object> b() {
            EdgeState edgeState = EdgeExtension.this.h;
            if (edgeState != null) {
                return edgeState.c();
            }
            return null;
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public String c() {
            EdgeState edgeState = EdgeExtension.this.h;
            if (edgeState != null) {
                return edgeState.d();
            }
            return null;
        }
    }

    protected EdgeExtension(ExtensionApi extensionApi) {
        this(extensionApi, null);
    }

    private Map<String, Object> j(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG == null || sharedStateResultG.a() != SharedStateStatus.SET) {
            return null;
        }
        return sharedStateResultG.b();
    }

    private ConsentStatus k(Event event) {
        SharedStateResult sharedStateResultH = a().h("com.adobe.edge.consent", event, false, SharedStateResolution.ANY);
        if (sharedStateResultH != null && sharedStateResultH.a() == SharedStateStatus.SET) {
            return ConsentStatus.getCollectConsentOrDefault(sharedStateResultH.b());
        }
        t.a("Edge", "EdgeExtension", "Consent XDM Shared state is unavailable for event %s, using current consent.", event.x());
        return this.h.b();
    }

    private Map<String, Object> l(Event event) {
        return m(event, false);
    }

    private Map<String, Object> m(Event event, boolean z) {
        SharedStateResult sharedStateResultH = a().h("com.adobe.edge.identity", event, z, SharedStateResolution.ANY);
        if (sharedStateResultH == null || sharedStateResultH.a() != SharedStateStatus.SET) {
            return null;
        }
        return sharedStateResultH.b();
    }

    private v n() {
        if (this.e == null) {
            this.e = k0.f().d().a("EdgeDataStorage");
        }
        return this.e;
    }

    private NetworkResponseHandler o() {
        synchronized (this.c) {
            try {
                if (this.d == null) {
                    this.d = new NetworkResponseHandler(n(), new EdgeExtensionStateCallback());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.d;
    }

    private boolean w(Event event) {
        if (k(event) != ConsentStatus.NO) {
            return false;
        }
        t.a("Edge", "EdgeExtension", "Ignoring event with id %s due to collect consent setting (n).", event.x());
        return true;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Edge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.edge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return "3.0.2";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        super.g();
        a().j("com.adobe.eventType.edge", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.a
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.r(event);
            }
        });
        a().j("com.adobe.eventType.edgeConsent", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.b
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.p(event);
            }
        });
        a().j("com.adobe.eventType.edge", "com.adobe.eventSource.updateConsent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.q(event);
            }
        });
        a().j("com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.resetComplete", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.t(event);
            }
        });
        a().j("com.adobe.eventType.edge", "com.adobe.eventSource.requestIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.s(event);
            }
        });
        a().j("com.adobe.eventType.edge", "com.adobe.eventSource.updateIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.f
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.u(event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void h() {
        super.h();
        this.f.c();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        if (!this.h.a()) {
            return false;
        }
        if (EventUtils.c(event) || EventUtils.e(event)) {
            return (j(event) == null || l(event) == null) ? false : true;
        }
        if (EventUtils.d(event)) {
            return (j(event) == null || m(event, true) == null) ? false : true;
        }
        return true;
    }

    void p(Event event) {
        if (td.h.a(event.o())) {
            t.e("Edge", "EdgeExtension", "Consent preferences with id %s contained no data, ignoring.", event.x());
        } else {
            this.h.h(ConsentStatus.getCollectConsentOrDefault(event.o()));
        }
    }

    void q(Event event) {
        if (td.h.a(event.o())) {
            t.e("Edge", "EdgeExtension", "Consent update request with id %s contained no data, ignoring.", event.x());
        } else {
            v(event);
        }
    }

    void r(Event event) {
        if (td.h.a(event.o())) {
            t.e("Edge", "EdgeExtension", "Event with id %s contained no data, ignoring.", event.x());
        } else {
            if (w(event)) {
                return;
            }
            v(event);
        }
    }

    void s(Event event) {
        a().e(new Event.Builder("Edge Location Hint Response", "com.adobe.eventType.edge", "com.adobe.eventSource.responseIdentity").d(new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.EdgeExtension.2
            {
                put("locationHint", EdgeExtension.this.h.d());
            }
        }).c(event).a());
    }

    void t(Event event) {
        o().t(event.u());
        if (this.f == null) {
            t.f("Edge", "EdgeExtension", "Hit queue is null, unable to queue reset complete event with id (%s).", event.x());
        } else {
            this.f.e(new EdgeDataEntity(event).e());
        }
    }

    void u(Event event) {
        Map<String, Object> mapO = event.o();
        if (td.h.a(mapO)) {
            t.e("Edge", "EdgeExtension", "Location Hint update request event with id %s contained no data, ignoring.", event.x());
            return;
        }
        try {
            this.h.f(td.b.e(mapO, "locationHint"), 1800);
        } catch (td.c e) {
            t.a("Edge", "EdgeExtension", "Failed to update location hint for request event '%s' with error '%s'.", event.x(), e.getLocalizedMessage());
        }
    }

    void v(Event event) {
        Map<String, Object> mapJ = j(event);
        if (mapJ == null) {
            t.f("Edge", "EdgeExtension", "Unable to process the event '%s', Configuration shared state is null.", event.x());
            return;
        }
        Map<String, Object> mapB = EventUtils.b(mapJ);
        if (m.a(td.b.q(mapB, "edge.configId", null))) {
            t.a("Edge", "EdgeExtension", "Missing edge.configId in Configuration, dropping event with unique id (%s)", event.x());
            return;
        }
        Map<String, Object> mapL = l(event);
        if (mapL == null) {
            t.f("Edge", "EdgeExtension", "Unable to process the event '%s', Identity shared state is null.", event.x());
        } else if (this.f == null) {
            t.f("Edge", "EdgeExtension", "Hit queue is null, unable to queue Edge event with id (%s).", event.x());
        } else {
            this.f.e(new EdgeDataEntity(event, mapB, mapL).e());
        }
    }

    protected EdgeExtension(ExtensionApi extensionApi, n nVar) {
        super(extensionApi);
        this.b = "EdgeExtension";
        this.c = new Object();
        EdgeSharedStateCallback edgeSharedStateCallback = new EdgeSharedStateCallback() { // from class: com.adobe.marketing.mobile.EdgeExtension.1
            @Override // com.adobe.marketing.mobile.EdgeSharedStateCallback
            public SharedStateResult a(String str, Event event) {
                return EdgeExtension.this.a().g(str, event, false, SharedStateResolution.ANY);
            }

            @Override // com.adobe.marketing.mobile.EdgeSharedStateCallback
            public void b(Map<String, Object> map, Event event) {
                EdgeExtension.this.a().c(map, event);
            }
        };
        this.g = edgeSharedStateCallback;
        if (nVar == null) {
            this.f = new f0(k0.f().c().a(e()), new EdgeHitProcessor(o(), new EdgeNetworkService(k0.f().h()), n(), edgeSharedStateCallback, new EdgeExtensionStateCallback()));
        } else {
            this.f = nVar;
        }
        this.h = new EdgeState(this.f, new EdgeProperties(n()), edgeSharedStateCallback);
    }
}
