package x7;

import com.baidu.mapapi.UIMsg;
import com.google.common.base.p;
import e7.f0;
import e7.h0;
import e7.j0;
import e7.m0;
import e7.o;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import e7.v;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import s7.n;
import x5.u;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g implements q {
    public static final v w = new v() { // from class: x7.d
        @Override // e7.v
        public final q[] e() {
            return g.h();
        }
    };
    private static final s7.h.a x = new s7.h.a() { // from class: x7.e
        @Override // s7.h.a
        public final boolean a(int i, int i2, int i3, int i4, int i5) {
            return g.i(i, i2, i3, i4, i5);
        }
    };
    private final int a;
    private final long b;
    private final e0 c;
    private final j0.a d;
    private final f0 e;
    private final h0 f;
    private final u0 g;
    private s h;
    private u0 i;
    private u0 j;
    private int k;
    private u l;
    private u m;
    private long n;
    private long o;
    private long p;
    private long q;
    private int r;
    private i s;
    private boolean t;
    private boolean u;
    private long v;

    public g() {
        this(0);
    }

    public static /* synthetic */ q[] h() {
        return new q[]{new g()};
    }

    public static /* synthetic */ boolean i(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    private void j() {
        p.s(this.i);
        t0.i(this.h);
    }

    private i k(r rVar) throws IOException {
        i iVarT = t(rVar);
        c cVarS = s(this.l, rVar.getPosition());
        if (this.t) {
            return new i.a();
        }
        if (cVarS != null) {
            iVarT = cVarS;
        } else if (iVarT == null) {
            iVarT = null;
        }
        if (iVarT == null) {
            iVarT = o(rVar, (this.a & 2) != 0);
        }
        if ((this.a & 4) != 0 && !iVarT.d()) {
            iVarT = new b(iVarT.i(), rVar.getPosition(), iVarT.g());
        }
        if (y(iVarT) && iVarT.i() != -9223372036854775807L && (iVarT.g() != -1 || rVar.getLength() != -1)) {
            long jE = iVarT.e() != -1 ? iVarT.e() : 0L;
            long jG = iVarT.g() != -1 ? iVarT.g() : rVar.getLength();
            iVarT = new a(jG, jE, com.google.common.primitives.g.o(t0.n1(jG - jE, 8000000L, iVarT.i(), RoundingMode.HALF_UP)), -1, false);
        } else if (y(iVarT)) {
            iVarT = o(rVar, (this.a & 2) != 0);
        }
        this.i.e(iVarT.i());
        return iVarT;
    }

    private long l(long j) {
        return this.n + ((j * 1000000) / ((long) this.d.d));
    }

    private i n(long j, k kVar, long j2) {
        long j3;
        long j4;
        long jA = kVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j5 = kVar.c;
        if (j5 != -1) {
            long j10 = j + j5;
            j3 = j5 - ((long) kVar.a.c);
            j4 = j10;
        } else {
            if (j2 == -1) {
                return null;
            }
            j3 = (j2 - j) - ((long) kVar.a.c);
            j4 = j2;
        }
        long j11 = j3;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j4, j + ((long) kVar.a.c), com.google.common.primitives.g.e(t0.n1(j11, 8000000L, jA, roundingMode)), com.google.common.primitives.g.e(lb0.e.b(j11, kVar.b, roundingMode)), false);
    }

    private i o(r rVar, boolean z) throws IOException {
        rVar.f(this.c.f(), 0, 4);
        this.c.f0(0);
        this.d.a(this.c.z());
        return new a(rVar.getLength(), rVar.getPosition(), this.d, z);
    }

    private static long p(u uVar) {
        n nVar;
        if (uVar == null || (nVar = (n) uVar.h(n.class, new com.google.common.base.q() { // from class: x7.f
            public final boolean apply(Object obj) {
                return ((n) obj).a.equals("TLEN");
            }
        })) == null) {
            return -9223372036854775807L;
        }
        return t0.U0(Long.parseLong((String) nVar.d.get(0)));
    }

    private static int q(e0 e0Var, int i) {
        if (e0Var.j() >= i + 4) {
            e0Var.f0(i);
            int iZ = e0Var.z();
            if (iZ == 1483304551 || iZ == 1231971951) {
                return iZ;
            }
        }
        if (e0Var.j() < 40) {
            return 0;
        }
        e0Var.f0(36);
        return e0Var.z() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean r(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    private static c s(u uVar, long j) {
        s7.l lVar;
        if (uVar == null || (lVar = (s7.l) uVar.g(s7.l.class)) == null) {
            return null;
        }
        return c.b(j, lVar, p(uVar));
    }

    private i t(r rVar) throws IOException {
        int i;
        int i2;
        e0 e0Var = new e0(this.d.c);
        rVar.f(e0Var.f(), 0, this.d.c);
        j0.a aVar = this.d;
        int i3 = 21;
        if ((aVar.a & 1) != 0) {
            if (aVar.e != 1) {
                i3 = 36;
            }
        } else if (aVar.e == 1) {
            i3 = 13;
        }
        int iQ = q(e0Var, i3);
        if (iQ != 1231971951) {
            if (iQ == 1447187017) {
                j jVarB = j.b(rVar.getLength(), rVar.getPosition(), this.d, e0Var);
                rVar.o(this.d.c);
                return jVarB;
            }
            if (iQ != 1483304551) {
                rVar.i();
                return null;
            }
        }
        k kVarC = k.c(this.d, e0Var);
        if (!this.e.c() && (i = kVarC.e) != -1 && (i2 = kVarC.f) != -1) {
            f0 f0Var = this.e;
            f0Var.a = i;
            f0Var.b = i2;
        }
        this.m = kVarC.b();
        long position = rVar.getPosition();
        if (rVar.getLength() != -1 && kVarC.c != -1 && rVar.getLength() != kVarC.c + position) {
            z5.v.f("Mp3Extractor", "Data size mismatch between stream (" + rVar.getLength() + ") and Xing frame (" + (kVarC.c + position) + "), using Xing value.");
        }
        rVar.o(this.d.c);
        return iQ == 1483304551 ? l.b(kVarC, position) : n(position, kVarC, rVar.getLength());
    }

    private void u() {
        i iVar = this.s;
        if ((iVar instanceof a) && iVar.d()) {
            long j = this.q;
            if (j == -1 || j == this.s.g()) {
                return;
            }
            this.s = ((a) this.s).l(this.q);
            ((s) p.s(this.h)).k(this.s);
            ((u0) p.s(this.i)).e(this.s.i());
        }
    }

    private boolean v(r rVar) throws IOException {
        i iVar = this.s;
        if (iVar != null) {
            long jG = iVar.g();
            if (jG != -1 && rVar.l() > jG - 4) {
                return true;
            }
        }
        try {
            return !rVar.h(this.c.f(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int w(r rVar) throws Throwable {
        if (this.k == 0) {
            try {
                z(rVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.s == null) {
            i iVarK = k(rVar);
            this.s = iVarK;
            this.h.k(iVarK);
            u uVarB = this.l;
            if (uVarB == null || (this.a & 8) != 0) {
                uVarB = this.m;
            } else {
                u uVar = this.m;
                if (uVar != null) {
                    uVarB = uVarB.b(uVar);
                }
            }
            androidx.media3.common.a.b bVarR0 = new androidx.media3.common.a.b().W("audio/mpeg").y0(this.d.b).o0(4096).T(this.d.e).z0(this.d.d).d0(this.e.a).e0(this.e.b).r0(uVarB);
            if (this.s.h() != -2147483647) {
                bVarR0.S(this.s.h());
            }
            this.j.g(bVarR0.P());
            this.p = rVar.getPosition();
        } else if (this.p != 0) {
            long position = rVar.getPosition();
            long j = this.p;
            if (position < j) {
                rVar.o((int) (j - position));
            }
        }
        return x(rVar);
    }

    private int x(r rVar) throws IOException {
        if (this.r == 0) {
            rVar.i();
            if (v(rVar)) {
                return -1;
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if (!r(iZ, this.k) || j0.j(iZ) == -1) {
                rVar.o(1);
                this.k = 0;
                return 0;
            }
            this.d.a(iZ);
            if (this.n == -9223372036854775807L) {
                this.n = this.s.a(rVar.getPosition());
                if (this.b != -9223372036854775807L) {
                    this.n += this.b - this.s.a(0L);
                }
            }
            this.r = this.d.c;
            long position = rVar.getPosition();
            j0.a aVar = this.d;
            this.q = position + ((long) aVar.c);
            i iVar = this.s;
            if (iVar instanceof b) {
                b bVar = (b) iVar;
                bVar.j(l(this.o + ((long) aVar.g)), this.q);
                if (this.u && bVar.b(this.v)) {
                    this.u = false;
                    this.j = this.i;
                }
            }
        }
        int iD = this.j.d(rVar, this.r, true);
        if (iD == -1) {
            return -1;
        }
        int i = this.r - iD;
        this.r = i;
        if (i > 0) {
            return 0;
        }
        this.j.b(l(this.o), 1, this.d.c, 0, null);
        this.o += (long) this.d.g;
        this.r = 0;
        return 0;
    }

    private boolean y(i iVar) {
        return (iVar.d() || (iVar instanceof a) || (this.a & 1) == 0) ? false : true;
    }

    private boolean z(r rVar, boolean z) throws Throwable {
        int iL;
        int i;
        int iJ;
        rVar.i();
        if (rVar.getPosition() == 0) {
            u uVarA = this.f.a(rVar, (this.a & 8) == 0 ? null : x, UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT);
            this.l = uVarA;
            if (uVarA != null) {
                this.e.e(uVarA);
            }
            iL = (int) rVar.l();
            if (!z) {
                rVar.o(iL);
            }
            i = 0;
        } else {
            iL = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (v(rVar)) {
                if (i2 > 0) {
                    break;
                }
                u();
                throw new EOFException();
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if ((i == 0 || r(iZ, i)) && (iJ = j0.j(iZ)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.d.a(iZ);
                    i = iZ;
                }
                rVar.n(iJ - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == 131072) {
                    if (z) {
                        return false;
                    }
                    u();
                    throw new EOFException();
                }
                if (z) {
                    rVar.i();
                    rVar.n(iL + i4);
                } else {
                    rVar.o(1);
                }
                i2 = 0;
                i3 = i4;
                i = 0;
            }
        }
        if (z) {
            rVar.o(iL + i3);
        } else {
            rVar.i();
        }
        this.k = i;
        return true;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        i iVar = this.s;
        if (!(iVar instanceof b) || ((b) iVar).b(j2)) {
            return;
        }
        this.u = true;
        this.j = this.g;
    }

    @Override // e7.q
    public void b(s sVar) {
        this.h = sVar;
        u0 u0VarD = sVar.d(0, 1);
        this.i = u0VarD;
        this.j = u0VarD;
        this.h.p();
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws Throwable {
        j();
        int iW = w(rVar);
        if (iW == -1 && (this.s instanceof b)) {
            long jL = l(this.o);
            if (this.s.i() != jL) {
                ((b) this.s).k(jL);
                this.h.k(this.s);
                this.i.e(this.s.i());
            }
        }
        return iW;
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        return z(rVar, true);
    }

    public void m() {
        this.t = true;
    }

    @Override // e7.q
    public void release() {
    }

    public g(int i) {
        this(i, -9223372036854775807L);
    }

    public g(int i, long j) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = j;
        this.c = new e0(10);
        this.d = new j0.a();
        this.e = new f0();
        this.n = -9223372036854775807L;
        this.f = new h0();
        o oVar = new o();
        this.g = oVar;
        this.j = oVar;
        this.q = -1L;
    }
}
