package p114x1;

import K0.x;
import N0.C0574a;
import N0.G;
import N0.m;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.B;
import p023e1.C1158m;
import p023e1.D;
import p023e1.F;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.O;
import p023e1.r;
import p023e1.u;
import p091s1.h;
import p091s1.l;
import p091s1.n;
import x5.d;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements InterfaceC1161p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f21323u = new u() { // from class: x1.d
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return f.d();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final h.a f21324v = new h.a() { // from class: x1.e
        @Override // s1.h.a
        public final boolean a(int i5, int i6, int i7, int i8, int i9) {
            return f.g(i5, i6, i7, i8, i9);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f21327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.a f21328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f21329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D f21330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O f21331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f21332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f21333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f21334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private x f21336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f21337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f21338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f21339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f21341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21343s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f21344t;

    public f() {
        this(0);
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new f()};
    }

    public static /* synthetic */ boolean g(int i5, int i6, int i7, int i8, int i9) {
        if (i6 == 67 && i7 == 79 && i8 == 77 && (i9 == 77 || i5 == 2)) {
            return true;
        }
        if (i6 == 77 && i7 == 76 && i8 == 76) {
            return i9 == 84 || i5 == 2;
        }
        return false;
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    private void i() {
        C0574a.i(this.f21333i);
        G.h(this.f21332h);
    }

    private g j(InterfaceC1162q interfaceC1162q) throws IOException {
        long jP;
        long jG;
        g gVarT = t(interfaceC1162q);
        c cVarS = s(this.f21336l, interfaceC1162q.getPosition());
        if (this.f21342r) {
            return new g.a();
        }
        if ((this.f21325a & 4) != 0) {
            if (cVarS != null) {
                jP = cVarS.m();
                jG = cVarS.g();
            } else if (gVarT != null) {
                jP = gVarT.m();
                jG = gVarT.g();
            } else {
                jP = p(this.f21336l);
                jG = -1;
            }
            gVarT = new b(jP, interfaceC1162q.getPosition(), jG);
        } else if (cVarS != null) {
            gVarT = cVarS;
        } else if (gVarT == null) {
            gVarT = null;
        }
        if (gVarT == null || !(gVarT.i() || (this.f21325a & 1) == 0)) {
            return o(interfaceC1162q, (this.f21325a & 2) != 0);
        }
        return gVarT;
    }

    private long l(long j5) {
        return this.f21337m + ((j5 * 1000000) / ((long) this.f21328d.f16990d));
    }

    private g n(long j5, i iVar, long j6) {
        long j7;
        long j8;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j9 = iVar.f21352c;
        if (j9 != -1) {
            long j10 = j5 + j9;
            j7 = j9 - ((long) iVar.f21350a.f16989c);
            j8 = j10;
        } else {
            if (j6 == -1) {
                return null;
            }
            j7 = (j6 - j5) - ((long) iVar.f21350a.f16989c);
            j8 = j6;
        }
        long j11 = j7;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j8, j5 + ((long) iVar.f21350a.f16989c), y5.f.d(G.W0(j11, 8000000L, jA, roundingMode)), y5.f.d(d.b(j11, iVar.f21351b, roundingMode)), false);
    }

    private g o(InterfaceC1162q interfaceC1162q, boolean z4) throws IOException {
        interfaceC1162q.o(this.f21327c.e(), 0, 4);
        this.f21327c.U(0);
        this.f21328d.a(this.f21327c.q());
        return new a(interfaceC1162q.b(), interfaceC1162q.getPosition(), this.f21328d, z4);
    }

    private static long p(x xVar) {
        if (xVar == null) {
            return -9223372036854775807L;
        }
        int iE = xVar.e();
        for (int i5 = 0; i5 < iE; i5++) {
            x.b bVarD = xVar.d(i5);
            if (bVarD instanceof n) {
                n nVar = (n) bVarD;
                if (nVar.f19783a.equals("TLEN")) {
                    return G.L0(Long.parseLong((String) nVar.f19797d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int q(v vVar, int i5) {
        if (vVar.g() >= i5 + 4) {
            vVar.U(i5);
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

    private static boolean r(int i5, long j5) {
        return ((long) (i5 & (-128000))) == (j5 & (-128000));
    }

    private static c s(x xVar, long j5) {
        if (xVar == null) {
            return null;
        }
        int iE = xVar.e();
        for (int i5 = 0; i5 < iE; i5++) {
            x.b bVarD = xVar.d(i5);
            if (bVarD instanceof l) {
                return c.a(j5, (l) bVarD, p(xVar));
            }
        }
        return null;
    }

    private g t(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5;
        int i6;
        v vVar = new v(this.f21328d.f16989c);
        interfaceC1162q.o(vVar.e(), 0, this.f21328d.f16989c);
        F.a aVar = this.f21328d;
        int i7 = 21;
        if ((aVar.f16987a & 1) != 0) {
            if (aVar.f16991e != 1) {
                i7 = 36;
            }
        } else if (aVar.f16991e == 1) {
            i7 = 13;
        }
        int iQ = q(vVar, i7);
        if (iQ != 1231971951) {
            if (iQ == 1447187017) {
                h hVarA = h.a(interfaceC1162q.b(), interfaceC1162q.getPosition(), this.f21328d, vVar);
                interfaceC1162q.m(this.f21328d.f16989c);
                return hVarA;
            }
            if (iQ != 1483304551) {
                interfaceC1162q.g();
                return null;
            }
        }
        i iVarB = i.b(this.f21328d, vVar);
        if (!this.f21329e.a() && (i5 = iVarB.f21353d) != -1 && (i6 = iVarB.f21354e) != -1) {
            B b5 = this.f21329e;
            b5.f16961a = i5;
            b5.f16962b = i6;
        }
        long position = interfaceC1162q.getPosition();
        if (interfaceC1162q.b() != -1 && iVarB.f21352c != -1 && interfaceC1162q.b() != iVarB.f21352c + position) {
            m.f("Mp3Extractor", "Data size mismatch between stream (" + interfaceC1162q.b() + ") and Xing frame (" + (iVarB.f21352c + position) + "), using Xing value.");
        }
        interfaceC1162q.m(this.f21328d.f16989c);
        return iQ == 1483304551 ? j.a(iVarB, position) : n(position, iVarB, interfaceC1162q.b());
    }

    private boolean u(InterfaceC1162q interfaceC1162q) throws IOException {
        g gVar = this.f21341q;
        if (gVar != null) {
            long jG = gVar.g();
            if (jG != -1 && interfaceC1162q.j() > jG - 4) {
                return true;
            }
        }
        try {
            return !interfaceC1162q.e(this.f21327c.e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private int v(InterfaceC1162q interfaceC1162q) throws Throwable {
        if (this.f21335k == 0) {
            try {
                x(interfaceC1162q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f21341q == null) {
            g gVarJ = j(interfaceC1162q);
            this.f21341q = gVarJ;
            this.f21332h.q(gVarJ);
            K0.r.b bVarH0 = new K0.r.b().o0(this.f21328d.f16988b).f0(4096).N(this.f21328d.f16991e).p0(this.f21328d.f16990d).V(this.f21329e.f16961a).W(this.f21329e.f16962b).h0((this.f21325a & 8) != 0 ? null : this.f21336l);
            if (this.f21341q.l() != -2147483647) {
                bVarH0.M(this.f21341q.l());
            }
            this.f21334j.a(bVarH0.K());
            this.f21339o = interfaceC1162q.getPosition();
        } else if (this.f21339o != 0) {
            long position = interfaceC1162q.getPosition();
            long j5 = this.f21339o;
            if (position < j5) {
                interfaceC1162q.m((int) (j5 - position));
            }
        }
        return w(interfaceC1162q);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    private int w(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f21340p == 0) {
            interfaceC1162q.g();
            if (u(interfaceC1162q)) {
                return -1;
            }
            this.f21327c.U(0);
            int iQ = this.f21327c.q();
            if (!r(iQ, this.f21335k) || F.j(iQ) == -1) {
                interfaceC1162q.m(1);
                this.f21335k = 0;
                return 0;
            }
            this.f21328d.a(iQ);
            if (this.f21337m == -9223372036854775807L) {
                this.f21337m = this.f21341q.j(interfaceC1162q.getPosition());
                if (this.f21326b != -9223372036854775807L) {
                    this.f21337m += this.f21326b - this.f21341q.j(0L);
                }
            }
            F.a aVar = this.f21328d;
            this.f21340p = aVar.f16989c;
            g gVar = this.f21341q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.b(l(this.f21338n + ((long) aVar.f16993g)), interfaceC1162q.getPosition() + ((long) this.f21328d.f16989c));
                if (this.f21343s && bVar.a(this.f21344t)) {
                    this.f21343s = false;
                    this.f21334j = this.f21333i;
                }
            }
        }
        int iF = this.f21334j.f(interfaceC1162q, this.f21340p, true);
        if (iF == -1) {
            return -1;
        }
        int i5 = this.f21340p - iF;
        this.f21340p = i5;
        if (i5 > 0) {
            return 0;
        }
        this.f21334j.b(l(this.f21338n), 1, this.f21328d.f16989c, 0, null);
        this.f21338n += (long) this.f21328d.f16993g;
        this.f21340p = 0;
        return 0;
    }

    private boolean x(InterfaceC1162q interfaceC1162q, boolean z4) throws Throwable {
        int iJ;
        int i5;
        int iJ2;
        int i6 = z4 ? 32768 : 131072;
        interfaceC1162q.g();
        if (interfaceC1162q.getPosition() == 0) {
            x xVarA = this.f21330f.a(interfaceC1162q, (this.f21325a & 8) == 0 ? null : f21324v);
            this.f21336l = xVarA;
            if (xVarA != null) {
                this.f21329e.c(xVarA);
            }
            iJ = (int) interfaceC1162q.j();
            if (!z4) {
                interfaceC1162q.m(iJ);
            }
            i5 = 0;
        } else {
            iJ = 0;
            i5 = 0;
        }
        int i7 = i5;
        int i8 = i7;
        while (true) {
            if (u(interfaceC1162q)) {
                if (i7 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f21327c.U(0);
            int iQ = this.f21327c.q();
            if ((i5 == 0 || r(iQ, i5)) && (iJ2 = F.j(iQ)) != -1) {
                i7++;
                if (i7 != 1) {
                    if (i7 == 4) {
                        break;
                    }
                } else {
                    this.f21328d.a(iQ);
                    i5 = iQ;
                }
                interfaceC1162q.k(iJ2 - 4);
            } else {
                int i9 = i8 + 1;
                if (i8 == i6) {
                    if (z4) {
                        return false;
                    }
                    throw ParserException.a("Searched too many bytes.", null);
                }
                if (z4) {
                    interfaceC1162q.g();
                    interfaceC1162q.k(iJ + i9);
                } else {
                    interfaceC1162q.m(1);
                }
                i7 = 0;
                i8 = i9;
                i5 = 0;
            }
        }
        if (z4) {
            interfaceC1162q.m(iJ + i8);
        } else {
            interfaceC1162q.g();
        }
        this.f21335k = i5;
        return true;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f21335k = 0;
        this.f21337m = -9223372036854775807L;
        this.f21338n = 0L;
        this.f21340p = 0;
        this.f21344t = j6;
        g gVar = this.f21341q;
        if (!(gVar instanceof b) || ((b) gVar).a(j6)) {
            return;
        }
        this.f21343s = true;
        this.f21334j = this.f21331g;
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return x(interfaceC1162q, true);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws Throwable {
        i();
        int iV = v(interfaceC1162q);
        if (iV == -1 && (this.f21341q instanceof b)) {
            long jL = l(this.f21338n);
            if (this.f21341q.m() != jL) {
                ((b) this.f21341q).c(jL);
                this.f21332h.q(this.f21341q);
            }
        }
        return iV;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f21332h = rVar;
        O oS = rVar.s(0, 1);
        this.f21333i = oS;
        this.f21334j = oS;
        this.f21332h.n();
    }

    public void m() {
        this.f21342r = true;
    }

    public f(int i5) {
        this(i5, -9223372036854775807L);
    }

    public f(int i5, long j5) {
        this.f21325a = (i5 & 2) != 0 ? i5 | 1 : i5;
        this.f21326b = j5;
        this.f21327c = new v(10);
        this.f21328d = new F.a();
        this.f21329e = new B();
        this.f21337m = -9223372036854775807L;
        this.f21330f = new D();
        C1158m c1158m = new C1158m();
        this.f21331g = c1158m;
        this.f21334j = c1158m;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
