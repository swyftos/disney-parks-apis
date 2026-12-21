package p289w1;

import J0.x;
import M0.C1466a;
import M0.G;
import M0.m;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.B;
import p042d1.C3278m;
import p042d1.D;
import p042d1.F;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.O;
import p042d1.r;
import p042d1.u;
import p224r1.h;
import p224r1.l;
import p224r1.n;
import p293w5.d;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements InterfaceC3281p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f57899u = new u() { // from class: w1.d
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return f.d();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final h.a f57900v = new h.a() { // from class: w1.e
        @Override // r1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return f.f(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f57902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f57903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.a f57904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f57905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D f57906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O f57907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f57908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f57909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f57910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private x f57912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f57913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f57915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f57917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f57918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f57919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f57920t;

    public f() {
        this(0);
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new f()};
    }

    public static /* synthetic */ boolean f(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    private void g() {
        C1466a.i(this.f57909i);
        G.h(this.f57908h);
    }

    private g h(InterfaceC3282q interfaceC3282q) throws IOException {
        long jP;
        long jF;
        g gVarT = t(interfaceC3282q);
        c cVarS = s(this.f57912l, interfaceC3282q.getPosition());
        if (this.f57918r) {
            return new g.a();
        }
        if ((this.f57901a & 4) != 0) {
            if (cVarS != null) {
                jP = cVarS.m();
                jF = cVarS.f();
            } else if (gVarT != null) {
                jP = gVarT.m();
                jF = gVarT.f();
            } else {
                jP = p(this.f57912l);
                jF = -1;
            }
            gVarT = new b(jP, interfaceC3282q.getPosition(), jF);
        } else if (cVarS != null) {
            gVarT = cVarS;
        } else if (gVarT == null) {
            gVarT = null;
        }
        if (gVarT == null || !(gVarT.g() || (this.f57901a & 1) == 0)) {
            return o(interfaceC3282q, (this.f57901a & 2) != 0);
        }
        return gVarT;
    }

    private long l(long j10) {
        return this.f57913m + ((j10 * 1000000) / ((long) this.f57904d.f32497d));
    }

    private g n(long j10, i iVar, long j11) {
        long j12;
        long j13;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j14 = iVar.f57928c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) iVar.f57926a.f32496c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) iVar.f57926a.f32496c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j13, j10 + ((long) iVar.f57926a.f32496c), p306x5.f.d(G.W0(j16, 8000000L, jA, roundingMode)), p306x5.f.d(d.b(j16, iVar.f57927b, roundingMode)), false);
    }

    private g o(InterfaceC3282q interfaceC3282q, boolean z10) throws IOException {
        interfaceC3282q.o(this.f57903c.e(), 0, 4);
        this.f57903c.U(0);
        this.f57904d.a(this.f57903c.q());
        return new a(interfaceC3282q.b(), interfaceC3282q.getPosition(), this.f57904d, z10);
    }

    private static long p(x xVar) {
        if (xVar == null) {
            return -9223372036854775807L;
        }
        int iE = xVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            x.b bVarD = xVar.d(i10);
            if (bVarD instanceof n) {
                n nVar = (n) bVarD;
                if (nVar.f50972a.equals("TLEN")) {
                    return G.L0(Long.parseLong(nVar.f50986d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int q(v vVar, int i10) {
        if (vVar.g() >= i10 + 4) {
            vVar.U(i10);
            int iQ = vVar.q();
            if (iQ == 1483304551 || iQ == 1231971951) {
                return iQ;
            }
        }
        if (vVar.g() < 40) {
            return 0;
        }
        vVar.U(36);
        return vVar.q() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean r(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    private static c s(x xVar, long j10) {
        if (xVar == null) {
            return null;
        }
        int iE = xVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            x.b bVarD = xVar.d(i10);
            if (bVarD instanceof l) {
                return c.a(j10, (l) bVarD, p(xVar));
            }
        }
        return null;
    }

    private g t(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10;
        int i11;
        v vVar = new v(this.f57904d.f32496c);
        interfaceC3282q.o(vVar.e(), 0, this.f57904d.f32496c);
        F.a aVar = this.f57904d;
        int i12 = 21;
        if ((aVar.f32494a & 1) != 0) {
            if (aVar.f32498e != 1) {
                i12 = 36;
            }
        } else if (aVar.f32498e == 1) {
            i12 = 13;
        }
        int iQ = q(vVar, i12);
        if (iQ != 1231971951) {
            if (iQ == 1447187017) {
                h hVarA = h.a(interfaceC3282q.b(), interfaceC3282q.getPosition(), this.f57904d, vVar);
                interfaceC3282q.m(this.f57904d.f32496c);
                return hVarA;
            }
            if (iQ != 1483304551) {
                interfaceC3282q.f();
                return null;
            }
        }
        i iVarB = i.b(this.f57904d, vVar);
        if (!this.f57905e.a() && (i10 = iVarB.f57929d) != -1 && (i11 = iVarB.f57930e) != -1) {
            B b10 = this.f57905e;
            b10.f32468a = i10;
            b10.f32469b = i11;
        }
        long position = interfaceC3282q.getPosition();
        if (interfaceC3282q.b() != -1 && iVarB.f57928c != -1 && interfaceC3282q.b() != iVarB.f57928c + position) {
            m.f("Mp3Extractor", "Data size mismatch between stream (" + interfaceC3282q.b() + ") and Xing frame (" + (iVarB.f57928c + position) + "), using Xing value.");
        }
        interfaceC3282q.m(this.f57904d.f32496c);
        return iQ == 1483304551 ? j.a(iVarB, position) : n(position, iVarB, interfaceC3282q.b());
    }

    private boolean u(InterfaceC3282q interfaceC3282q) throws IOException {
        g gVar = this.f57917q;
        if (gVar != null) {
            long jF = gVar.f();
            if (jF != -1 && interfaceC3282q.j() > jF - 4) {
                return true;
            }
        }
        try {
            return !interfaceC3282q.d(this.f57903c.e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private int v(InterfaceC3282q interfaceC3282q) throws Throwable {
        if (this.f57911k == 0) {
            try {
                x(interfaceC3282q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f57917q == null) {
            g gVarH = h(interfaceC3282q);
            this.f57917q = gVarH;
            this.f57908h.k(gVarH);
            J0.r.b bVarH0 = new J0.r.b().o0(this.f57904d.f32495b).f0(4096).N(this.f57904d.f32498e).p0(this.f57904d.f32497d).V(this.f57905e.f32468a).W(this.f57905e.f32469b).h0((this.f57901a & 8) != 0 ? null : this.f57912l);
            if (this.f57917q.l() != -2147483647) {
                bVarH0.M(this.f57917q.l());
            }
            this.f57910j.f(bVarH0.K());
            this.f57915o = interfaceC3282q.getPosition();
        } else if (this.f57915o != 0) {
            long position = interfaceC3282q.getPosition();
            long j10 = this.f57915o;
            if (position < j10) {
                interfaceC3282q.m((int) (j10 - position));
            }
        }
        return w(interfaceC3282q);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    private int w(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f57916p == 0) {
            interfaceC3282q.f();
            if (u(interfaceC3282q)) {
                return -1;
            }
            this.f57903c.U(0);
            int iQ = this.f57903c.q();
            if (!r(iQ, this.f57911k) || F.j(iQ) == -1) {
                interfaceC3282q.m(1);
                this.f57911k = 0;
                return 0;
            }
            this.f57904d.a(iQ);
            if (this.f57913m == -9223372036854775807L) {
                this.f57913m = this.f57917q.h(interfaceC3282q.getPosition());
                if (this.f57902b != -9223372036854775807L) {
                    this.f57913m += this.f57902b - this.f57917q.h(0L);
                }
            }
            F.a aVar = this.f57904d;
            this.f57916p = aVar.f32496c;
            g gVar = this.f57917q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.b(l(this.f57914n + ((long) aVar.f32500g)), interfaceC3282q.getPosition() + ((long) this.f57904d.f32496c));
                if (this.f57919s && bVar.a(this.f57920t)) {
                    this.f57919s = false;
                    this.f57910j = this.f57909i;
                }
            }
        }
        int iE = this.f57910j.e(interfaceC3282q, this.f57916p, true);
        if (iE == -1) {
            return -1;
        }
        int i10 = this.f57916p - iE;
        this.f57916p = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f57910j.c(l(this.f57914n), 1, this.f57904d.f32496c, 0, null);
        this.f57914n += (long) this.f57904d.f32500g;
        this.f57916p = 0;
        return 0;
    }

    private boolean x(InterfaceC3282q interfaceC3282q, boolean z10) throws Throwable {
        int iJ;
        int i10;
        int iJ2;
        int i11 = z10 ? 32768 : 131072;
        interfaceC3282q.f();
        if (interfaceC3282q.getPosition() == 0) {
            x xVarA = this.f57906f.a(interfaceC3282q, (this.f57901a & 8) == 0 ? null : f57900v);
            this.f57912l = xVarA;
            if (xVarA != null) {
                this.f57905e.c(xVarA);
            }
            iJ = (int) interfaceC3282q.j();
            if (!z10) {
                interfaceC3282q.m(iJ);
            }
            i10 = 0;
        } else {
            iJ = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (u(interfaceC3282q)) {
                if (i12 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f57903c.U(0);
            int iQ = this.f57903c.q();
            if ((i10 == 0 || r(iQ, i10)) && (iJ2 = F.j(iQ)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f57904d.a(iQ);
                    i10 = iQ;
                }
                interfaceC3282q.k(iJ2 - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw ParserException.a("Searched too many bytes.", null);
                }
                if (z10) {
                    interfaceC3282q.f();
                    interfaceC3282q.k(iJ + i14);
                } else {
                    interfaceC3282q.m(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC3282q.m(iJ + i13);
        } else {
            interfaceC3282q.f();
        }
        this.f57911k = i10;
        return true;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f57911k = 0;
        this.f57913m = -9223372036854775807L;
        this.f57914n = 0L;
        this.f57916p = 0;
        this.f57920t = j11;
        g gVar = this.f57917q;
        if (!(gVar instanceof b) || ((b) gVar).a(j11)) {
            return;
        }
        this.f57919s = true;
        this.f57910j = this.f57907g;
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f57908h = rVar;
        O oS = rVar.s(0, 1);
        this.f57909i = oS;
        this.f57910j = oS;
        this.f57908h.n();
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws Throwable {
        g();
        int iV = v(interfaceC3282q);
        if (iV == -1 && (this.f57917q instanceof b)) {
            long jL = l(this.f57914n);
            if (this.f57917q.m() != jL) {
                ((b) this.f57917q).c(jL);
                this.f57908h.k(this.f57917q);
            }
        }
        return iV;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return x(interfaceC3282q, true);
    }

    public void m() {
        this.f57918r = true;
    }

    public f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public f(int i10, long j10) {
        this.f57901a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f57902b = j10;
        this.f57903c = new v(10);
        this.f57904d = new F.a();
        this.f57905e = new B();
        this.f57913m = -9223372036854775807L;
        this.f57906f = new D();
        C3278m c3278m = new C3278m();
        this.f57907g = c3278m;
        this.f57910j = c3278m;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
