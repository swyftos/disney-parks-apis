package androidx.media3.exoplayer;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a implements h2, i2 {
    private final int b;
    private l6.a0 d;
    private int e;
    private m6.k2 f;
    private h6.g g;
    private int h;
    private b7.b1 i;
    private androidx.media3.common.a[] j;
    private long k;
    private long l;
    private boolean n;
    private boolean o;
    private b7.d0.b q;
    private i2.a r;
    private final Object a = new Object();
    private final l6.w c = new l6.w();
    private long m = Long.MIN_VALUE;
    private e6.d0 p = e6.d0.a;

    public a(int i) {
        this.b = i;
    }

    private void W(long j, boolean z, boolean z2) throws m {
        this.n = false;
        this.l = j;
        this.m = j;
        if (!z2) {
            z2 = X(j) != 0;
        }
        N(j, z, z2);
    }

    protected final l6.a0 A() {
        return (l6.a0) com.google.common.base.s.s(this.d);
    }

    protected final l6.w B() {
        this.c.a();
        return this.c;
    }

    protected final int C() {
        return this.e;
    }

    protected final long D() {
        return this.l;
    }

    protected final b7.d0.b E() {
        return this.q;
    }

    protected final m6.k2 F() {
        return (m6.k2) com.google.common.base.s.s(this.f);
    }

    protected final androidx.media3.common.a[] G() {
        return (androidx.media3.common.a[]) com.google.common.base.s.s(this.j);
    }

    protected final long H() {
        return this.k;
    }

    protected final e6.d0 I() {
        return this.p;
    }

    protected final boolean J() {
        return hasReadStreamToEnd() ? this.n : ((b7.b1) com.google.common.base.s.s(this.i)).isReady();
    }

    protected abstract void K();

    protected void L(boolean z, boolean z2) throws m {
    }

    protected void M() {
    }

    protected abstract void N(long j, boolean z, boolean z2) throws m;

    protected void O() {
    }

    protected final void P() {
        i2.a aVar;
        synchronized (this.a) {
            aVar = this.r;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    protected void Q() {
    }

    protected void R() throws m {
    }

    protected void S() {
    }

    protected void T(androidx.media3.common.a[] aVarArr, long j, long j2, b7.d0.b bVar) throws m {
    }

    protected void U(e6.d0 d0Var) {
    }

    protected final int V(l6.w wVar, k6.f fVar, int i) {
        int iE = ((b7.b1) com.google.common.base.s.s(this.i)).e(wVar, fVar, i);
        if (iE != -4) {
            if (iE == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(wVar.b);
                if (aVar.t != Long.MAX_VALUE) {
                    wVar.b = aVar.b().C0(aVar.t + this.k).P();
                }
            }
            return iE;
        }
        if (fVar.f()) {
            this.m = Long.MIN_VALUE;
            return this.n ? -4 : -3;
        }
        long j = fVar.f + this.k;
        fVar.f = j;
        this.m = Math.max(this.m, j);
        return iE;
    }

    protected int X(long j) {
        return ((b7.b1) com.google.common.base.s.s(this.i)).skipData(j - this.k);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void disable() {
        com.google.common.base.s.y(this.h == 1);
        this.c.a();
        this.h = 0;
        this.i = null;
        this.j = null;
        this.n = false;
        K();
        this.q = null;
    }

    @Override // androidx.media3.exoplayer.h2
    public final i2 getCapabilities() {
        return this;
    }

    @Override // androidx.media3.exoplayer.h2
    public l6.y getMediaClock() {
        return null;
    }

    @Override // androidx.media3.exoplayer.h2
    public final long getReadingPositionUs() {
        return this.m;
    }

    @Override // androidx.media3.exoplayer.h2
    public final int getState() {
        return this.h;
    }

    @Override // androidx.media3.exoplayer.h2
    public final b7.b1 getStream() {
        return this.i;
    }

    @Override // androidx.media3.exoplayer.h2, androidx.media3.exoplayer.i2
    public final int getTrackType() {
        return this.b;
    }

    @Override // androidx.media3.exoplayer.f2.b
    public void handleMessage(int i, Object obj) throws m {
    }

    @Override // androidx.media3.exoplayer.h2
    public final boolean hasReadStreamToEnd() {
        return this.m == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.h2
    public final void i(long j, boolean z) throws m {
        W(j, false, z);
    }

    @Override // androidx.media3.exoplayer.h2
    public final boolean isCurrentStreamFinal() {
        return this.n;
    }

    @Override // androidx.media3.exoplayer.h2
    public final void k(l6.a0 a0Var, androidx.media3.common.a[] aVarArr, b7.b1 b1Var, long j, boolean z, boolean z2, long j2, long j3, b7.d0.b bVar) throws m {
        com.google.common.base.s.y(this.h == 0);
        this.d = a0Var;
        this.q = bVar;
        this.h = 1;
        L(z, z2);
        q(aVarArr, b1Var, j2, j3, bVar);
        W(j2, z, true);
    }

    @Override // androidx.media3.exoplayer.i2
    public final void l() {
        synchronized (this.a) {
            this.r = null;
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public final void maybeThrowStreamError() throws IOException {
        ((b7.b1) com.google.common.base.s.s(this.i)).maybeThrowError();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void o(e6.d0 d0Var) {
        if (Objects.equals(this.p, d0Var)) {
            return;
        }
        this.p = d0Var;
        U(d0Var);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void q(androidx.media3.common.a[] aVarArr, b7.b1 b1Var, long j, long j2, b7.d0.b bVar) throws m {
        com.google.common.base.s.y(!this.n);
        this.i = b1Var;
        this.q = bVar;
        if (this.m == Long.MIN_VALUE) {
            this.m = j;
        }
        this.j = aVarArr;
        this.k = j2;
        T(aVarArr, j, j2, bVar);
    }

    @Override // androidx.media3.exoplayer.h2
    public final void release() {
        com.google.common.base.s.y(this.h == 0);
        O();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void reset() {
        com.google.common.base.s.y(this.h == 0);
        this.c.a();
        Q();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void setCurrentStreamFinal() {
        this.n = true;
    }

    @Override // androidx.media3.exoplayer.h2
    public final void start() throws m {
        com.google.common.base.s.y(this.h == 1);
        this.h = 2;
        R();
    }

    @Override // androidx.media3.exoplayer.h2
    public final void stop() {
        com.google.common.base.s.y(this.h == 2);
        this.h = 1;
        S();
    }

    @Override // androidx.media3.exoplayer.i2
    public int supportsMixedMimeTypeAdaptation() throws m {
        return 0;
    }

    @Override // androidx.media3.exoplayer.i2
    public final void v(i2.a aVar) {
        synchronized (this.a) {
            this.r = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public final void w(int i, m6.k2 k2Var, h6.g gVar) {
        this.e = i;
        this.f = k2Var;
        this.g = gVar;
        M();
    }

    protected final m x(Throwable th2, androidx.media3.common.a aVar, int i) {
        return y(th2, aVar, false, i);
    }

    protected final m y(Throwable th2, androidx.media3.common.a aVar, boolean z, int i) {
        int formatSupport;
        if (aVar == null || this.o) {
            formatSupport = 4;
        } else {
            this.o = true;
            try {
                formatSupport = i2.getFormatSupport(a(aVar));
                this.o = false;
            } catch (m unused) {
                this.o = false;
                formatSupport = 4;
            } catch (Throwable th3) {
                this.o = false;
                throw th3;
            }
        }
        return m.b(th2, getName(), C(), aVar, formatSupport, this.q, z, i);
    }

    protected final h6.g z() {
        return (h6.g) com.google.common.base.s.s(this.g);
    }
}
