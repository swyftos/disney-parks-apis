package p107i1;

import J0.x;
import M0.C1466a;
import M0.G;
import M0.v;
import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.O;
import p042d1.r;
import p042d1.u;
import p042d1.w;
import p042d1.y;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements InterfaceC3281p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f34353o = new u() { // from class: i1.c
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return d.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f34354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f34355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d1.v.a f34357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f34358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f34359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f34361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f34362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f34363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f34364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f34365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f34366m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f34367n;

    public d() {
        this(0);
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new d()};
    }

    private long f(v vVar, boolean z10) {
        boolean zD;
        C1466a.e(this.f34362i);
        int iF = vVar.f();
        while (iF <= vVar.g() - 16) {
            vVar.U(iF);
            if (p042d1.v.d(vVar, this.f34362i, this.f34364k, this.f34357d)) {
                vVar.U(iF);
                return this.f34357d.f32672a;
            }
            iF++;
        }
        if (!z10) {
            vVar.U(iF);
            return -1L;
        }
        while (iF <= vVar.g() - this.f34363j) {
            vVar.U(iF);
            try {
                zD = p042d1.v.d(vVar, this.f34362i, this.f34364k, this.f34357d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (vVar.f() <= vVar.g() ? zD : false) {
                vVar.U(iF);
                return this.f34357d.f32672a;
            }
            iF++;
        }
        vVar.U(vVar.g());
        return -1L;
    }

    private void g(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f34364k = w.b(interfaceC3282q);
        ((r) G.h(this.f34358e)).k(h(interfaceC3282q.getPosition(), interfaceC3282q.b()));
        this.f34360g = 5;
    }

    private J h(long j10, long j11) {
        C1466a.e(this.f34362i);
        y yVar = this.f34362i;
        if (yVar.f32686k != null) {
            return new p042d1.x(yVar, j10);
        }
        if (j11 == -1 || yVar.f32685j <= 0) {
            return new J.b(yVar.f());
        }
        b bVar = new b(yVar, this.f34364k, j10, j11);
        this.f34365l = bVar;
        return bVar.b();
    }

    private void l(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr = this.f34354a;
        interfaceC3282q.o(bArr, 0, bArr.length);
        interfaceC3282q.f();
        this.f34360g = 2;
    }

    private void m() {
        ((O) G.h(this.f34359f)).c((this.f34367n * 1000000) / ((long) ((y) G.h(this.f34362i)).f32680e), 1, this.f34366m, 0, null);
    }

    private int n(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        boolean z10;
        C1466a.e(this.f34359f);
        C1466a.e(this.f34362i);
        b bVar = this.f34365l;
        if (bVar != null && bVar.d()) {
            return this.f34365l.c(interfaceC3282q, i10);
        }
        if (this.f34367n == -1) {
            this.f34367n = p042d1.v.i(interfaceC3282q, this.f34362i);
            return 0;
        }
        int iG = this.f34355b.g();
        if (iG < 32768) {
            int iC = interfaceC3282q.c(this.f34355b.e(), iG, 32768 - iG);
            z10 = iC == -1;
            if (!z10) {
                this.f34355b.T(iG + iC);
            } else if (this.f34355b.a() == 0) {
                m();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iF = this.f34355b.f();
        int i11 = this.f34366m;
        int i12 = this.f34363j;
        if (i11 < i12) {
            v vVar = this.f34355b;
            vVar.V(Math.min(i12 - i11, vVar.a()));
        }
        long jF = f(this.f34355b, z10);
        int iF2 = this.f34355b.f() - iF;
        this.f34355b.U(iF);
        this.f34359f.d(this.f34355b, iF2);
        this.f34366m += iF2;
        if (jF != -1) {
            m();
            this.f34366m = 0;
            this.f34367n = jF;
        }
        if (this.f34355b.a() < 16) {
            int iA = this.f34355b.a();
            System.arraycopy(this.f34355b.e(), this.f34355b.f(), this.f34355b.e(), 0, iA);
            this.f34355b.U(0);
            this.f34355b.T(iA);
        }
        return 0;
    }

    private void o(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f34361h = w.d(interfaceC3282q, !this.f34356c);
        this.f34360g = 1;
    }

    private void p(InterfaceC3282q interfaceC3282q) throws IOException {
        w.a aVar = new w.a(this.f34362i);
        boolean zE = false;
        while (!zE) {
            zE = w.e(interfaceC3282q, aVar);
            this.f34362i = (y) G.h(aVar.f32673a);
        }
        C1466a.e(this.f34362i);
        this.f34363j = Math.max(this.f34362i.f32678c, 6);
        ((O) G.h(this.f34359f)).f(this.f34362i.g(this.f34354a, this.f34361h));
        this.f34360g = 4;
    }

    private void q(InterfaceC3282q interfaceC3282q) throws IOException {
        w.i(interfaceC3282q);
        this.f34360g = 3;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f34360g = 0;
        } else {
            b bVar = this.f34365l;
            if (bVar != null) {
                bVar.h(j11);
            }
        }
        this.f34367n = j11 != 0 ? -1L : 0L;
        this.f34366m = 0;
        this.f34355b.Q(0);
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f34358e = rVar;
        this.f34359f = rVar.s(0, 1);
        rVar.n();
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        int i11 = this.f34360g;
        if (i11 == 0) {
            o(interfaceC3282q);
            return 0;
        }
        if (i11 == 1) {
            l(interfaceC3282q);
            return 0;
        }
        if (i11 == 2) {
            q(interfaceC3282q);
            return 0;
        }
        if (i11 == 3) {
            p(interfaceC3282q);
            return 0;
        }
        if (i11 == 4) {
            g(interfaceC3282q);
            return 0;
        }
        if (i11 == 5) {
            return n(interfaceC3282q, i10);
        }
        throw new IllegalStateException();
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws Throwable {
        w.c(interfaceC3282q, false);
        return w.a(interfaceC3282q);
    }

    public d(int i10) {
        this.f34354a = new byte[42];
        this.f34355b = new v(new byte[32768], 0);
        this.f34356c = (i10 & 1) != 0;
        this.f34357d = new d1.v.a();
        this.f34360g = 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
