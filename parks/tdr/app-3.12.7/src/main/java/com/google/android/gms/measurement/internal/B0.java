package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B0 extends C3116c1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f29495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f29496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29497d;

    public B0(W1 w10) {
        super(w10);
        this.f29496c = new S.a();
        this.f29495b = new S.a();
    }

    static /* synthetic */ void i(B0 b10, String str, long j10) {
        b10.h();
        C2608m.f(str);
        if (b10.f29496c.isEmpty()) {
            b10.f29497d = j10;
        }
        Integer num = (Integer) b10.f29496c.get(str);
        if (num != null) {
            b10.f29496c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (b10.f29496c.size() >= 100) {
            b10.f30193a.b().w().a("Too many ads visible");
        } else {
            b10.f29496c.put(str, 1);
            b10.f29495b.put(str, Long.valueOf(j10));
        }
    }

    static /* synthetic */ void j(B0 b10, String str, long j10) {
        b10.h();
        C2608m.f(str);
        Integer num = (Integer) b10.f29496c.get(str);
        if (num == null) {
            b10.f30193a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        Z2 z2T = b10.f30193a.K().t(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            b10.f29496c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        b10.f29496c.remove(str);
        Long l10 = (Long) b10.f29495b.get(str);
        if (l10 == null) {
            b10.f30193a.b().r().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l10.longValue();
            b10.f29495b.remove(str);
            b10.p(str, j10 - jLongValue, z2T);
        }
        if (b10.f29496c.isEmpty()) {
            long j11 = b10.f29497d;
            if (j11 == 0) {
                b10.f30193a.b().r().a("First ad exposure time was never set");
            } else {
                b10.o(j10 - j11, z2T);
                b10.f29497d = 0L;
            }
        }
    }

    private final void o(long j10, Z2 z10) {
        if (z10 == null) {
            this.f30193a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.f30193a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j10);
        t4.y(z10, bundle, true);
        this.f30193a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j10, Z2 z10) {
        if (z10 == null) {
            this.f30193a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.f30193a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j10);
        t4.y(z10, bundle, true);
        this.f30193a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j10) {
        Iterator it = this.f29495b.keySet().iterator();
        while (it.hasNext()) {
            this.f29495b.put((String) it.next(), Long.valueOf(j10));
        }
        if (this.f29495b.isEmpty()) {
            return;
        }
        this.f29497d = j10;
    }

    public final void l(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.f30193a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f30193a.a().z(new RunnableC3102a(this, str, j10));
        }
    }

    public final void m(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.f30193a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.f30193a.a().z(new RunnableC3227y(this, str, j10));
        }
    }

    public final void n(long j10) {
        Z2 z2T = this.f30193a.K().t(false);
        for (String str : this.f29495b.keySet()) {
            p(str, j10 - ((Long) this.f29495b.get(str)).longValue(), z2T);
        }
        if (!this.f29495b.isEmpty()) {
            o(j10 - this.f29497d, z2T);
        }
        q(j10);
    }
}
