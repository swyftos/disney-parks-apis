package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class db1 {
    public final /* synthetic */ fv1 a;

    public db1(fv1 fv1Var) {
        this.a = fv1Var;
    }

    public final void a(gm gmVar, boolean z, boolean z2, int i) {
        ox3 ox3Var;
        l25.a.getClass();
        try {
            if (gmVar == null) {
                ox3Var = fv1.p;
            } else {
                ox3Var = gmVar.a;
                int i2 = (int) ox3Var.b;
                if (i2 > 0) {
                    fv1.l(this.a, i2);
                }
            }
            synchronized (this.a.l.w) {
                try {
                    kl1.j(this.a.l, ox3Var, z, z2);
                    fz5 fz5Var = this.a.a;
                    if (i == 0) {
                        fz5Var.getClass();
                    } else {
                        fz5Var.getClass();
                        fz5Var.a.getClass();
                        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                l25.a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void b(jg1 jg1Var, byte[] bArr) {
        l25.a.getClass();
        try {
            String str = Constants.SEPARATOR + this.a.h.b;
            if (bArr != null) {
                this.a.o = true;
                str = str + "?" + fd.c.c(bArr);
            }
            synchronized (this.a.l.w) {
                kl1.i(this.a.l, jg1Var, str);
            }
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void c(lg2 lg2Var) {
        l25.a.getClass();
        try {
            synchronized (this.a.l.w) {
                this.a.l.k(lg2Var, true, null);
            }
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
