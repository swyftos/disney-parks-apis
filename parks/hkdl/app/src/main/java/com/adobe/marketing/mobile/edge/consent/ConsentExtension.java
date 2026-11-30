package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import ed.k0;
import ed.t;
import ed.v;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class ConsentExtension extends Extension {
    private final f b;
    private long c;

    protected ConsentExtension(ExtensionApi extensionApi) {
        this(extensionApi, k0.f().d().a("com.adobe.edge.consent"));
    }

    private void j(g gVar) {
        if (gVar == null || gVar.e()) {
            t.a("Consent", "ConsentExtension", "Consent data is null/empty, not dispatching Edge Consent Update event.", new Object[0]);
        } else {
            a().e(new Event.Builder("Edge Consent Update Request", "com.adobe.eventType.edge", "com.adobe.eventSource.updateConsent").d(gVar.a()).a());
        }
    }

    private Map<String, Object> p(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("consents", map);
        return map2;
    }

    private void q(Event event) {
        Map<String, Object> mapA = this.b.a().a();
        a().d(mapA, event);
        a().e(new Event.Builder("Consent Preferences Updated", "com.adobe.eventType.edgeConsent", "com.adobe.eventSource.responseContent").d(mapA).a());
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Consent";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.edge.consent";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return "3.0.2";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.edge", "consent:preferences", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.b
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.m(event);
            }
        });
        a().j("com.adobe.eventType.edgeConsent", "com.adobe.eventSource.updateConsent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.l(event);
            }
        });
        a().j("com.adobe.eventType.edgeConsent", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.d
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.o(event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.k(event);
            }
        });
        n();
    }

    void k(Event event) {
        Map<String, Object> mapO = event.o();
        if (mapO == null || mapO.isEmpty()) {
            t.a("Consent", "ConsentExtension", "Event data configuration response event is empty, unable to read configuration consent.default. Dropping event.", new Object[0]);
            return;
        }
        Map mapV = td.b.v(Object.class, mapO, "consent.default", null);
        if (mapV == null || mapV.isEmpty()) {
            t.a("Consent", "ConsentExtension", "consent.default not found in configuration. Make sure Consent extension is installed in your mobile property", new Object[0]);
        }
        if (this.b.e(new g((Map<String, Object>) mapV))) {
            q(event);
        }
    }

    void l(Event event) {
        Map<String, Object> mapO = event.o();
        if (mapO == null || mapO.isEmpty()) {
            t.a("Consent", "ConsentExtension", "Consent data not found in consent update event. Dropping event.", new Object[0]);
            return;
        }
        g gVar = new g(mapO);
        if (gVar.e()) {
            t.a("Consent", "ConsentExtension", "Unable to find valid data from consent update event. Dropping event.", new Object[0]);
            return;
        }
        boolean z = event.u() > this.c + 1000;
        gVar.h(event.u());
        if (!this.b.c(gVar) && !z) {
            t.a("Consent", "ConsentExtension", "Consent update request did not change preferences and is within %d ms of the previous update request, dropping event.", 1000L);
            return;
        }
        q(event);
        j(gVar);
        this.c = event.u();
    }

    void m(Event event) {
        List listU = td.b.u(Object.class, event.o(), "payload", null);
        if (listU == null || listU.isEmpty()) {
            t.a("Consent", "ConsentExtension", "Ignoring the consent:preferences handle event from Edge Network, empty/missing payload.", new Object[0]);
            return;
        }
        g gVar = new g(p((Map) listU.get(0)));
        if (gVar.e()) {
            t.a("Consent", "ConsentExtension", "Ignoring the consent:preferences handle event from Edge Network, no valid consent data found.", new Object[0]);
            return;
        }
        g gVarA = this.b.a();
        if ((gVar.d() == null || gVar.d().equals(gVarA.d())) && gVar.c(gVarA)) {
            t.a("Consent", "ConsentExtension", "Ignoring the consent:preferences handle event from Edge Network. There is no modification from existing consent data", new Object[0]);
            return;
        }
        gVar.h(event.u());
        this.b.c(gVar);
        q(event);
    }

    void n() {
        if (this.b.a().e()) {
            return;
        }
        q(null);
    }

    void o(Event event) {
        a().e(new Event.Builder("Get Consents Response", "com.adobe.eventType.edgeConsent", "com.adobe.eventSource.responseContent").d(this.b.a().a()).c(event).a());
    }

    protected ConsentExtension(ExtensionApi extensionApi, v vVar) {
        this(extensionApi, new f(vVar));
    }

    protected ConsentExtension(ExtensionApi extensionApi, f fVar) {
        super(extensionApi);
        this.c = 0L;
        this.b = fVar;
    }
}
