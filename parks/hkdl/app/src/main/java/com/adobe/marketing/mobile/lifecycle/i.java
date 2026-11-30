package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i {
    private final ed.v a;
    private final ExtensionApi b;
    private final f c;

    i(ed.v vVar, ed.j jVar, ExtensionApi extensionApi) {
        this.a = vVar;
        this.b = extensionApi;
        this.c = new f(vVar, jVar);
    }

    private void a(long j, long j2, long j3, Event event) {
        HashMap map = new HashMap();
        map.put("lifecyclecontextdata", this.c.c());
        map.put("sessionevent", "start");
        map.put("maxsessionlength", Long.valueOf(a.a));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        map.put("starttimestampmillis", Long.valueOf(timeUnit.toMillis(j)));
        map.put("previoussessionstarttimestampmillis", Long.valueOf(timeUnit.toMillis(j2)));
        map.put("previoussessionpausetimestampmillis", Long.valueOf(timeUnit.toMillis(j3)));
        this.b.e(new Event.Builder("LifecycleStart", "com.adobe.eventType.lifecycle", "com.adobe.eventSource.responseContent").d(map).b(event).a());
    }

    private String b(Event event) {
        SharedStateResult sharedStateResultG = this.b.g("com.adobe.module.identity", event, false, SharedStateResolution.ANY);
        if (sharedStateResultG == null || sharedStateResultG.a() != SharedStateStatus.SET) {
            return null;
        }
        return td.b.q(sharedStateResultG.b(), "advertisingidentifier", null);
    }

    private long c(Map<String, Object> map) {
        return td.b.p(map, "lifecycle.sessionTimeout", 300L);
    }

    private void g(Event event, long j, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("maxsessionlength", Long.valueOf(a.a));
        map2.put("lifecyclecontextdata", map);
        map2.put("starttimestampmillis", Long.valueOf(TimeUnit.SECONDS.toMillis(j)));
        this.b.c(map2, event);
    }

    void d() {
        g(null, 0L, this.c.b());
    }

    void e(Event event) {
        this.c.f(event);
    }

    void f(Event event, Map<String, Object> map, boolean z) {
        ed.v vVar;
        long jV = event.v();
        e.a aVarH = this.c.h(jV, td.b.s(event.o(), "additionalcontextdata", null), b(event), c(map), z);
        if (aVarH == null && (vVar = this.a) != null) {
            g(event, vVar.getLong("SessionStart", 0L), this.c.c());
            return;
        }
        g(event, jV, this.c.c());
        if (aVarH != null) {
            a(jV, aVarH.b(), aVarH.a(), event);
        }
    }
}
