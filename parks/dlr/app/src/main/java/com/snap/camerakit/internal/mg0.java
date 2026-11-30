package com.snap.camerakit.internal;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mg0 extends ps2 {
    public static final Object g = new Object();
    public final long b;
    public final long c;
    public final boolean d;
    public final jv4 e;
    public final ko3 f;

    static {
        fp1 fp1Var = new fp1();
        fp1Var.a = "SinglePeriodTimeline";
        fp1Var.b = Uri.EMPTY;
        fp1Var.a();
    }

    public mg0(long j, boolean z, boolean z2, jv4 jv4Var) {
        ko3 ko3Var = z2 ? jv4Var.c : null;
        this.b = j;
        this.c = j;
        this.d = z;
        jv4Var.getClass();
        this.e = jv4Var;
        this.f = ko3Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int a() {
        return 1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int d(Object obj) {
        return g.equals(obj) ? 0 : -1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final dy1 h(int i, dy1 dy1Var, boolean z) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        Object obj = z ? g : null;
        long j = this.b;
        dy1Var.getClass();
        return dy1Var.d(null, obj, 0, j, 0L, h91.f, false);
    }

    @Override // com.snap.camerakit.internal.ps2
    public final di2 j(int i, di2 di2Var, long j) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        return di2Var.a(di2.p, this.e, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.d, false, this.f, 0L, this.c, 0, 0, 0L);
    }

    @Override // com.snap.camerakit.internal.ps2
    public final Object k(int i) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        return g;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int l() {
        return 1;
    }
}
