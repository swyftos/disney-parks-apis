package androidx.media3.exoplayer;

import N0.C0574a;
import androidx.media3.exoplayer.source.C0888b;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.q f10222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y0.q[] f10224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f10227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f10229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q0[] f10230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p002a1.C f10231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l0 f10232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private U f10233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Y0.v f10234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p002a1.D f10235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10236o;

    /* JADX INFO: compiled from: MediaPeriodHolder.java */
    interface a {
        U a(V v4, long j5);
    }

    public U(q0[] q0VarArr, long j5, p002a1.C c5, p008b1.b bVar, l0 l0Var, V v4, p002a1.D d5) {
        this.f10230i = q0VarArr;
        this.f10236o = j5;
        this.f10231j = c5;
        this.f10232k = l0Var;
        androidx.media3.exoplayer.source.r.b bVar2 = v4.f10237a;
        this.f10223b = bVar2.f11312a;
        this.f10227f = v4;
        this.f10234m = Y0.v.f5324d;
        this.f10235n = d5;
        this.f10224c = new Y0.q[q0VarArr.length];
        this.f10229h = new boolean[q0VarArr.length];
        this.f10222a = f(bVar2, l0Var, bVar, v4.f10238b, v4.f10240d);
    }

    private void c(Y0.q[] qVarArr) {
        int i5 = 0;
        while (true) {
            q0[] q0VarArr = this.f10230i;
            if (i5 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i5].h() == -2 && this.f10235n.c(i5)) {
                qVarArr[i5] = new Y0.h();
            }
            i5++;
        }
    }

    private static androidx.media3.exoplayer.source.q f(androidx.media3.exoplayer.source.r.b bVar, l0 l0Var, p008b1.b bVar2, long j5, long j6) {
        androidx.media3.exoplayer.source.q qVarH = l0Var.h(bVar, bVar2, j5);
        return j6 != -9223372036854775807L ? new C0888b(qVarH, true, 0L, j6) : qVarH;
    }

    private void g() {
        if (!s()) {
            return;
        }
        int i5 = 0;
        while (true) {
            p002a1.D d5 = this.f10235n;
            if (i5 >= d5.f5440a) {
                return;
            }
            boolean zC = d5.c(i5);
            p002a1.x xVar = this.f10235n.f5442c[i5];
            if (zC && xVar != null) {
                xVar.g();
            }
            i5++;
        }
    }

    private void h(Y0.q[] qVarArr) {
        int i5 = 0;
        while (true) {
            q0[] q0VarArr = this.f10230i;
            if (i5 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i5].h() == -2) {
                qVarArr[i5] = null;
            }
            i5++;
        }
    }

    private void i() {
        if (!s()) {
            return;
        }
        int i5 = 0;
        while (true) {
            p002a1.D d5 = this.f10235n;
            if (i5 >= d5.f5440a) {
                return;
            }
            boolean zC = d5.c(i5);
            p002a1.x xVar = this.f10235n.f5442c[i5];
            if (zC && xVar != null) {
                xVar.l();
            }
            i5++;
        }
    }

    private boolean s() {
        return this.f10233l == null;
    }

    private static void v(l0 l0Var, androidx.media3.exoplayer.source.q qVar) {
        try {
            if (qVar instanceof C0888b) {
                l0Var.z(((C0888b) qVar).f11217a);
            } else {
                l0Var.z(qVar);
            }
        } catch (RuntimeException e5) {
            N0.m.d("MediaPeriodHolder", "Period release failed.", e5);
        }
    }

    public long A(long j5) {
        return j5 + m();
    }

    public void B() {
        androidx.media3.exoplayer.source.q qVar = this.f10222a;
        if (qVar instanceof C0888b) {
            long j5 = this.f10227f.f10240d;
            if (j5 == -9223372036854775807L) {
                j5 = Long.MIN_VALUE;
            }
            ((C0888b) qVar).u(0L, j5);
        }
    }

    public long a(p002a1.D d5, long j5, boolean z4) {
        return b(d5, j5, z4, new boolean[this.f10230i.length]);
    }

    public long b(p002a1.D d5, long j5, boolean z4, boolean[] zArr) {
        int i5 = 0;
        while (true) {
            boolean z5 = true;
            if (i5 >= d5.f5440a) {
                break;
            }
            boolean[] zArr2 = this.f10229h;
            if (z4 || !d5.b(this.f10235n, i5)) {
                z5 = false;
            }
            zArr2[i5] = z5;
            i5++;
        }
        h(this.f10224c);
        g();
        this.f10235n = d5;
        i();
        long jL = this.f10222a.l(d5.f5442c, this.f10229h, this.f10224c, zArr, j5);
        c(this.f10224c);
        this.f10226e = false;
        int i6 = 0;
        while (true) {
            Y0.q[] qVarArr = this.f10224c;
            if (i6 >= qVarArr.length) {
                return jL;
            }
            if (qVarArr[i6] != null) {
                C0574a.g(d5.c(i6));
                if (this.f10230i[i6].h() != -2) {
                    this.f10226e = true;
                }
            } else {
                C0574a.g(d5.f5442c[i6] == null);
            }
            i6++;
        }
    }

    public boolean d(V v4) {
        if (!X.d(this.f10227f.f10241e, v4.f10241e)) {
            return false;
        }
        V v5 = this.f10227f;
        return v5.f10238b == v4.f10238b && v5.f10237a.equals(v4.f10237a);
    }

    public void e(long j5, float f5, long j6) {
        C0574a.g(s());
        this.f10222a.a(new T.b().f(z(j5)).g(f5).e(j6).d());
    }

    public long j() {
        if (!this.f10225d) {
            return this.f10227f.f10238b;
        }
        long jD = this.f10226e ? this.f10222a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f10227f.f10241e : jD;
    }

    public U k() {
        return this.f10233l;
    }

    public long l() {
        if (this.f10225d) {
            return this.f10222a.b();
        }
        return 0L;
    }

    public long m() {
        return this.f10236o;
    }

    public long n() {
        return this.f10227f.f10238b + this.f10236o;
    }

    public Y0.v o() {
        return this.f10234m;
    }

    public p002a1.D p() {
        return this.f10235n;
    }

    public void q(float f5, K0.E e5) throws ExoPlaybackException {
        this.f10225d = true;
        this.f10234m = this.f10222a.p();
        p002a1.D dW = w(f5, e5);
        V v4 = this.f10227f;
        long jMax = v4.f10238b;
        long j5 = v4.f10241e;
        if (j5 != -9223372036854775807L && jMax >= j5) {
            jMax = Math.max(0L, j5 - 1);
        }
        long jA = a(dW, jMax, false);
        long j6 = this.f10236o;
        V v5 = this.f10227f;
        this.f10236o = j6 + (v5.f10238b - jA);
        this.f10227f = v5.b(jA);
    }

    public boolean r() {
        if (this.f10225d) {
            return !this.f10226e || this.f10222a.d() == Long.MIN_VALUE;
        }
        return false;
    }

    public void t(long j5) {
        C0574a.g(s());
        if (this.f10225d) {
            this.f10222a.e(z(j5));
        }
    }

    public void u() {
        g();
        v(this.f10232k, this.f10222a);
    }

    public p002a1.D w(float f5, K0.E e5) throws ExoPlaybackException {
        p002a1.D dK = this.f10231j.k(this.f10230i, o(), this.f10227f.f10237a, e5);
        for (int i5 = 0; i5 < dK.f5440a; i5++) {
            boolean z4 = true;
            if (dK.c(i5)) {
                if (dK.f5442c[i5] == null && this.f10230i[i5].h() != -2) {
                    z4 = false;
                }
                C0574a.g(z4);
            } else {
                C0574a.g(dK.f5442c[i5] == null);
            }
        }
        for (p002a1.x xVar : dK.f5442c) {
            if (xVar != null) {
                xVar.i(f5);
            }
        }
        return dK;
    }

    public void x(U u4) {
        if (u4 == this.f10233l) {
            return;
        }
        g();
        this.f10233l = u4;
        i();
    }

    public void y(long j5) {
        this.f10236o = j5;
    }

    public long z(long j5) {
        return j5 - m();
    }
}
