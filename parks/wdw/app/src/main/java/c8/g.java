package c8;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.t;
import e6.u;
import h6.c0;
import h6.q0;
import j7.f0;
import j7.h0;
import j7.j0;
import j7.m0;
import j7.o;
import j7.q;
import j7.r;
import j7.s;
import j7.u0;
import j7.v;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import x7.n;

/* JADX INFO: loaded from: classes13.dex */
public final class g implements q {
    public static final v w = new v() { // from class: c8.d
        @Override // j7.v
        public final q[] createExtractors() {
            return g.g();
        }
    };
    private static final x7.h.a x = new x7.h.a() { // from class: c8.e
        @Override // x7.h.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return g.h(i, i2, i3, i4, i5);
        }
    };
    private final int a;
    private final long b;
    private final c0 c;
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

    public static /* synthetic */ q[] g() {
        return new q[]{new g()};
    }

    public static /* synthetic */ boolean h(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    private void i() {
        com.google.common.base.s.s(this.i);
        q0.i(this.h);
    }

    private i j(r rVar) throws IOException {
        i iVarS = s(rVar);
        c cVarR = r(this.l, rVar.getPosition());
        if (this.t) {
            return new i.a();
        }
        if (cVarR != null) {
            iVarS = cVarR;
        } else if (iVarS == null) {
            iVarS = null;
        }
        if (iVarS == null) {
            iVarS = n(rVar, (this.a & 2) != 0);
        }
        if ((this.a & 4) != 0 && !iVarS.isSeekable()) {
            iVarS = new b(iVarS.getDurationUs(), rVar.getPosition(), iVarS.getDataEndPosition());
        }
        if (x(iVarS) && iVarS.getDurationUs() != -9223372036854775807L && (iVarS.getDataEndPosition() != -1 || rVar.getLength() != -1)) {
            long jA = iVarS.a() != -1 ? iVarS.a() : 0L;
            long dataEndPosition = iVarS.getDataEndPosition() != -1 ? iVarS.getDataEndPosition() : rVar.getLength();
            iVarS = new a(dataEndPosition, jA, com.google.common.primitives.g.o(q0.m1(dataEndPosition - jA, 8000000L, iVarS.getDurationUs(), RoundingMode.HALF_UP)), -1, false);
        } else if (x(iVarS)) {
            iVarS = n(rVar, (this.a & 2) != 0);
        }
        this.i.b(iVarS.getDurationUs());
        return iVarS;
    }

    private long k(long j) {
        return this.n + ((j * 1000000) / ((long) this.d.d));
    }

    private i m(long j, k kVar, long j2) {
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
        return new a(j4, j + ((long) kVar.a.c), com.google.common.primitives.g.e(q0.m1(j11, 8000000L, jA, roundingMode)), com.google.common.primitives.g.e(sb0.e.b(j11, kVar.b, roundingMode)), false);
    }

    private i n(r rVar, boolean z) throws IOException {
        rVar.peekFully(this.c.f(), 0, 4);
        this.c.f0(0);
        this.d.a(this.c.z());
        return new a(rVar.getLength(), rVar.getPosition(), this.d, z);
    }

    private static long o(u uVar) {
        n nVar;
        if (uVar == null || (nVar = (n) uVar.h(n.class, new t() { // from class: c8.f
            public final boolean apply(Object obj) {
                return ((n) obj).a.equals("TLEN");
            }
        })) == null) {
            return -9223372036854775807L;
        }
        return q0.U0(Long.parseLong((String) nVar.d.get(0)));
    }

    private static int p(c0 c0Var, int i) {
        if (c0Var.j() >= i + 4) {
            c0Var.f0(i);
            int iZ = c0Var.z();
            if (iZ == 1483304551 || iZ == 1231971951) {
                return iZ;
            }
        }
        if (c0Var.j() < 40) {
            return 0;
        }
        c0Var.f0(36);
        return c0Var.z() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean q(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    private static c r(u uVar, long j) {
        x7.l lVar;
        if (uVar == null || (lVar = (x7.l) uVar.g(x7.l.class)) == null) {
            return null;
        }
        return c.d(j, lVar, o(uVar));
    }

    private i s(r rVar) throws IOException {
        int i;
        int i2;
        c0 c0Var = new c0(this.d.c);
        rVar.peekFully(c0Var.f(), 0, this.d.c);
        j0.a aVar = this.d;
        int i3 = 21;
        if ((aVar.a & 1) != 0) {
            if (aVar.e != 1) {
                i3 = 36;
            }
        } else if (aVar.e == 1) {
            i3 = 13;
        }
        int iP = p(c0Var, i3);
        if (iP != 1231971951) {
            if (iP == 1447187017) {
                j jVarD = j.d(rVar.getLength(), rVar.getPosition(), this.d, c0Var);
                rVar.skipFully(this.d.c);
                return jVarD;
            }
            if (iP != 1483304551) {
                rVar.resetPeekPosition();
                return null;
            }
        }
        k kVarC = k.c(this.d, c0Var);
        if (!this.e.c() && (i = kVarC.e) != -1 && (i2 = kVarC.f) != -1) {
            f0 f0Var = this.e;
            f0Var.a = i;
            f0Var.b = i2;
        }
        this.m = kVarC.b();
        long position = rVar.getPosition();
        if (rVar.getLength() != -1 && kVarC.c != -1 && rVar.getLength() != kVarC.c + position) {
            h6.t.f("Mp3Extractor", "Data size mismatch between stream (" + rVar.getLength() + ") and Xing frame (" + (kVarC.c + position) + "), using Xing value.");
        }
        rVar.skipFully(this.d.c);
        return iP == 1483304551 ? l.d(kVarC, position) : m(position, kVarC, rVar.getLength());
    }

    private void t() {
        i iVar = this.s;
        if ((iVar instanceof a) && iVar.isSeekable()) {
            long j = this.q;
            if (j == -1 || j == this.s.getDataEndPosition()) {
                return;
            }
            this.s = ((a) this.s).g(this.q);
            ((s) com.google.common.base.s.s(this.h)).e(this.s);
            ((u0) com.google.common.base.s.s(this.i)).b(this.s.getDurationUs());
        }
    }

    private boolean u(r rVar) throws IOException {
        i iVar = this.s;
        if (iVar != null) {
            long dataEndPosition = iVar.getDataEndPosition();
            if (dataEndPosition != -1 && rVar.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !rVar.peekFully(this.c.f(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int v(r rVar) throws Throwable {
        if (this.k == 0) {
            try {
                y(rVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.s == null) {
            i iVarJ = j(rVar);
            this.s = iVarJ;
            this.h.e(iVarJ);
            u uVarB = this.l;
            if (uVarB == null || (this.a & 8) != 0) {
                uVarB = this.m;
            } else {
                u uVar = this.m;
                if (uVar != null) {
                    uVarB = uVarB.b(uVar);
                }
            }
            androidx.media3.common.a.b bVarR0 = new androidx.media3.common.a.b().W("audio/mpeg").y0(this.d.b).o0(RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT).T(this.d.e).z0(this.d.d).d0(this.e.a).e0(this.e.b).r0(uVarB);
            if (this.s.c() != -2147483647) {
                bVarR0.S(this.s.c());
            }
            this.j.d(bVarR0.P());
            this.p = rVar.getPosition();
        } else if (this.p != 0) {
            long position = rVar.getPosition();
            long j = this.p;
            if (position < j) {
                rVar.skipFully((int) (j - position));
            }
        }
        return w(rVar);
    }

    private int w(r rVar) throws IOException {
        if (this.r == 0) {
            rVar.resetPeekPosition();
            if (u(rVar)) {
                return -1;
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if (!q(iZ, this.k) || j0.j(iZ) == -1) {
                rVar.skipFully(1);
                this.k = 0;
                return 0;
            }
            this.d.a(iZ);
            if (this.n == -9223372036854775807L) {
                this.n = this.s.getTimeUs(rVar.getPosition());
                if (this.b != -9223372036854775807L) {
                    this.n += this.b - this.s.getTimeUs(0L);
                }
            }
            this.r = this.d.c;
            long position = rVar.getPosition();
            j0.a aVar = this.d;
            this.q = position + ((long) aVar.c);
            i iVar = this.s;
            if (iVar instanceof b) {
                b bVar = (b) iVar;
                bVar.e(k(this.o + ((long) aVar.g)), this.q);
                if (this.u && bVar.d(this.v)) {
                    this.u = false;
                    this.j = this.i;
                }
            }
        }
        int iG = this.j.g(rVar, this.r, true);
        if (iG == -1) {
            return -1;
        }
        int i = this.r - iG;
        this.r = i;
        if (i > 0) {
            return 0;
        }
        this.j.c(k(this.o), 1, this.d.c, 0, null);
        this.o += (long) this.d.g;
        this.r = 0;
        return 0;
    }

    private boolean x(i iVar) {
        return (iVar.isSeekable() || (iVar instanceof a) || (this.a & 1) == 0) ? false : true;
    }

    private boolean y(r rVar, boolean z) throws Throwable {
        int peekPosition;
        int i;
        int iJ;
        rVar.resetPeekPosition();
        if (rVar.getPosition() == 0) {
            u uVarA = this.f.a(rVar, (this.a & 8) == 0 ? null : x, 131072);
            this.l = uVarA;
            if (uVarA != null) {
                this.e.e(uVarA);
            }
            peekPosition = (int) rVar.getPeekPosition();
            if (!z) {
                rVar.skipFully(peekPosition);
            }
            i = 0;
        } else {
            peekPosition = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (u(rVar)) {
                if (i2 > 0) {
                    break;
                }
                t();
                throw new EOFException();
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if ((i == 0 || q(iZ, i)) && (iJ = j0.j(iZ)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.d.a(iZ);
                    i = iZ;
                }
                rVar.advancePeekPosition(iJ - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == 131072) {
                    if (z) {
                        return false;
                    }
                    t();
                    throw new EOFException();
                }
                if (z) {
                    rVar.resetPeekPosition();
                    rVar.advancePeekPosition(peekPosition + i4);
                } else {
                    rVar.skipFully(1);
                }
                i2 = 0;
                i3 = i4;
                i = 0;
            }
        }
        if (z) {
            rVar.skipFully(peekPosition + i3);
        } else {
            rVar.resetPeekPosition();
        }
        this.k = i;
        return true;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.h = sVar;
        u0 u0VarTrack = sVar.track(0, 1);
        this.i = u0VarTrack;
        this.j = u0VarTrack;
        this.h.endTracks();
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws Throwable {
        i();
        int iV = v(rVar);
        if (iV == -1 && (this.s instanceof b)) {
            long jK = k(this.o);
            if (this.s.getDurationUs() != jK) {
                ((b) this.s).f(jK);
                this.h.e(this.s);
                this.i.b(this.s.getDurationUs());
            }
        }
        return iV;
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        return y(rVar, true);
    }

    public void l() {
        this.t = true;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        i iVar = this.s;
        if (!(iVar instanceof b) || ((b) iVar).d(j2)) {
            return;
        }
        this.u = true;
        this.j = this.g;
    }

    public g(int i) {
        this(i, -9223372036854775807L);
    }

    public g(int i, long j) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = j;
        this.c = new c0(10);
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
