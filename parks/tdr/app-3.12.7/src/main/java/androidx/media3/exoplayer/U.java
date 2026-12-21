package androidx.media3.exoplayer;

import M0.C1466a;
import androidx.media3.exoplayer.source.C2361b;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.q f19574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X0.q[] f19576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f19579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f19581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q0[] f19582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Z0.C f19583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l0 f19584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private U f19585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private X0.v f19586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Z0.D f19587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f19588o;

    /* JADX INFO: compiled from: MediaPeriodHolder.java */
    interface a {
        U a(V v10, long j10);
    }

    public U(q0[] q0VarArr, long j10, Z0.C c10, p002a1.b bVar, l0 l0Var, V v10, Z0.D d10) {
        this.f19582i = q0VarArr;
        this.f19588o = j10;
        this.f19583j = c10;
        this.f19584k = l0Var;
        androidx.media3.exoplayer.source.r.b bVar2 = v10.f19589a;
        this.f19575b = bVar2.f20664a;
        this.f19579f = v10;
        this.f19586m = X0.v.f13081d;
        this.f19587n = d10;
        this.f19576c = new X0.q[q0VarArr.length];
        this.f19581h = new boolean[q0VarArr.length];
        this.f19574a = f(bVar2, l0Var, bVar, v10.f19590b, v10.f19592d);
    }

    private void c(X0.q[] qVarArr) {
        int i10 = 0;
        while (true) {
            q0[] q0VarArr = this.f19582i;
            if (i10 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i10].h() == -2 && this.f19587n.c(i10)) {
                qVarArr[i10] = new X0.h();
            }
            i10++;
        }
    }

    private static androidx.media3.exoplayer.source.q f(androidx.media3.exoplayer.source.r.b bVar, l0 l0Var, p002a1.b bVar2, long j10, long j11) {
        androidx.media3.exoplayer.source.q qVarH = l0Var.h(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new C2361b(qVarH, true, 0L, j11) : qVarH;
    }

    private void g() {
        if (!s()) {
            return;
        }
        int i10 = 0;
        while (true) {
            Z0.D d10 = this.f19587n;
            if (i10 >= d10.f13901a) {
                return;
            }
            boolean zC = d10.c(i10);
            Z0.x xVar = this.f19587n.f13903c[i10];
            if (zC && xVar != null) {
                xVar.g();
            }
            i10++;
        }
    }

    private void h(X0.q[] qVarArr) {
        int i10 = 0;
        while (true) {
            q0[] q0VarArr = this.f19582i;
            if (i10 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i10].h() == -2) {
                qVarArr[i10] = null;
            }
            i10++;
        }
    }

    private void i() {
        if (!s()) {
            return;
        }
        int i10 = 0;
        while (true) {
            Z0.D d10 = this.f19587n;
            if (i10 >= d10.f13901a) {
                return;
            }
            boolean zC = d10.c(i10);
            Z0.x xVar = this.f19587n.f13903c[i10];
            if (zC && xVar != null) {
                xVar.l();
            }
            i10++;
        }
    }

    private boolean s() {
        return this.f19585l == null;
    }

    private static void v(l0 l0Var, androidx.media3.exoplayer.source.q qVar) {
        try {
            if (qVar instanceof C2361b) {
                l0Var.z(((C2361b) qVar).f20569a);
            } else {
                l0Var.z(qVar);
            }
        } catch (RuntimeException e10) {
            M0.m.d("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long A(long j10) {
        return j10 + m();
    }

    public void B() {
        androidx.media3.exoplayer.source.q qVar = this.f19574a;
        if (qVar instanceof C2361b) {
            long j10 = this.f19579f.f19592d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C2361b) qVar).u(0L, j10);
        }
    }

    public long a(Z0.D d10, long j10, boolean z10) {
        return b(d10, j10, z10, new boolean[this.f19582i.length]);
    }

    public long b(Z0.D d10, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= d10.f13901a) {
                break;
            }
            boolean[] zArr2 = this.f19581h;
            if (z10 || !d10.b(this.f19587n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        h(this.f19576c);
        g();
        this.f19587n = d10;
        i();
        long jO = this.f19574a.o(d10.f13903c, this.f19581h, this.f19576c, zArr, j10);
        c(this.f19576c);
        this.f19578e = false;
        int i11 = 0;
        while (true) {
            X0.q[] qVarArr = this.f19576c;
            if (i11 >= qVarArr.length) {
                return jO;
            }
            if (qVarArr[i11] != null) {
                C1466a.g(d10.c(i11));
                if (this.f19582i[i11].h() != -2) {
                    this.f19578e = true;
                }
            } else {
                C1466a.g(d10.f13903c[i11] == null);
            }
            i11++;
        }
    }

    public boolean d(V v10) {
        if (!X.d(this.f19579f.f19593e, v10.f19593e)) {
            return false;
        }
        V v11 = this.f19579f;
        return v11.f19590b == v10.f19590b && v11.f19589a.equals(v10.f19589a);
    }

    public void e(long j10, float f10, long j11) {
        C1466a.g(s());
        this.f19574a.a(new T.b().f(z(j10)).g(f10).e(j11).d());
    }

    public long j() {
        if (!this.f19577d) {
            return this.f19579f.f19590b;
        }
        long jD = this.f19578e ? this.f19574a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f19579f.f19593e : jD;
    }

    public U k() {
        return this.f19585l;
    }

    public long l() {
        if (this.f19577d) {
            return this.f19574a.b();
        }
        return 0L;
    }

    public long m() {
        return this.f19588o;
    }

    public long n() {
        return this.f19579f.f19590b + this.f19588o;
    }

    public X0.v o() {
        return this.f19586m;
    }

    public Z0.D p() {
        return this.f19587n;
    }

    public void q(float f10, J0.E e10) throws ExoPlaybackException {
        this.f19577d = true;
        this.f19586m = this.f19574a.q();
        Z0.D dW = w(f10, e10);
        V v10 = this.f19579f;
        long jMax = v10.f19590b;
        long j10 = v10.f19593e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(dW, jMax, false);
        long j11 = this.f19588o;
        V v11 = this.f19579f;
        this.f19588o = j11 + (v11.f19590b - jA);
        this.f19579f = v11.b(jA);
    }

    public boolean r() {
        if (this.f19577d) {
            return !this.f19578e || this.f19574a.d() == Long.MIN_VALUE;
        }
        return false;
    }

    public void t(long j10) {
        C1466a.g(s());
        if (this.f19577d) {
            this.f19574a.e(z(j10));
        }
    }

    public void u() {
        g();
        v(this.f19584k, this.f19574a);
    }

    public Z0.D w(float f10, J0.E e10) throws ExoPlaybackException {
        Z0.D dK = this.f19583j.k(this.f19582i, o(), this.f19579f.f19589a, e10);
        for (int i10 = 0; i10 < dK.f13901a; i10++) {
            boolean z10 = true;
            if (dK.c(i10)) {
                if (dK.f13903c[i10] == null && this.f19582i[i10].h() != -2) {
                    z10 = false;
                }
                C1466a.g(z10);
            } else {
                C1466a.g(dK.f13903c[i10] == null);
            }
        }
        for (Z0.x xVar : dK.f13903c) {
            if (xVar != null) {
                xVar.i(f10);
            }
        }
        return dK;
    }

    public void x(U u10) {
        if (u10 == this.f19585l) {
            return;
        }
        g();
        this.f19585l = u10;
        i();
    }

    public void y(long j10) {
        this.f19588o = j10;
    }

    public long z(long j10) {
        return j10 - m();
    }
}
