package androidx.media3.exoplayer;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a implements h2, i2 {
    private final int b;
    private f6.i0 d;
    private int e;
    private g6.k2 f;
    private z5.i g;
    private int h;
    private z6.b1 i;
    private androidx.media3.common.a[] j;
    private long k;
    private long l;
    private boolean n;
    private boolean o;
    private z6.d0.b q;
    private i2.a r;
    private final Object a = new Object();
    private final f6.d0 c = new f6.d0();
    private long m = Long.MIN_VALUE;
    private x5.d0 p = x5.d0.a;

    public a(int i) {
        this.b = i;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void q0(long j, boolean z, boolean z2) {
        this.n = false;
        this.l = j;
        this.m = j;
        if (!z2) {
            z2 = r0(j) != 0;
        }
        h0(j, z, z2);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void D() {
        this.n = true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public final void G(androidx.media3.common.a[] aVarArr, z6.b1 b1Var, long j, long j2, z6.d0.b bVar) {
        com.google.common.base.p.y(!this.n);
        this.i = b1Var;
        this.q = bVar;
        if (this.m == Long.MIN_VALUE) {
            this.m = j;
        }
        this.j = aVarArr;
        this.k = j2;
        n0(aVarArr, j, j2, bVar);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void I() throws IOException {
        ((z6.b1) com.google.common.base.p.s(this.i)).a();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void M(x5.d0 d0Var) {
        if (Objects.equals(this.p, d0Var)) {
            return;
        }
        this.p = d0Var;
        o0(d0Var);
    }

    @Override // androidx.media3.exoplayer.h2
    public final i2 N() {
        return this;
    }

    @Override // androidx.media3.exoplayer.i2
    public final void O(i2.a aVar) {
        synchronized (this.a) {
            this.r = aVar;
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.i2
    public int Q() {
        return 0;
    }

    protected final m R(Throwable th2, androidx.media3.common.a aVar, int i) {
        return S(th2, aVar, false, i);
    }

    protected final m S(Throwable th2, androidx.media3.common.a aVar, boolean z, int i) {
        int iY;
        if (aVar == null || this.o) {
            iY = 4;
        } else {
            this.o = true;
            try {
                iY = i2.y(a(aVar));
                this.o = false;
            } catch (m unused) {
                this.o = false;
                iY = 4;
            } catch (Throwable th3) {
                this.o = false;
                throw th3;
            }
        }
        return m.d(th2, getName(), W(), aVar, iY, this.q, z, i);
    }

    protected final z5.i T() {
        return (z5.i) com.google.common.base.p.s(this.g);
    }

    protected final f6.i0 U() {
        return (f6.i0) com.google.common.base.p.s(this.d);
    }

    protected final f6.d0 V() {
        this.c.a();
        return this.c;
    }

    protected final int W() {
        return this.e;
    }

    protected final long X() {
        return this.l;
    }

    protected final z6.d0.b Y() {
        return this.q;
    }

    protected final g6.k2 Z() {
        return (g6.k2) com.google.common.base.p.s(this.f);
    }

    protected final androidx.media3.common.a[] a0() {
        return (androidx.media3.common.a[]) com.google.common.base.p.s(this.j);
    }

    protected final long b0() {
        return this.k;
    }

    protected final x5.d0 c0() {
        return this.p;
    }

    protected final boolean d0() {
        return f() ? this.n : ((z6.b1) com.google.common.base.p.s(this.i)).isReady();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void disable() {
        com.google.common.base.p.y(this.h == 1);
        this.c.a();
        this.h = 0;
        this.i = null;
        this.j = null;
        this.n = false;
        e0();
        this.q = null;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public final int e() {
        return this.b;
    }

    protected abstract void e0();

    @Override // androidx.media3.exoplayer.h2
    public final boolean f() {
        return this.m == Long.MIN_VALUE;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected void f0(boolean z, boolean z2) {
    }

    protected void g0() {
    }

    @Override // androidx.media3.exoplayer.h2
    public final int getState() {
        return this.h;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected abstract void h0(long j, boolean z, boolean z2);

    protected void i0() {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public final void j(f6.i0 i0Var, androidx.media3.common.a[] aVarArr, z6.b1 b1Var, long j, boolean z, boolean z2, long j2, long j3, z6.d0.b bVar) {
        com.google.common.base.p.y(this.h == 0);
        this.d = i0Var;
        this.q = bVar;
        this.h = 1;
        f0(z, z2);
        G(aVarArr, b1Var, j2, j3, bVar);
        q0(j2, z, true);
    }

    protected final void j0() {
        i2.a aVar;
        synchronized (this.a) {
            aVar = this.r;
        }
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected void k0() {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected void l0() {
    }

    protected void m0() {
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
    }

    @Override // androidx.media3.exoplayer.h2
    public final boolean o() {
        return this.n;
    }

    protected void o0(x5.d0 d0Var) {
    }

    @Override // androidx.media3.exoplayer.h2
    public final void p(int i, g6.k2 k2Var, z5.i iVar) {
        this.e = i;
        this.f = k2Var;
        this.g = iVar;
        g0();
    }

    protected final int p0(f6.d0 d0Var, e6.f fVar, int i) {
        int iD = ((z6.b1) com.google.common.base.p.s(this.i)).d(d0Var, fVar, i);
        if (iD != -4) {
            if (iD == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(d0Var.b);
                if (aVar.t != Long.MAX_VALUE) {
                    d0Var.b = aVar.b().C0(aVar.t + this.k).P();
                }
            }
            return iD;
        }
        if (fVar.l()) {
            this.m = Long.MIN_VALUE;
            return this.n ? -4 : -3;
        }
        long j = fVar.f + this.k;
        fVar.f = j;
        this.m = Math.max(this.m, j);
        return iD;
    }

    protected int r0(long j) {
        return ((z6.b1) com.google.common.base.p.s(this.i)).k(j - this.k);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void release() {
        com.google.common.base.p.y(this.h == 0);
        i0();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void reset() {
        com.google.common.base.p.y(this.h == 0);
        this.c.a();
        k0();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public final void s(long j, boolean z) {
        q0(j, false, z);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public final void start() {
        com.google.common.base.p.y(this.h == 1);
        this.h = 2;
        l0();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void stop() {
        com.google.common.base.p.y(this.h == 2);
        this.h = 1;
        m0();
    }

    @Override // androidx.media3.exoplayer.h2
    public final z6.b1 v() {
        return this.i;
    }

    @Override // androidx.media3.exoplayer.h2
    public final long w() {
        return this.m;
    }

    @Override // androidx.media3.exoplayer.h2
    public f6.f0 x() {
        return null;
    }

    @Override // androidx.media3.exoplayer.i2
    public final void z() {
        synchronized (this.a) {
            this.r = null;
        }
    }
}
