package com.adobe.marketing.mobile.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class e {
    private final ed.v a;
    private boolean b;

    static class a {
        private final long a;
        private final long b;
        private final boolean c;

        a(long j, long j2, boolean z) {
            this.a = j;
            this.b = j2;
            this.c = z;
        }

        long a() {
            return this.b;
        }

        long b() {
            return this.a;
        }

        boolean c() {
            return this.c;
        }
    }

    e(ed.v vVar) {
        this.a = vVar;
    }

    Map<String, String> a(long j, long j2, a aVar) {
        HashMap map = new HashMap();
        if (this.a == null) {
            ed.t.a("Lifecycle", "LifecycleSession", "%s (data store), Failed to get session length data", "Unexpected Null Value");
            return map;
        }
        if (aVar == null) {
            ed.t.a("Lifecycle", "LifecycleSession", "%s (previous session info), Failed to get session length data", "Unexpected Null Value");
            return map;
        }
        long jA = j - aVar.a();
        long jA2 = aVar.a() - aVar.b();
        if (jA < j2) {
            return map;
        }
        if (jA2 <= 0 || jA2 >= com.adobe.marketing.mobile.lifecycle.a.a) {
            map.put("ignoredsessionlength", Long.toString(jA2));
            return map;
        }
        map.put("prevsessionlength", Long.toString(jA2));
        return map;
    }

    void b(long j) {
        ed.v vVar = this.a;
        if (vVar == null) {
            ed.t.a("Lifecycle", "LifecycleSession", "Failed to pause session, %s (persisted data)", "Unexpected Null Value");
            return;
        }
        vVar.setBoolean("SuccessfulClose", true);
        this.a.setLong("PauseDate", j);
        ed.t.e("Lifecycle", "LifecycleSession", "Lifecycle session paused", new Object[0]);
        this.b = false;
    }

    a c(long j, long j2, Map<String, String> map) {
        if (this.b) {
            return null;
        }
        ed.v vVar = this.a;
        if (vVar == null) {
            ed.t.a("Lifecycle", "LifecycleSession", "Failed to start session, %s (persisted data)", "Unexpected Null Value");
            return null;
        }
        this.b = true;
        long j3 = vVar.getLong("SessionStart", 0L);
        long j4 = this.a.getLong("PauseDate", 0L);
        boolean z = !this.a.getBoolean("SuccessfulClose", true);
        if (j4 > 0) {
            long j5 = j - j4;
            if (j5 < j2 && j3 > 0) {
                this.a.setLong("SessionStart", j3 + j5);
                this.a.setBoolean("SuccessfulClose", false);
                this.a.remove("PauseDate");
                return null;
            }
        }
        this.a.setLong("SessionStart", j);
        this.a.remove("PauseDate");
        this.a.setBoolean("SuccessfulClose", false);
        this.a.setInt("Launches", this.a.getInt("Launches", 0) + 1);
        this.a.setString("OsVersion", map.get("osversion"));
        this.a.setString("AppId", map.get("appid"));
        ed.t.e("Lifecycle", "LifecycleSession", "New lifecycle session started", new Object[0]);
        return new a(j3, j4, z);
    }
}
