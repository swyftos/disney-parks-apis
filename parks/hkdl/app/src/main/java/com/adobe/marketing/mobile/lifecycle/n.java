package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class n {
    private final k a;
    private final q b;
    private final o c;
    private final ed.v d;
    private final ed.j e;
    private final long f;
    private final ExtensionApi g;

    n(ed.v vVar, ed.j jVar, ExtensionApi extensionApi) {
        this(vVar, jVar, null, extensionApi);
    }

    public static /* synthetic */ void a(n nVar, boolean z, Event event, Boolean bool) {
        nVar.getClass();
        if (bool.booleanValue()) {
            if (!z && nVar.e(nVar.a.b(), nVar.a.a())) {
                nVar.c(nVar.c.a(nVar.a.b(), nVar.a.c(), event.u() - 1000, true), event);
            }
            long jU = event.u();
            nVar.a.g(jU);
            nVar.d(nVar.c.b(jU, z, nVar.f()), td.b.s(event.o(), "additionalcontextdata", null), event);
            nVar.h();
        }
    }

    public static /* synthetic */ void b(n nVar, Event event, Boolean bool) {
        nVar.getClass();
        if (bool.booleanValue()) {
            long jU = event.u();
            nVar.a.f(jU);
            nVar.c(nVar.c.a(nVar.a.b(), jU, jU, false), event);
        }
    }

    private void c(Map<String, Object> map, Event event) {
        if (map == null || map.isEmpty()) {
            ed.t.e("Lifecycle", "LifecycleV2Extension", "Not dispatching application close event as xdm data was null", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("xdm", map);
        this.g.e(new Event.Builder("Application Close (Background)", "com.adobe.eventType.lifecycle", "com.adobe.eventSource.applicationClose").d(map2).b(event).a());
    }

    private void d(Map<String, Object> map, Map<String, String> map2, Event event) {
        if (map == null || map.isEmpty()) {
            ed.t.e("Lifecycle", "LifecycleV2Extension", "Not dispatching application launch event as xdm data was null", new Object[0]);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("xdm", map);
        if (map2 != null && !map2.isEmpty()) {
            map3.put("data", map2);
        }
        this.g.e(new Event.Builder("Application Launch (Foreground)", "com.adobe.eventType.lifecycle", "com.adobe.eventSource.applicationLaunch").d(map3).b(event).a());
    }

    private boolean e(long j, long j2) {
        return j <= 0 || j > j2;
    }

    private boolean f() {
        ed.v vVar = this.d;
        String string = vVar != null ? vVar.getString("v2LastAppVersion", "") : "";
        return (this.e == null || td.m.a(string) || string.equalsIgnoreCase(h.e(this.e))) ? false : true;
    }

    private void h() {
        ed.j jVar;
        ed.v vVar = this.d;
        if (vVar == null || (jVar = this.e) == null) {
            return;
        }
        vVar.setString("v2LastAppVersion", h.e(jVar));
    }

    void g(final Event event) {
        this.b.e(q.a.PAUSE, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.l
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                n.b(this.a, event, (Boolean) obj);
            }
        });
    }

    void i(final Event event, final boolean z) {
        this.b.e(q.a.START, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.m
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                n.a(this.a, z, event, (Boolean) obj);
            }
        });
    }

    void j(Event event) {
        this.a.h(event.u());
    }

    n(ed.v vVar, ed.j jVar, o oVar, ExtensionApi extensionApi) {
        this.f = 1000L;
        this.d = vVar;
        this.e = jVar;
        this.g = extensionApi;
        this.b = new q();
        this.a = new k(vVar);
        this.c = oVar == null ? new o(jVar) : oVar;
    }
}
