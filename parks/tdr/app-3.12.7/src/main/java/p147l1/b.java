package p147l1;

import J0.x;
import M0.C1466a;
import M0.v;
import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.r;
import p237s1.a;
import p302x1.m;

/* JADX INFO: compiled from: JpegMotionPhotoExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b implements InterfaceC3281p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f47331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f47333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f47334e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f47336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC3282q f47337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f47338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f47339j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f47330a = new v(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f47335f = -1;

    private void d(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f47330a.Q(2);
        interfaceC3282q.o(this.f47330a.e(), 0, 2);
        interfaceC3282q.k(this.f47330a.N() - 2);
    }

    private void f() {
        ((r) C1466a.e(this.f47331b)).n();
        this.f47331b.k(new J.b(-9223372036854775807L));
        this.f47332c = 6;
    }

    private static a g(String str, long j10) throws IOException {
        c cVarA;
        if (j10 == -1 || (cVarA = f.a(str)) == null) {
            return null;
        }
        return cVarA.a(j10);
    }

    private void h(a aVar) {
        ((r) C1466a.e(this.f47331b)).s(1024, 4).f(new J0.r.b().Q("image/jpeg").h0(new x(aVar)).K());
    }

    private int l(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f47330a.Q(2);
        interfaceC3282q.o(this.f47330a.e(), 0, 2);
        return this.f47330a.N();
    }

    private void m(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f47330a.Q(2);
        interfaceC3282q.readFully(this.f47330a.e(), 0, 2);
        int iN = this.f47330a.N();
        this.f47333d = iN;
        if (iN == 65498) {
            if (this.f47335f != -1) {
                this.f47332c = 4;
                return;
            } else {
                f();
                return;
            }
        }
        if ((iN < 65488 || iN > 65497) && iN != 65281) {
            this.f47332c = 1;
        }
    }

    private void n(InterfaceC3282q interfaceC3282q) throws IOException {
        String strB;
        if (this.f47333d == 65505) {
            v vVar = new v(this.f47334e);
            interfaceC3282q.readFully(vVar.e(), 0, this.f47334e);
            if (this.f47336g == null && "http://ns.adobe.com/xap/1.0/".equals(vVar.B()) && (strB = vVar.B()) != null) {
                a aVarG = g(strB, interfaceC3282q.b());
                this.f47336g = aVarG;
                if (aVarG != null) {
                    this.f47335f = aVarG.f51286d;
                }
            }
        } else {
            interfaceC3282q.m(this.f47334e);
        }
        this.f47332c = 0;
    }

    private void o(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f47330a.Q(2);
        interfaceC3282q.readFully(this.f47330a.e(), 0, 2);
        this.f47334e = this.f47330a.N() - 2;
        this.f47332c = 2;
    }

    private void p(InterfaceC3282q interfaceC3282q) throws IOException {
        if (!interfaceC3282q.d(this.f47330a.e(), 0, 1, true)) {
            f();
            return;
        }
        interfaceC3282q.f();
        if (this.f47339j == null) {
            this.f47339j = new m(A1.r.a.f81a, 8);
        }
        d dVar = new d(interfaceC3282q, this.f47335f);
        this.f47338i = dVar;
        if (!this.f47339j.k(dVar)) {
            f();
        } else {
            this.f47339j.c(new e(this.f47335f, (r) C1466a.e(this.f47331b)));
            q();
        }
    }

    private void q() {
        h((a) C1466a.e(this.f47336g));
        this.f47332c = 5;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
        m mVar = this.f47339j;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f47332c = 0;
            this.f47339j = null;
        } else if (this.f47332c == 5) {
            ((m) C1466a.e(this.f47339j)).b(j10, j11);
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f47331b = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        int i11 = this.f47332c;
        if (i11 == 0) {
            m(interfaceC3282q);
            return 0;
        }
        if (i11 == 1) {
            o(interfaceC3282q);
            return 0;
        }
        if (i11 == 2) {
            n(interfaceC3282q);
            return 0;
        }
        if (i11 == 4) {
            long position = interfaceC3282q.getPosition();
            long j10 = this.f47335f;
            if (position != j10) {
                i10.f32501a = j10;
                return 1;
            }
            p(interfaceC3282q);
            return 0;
        }
        if (i11 != 5) {
            if (i11 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f47338i == null || interfaceC3282q != this.f47337h) {
            this.f47337h = interfaceC3282q;
            this.f47338i = new d(interfaceC3282q, this.f47335f);
        }
        int i12 = ((m) C1466a.e(this.f47339j)).i(this.f47338i, i10);
        if (i12 == 1) {
            i10.f32501a += this.f47335f;
        }
        return i12;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        if (l(interfaceC3282q) != 65496) {
            return false;
        }
        int iL = l(interfaceC3282q);
        this.f47333d = iL;
        if (iL == 65504) {
            d(interfaceC3282q);
            this.f47333d = l(interfaceC3282q);
        }
        if (this.f47333d != 65505) {
            return false;
        }
        interfaceC3282q.k(2);
        this.f47330a.Q(6);
        interfaceC3282q.o(this.f47330a.e(), 0, 6);
        return this.f47330a.J() == 1165519206 && this.f47330a.N() == 0;
    }
}
