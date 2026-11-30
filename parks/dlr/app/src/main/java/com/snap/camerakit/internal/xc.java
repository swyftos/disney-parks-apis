package com.snap.camerakit.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xc implements se1 {
    public final dn5 a;
    public boolean b;
    public long c;
    public long d;
    public hb3 e = hb3.d;

    public xc(dn5 dn5Var) {
        this.a = dn5Var;
    }

    @Override // com.snap.camerakit.internal.se1
    public final hb3 a() {
        return this.e;
    }

    public final void b(long j) {
        this.c = j;
        if (this.b) {
            this.a.getClass();
            this.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.snap.camerakit.internal.se1
    public final void m(hb3 hb3Var) {
        if (this.b) {
            b(b());
        }
        this.e = hb3Var;
    }

    @Override // com.snap.camerakit.internal.se1
    public final long b() {
        long jE;
        long j = this.c;
        if (!this.b) {
            return j;
        }
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        hb3 hb3Var = this.e;
        if (hb3Var.a == 1.0f) {
            jE = up3.e(jElapsedRealtime);
        } else {
            jE = jElapsedRealtime * ((long) hb3Var.c);
        }
        return jE + j;
    }
}
