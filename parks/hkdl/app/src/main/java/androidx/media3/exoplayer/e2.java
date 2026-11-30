package androidx.media3.exoplayer;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e2 {
    private static final z6.d0.b u = new z6.d0.b(new Object());
    public final x5.d0 a;
    public final z6.d0.b b;
    public final long c;
    public final long d;
    public final int e;
    public final m f;
    public final boolean g;
    public final z6.l1 h;
    public final androidx.media3.exoplayer.trackselection.y i;
    public final List<x5.u> j;
    public final z6.d0.b k;
    public final boolean l;
    public final int m;
    public final int n;
    public final x5.y o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public e2(x5.d0 d0Var, z6.d0.b bVar, long j, long j2, int i, m mVar, boolean z, z6.l1 l1Var, androidx.media3.exoplayer.trackselection.y yVar, List<x5.u> list, z6.d0.b bVar2, boolean z2, int i2, int i3, x5.y yVar2, long j3, long j4, long j5, long j10, boolean z3) {
        this.a = d0Var;
        this.b = bVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = mVar;
        this.g = z;
        this.h = l1Var;
        this.i = yVar;
        this.j = list;
        this.k = bVar2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = yVar2;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j10;
        this.p = z3;
    }

    public static e2 k(androidx.media3.exoplayer.trackselection.y yVar) {
        x5.d0 d0Var = x5.d0.a;
        z6.d0.b bVar = u;
        return new e2(d0Var, bVar, -9223372036854775807L, 0L, 1, null, false, z6.l1.d, yVar, com.google.common.collect.j0.w(), bVar, false, 1, 0, x5.y.d, 0L, 0L, 0L, 0L, false);
    }

    public static z6.d0.b l() {
        return u;
    }

    public e2 a() {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, m(), SystemClock.elapsedRealtime(), this.p);
    }

    public e2 b(boolean z) {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 c(z6.d0.b bVar) {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, bVar, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 d(z6.d0.b bVar, long j, long j2, long j3, long j4, z6.l1 l1Var, androidx.media3.exoplayer.trackselection.y yVar, List<x5.u> list) {
        return new e2(this.a, bVar, j2, j3, this.e, this.f, this.g, l1Var, yVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public e2 e(boolean z, int i, int i2) {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 f(m mVar) {
        return new e2(this.a, this.b, this.c, this.d, this.e, mVar, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 g(x5.y yVar) {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, yVar, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 h(int i) {
        return new e2(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public e2 i(boolean z) {
        return new e2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public e2 j(x5.d0 d0Var) {
        return new e2(d0Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public long m() {
        long j;
        long j2;
        if (!n()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return z5.t0.U0(z5.t0.F1(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public boolean n() {
        return this.e == 3 && this.l && this.n == 0;
    }

    public void o(long j) {
        this.s = j;
        this.t = SystemClock.elapsedRealtime();
    }
}
