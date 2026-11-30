package com.snap.camerakit.internal;

import java.text.MessageFormat;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fb4 extends iq3 {
    public final kh5 a;
    public final y31 b;

    public fb4(kh5 kh5Var, y31 y31Var) {
        this.a = kh5Var;
        this.b = (y31) gt0.a(y31Var, "time");
    }

    public static Level d(uf3 uf3Var) {
        int i = b14.a[uf3Var.ordinal()];
        if (i == 1 || i == 2) {
            return Level.FINE;
        }
        return i != 3 ? Level.FINEST : Level.FINER;
    }

    @Override // com.snap.camerakit.internal.iq3
    public final void a(uf3 uf3Var, String str) {
        z06 z06Var;
        w61 w61Var = this.a.b;
        Level levelD = d(uf3Var);
        if (kh5.c.isLoggable(levelD)) {
            kh5.a(w61Var, levelD, str);
        }
        if (!c(uf3Var) || uf3Var == uf3.DEBUG) {
            return;
        }
        kh5 kh5Var = this.a;
        int i = b14.a[uf3Var.ordinal()];
        if (i != 1) {
            z06Var = i != 2 ? z06.CT_INFO : z06.CT_WARNING;
        } else {
            z06Var = z06.CT_ERROR;
        }
        z06 z06Var2 = z06Var;
        this.b.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        gt0.a(str, "description");
        gt0.a(z06Var2, "severity");
        new pa6(str, z06Var2, nanos, null);
        synchronized (kh5Var.a) {
        }
    }

    @Override // com.snap.camerakit.internal.iq3
    public final void b(uf3 uf3Var, String str, Object... objArr) {
        a(uf3Var, (c(uf3Var) || kh5.c.isLoggable(d(uf3Var))) ? MessageFormat.format(str, objArr) : null);
    }

    public final boolean c(uf3 uf3Var) {
        if (uf3Var == uf3.DEBUG) {
            return false;
        }
        synchronized (this.a.a) {
        }
        return false;
    }
}
