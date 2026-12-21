package androidx.media3.exoplayer;

import M0.C1466a;
import M0.InterfaceC1468c;
import R0.u1;
import androidx.media3.decoder.DecoderInputBuffer;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2345d implements p0, q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19898b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Q0.p f19900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u1 f19902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC1468c f19903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private X0.q f19905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J0.r[] f19906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f19907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f19908l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f19911o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q0.a f19913q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19897a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q0.m f19899c = new Q0.m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f19909m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private J0.E f19912p = J0.E.f3116a;

    public AbstractC2345d(int i10) {
        this.f19898b = i10;
    }

    private void q0(long j10, boolean z10) throws ExoPlaybackException {
        this.f19910n = false;
        this.f19908l = j10;
        this.f19909m = j10;
        h0(j10, z10);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void B() throws IOException {
        ((X0.q) C1466a.e(this.f19905i)).f();
    }

    @Override // androidx.media3.exoplayer.p0
    public final boolean E() {
        return this.f19910n;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void H(int i10, u1 u1Var, InterfaceC1468c interfaceC1468c) {
        this.f19901e = i10;
        this.f19902f = u1Var;
        this.f19903g = interfaceC1468c;
        g0();
    }

    @Override // androidx.media3.exoplayer.q0
    public final void L(q0.a aVar) {
        synchronized (this.f19897a) {
            this.f19913q = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int P() throws ExoPlaybackException {
        return 0;
    }

    @Override // androidx.media3.exoplayer.p0
    public final long Q() {
        return this.f19909m;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void R(long j10) throws ExoPlaybackException {
        q0(j10, false);
    }

    @Override // androidx.media3.exoplayer.p0
    public Q0.o S() {
        return null;
    }

    protected final ExoPlaybackException U(Throwable th, J0.r rVar, int i10) {
        return V(th, rVar, false, i10);
    }

    protected final ExoPlaybackException V(Throwable th, J0.r rVar, boolean z10, int i10) {
        int iT;
        if (rVar == null || this.f19911o) {
            iT = 4;
        } else {
            this.f19911o = true;
            try {
                iT = q0.T(c(rVar));
                this.f19911o = false;
            } catch (ExoPlaybackException unused) {
                this.f19911o = false;
                iT = 4;
            } catch (Throwable th2) {
                this.f19911o = false;
                throw th2;
            }
        }
        return ExoPlaybackException.b(th, getName(), Z(), rVar, iT, z10, i10);
    }

    protected final InterfaceC1468c W() {
        return (InterfaceC1468c) C1466a.e(this.f19903g);
    }

    protected final Q0.p X() {
        return (Q0.p) C1466a.e(this.f19900d);
    }

    protected final Q0.m Y() {
        this.f19899c.a();
        return this.f19899c;
    }

    protected final int Z() {
        return this.f19901e;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void a() {
        C1466a.g(this.f19904h == 0);
        i0();
    }

    protected final long a0() {
        return this.f19908l;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void b() {
        C1466a.g(this.f19904h == 0);
        this.f19899c.a();
        k0();
    }

    protected final u1 b0() {
        return (u1) C1466a.e(this.f19902f);
    }

    protected final J0.r[] c0() {
        return (J0.r[]) C1466a.e(this.f19906j);
    }

    protected final boolean d0() {
        return l() ? this.f19910n : ((X0.q) C1466a.e(this.f19905i)).e();
    }

    protected abstract void e0();

    @Override // androidx.media3.exoplayer.p0
    public final void g() {
        C1466a.g(this.f19904h == 1);
        this.f19899c.a();
        this.f19904h = 0;
        this.f19905i = null;
        this.f19906j = null;
        this.f19910n = false;
        e0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final int getState() {
        return this.f19904h;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public final int h() {
        return this.f19898b;
    }

    protected abstract void h0(long j10, boolean z10) throws ExoPlaybackException;

    @Override // androidx.media3.exoplayer.p0
    public final X0.q j() {
        return this.f19905i;
    }

    protected final void j0() {
        q0.a aVar;
        synchronized (this.f19897a) {
            aVar = this.f19913q;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public final void k() {
        synchronized (this.f19897a) {
            this.f19913q = null;
        }
    }

    @Override // androidx.media3.exoplayer.p0
    public final boolean l() {
        return this.f19909m == Long.MIN_VALUE;
    }

    protected final int p0(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10) {
        int iH = ((X0.q) C1466a.e(this.f19905i)).h(mVar, decoderInputBuffer, i10);
        if (iH != -4) {
            if (iH == -5) {
                J0.r rVar = (J0.r) C1466a.e(mVar.f10027b);
                if (rVar.f3468s != Long.MAX_VALUE) {
                    mVar.f10027b = rVar.a().s0(rVar.f3468s + this.f19907k).K();
                }
            }
            return iH;
        }
        if (decoderInputBuffer.n()) {
            this.f19909m = Long.MIN_VALUE;
            return this.f19910n ? -4 : -3;
        }
        long j10 = decoderInputBuffer.f19320f + this.f19907k;
        decoderInputBuffer.f19320f = j10;
        this.f19909m = Math.max(this.f19909m, j10);
        return iH;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void q(J0.r[] rVarArr, X0.q qVar, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        C1466a.g(!this.f19910n);
        this.f19905i = qVar;
        if (this.f19909m == Long.MIN_VALUE) {
            this.f19909m = j10;
        }
        this.f19906j = rVarArr;
        this.f19907k = j11;
        n0(rVarArr, j10, j11, bVar);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void r() {
        this.f19910n = true;
    }

    protected int r0(long j10) {
        return ((X0.q) C1466a.e(this.f19905i)).g(j10 - this.f19907k);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void start() throws ExoPlaybackException {
        C1466a.g(this.f19904h == 1);
        this.f19904h = 2;
        l0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final void stop() {
        C1466a.g(this.f19904h == 2);
        this.f19904h = 1;
        m0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final void v(J0.E e10) {
        if (M0.G.c(this.f19912p, e10)) {
            return;
        }
        this.f19912p = e10;
        o0(e10);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void x(Q0.p pVar, J0.r[] rVarArr, X0.q qVar, long j10, boolean z10, boolean z11, long j11, long j12, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        C1466a.g(this.f19904h == 0);
        this.f19900d = pVar;
        this.f19904h = 1;
        f0(z10, z11);
        q(rVarArr, qVar, j11, j12, bVar);
        q0(j11, z10);
    }

    @Override // androidx.media3.exoplayer.p0
    public final q0 K() {
        return this;
    }

    protected void g0() {
    }

    protected void i0() {
    }

    protected void k0() {
    }

    protected void l0() throws ExoPlaybackException {
    }

    protected void m0() {
    }

    protected void o0(J0.E e10) {
    }

    @Override // androidx.media3.exoplayer.n0.b
    public void A(int i10, Object obj) throws ExoPlaybackException {
    }

    protected void f0(boolean z10, boolean z11) throws ExoPlaybackException {
    }

    protected void n0(J0.r[] rVarArr, long j10, long j11, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
    }
}
