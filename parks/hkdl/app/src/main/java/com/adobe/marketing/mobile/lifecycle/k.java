package com.adobe.marketing.mobile.lifecycle;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class k {
    private final ed.v a;
    private final long b;
    private long c;

    k(ed.v vVar) {
        this.a = vVar;
        if (vVar == null) {
            ed.t.f("Lifecycle", "LifecycleV2DataStoreCache", "%s DataStore was provided, the functionality is limited", "Unexpected Empty Value");
            this.b = 0L;
        } else {
            e();
            long j = vVar.getLong("v2AppCloseTimestampMillis", 0L);
            this.b = j > 0 ? j + 2000 : j;
        }
    }

    private void d(String str, String str2) {
        ed.v vVar = this.a;
        if (vVar != null && vVar.contains(str)) {
            long j = this.a.getLong(str, 0L);
            if (j > 0) {
                this.a.setLong(str2, TimeUnit.SECONDS.toMillis(j));
                ed.t.e("Lifecycle", "LifecycleV2DataStoreCache", "Migrated persisted '%s' to '%s'.", str, str2);
            }
            this.a.remove(str);
        }
    }

    private void e() {
        d("v2AppStartTimestamp", "v2AppStartTimestampMillis");
        d("v2AppPauseTimestamp", "v2AppPauseTimestampMillis");
        d("v2AppCloseTimestamp", "v2AppCloseTimestampMillis");
    }

    long a() {
        ed.v vVar = this.a;
        if (vVar != null) {
            return vVar.getLong("v2AppPauseTimestampMillis", 0L);
        }
        return 0L;
    }

    long b() {
        ed.v vVar = this.a;
        if (vVar != null) {
            return vVar.getLong("v2AppStartTimestampMillis", 0L);
        }
        return 0L;
    }

    long c() {
        return this.b;
    }

    void f(long j) {
        ed.v vVar = this.a;
        if (vVar != null) {
            vVar.setLong("v2AppPauseTimestampMillis", j);
        }
    }

    void g(long j) {
        ed.v vVar = this.a;
        if (vVar != null) {
            vVar.setLong("v2AppStartTimestampMillis", j);
        }
    }

    void h(long j) {
        ed.v vVar = this.a;
        if (vVar == null || j - this.c < 2000) {
            return;
        }
        vVar.setLong("v2AppCloseTimestampMillis", j);
        this.c = j;
    }
}
