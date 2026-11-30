package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j13 {
    public static final i6 t = new i6(new Object());
    public final ps2 a;
    public final i6 b;
    public final long c;
    public final long d;
    public final int e;
    public final mi1 f;
    public final boolean g;
    public final ct2 h;
    public final so5 i;
    public final List j;
    public final i6 k;
    public final boolean l;
    public final int m;
    public final hb3 n;
    public final boolean o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public j13(ps2 ps2Var, i6 i6Var, long j, long j2, int i, mi1 mi1Var, boolean z, ct2 ct2Var, so5 so5Var, List list, i6 i6Var2, boolean z2, int i2, hb3 hb3Var, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.a = ps2Var;
        this.b = i6Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = mi1Var;
        this.g = z;
        this.h = ct2Var;
        this.i = so5Var;
        this.j = list;
        this.k = i6Var2;
        this.l = z2;
        this.m = i2;
        this.n = hb3Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.o = z3;
        this.p = z4;
    }

    public final j13 a(int i) {
        return new j13(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final j13 b(i6 i6Var) {
        return new j13(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, i6Var, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final j13 c(i6 i6Var, long j, long j2, long j3, long j4, ct2 ct2Var, so5 so5Var, List list) {
        return new j13(this.a, i6Var, j2, j3, this.e, this.f, this.g, ct2Var, so5Var, list, this.k, this.l, this.m, this.n, this.q, j4, j, this.o, this.p);
    }

    public final j13 d(mi1 mi1Var) {
        return new j13(this.a, this.b, this.c, this.d, this.e, mi1Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final j13 e(ps2 ps2Var) {
        return new j13(ps2Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }
}
