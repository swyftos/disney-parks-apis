package androidx.media3.exoplayer;

import N0.C0574a;
import N0.InterfaceC0576c;
import S0.u1;
import androidx.media3.decoder.DecoderInputBuffer;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0872d implements p0, q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10546b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private R0.p f10548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u1 f10550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC0576c f10551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Y0.q f10553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private K0.r[] f10554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f10555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10556l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10558n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10559o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q0.a f10561q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10545a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final R0.m f10547c = new R0.m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10557m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private K0.E f10560p = K0.E.f1561a;

    public AbstractC0872d(int i5) {
        this.f10546b = i5;
    }

    private void q0(long j5, boolean z4) throws ExoPlaybackException {
        this.f10558n = false;
        this.f10556l = j5;
        this.f10557m = j5;
        h0(j5, z4);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void A() throws IOException {
        ((Y0.q) C0574a.e(this.f10553i)).g();
    }

    @Override // androidx.media3.exoplayer.p0
    public final boolean D() {
        return this.f10558n;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void E(R0.p pVar, K0.r[] rVarArr, Y0.q qVar, long j5, boolean z4, boolean z5, long j6, long j7, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        C0574a.g(this.f10552h == 0);
        this.f10548d = pVar;
        this.f10552h = 1;
        f0(z4, z5);
        q(rVarArr, qVar, j6, j7, bVar);
        q0(j6, z4);
    }

    @Override // androidx.media3.exoplayer.q0
    public final void K(q0.a aVar) {
        synchronized (this.f10545a) {
            this.f10561q = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public int O() throws ExoPlaybackException {
        return 0;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void P(K0.E e5) {
        if (N0.G.c(this.f10560p, e5)) {
            return;
        }
        this.f10560p = e5;
        o0(e5);
    }

    @Override // androidx.media3.exoplayer.p0
    public final long Q() {
        return this.f10557m;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void R(long j5) throws ExoPlaybackException {
        q0(j5, false);
    }

    @Override // androidx.media3.exoplayer.p0
    public R0.o S() {
        return null;
    }

    protected final ExoPlaybackException U(Throwable th, K0.r rVar, int i5) {
        return V(th, rVar, false, i5);
    }

    protected final ExoPlaybackException V(Throwable th, K0.r rVar, boolean z4, int i5) {
        int iT;
        if (rVar == null || this.f10559o) {
            iT = 4;
        } else {
            this.f10559o = true;
            try {
                iT = q0.T(b(rVar));
                this.f10559o = false;
            } catch (ExoPlaybackException unused) {
                this.f10559o = false;
                iT = 4;
            } catch (Throwable th2) {
                this.f10559o = false;
                throw th2;
            }
        }
        return ExoPlaybackException.b(th, getName(), Z(), rVar, iT, z4, i5);
    }

    protected final InterfaceC0576c W() {
        return (InterfaceC0576c) C0574a.e(this.f10551g);
    }

    protected final R0.p X() {
        return (R0.p) C0574a.e(this.f10548d);
    }

    protected final R0.m Y() {
        this.f10547c.a();
        return this.f10547c;
    }

    protected final int Z() {
        return this.f10549e;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void a() {
        C0574a.g(this.f10552h == 0);
        i0();
    }

    protected final long a0() {
        return this.f10556l;
    }

    protected final u1 b0() {
        return (u1) C0574a.e(this.f10550f);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void c() {
        C0574a.g(this.f10552h == 0);
        this.f10547c.a();
        k0();
    }

    protected final K0.r[] c0() {
        return (K0.r[]) C0574a.e(this.f10554j);
    }

    protected final boolean d0() {
        return l() ? this.f10558n : ((Y0.q) C0574a.e(this.f10553i)).e();
    }

    protected abstract void e0();

    @Override // androidx.media3.exoplayer.p0
    public final void g() {
        C0574a.g(this.f10552h == 1);
        this.f10547c.a();
        this.f10552h = 0;
        this.f10553i = null;
        this.f10554j = null;
        this.f10558n = false;
        e0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final int getState() {
        return this.f10552h;
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public final int h() {
        return this.f10546b;
    }

    protected abstract void h0(long j5, boolean z4) throws ExoPlaybackException;

    @Override // androidx.media3.exoplayer.p0
    public final Y0.q j() {
        return this.f10553i;
    }

    protected final void j0() {
        q0.a aVar;
        synchronized (this.f10545a) {
            aVar = this.f10561q;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.q0
    public final void k() {
        synchronized (this.f10545a) {
            this.f10561q = null;
        }
    }

    @Override // androidx.media3.exoplayer.p0
    public final boolean l() {
        return this.f10557m == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void m(int i5, u1 u1Var, InterfaceC0576c interfaceC0576c) {
        this.f10549e = i5;
        this.f10550f = u1Var;
        this.f10551g = interfaceC0576c;
        g0();
    }

    protected final int p0(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
        int iF = ((Y0.q) C0574a.e(this.f10553i)).f(mVar, decoderInputBuffer, i5);
        if (iF != -4) {
            if (iF == -5) {
                K0.r rVar = (K0.r) C0574a.e(mVar.f3814b);
                if (rVar.f1913s != Long.MAX_VALUE) {
                    mVar.f3814b = rVar.a().s0(rVar.f1913s + this.f10555k).K();
                }
            }
            return iF;
        }
        if (decoderInputBuffer.n()) {
            this.f10557m = Long.MIN_VALUE;
            return this.f10558n ? -4 : -3;
        }
        long j5 = decoderInputBuffer.f9968f + this.f10555k;
        decoderInputBuffer.f9968f = j5;
        this.f10557m = Math.max(this.f10557m, j5);
        return iF;
    }

    @Override // androidx.media3.exoplayer.p0
    public final void q(K0.r[] rVarArr, Y0.q qVar, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
        C0574a.g(!this.f10558n);
        this.f10553i = qVar;
        if (this.f10557m == Long.MIN_VALUE) {
            this.f10557m = j5;
        }
        this.f10554j = rVarArr;
        this.f10555k = j6;
        n0(rVarArr, j5, j6, bVar);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void r() {
        this.f10558n = true;
    }

    protected int r0(long j5) {
        return ((Y0.q) C0574a.e(this.f10553i)).h(j5 - this.f10555k);
    }

    @Override // androidx.media3.exoplayer.p0
    public final void start() throws ExoPlaybackException {
        C0574a.g(this.f10552h == 1);
        this.f10552h = 2;
        l0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final void stop() {
        C0574a.g(this.f10552h == 2);
        this.f10552h = 1;
        m0();
    }

    @Override // androidx.media3.exoplayer.p0
    public final q0 J() {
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

    protected void o0(K0.E e5) {
    }

    protected void f0(boolean z4, boolean z5) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
    }

    protected void n0(K0.r[] rVarArr, long j5, long j6, androidx.media3.exoplayer.source.r.b bVar) throws ExoPlaybackException {
    }
}
