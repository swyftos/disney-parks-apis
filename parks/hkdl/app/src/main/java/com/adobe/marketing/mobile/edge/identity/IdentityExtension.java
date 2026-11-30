package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import ed.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class IdentityExtension extends Extension {
    private final p b;
    private final n c;

    class a implements p {
        a() {
        }

        @Override // com.adobe.marketing.mobile.edge.identity.p
        public SharedStateResult a(String str, Event event) {
            return IdentityExtension.this.a().g(str, event, false, SharedStateResolution.LAST_SET);
        }

        @Override // com.adobe.marketing.mobile.edge.identity.p
        public void b(Map<String, Object> map, Event event) {
            IdentityExtension.this.a().d(map, event);
        }
    }

    class b extends HashMap<String, Object> {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
            put("urlvariables", str);
        }
    }

    protected IdentityExtension(ExtensionApi extensionApi) {
        this(extensionApi, new n());
    }

    private void j(Event event) {
        a().e(new Event.Builder("Edge Identity Response Content One Time", "com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.responseIdentity").d(this.c.d().j(true)).c(event).a());
    }

    private void q(Event event, String str) {
        r(event, str, null);
    }

    private void r(Event event, String str, String str2) {
        Event eventA = new Event.Builder("Edge Identity Response URL Variables", "com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.responseIdentity").d(new b(str)).c(event).a();
        if (td.m.a(str) && !td.m.a(str2)) {
            t.f("EdgeIdentity", "IdentityExtension", str2, new Object[0]);
        }
        a().e(eventA);
    }

    private void t(Event event) {
        this.b.b(this.c.d().i(), event);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Edge Identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.edge.identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return "3.0.1";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        super.g();
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.m(event);
            }
        });
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestReset", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.f
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.o(event);
            }
        });
        a().j("com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.requestIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.g
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.n(event);
            }
        });
        a().j("com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.updateIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.h
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.p(event);
            }
        });
        a().j("com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.removeIdentity", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.i
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.l(event);
            }
        });
        a().j("com.adobe.eventType.hub", "com.adobe.eventSource.sharedState", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.j
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.k(event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        if (!this.c.a(this.b)) {
            return false;
        }
        if (!c.e(event)) {
            return true;
        }
        SharedStateResult sharedStateResultA = this.b.a("com.adobe.module.configuration", event);
        return sharedStateResultA != null && sharedStateResultA.a() == SharedStateStatus.SET;
    }

    void k(Event event) {
        if (c.f("com.adobe.module.identity", event)) {
            SharedStateResult sharedStateResultA = this.b.a("com.adobe.module.identity", event);
            Map<String, Object> mapB = sharedStateResultA != null ? sharedStateResultA.b() : null;
            if (mapB == null) {
                return;
            }
            if (this.c.k(c.b(mapB))) {
                t(event);
            }
        }
    }

    void l(Event event) {
        SharedStateResolver sharedStateResolverB = a().b(event);
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            t.e("EdgeIdentity", "IdentityExtension", "Cannot remove identifiers, event data is null.", new Object[0]);
            sharedStateResolverB.a(this.c.d().i());
            return;
        }
        l lVarF = l.f(mapO);
        if (lVarF == null) {
            t.a("EdgeIdentity", "IdentityExtension", "Failed to remove identifiers as no identifiers were found in the event data.", new Object[0]);
            sharedStateResolverB.a(this.c.d().i());
        } else {
            this.c.g(lVarF);
            sharedStateResolverB.a(this.c.d().i());
        }
    }

    void m(Event event) {
        if (c.d(event)) {
            this.c.i(event, this.b);
        }
    }

    void n(Event event) {
        if (c.e(event)) {
            s(event);
        } else {
            j(event);
        }
    }

    void o(Event event) {
        SharedStateResolver sharedStateResolverB = a().b(event);
        this.c.h();
        sharedStateResolverB.a(this.c.d().i());
        a().e(new Event.Builder("Edge Identity Reset Identities Complete", "com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.resetComplete").c(event).a());
    }

    void p(Event event) {
        SharedStateResolver sharedStateResolverB = a().b(event);
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            t.e("EdgeIdentity", "IdentityExtension", "Cannot update identifiers, event data is null.", new Object[0]);
            sharedStateResolverB.a(this.c.d().i());
            return;
        }
        l lVarF = l.f(mapO);
        if (lVarF == null) {
            t.a("EdgeIdentity", "IdentityExtension", "Failed to update identifiers as no identifiers were found in the event data.", new Object[0]);
            sharedStateResolverB.a(this.c.d().i());
        } else {
            this.c.j(lVarF);
            sharedStateResolverB.a(this.c.d().i());
        }
    }

    void s(Event event) {
        SharedStateResult sharedStateResultA = this.b.a("com.adobe.module.configuration", event);
        String strC = c.c(sharedStateResultA != null ? sharedStateResultA.b() : null);
        if (td.m.a(strC)) {
            r(event, null, "Cannot process getUrlVariables request Identity event, Experience Cloud Org ID not found in configuration.");
            return;
        }
        com.adobe.marketing.mobile.edge.identity.b bVarB = this.c.d().b();
        String string = bVarB != null ? bVarB.toString() : null;
        if (td.m.a(string)) {
            r(event, null, "Cannot process getUrlVariables request Identity event, ECID not found.");
        } else {
            q(event, q.b(String.valueOf(td.n.h()), string, strC));
        }
    }

    IdentityExtension(ExtensionApi extensionApi, n nVar) {
        super(extensionApi);
        this.b = new a();
        this.c = nVar;
    }
}
