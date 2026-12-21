package androidx.media3.extractor.flv;

import M0.C1466a;
import M0.v;
import androidx.media3.extractor.flv.b;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.E;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.r;
import p042d1.u;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements InterfaceC3281p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f20860q = new u() { // from class: j1.a
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f20866f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f20873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f20875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f20876p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f20861a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f20862b = new v(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f20863c = new v(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f20864d = new v();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f20865e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20867g = 1;

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new b()};
    }

    @RequiresNonNull({"extractorOutput"})
    private void f() {
        if (this.f20874n) {
            return;
        }
        this.f20866f.k(new J.b(-9223372036854775807L));
        this.f20874n = true;
    }

    private long g() {
        if (this.f20868h) {
            return this.f20869i + this.f20873m;
        }
        if (this.f20865e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f20873m;
    }

    private v h(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f20872l > this.f20864d.b()) {
            v vVar = this.f20864d;
            vVar.S(new byte[Math.max(vVar.b() * 2, this.f20872l)], 0);
        } else {
            this.f20864d.U(0);
        }
        this.f20864d.T(this.f20872l);
        interfaceC3282q.readFully(this.f20864d.e(), 0, this.f20872l);
        return this.f20864d;
    }

    @RequiresNonNull({"extractorOutput"})
    private boolean l(InterfaceC3282q interfaceC3282q) throws IOException {
        if (!interfaceC3282q.g(this.f20862b.e(), 0, 9, true)) {
            return false;
        }
        this.f20862b.U(0);
        this.f20862b.V(4);
        int iH = this.f20862b.H();
        boolean z10 = (iH & 4) != 0;
        boolean z11 = (iH & 1) != 0;
        if (z10 && this.f20875o == null) {
            this.f20875o = new a(this.f20866f.s(8, 1));
        }
        if (z11 && this.f20876p == null) {
            this.f20876p = new d(this.f20866f.s(9, 2));
        }
        this.f20866f.n();
        this.f20870j = this.f20862b.q() - 5;
        this.f20867g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    @RequiresNonNull({"extractorOutput"})
    private boolean m(InterfaceC3282q interfaceC3282q) throws IOException {
        boolean zA;
        boolean z10;
        long j10;
        long jG = g();
        int i10 = this.f20871k;
        if (i10 == 8 && this.f20875o != null) {
            f();
            zA = this.f20875o.a(h(interfaceC3282q), jG);
        } else {
            if (i10 != 9 || this.f20876p == null) {
                if (i10 != 18 || this.f20874n) {
                    interfaceC3282q.m(this.f20872l);
                    zA = false;
                    z10 = false;
                } else {
                    zA = this.f20865e.a(h(interfaceC3282q), jG);
                    long jD = this.f20865e.d();
                    if (jD != -9223372036854775807L) {
                        this.f20866f.k(new E(this.f20865e.e(), this.f20865e.f(), jD));
                        this.f20874n = true;
                    }
                }
                if (!this.f20868h && zA) {
                    this.f20868h = true;
                    if (this.f20865e.d() == -9223372036854775807L) {
                        j10 = -this.f20873m;
                    } else {
                        j10 = 0;
                    }
                    this.f20869i = j10;
                }
                this.f20870j = 4;
                this.f20867g = 2;
                return z10;
            }
            f();
            zA = this.f20876p.a(h(interfaceC3282q), jG);
        }
        z10 = true;
        if (!this.f20868h) {
            this.f20868h = true;
            if (this.f20865e.d() == -9223372036854775807L) {
                j10 = -this.f20873m;
            } else {
                j10 = 0;
            }
            this.f20869i = j10;
        }
        this.f20870j = 4;
        this.f20867g = 2;
        return z10;
    }

    private boolean n(InterfaceC3282q interfaceC3282q) throws IOException {
        if (!interfaceC3282q.g(this.f20863c.e(), 0, 11, true)) {
            return false;
        }
        this.f20863c.U(0);
        this.f20871k = this.f20863c.H();
        this.f20872l = this.f20863c.K();
        this.f20873m = this.f20863c.K();
        this.f20873m = (((long) (this.f20863c.H() << 24)) | this.f20873m) * 1000;
        this.f20863c.V(3);
        this.f20867g = 4;
        return true;
    }

    private void o(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.m(this.f20870j);
        this.f20870j = 0;
        this.f20867g = 3;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f20867g = 1;
            this.f20868h = false;
        } else {
            this.f20867g = 3;
        }
        this.f20870j = 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f20866f = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        C1466a.i(this.f20866f);
        while (true) {
            int i11 = this.f20867g;
            if (i11 != 1) {
                if (i11 == 2) {
                    o(interfaceC3282q);
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m(interfaceC3282q)) {
                        return 0;
                    }
                } else if (!n(interfaceC3282q)) {
                    return -1;
                }
            } else if (!l(interfaceC3282q)) {
                return -1;
            }
        }
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.o(this.f20861a.e(), 0, 3);
        this.f20861a.U(0);
        if (this.f20861a.K() != 4607062) {
            return false;
        }
        interfaceC3282q.o(this.f20861a.e(), 0, 2);
        this.f20861a.U(0);
        if ((this.f20861a.N() & 250) != 0) {
            return false;
        }
        interfaceC3282q.o(this.f20861a.e(), 0, 4);
        this.f20861a.U(0);
        int iQ = this.f20861a.q();
        interfaceC3282q.f();
        interfaceC3282q.k(iQ);
        interfaceC3282q.o(this.f20861a.e(), 0, 4);
        this.f20861a.U(0);
        return this.f20861a.q() == 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
