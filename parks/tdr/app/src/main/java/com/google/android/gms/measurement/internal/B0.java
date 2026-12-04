package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B0 extends C1327c1 {
    private final Map b;
    private final Map c;
    private long d;

    public B0(W1 w1) {
        super(w1);
        this.c = new S.a();
        this.b = new S.a();
    }

    static /* synthetic */ void i(B0 b0, String str, long j) {
        b0.h();
        C0819m.f(str);
        if (b0.c.isEmpty()) {
            b0.d = j;
        }
        Integer num = (Integer) b0.c.get(str);
        if (num != null) {
            b0.c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (b0.c.size() >= 100) {
            b0.a.b().w().a("Too many ads visible");
        } else {
            b0.c.put(str, 1);
            b0.b.put(str, Long.valueOf(j));
        }
    }

    static /* synthetic */ void j(B0 b0, String str, long j) {
        b0.h();
        C0819m.f(str);
        Integer num = (Integer) b0.c.get(str);
        if (num == null) {
            b0.a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        Z2 z2T = b0.a.K().t(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            b0.c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        b0.c.remove(str);
        Long l = (Long) b0.b.get(str);
        if (l == null) {
            b0.a.b().r().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l.longValue();
            b0.b.remove(str);
            b0.p(str, j - jLongValue, z2T);
        }
        if (b0.c.isEmpty()) {
            long j2 = b0.d;
            if (j2 == 0) {
                b0.a.b().r().a("First ad exposure time was never set");
            } else {
                b0.o(j - j2, z2T);
                b0.d = 0L;
            }
        }
    }

    private final void o(long j, Z2 z2) {
        if (z2 == null) {
            this.a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        t4.y(z2, bundle, true);
        this.a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j, Z2 z2) {
        if (z2 == null) {
            this.a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        t4.y(z2, bundle, true);
        this.a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j) {
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put((String) it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public final void l(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new RunnableC1313a(this, str, j));
        }
    }

    public final void m(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new RunnableC1438y(this, str, j));
        }
    }

    public final void n(long j) {
        Z2 z2T = this.a.K().t(false);
        for (String str : this.b.keySet()) {
            p(str, j - ((Long) this.b.get(str)).longValue(), z2T);
        }
        if (!this.b.isEmpty()) {
            o(j - this.d, z2T);
        }
        q(j);
    }
}
