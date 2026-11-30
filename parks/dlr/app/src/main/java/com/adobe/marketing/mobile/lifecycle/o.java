package com.adobe.marketing.mobile.lifecycle;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class o {
    private final ld.j a;
    private u b;
    private w c;

    o(ld.j jVar) {
        this.a = jVar;
        if (jVar == null) {
            ld.t.a("Lifecycle", "LifecycleV2MetricsBuilder", "%s (Device Info Services), while creating XDMLifecycleMetricsBuilder.", "Unexpected Null Value");
        }
    }

    private s c(long j, long j2, boolean z) {
        s sVar = new s();
        sVar.d(true);
        sVar.b(z ? t.UNKNOWN : t.CLOSE);
        sVar.j(g(j, j2));
        return sVar;
    }

    private s d(boolean z, boolean z2) {
        s sVar = new s();
        sVar.f(true);
        if (z) {
            sVar.e(true);
        } else if (z2) {
            sVar.g(true);
        }
        ld.j jVar = this.a;
        if (jVar == null) {
            ld.t.a("Lifecycle", "LifecycleV2MetricsBuilder", "Unable to add XDM Application data for app launch due to DeviceInfoService being not initialized.", new Object[0]);
            return sVar;
        }
        sVar.i(jVar.a());
        sVar.c(this.a.c());
        sVar.k(h.e(this.a));
        sVar.h(h.d(this.a.n()));
        return sVar;
    }

    private u e() {
        u uVar = this.b;
        if (uVar != null) {
            return uVar;
        }
        if (this.a == null) {
            ld.t.a("Lifecycle", "LifecycleV2MetricsBuilder", "Unable to add XDM Device data due to DeviceInfoService being not initialized.", new Object[0]);
            return null;
        }
        this.b = new u();
        ld.j.b bVarJ = this.a.j();
        if (bVarJ != null) {
            this.b.f(bVarJ.b());
            this.b.e(bVarJ.a());
        }
        this.b.g(j.a(this.a.getDeviceType()));
        this.b.c(this.a.b());
        this.b.d(this.a.d());
        this.b.b(this.a.k());
        return this.b;
    }

    private w f() {
        w wVar = this.c;
        if (wVar != null) {
            return wVar;
        }
        if (this.a == null) {
            ld.t.a("Lifecycle", "LifecycleV2MetricsBuilder", "Unable to add XDM Environment data due to DeviceInfoService being not initialized.", new Object[0]);
            return null;
        }
        w wVar2 = new w();
        this.c = wVar2;
        wVar2.b(this.a.r());
        this.c.f(j.b(this.a.h()));
        this.c.d(this.a.p());
        this.c.e(this.a.q());
        this.c.c(h.d(this.a.f()));
        return this.c;
    }

    private int g(long j, long j2) {
        long j3 = 0;
        if (j > 0 && j2 > 0 && j2 > j) {
            j3 = j2 - j;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j3);
        if (seconds <= 2147483647L) {
            return (int) seconds;
        }
        return 0;
    }

    Map<String, Object> a(long j, long j2, long j3, boolean z) {
        y yVar = new y();
        yVar.b(c(j, j2, z));
        yVar.e("application.close");
        yVar.f(new Date(j2 > 0 ? j2 : j3));
        return yVar.a();
    }

    Map<String, Object> b(long j, boolean z, boolean z2) {
        y yVar = new y();
        yVar.b(d(z, z2));
        yVar.c(e());
        yVar.d(f());
        yVar.e("application.launch");
        yVar.f(new Date(j));
        return yVar.a();
    }
}
