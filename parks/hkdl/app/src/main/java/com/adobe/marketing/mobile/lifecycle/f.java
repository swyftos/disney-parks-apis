package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class f {
    private final ed.v a;
    private final ed.j b;
    private final e c;
    private final Map<String, String> d = new HashMap();
    private final Map<String, String> e = new HashMap();

    f(ed.v vVar, ed.j jVar) {
        this.a = vVar;
        this.b = jVar;
        this.c = new e(vVar);
    }

    private boolean e() {
        ed.v vVar = this.a;
        String string = vVar != null ? vVar.getString("LastVersion", "") : "";
        return (this.b == null || td.m.a(string) || string.equalsIgnoreCase(this.b.e())) ? false : true;
    }

    private void g(long j) {
        ed.v vVar = this.a;
        if (vVar == null) {
            ed.t.a("Lifecycle", "LifecycleState", "Failed to update lifecycle data, %s (DataStore)", "Unexpected Null Value");
            return;
        }
        vVar.b("LifecycleData", this.d);
        this.a.setLong("LastDateUsed", j);
        ed.j jVar = this.b;
        if (jVar != null) {
            this.a.setString("LastVersion", jVar.e());
        }
    }

    void a(String str) {
        Map<String, String> mapC;
        if (!e() || (mapC = c()) == null || mapC.isEmpty()) {
            return;
        }
        mapC.put("appid", str);
        if (!this.d.isEmpty()) {
            this.d.putAll(mapC);
            return;
        }
        this.e.put("appid", str);
        ed.v vVar = this.a;
        if (vVar != null) {
            vVar.b("LifecycleData", mapC);
        }
    }

    Map<String, String> b() {
        HashMap map = new HashMap();
        Map<String, String> mapC = c();
        if (mapC != null) {
            map.putAll(mapC);
        }
        map.putAll(new d(this.b, this.a, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())).a().c().g());
        return map;
    }

    Map<String, String> c() {
        if (!this.d.isEmpty()) {
            return this.d;
        }
        if (!this.e.isEmpty()) {
            return this.e;
        }
        this.e.putAll(d());
        return this.e;
    }

    Map<String, String> d() {
        ed.v vVar = this.a;
        if (vVar == null) {
            ed.t.f("Lifecycle", "LifecycleState", "Failed to read lifecycle data from persistence %s (DataStore)", "Unexpected Null Value");
            return new HashMap();
        }
        Map<String, String> mapC = vVar.c("LifecycleData");
        return mapC != null ? mapC : new HashMap();
    }

    void f(Event event) {
        this.c.b(event.v());
    }

    e.a h(long j, Map<String, String> map, String str, long j2, boolean z) {
        String string;
        ed.v vVar = this.a;
        String string2 = "";
        if (vVar != null) {
            string2 = vVar.getString("OsVersion", "");
            string = this.a.getString("AppId", "");
        } else {
            string = "";
        }
        d dVar = new d(this.b, this.a, j);
        Map<String, String> mapG = dVar.a().c().g();
        if (!z) {
            a(mapG.get("appid"));
        }
        e.a aVarC = this.c.c(j, j2, mapG);
        if (aVarC == null) {
            return null;
        }
        this.d.clear();
        HashMap map2 = new HashMap();
        if (z) {
            dVar.d().c().a();
            map2.putAll(dVar.g());
        } else {
            dVar.e().f(e()).b(aVarC.c()).c().a();
            map2.putAll(dVar.g());
            map2.putAll(this.c.a(j, j2, aVarC));
            if (!td.m.a(string2)) {
                map2.put("previousosversion", string2);
            }
            if (!td.m.a(string)) {
                map2.put("previousappid", string);
            }
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (!td.m.a(str)) {
            map2.put("advertisingidentifier", str);
        }
        this.d.putAll(map2);
        g(j);
        return aVarC;
    }
}
