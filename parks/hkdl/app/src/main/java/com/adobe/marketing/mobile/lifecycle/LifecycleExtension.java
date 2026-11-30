package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Lifecycle;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import ed.k0;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class LifecycleExtension extends Extension {
    private final ed.v b;
    private final i c;
    private final n d;

    protected LifecycleExtension(ExtensionApi extensionApi) {
        this(extensionApi, k0.f().d().a("AdobeMobile_Lifecycle"), k0.f().e());
    }

    private boolean k() {
        ed.v vVar = this.b;
        return (vVar == null || vVar.contains("InstallDate")) ? false : true;
    }

    private void l(Event event) {
        this.c.e(event);
        this.d.g(event);
    }

    private void m(Event event) {
        if (this.b == null) {
            return;
        }
        this.b.setLong("InstallDate", event.v());
    }

    private void n(Event event, Map<String, Object> map) {
        boolean zK = k();
        this.c.f(event, map, zK);
        this.d.i(event, zK);
        if (zK) {
            m(event);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Lifecycle";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.module.lifecycle";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return Lifecycle.a();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.generic.lifecycle", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.lifecycle.b
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.j(event);
            }
        });
        a().j("com.adobe.eventType._wildcard_", "com.adobe.eventSource._wildcard_", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.lifecycle.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.o(event);
            }
        });
        this.c.d();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        if (!event.w().equalsIgnoreCase("com.adobe.eventType.generic.lifecycle") || !event.t().equalsIgnoreCase("com.adobe.eventSource.requestContent")) {
            return true;
        }
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        return sharedStateResultG != null && sharedStateResultG.a() == SharedStateStatus.SET;
    }

    void j(Event event) {
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG == null || sharedStateResultG.a() == SharedStateStatus.PENDING) {
            ed.t.e("Lifecycle", "LifecycleExtension", "Waiting for configuration to process lifecycle request event", new Object[0]);
            return;
        }
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            ed.t.e("Lifecycle", "LifecycleExtension", "Failed to process lifecycle event '%s for event data'", "Unexpected Null Value");
            return;
        }
        String strQ = td.b.q(mapO, "action", "");
        if ("start".equals(strQ)) {
            ed.t.a("Lifecycle", "LifecycleExtension", "Starting lifecycle", new Object[0]);
            n(event, sharedStateResultG.b());
        } else if (!"pause".equals(strQ)) {
            ed.t.f("Lifecycle", "LifecycleExtension", "Invalid action for lifecycle request event", new Object[0]);
        } else {
            ed.t.a("Lifecycle", "LifecycleExtension", "Pausing lifecycle", new Object[0]);
            l(event);
        }
    }

    void o(Event event) {
        this.d.j(event);
    }

    protected LifecycleExtension(ExtensionApi extensionApi, ed.v vVar, ed.j jVar) {
        this(extensionApi, vVar, new i(vVar, jVar, extensionApi), new n(vVar, jVar, extensionApi));
    }

    protected LifecycleExtension(ExtensionApi extensionApi, ed.v vVar, i iVar, n nVar) {
        super(extensionApi);
        this.b = vVar;
        this.c = iVar;
        this.d = nVar;
    }
}
