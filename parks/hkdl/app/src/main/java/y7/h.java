package y7;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.j0;
import e7.f0;
import e7.m0;
import e7.n0;
import e7.r0;
import e7.u0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import z5.e0;
import z5.o0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h implements e7.q {

    @Deprecated
    public static final e7.v P = new e7.v() { // from class: y7.f
        @Override // e7.v
        public final e7.q[] e() {
            return h.g();
        }
    };
    private static final byte[] Q = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final androidx.media3.common.a R = new androidx.media3.common.a.b().y0("application/x-emsg").P();
    private long A;
    private long B;
    private long C;
    private b D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private boolean I;
    private e7.s J;
    private u0[] K;
    private u0[] L;
    private boolean M;
    private boolean N;
    private long O;
    private final b8.s.a a;
    private final int b;
    private final w c;
    private final List<androidx.media3.common.a> d;
    private final SparseArray<b> e;
    private final e0 f;
    private final e0 g;
    private final e0 h;
    private final byte[] i;
    private final e0 j;
    private final o0 k;
    private final p7.c l;
    private final e0 m;
    private final ArrayDeque<a6.d.b> n;
    private final ArrayDeque<a> o;
    private final a6.j p;
    private final u0 q;
    private final e7.h r;
    private j0<r0> s;
    private int t;
    private int u;
    private long v;
    private int w;
    private e0 x;
    private long y;
    private int z;

    private static final class a {
        public final long a;
        public final boolean b;
        public final int c;

        public a(long j, boolean z, int i) {
            this.a = j;
            this.b = z;
            this.c = i;
        }
    }

    private static final class b {
        public final u0 a;
        public z d;
        public c e;
        public int f;
        public int g;
        public int h;
        public int i;
        private final androidx.media3.common.a j;
        private boolean m;
        public final y b = new y();
        public final e0 c = new e0();
        private final e0 k = new e0(1);
        private final e0 l = new e0();

        public b(u0 u0Var, z zVar, c cVar, androidx.media3.common.a aVar) {
            this.a = u0Var;
            this.d = zVar;
            this.e = cVar;
            this.j = aVar;
            j(zVar, cVar);
        }

        public int c() {
            int i;
            if (this.m) {
                i = this.b.k[this.f] ? 1 : 0;
            } else {
                i = this.d.g[this.f];
            }
            return g() != null ? 1073741824 | i : i;
        }

        public long d() {
            return !this.m ? this.d.c[this.f] : this.b.g[this.h];
        }

        public long e() {
            return !this.m ? this.d.f[this.f] : this.b.c(this.f);
        }

        public int f() {
            return !this.m ? this.d.d[this.f] : this.b.i[this.f];
        }

        public x g() {
            if (!this.m) {
                return null;
            }
            int i = ((c) t0.i(this.b.a)).a;
            x xVarB = this.b.n;
            if (xVarB == null) {
                xVarB = this.d.a.b(i);
            }
            if (xVarB == null || !xVarB.a) {
                return null;
            }
            return xVarB;
        }

        public boolean h() {
            this.f++;
            if (!this.m) {
                return false;
            }
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public int i(int i, int i2) {
            e0 e0Var;
            x xVarG = g();
            if (xVarG == null) {
                return 0;
            }
            int length = xVarG.d;
            if (length != 0) {
                e0Var = this.b.o;
            } else {
                byte[] bArr = (byte[]) t0.i(xVarG.e);
                this.l.d0(bArr, bArr.length);
                e0 e0Var2 = this.l;
                length = bArr.length;
                e0Var = e0Var2;
            }
            boolean zG = this.b.g(this.f);
            boolean z = zG || i2 != 0;
            this.k.f()[0] = (byte) ((z ? BmTrackAnimation.TRACK_MOVE_FORWARD : 0) | length);
            this.k.f0(0);
            this.a.c(this.k, 1, 1);
            this.a.c(e0Var, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zG) {
                this.c.b0(8);
                byte[] bArrF = this.c.f();
                bArrF[0] = 0;
                bArrF[1] = 1;
                bArrF[2] = (byte) ((i2 >> 8) & 255);
                bArrF[3] = (byte) (i2 & 255);
                bArrF[4] = (byte) ((i >> 24) & 255);
                bArrF[5] = (byte) ((i >> 16) & 255);
                bArrF[6] = (byte) ((i >> 8) & 255);
                bArrF[7] = (byte) (i & 255);
                this.a.c(this.c, 8, 1);
                return length + 9;
            }
            e0 e0Var3 = this.b.o;
            int iY = e0Var3.Y();
            e0Var3.g0(-2);
            int i3 = (iY * 6) + 2;
            if (i2 != 0) {
                this.c.b0(i3);
                byte[] bArrF2 = this.c.f();
                e0Var3.u(bArrF2, 0, i3);
                int i4 = (((bArrF2[2] & 255) << 8) | (bArrF2[3] & 255)) + i2;
                bArrF2[2] = (byte) ((i4 >> 8) & 255);
                bArrF2[3] = (byte) (i4 & 255);
                e0Var3 = this.c;
            }
            this.a.c(e0Var3, i3, 1);
            return length + 1 + i3;
        }

        public void j(z zVar, c cVar) {
            this.d = zVar;
            this.e = cVar;
            this.a.g(this.j);
            k();
        }

        public void k() {
            this.b.f();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
            this.m = false;
        }

        public void l(long j) {
            int i = this.f;
            while (true) {
                y yVar = this.b;
                if (i >= yVar.f || yVar.c(i) > j) {
                    return;
                }
                if (this.b.k[i]) {
                    this.i = i;
                }
                i++;
            }
        }

        public void m() {
            x xVarG = g();
            if (xVarG == null) {
                return;
            }
            e0 e0Var = this.b.o;
            int i = xVarG.d;
            if (i != 0) {
                e0Var.g0(i);
            }
            if (this.b.g(this.f)) {
                e0Var.g0(e0Var.Y() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            x xVarB = this.d.a.b(((c) t0.i(this.b.a)).a);
            this.a.g(this.j.b().c0(drmInitData.c(xVarB != null ? xVarB.b : null)).P());
        }
    }

    public h(b8.s.a aVar, int i) {
        this(aVar, i, null, null, j0.w(), null);
    }

    private static long A(e0 e0Var) {
        e0Var.f0(8);
        return y7.b.q(e0Var.z()) == 0 ? e0Var.S() : e0Var.X();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void B(a6.d.b bVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws x5.w {
        int size = bVar.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            a6.d.b bVar2 = (a6.d.b) bVar.d.get(i2);
            if (((a6.d) bVar2).a == 1953653094) {
                K(bVar2, sparseArray, z, i, bArr);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void C(e0 e0Var, y yVar) throws x5.w {
        e0Var.f0(8);
        int iZ = e0Var.z();
        if ((y7.b.p(iZ) & 1) == 1) {
            e0Var.g0(8);
        }
        int iU = e0Var.U();
        if (iU == 1) {
            yVar.d += y7.b.q(iZ) == 0 ? e0Var.S() : e0Var.X();
        } else {
            throw x5.w.a("Unexpected saio entry count: " + iU, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void D(x xVar, e0 e0Var, y yVar) throws x5.w {
        int i;
        int i2 = xVar.d;
        e0Var.f0(8);
        if ((y7.b.p(e0Var.z()) & 1) == 1) {
            e0Var.g0(8);
        }
        int iQ = e0Var.Q();
        int iU = e0Var.U();
        if (iU > yVar.f) {
            throw x5.w.a("Saiz sample count " + iU + " is greater than fragment sample count" + yVar.f, (Throwable) null);
        }
        if (iQ == 0) {
            boolean[] zArr = yVar.m;
            i = 0;
            for (int i3 = 0; i3 < iU; i3++) {
                int iQ2 = e0Var.Q();
                i += iQ2;
                zArr[i3] = iQ2 > i2;
            }
        } else {
            i = iQ * iU;
            Arrays.fill(yVar.m, 0, iU, iQ > i2);
        }
        Arrays.fill(yVar.m, iU, yVar.f, false);
        if (i > 0) {
            yVar.d(i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void E(a6.d.b bVar, String str, y yVar) throws x5.w {
        byte[] bArr = null;
        e0 e0Var = null;
        e0 e0Var2 = null;
        for (int i = 0; i < bVar.c.size(); i++) {
            a6.d.c cVar = (a6.d.c) bVar.c.get(i);
            e0 e0Var3 = cVar.b;
            int i2 = ((a6.d) cVar).a;
            if (i2 == 1935828848) {
                e0Var3.f0(12);
                if (e0Var3.z() == 1936025959) {
                    e0Var = e0Var3;
                }
            } else if (i2 == 1936158820) {
                e0Var3.f0(12);
                if (e0Var3.z() == 1936025959) {
                    e0Var2 = e0Var3;
                }
            }
        }
        if (e0Var == null || e0Var2 == null) {
            return;
        }
        e0Var.f0(8);
        int iQ = y7.b.q(e0Var.z());
        e0Var.g0(4);
        if (iQ == 1) {
            e0Var.g0(4);
        }
        if (e0Var.z() != 1) {
            throw x5.w.e("Entry count in sbgp != 1 (unsupported).");
        }
        e0Var2.f0(8);
        int iQ2 = y7.b.q(e0Var2.z());
        e0Var2.g0(4);
        if (iQ2 == 1) {
            if (e0Var2.S() == 0) {
                throw x5.w.e("Variable length description in sgpd found (unsupported)");
            }
        } else if (iQ2 >= 2) {
            e0Var2.g0(4);
        }
        if (e0Var2.S() != 1) {
            throw x5.w.e("Entry count in sgpd != 1 (unsupported).");
        }
        e0Var2.g0(1);
        int iQ3 = e0Var2.Q();
        int i3 = (iQ3 & 240) >> 4;
        int i4 = iQ3 & 15;
        boolean z = e0Var2.Q() == 1;
        if (z) {
            int iQ4 = e0Var2.Q();
            byte[] bArr2 = new byte[16];
            e0Var2.u(bArr2, 0, 16);
            if (iQ4 == 0) {
                int iQ5 = e0Var2.Q();
                bArr = new byte[iQ5];
                e0Var2.u(bArr, 0, iQ5);
            }
            yVar.l = true;
            yVar.n = new x(z, str, iQ4, bArr2, i3, i4, bArr);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void F(e0 e0Var, int i, y yVar) throws x5.w {
        e0Var.f0(i + 8);
        int iP = y7.b.p(e0Var.z());
        if ((iP & 1) != 0) {
            throw x5.w.e("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iP & 2) != 0;
        int iU = e0Var.U();
        if (iU == 0) {
            Arrays.fill(yVar.m, 0, yVar.f, false);
            return;
        }
        if (iU == yVar.f) {
            Arrays.fill(yVar.m, 0, iU, z);
            yVar.d(e0Var.a());
            yVar.b(e0Var);
        } else {
            throw x5.w.a("Senc sample count " + iU + " is different from fragment sample count" + yVar.f, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void G(e0 e0Var, y yVar) throws x5.w {
        F(e0Var, 0, yVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static Pair<Long, e7.g> H(e0 e0Var, long j) throws x5.w {
        long jX;
        long jX2;
        e0Var.f0(8);
        int iQ = y7.b.q(e0Var.z());
        e0Var.g0(4);
        long jS = e0Var.S();
        if (iQ == 0) {
            jX = e0Var.S();
            jX2 = e0Var.S();
        } else {
            jX = e0Var.X();
            jX2 = e0Var.X();
        }
        long j2 = j + jX2;
        long jK1 = t0.k1(jX, 1000000L, jS);
        e0Var.g0(2);
        int iY = e0Var.Y();
        int[] iArr = new int[iY];
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        long[] jArr3 = new long[iY];
        long j3 = j2;
        long jK2 = jK1;
        int i = 0;
        while (i < iY) {
            int iZ = e0Var.z();
            if ((Integer.MIN_VALUE & iZ) != 0) {
                throw x5.w.a("Unhandled indirect reference", (Throwable) null);
            }
            long jS2 = e0Var.S();
            iArr[i] = iZ & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = jK2;
            jX += jS2;
            long[] jArr4 = jArr3;
            jK2 = t0.k1(jX, 1000000L, jS);
            jArr2[i] = jK2 - jArr4[i];
            e0Var.g0(4);
            j3 += (long) iArr[i];
            i++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jK1), new e7.g(iArr, jArr, jArr2, jArr3));
    }

    private static long I(e0 e0Var) {
        e0Var.f0(8);
        return y7.b.q(e0Var.z()) == 1 ? e0Var.X() : e0Var.S();
    }

    private static b J(e0 e0Var, SparseArray<b> sparseArray, boolean z) {
        e0Var.f0(8);
        int iP = y7.b.p(e0Var.z());
        b bVarValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(e0Var.z());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iP & 1) != 0) {
            long jX = e0Var.X();
            y yVar = bVarValueAt.b;
            yVar.c = jX;
            yVar.d = jX;
        }
        c cVar = bVarValueAt.e;
        bVarValueAt.b.a = new c((iP & 2) != 0 ? e0Var.z() - 1 : cVar.a, (iP & 8) != 0 ? e0Var.z() : cVar.b, (iP & 16) != 0 ? e0Var.z() : cVar.c, (iP & 32) != 0 ? e0Var.z() : cVar.d);
        return bVarValueAt;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void K(a6.d.b bVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws x5.w {
        b bVarJ = J(((a6.d.c) com.google.common.base.p.s(bVar.e(1952868452))).b, sparseArray, z);
        if (bVarJ == null) {
            return;
        }
        y yVar = bVarJ.b;
        long j = yVar.q;
        boolean z2 = yVar.r;
        bVarJ.k();
        bVarJ.m = true;
        a6.d.c cVarE = bVar.e(1952867444);
        if (cVarE == null || (i & 2) != 0) {
            yVar.q = j;
            yVar.r = z2;
        } else {
            yVar.q = I(cVarE.b);
            yVar.r = true;
        }
        N(bVar, bVarJ, i);
        x xVarB = bVarJ.d.a.b(((c) com.google.common.base.p.s(yVar.a)).a);
        a6.d.c cVarE2 = bVar.e(1935763834);
        if (cVarE2 != null) {
            D((x) com.google.common.base.p.s(xVarB), cVarE2.b, yVar);
        }
        a6.d.c cVarE3 = bVar.e(1935763823);
        if (cVarE3 != null) {
            C(cVarE3.b, yVar);
        }
        a6.d.c cVarE4 = bVar.e(1936027235);
        if (cVarE4 != null) {
            G(cVarE4.b, yVar);
        }
        E(bVar, xVarB != null ? xVarB.b : null, yVar);
        int size = bVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            a6.d.c cVar = (a6.d.c) bVar.c.get(i2);
            if (((a6.d) cVar).a == 1970628964) {
                O(cVar.b, yVar, bArr);
            }
        }
    }

    private static Pair<Integer, c> L(e0 e0Var) {
        e0Var.f0(12);
        return Pair.create(Integer.valueOf(e0Var.z()), new c(e0Var.z() - 1, e0Var.z(), e0Var.z(), e0Var.z()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int M(b bVar, int i, int i2, e0 e0Var, int i3) throws x5.w {
        int iZ;
        e0Var.f0(8);
        int iP = y7.b.p(e0Var.z());
        w wVar = bVar.d.a;
        y yVar = bVar.b;
        c cVar = (c) t0.i(yVar.a);
        yVar.h[i] = e0Var.U();
        long[] jArr = yVar.g;
        long j = yVar.c;
        jArr[i] = j;
        if ((iP & 1) != 0) {
            jArr[i] = j + ((long) e0Var.z());
        }
        boolean z = (iP & 4) != 0;
        int iZ2 = cVar.d;
        if (z) {
            iZ2 = e0Var.z();
        }
        boolean z2 = (iP & 256) != 0;
        boolean z3 = (iP & 512) != 0;
        boolean z4 = (iP & BmLocated.HALF_TOP) != 0;
        boolean z5 = (iP & 2048) != 0;
        long j2 = r(wVar) ? ((long[]) t0.i(wVar.j))[0] : 0L;
        int[] iArr = yVar.i;
        long[] jArr2 = yVar.j;
        boolean[] zArr = yVar.k;
        boolean z10 = z5;
        boolean z11 = wVar.b == 2 && (i2 & 1) != 0;
        int i4 = i3 + yVar.h[i];
        boolean z12 = z;
        long j3 = wVar.c;
        long j4 = yVar.q;
        int i5 = i3;
        while (i5 < i4) {
            int iJ = j(z2 ? e0Var.z() : cVar.b);
            int iJ2 = j(z3 ? e0Var.z() : cVar.c);
            if (z4) {
                iZ = e0Var.z();
            } else {
                iZ = (i5 == 0 && z12) ? iZ2 : cVar.d;
            }
            int i10 = i5;
            long jK1 = t0.k1((((long) (z10 ? e0Var.z() : 0)) + j4) - j2, 1000000L, j3);
            jArr2[i10] = jK1;
            if (!yVar.r) {
                jArr2[i10] = jK1 + bVar.d.i;
            }
            iArr[i10] = iJ2;
            zArr[i10] = ((iZ >> 16) & 1) == 0 && (!z11 || i10 == 0);
            j4 += (long) iJ;
            i5 = i10 + 1;
            i4 = i4;
            z11 = z11;
        }
        int i11 = i4;
        yVar.q = j4;
        return i11;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void N(a6.d.b bVar, b bVar2, int i) throws x5.w {
        List list = bVar.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            a6.d.c cVar = (a6.d.c) list.get(i4);
            if (((a6.d) cVar).a == 1953658222) {
                e0 e0Var = cVar.b;
                e0Var.f0(12);
                int iU = e0Var.U();
                if (iU > 0) {
                    i3 += iU;
                    i2++;
                }
            }
        }
        bVar2.h = 0;
        bVar2.g = 0;
        bVar2.f = 0;
        bVar2.b.e(i2, i3);
        int i5 = 0;
        int iM = 0;
        for (int i10 = 0; i10 < size; i10++) {
            a6.d.c cVar2 = (a6.d.c) list.get(i10);
            if (((a6.d) cVar2).a == 1953658222) {
                iM = M(bVar2, i5, i, cVar2.b, iM);
                i5++;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static void O(e0 e0Var, y yVar, byte[] bArr) throws x5.w {
        e0Var.f0(8);
        e0Var.u(bArr, 0, 16);
        if (Arrays.equals(bArr, Q)) {
            F(e0Var, 16, yVar);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void P(long j) throws x5.w {
        while (!this.n.isEmpty() && this.n.peek().b == j) {
            u(this.n.pop());
        }
        l();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private boolean Q(e7.r rVar) throws x5.w, IOException {
        if (this.w == 0) {
            if (!rVar.d(this.m.f(), 0, 8, true)) {
                return false;
            }
            this.w = 8;
            this.m.f0(0);
            this.v = this.m.S();
            this.u = this.m.z();
        }
        long j = this.v;
        if (j == 1) {
            rVar.readFully(this.m.f(), 8, 8);
            this.w += 8;
            this.v = this.m.X();
        } else if (j == 0) {
            long length = rVar.getLength();
            if (length == -1 && !this.n.isEmpty()) {
                length = this.n.peek().b;
            }
            if (length != -1) {
                this.v = (length - rVar.getPosition()) + ((long) this.w);
            }
        }
        long j2 = this.v;
        int i = this.w;
        if (j2 < i) {
            if (this.u != 1718773093 || i != 8) {
                throw x5.w.e("Atom size less than header length (unsupported).");
            }
            this.v = i;
        }
        if (this.O != -1) {
            if (this.u == 1936286840) {
                this.j.b0((int) this.v);
                System.arraycopy(this.m.f(), 0, this.j.f(), 0, 8);
                rVar.readFully(this.j.f(), 8, (int) (this.v - ((long) this.w)));
                this.r.a((e7.g) H(new a6.d.c(1936286840, this.j).b, rVar.l()).second);
            } else {
                rVar.c((int) (this.v - ((long) i)), true);
            }
            l();
            return true;
        }
        long position = rVar.getPosition() - ((long) this.w);
        int i2 = this.u;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.M) {
            this.J.k(new n0.b(this.B, position));
            this.M = true;
        }
        if (this.u == 1836019558) {
            int size = this.e.size();
            for (int i3 = 0; i3 < size; i3++) {
                y yVar = this.e.valueAt(i3).b;
                yVar.b = position;
                yVar.d = position;
                yVar.c = position;
            }
        }
        int i4 = this.u;
        if (i4 == 1835295092) {
            this.D = null;
            this.y = position + this.v;
            this.t = 2;
            return true;
        }
        if (U(i4)) {
            long position2 = rVar.getPosition();
            long j3 = this.v;
            long j4 = (position2 + j3) - 8;
            if (j3 != this.w && this.u == 1835365473) {
                s(rVar);
            }
            this.n.push(new a6.d.b(this.u, j4));
            if (this.v == this.w) {
                P(j4);
            } else {
                l();
            }
        } else if (V(this.u)) {
            if (this.w != 8) {
                throw x5.w.e("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.v > 2147483647L) {
                throw x5.w.e("Leaf atom with length > 2147483647 (unsupported).");
            }
            e0 e0Var = new e0((int) this.v);
            System.arraycopy(this.m.f(), 0, e0Var.f(), 0, 8);
            this.x = e0Var;
            this.t = 1;
        } else {
            if (this.v > 2147483647L) {
                throw x5.w.e("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.x = null;
            this.t = 1;
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void R(e7.r rVar) throws x5.w, IOException {
        int i = (int) (this.v - ((long) this.w));
        e0 e0Var = this.x;
        if (e0Var != null) {
            rVar.readFully(e0Var.f(), 8, i);
            w(new a6.d.c(this.u, e0Var), rVar);
        } else {
            rVar.o(i);
        }
        P(rVar.getPosition());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void S(e7.r rVar) throws x5.w, IOException {
        int size = this.e.size();
        long j = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i = 0; i < size; i++) {
            y yVar = this.e.valueAt(i).b;
            if (yVar.p) {
                long j2 = yVar.d;
                if (j2 < j) {
                    bVarValueAt = this.e.valueAt(i);
                    j = j2;
                }
            }
        }
        if (bVarValueAt == null) {
            this.t = 3;
            return;
        }
        int position = (int) (j - rVar.getPosition());
        if (position < 0) {
            throw x5.w.a("Offset to encryption data was negative.", (Throwable) null);
        }
        rVar.o(position);
        bVarValueAt.b.a(rVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    private boolean T(e7.r rVar) throws x5.w, IOException {
        int iD;
        int iP;
        b bVarO = this.D;
        if (bVarO == null) {
            bVarO = o(this.e);
            if (bVarO == null) {
                int position = (int) (this.y - rVar.getPosition());
                if (position < 0) {
                    throw x5.w.a("Offset to end of mdat was negative.", (Throwable) null);
                }
                rVar.o(position);
                l();
                return false;
            }
            int iD2 = (int) (bVarO.d() - rVar.getPosition());
            if (iD2 < 0) {
                z5.v.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD2 = 0;
            }
            rVar.o(iD2);
            this.D = bVarO;
        }
        if (this.t == 3) {
            this.E = bVarO.f();
            this.H = !i(bVarO.d.a.g);
            if (bVarO.f < bVarO.i) {
                rVar.o(this.E);
                bVarO.m();
                if (!bVarO.h()) {
                    this.D = null;
                }
                this.t = 3;
                return true;
            }
            if (bVarO.d.a.h == 1) {
                this.E -= 8;
                rVar.o(8);
            }
            if ("audio/ac4".equals(bVarO.d.a.g.o)) {
                this.F = bVarO.i(this.E, 7);
                e7.c.b(this.E, this.j);
                bVarO.a.a(this.j, 7);
                this.F += 7;
            } else {
                this.F = bVarO.i(this.E, 0);
            }
            this.E += this.F;
            this.t = 4;
            this.G = 0;
        }
        w wVar = bVarO.d.a;
        u0 u0Var = bVarO.a;
        long jE = bVarO.e();
        o0 o0Var = this.k;
        if (o0Var != null) {
            jE = o0Var.a(jE);
        }
        if (wVar.k == 0) {
            while (true) {
                int i = this.F;
                int i2 = this.E;
                if (i >= i2) {
                    break;
                }
                this.F += u0Var.d(rVar, i2 - i, false);
            }
        } else {
            byte[] bArrF = this.g.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i3 = 4 - wVar.k;
            while (this.F < this.E) {
                int i4 = this.G;
                if (i4 == 0) {
                    if (this.L.length > 0 || !this.H) {
                        iP = a6.g.p(wVar.g);
                        if (wVar.k + iP > this.E - this.F) {
                            iP = 0;
                        }
                    } else {
                        iP = 0;
                    }
                    rVar.readFully(bArrF, i3, wVar.k + iP);
                    this.g.f0(0);
                    int iZ = this.g.z();
                    if (iZ < 0) {
                        throw x5.w.a("Invalid NAL length", (Throwable) null);
                    }
                    this.G = iZ - iP;
                    this.f.f0(0);
                    u0Var.a(this.f, 4);
                    this.F += 4;
                    this.E += i3;
                    this.I = this.L.length > 0 && iP > 0 && a6.g.o(wVar.g, bArrF[4]);
                    u0Var.a(this.g, iP);
                    this.F += iP;
                    if (iP > 0 && !this.H && a6.g.l(bArrF, 4, iP, wVar.g)) {
                        this.H = true;
                    }
                } else {
                    if (this.I) {
                        this.h.b0(i4);
                        rVar.readFully(this.h.f(), 0, this.G);
                        u0Var.a(this.h, this.G);
                        iD = this.G;
                        int iM = a6.g.M(this.h.f(), this.h.j());
                        this.h.f0(0);
                        this.h.e0(iM);
                        if (wVar.g.q != -1) {
                            int iF = this.p.f();
                            int i5 = wVar.g.q;
                            if (iF != i5) {
                                this.p.g(i5);
                            }
                        } else if (this.p.f() != 0) {
                            this.p.g(0);
                        }
                        this.p.a(jE, this.h);
                        if ((bVarO.c() & 4) != 0) {
                            this.p.d();
                        }
                    } else {
                        iD = u0Var.d(rVar, i4, false);
                    }
                    this.F += iD;
                    this.G -= iD;
                }
            }
        }
        int iC = bVarO.c();
        if (!this.H) {
            iC |= 67108864;
        }
        int i10 = iC;
        x xVarG = bVarO.g();
        u0Var.b(jE, i10, this.E, 0, xVarG != null ? xVarG.c : null);
        z(jE);
        if (!bVarO.h()) {
            this.D = null;
        }
        this.t = 3;
        return true;
    }

    private static boolean U(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227 || i == 1835365473;
    }

    private static boolean V(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    public static /* synthetic */ e7.q[] g() {
        return new e7.q[]{new h(b8.s.a.a, 32)};
    }

    private boolean i(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, "video/avc")) {
            return (this.b & 64) != 0;
        }
        return Objects.equals(aVar.o, "video/hevc") && (this.b & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int j(int i) throws x5.w {
        if (i >= 0) {
            return i;
        }
        throw x5.w.a("Unexpected negative value: " + i, (Throwable) null);
    }

    public static int k(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | BmTrackAnimation.TRACK_MOVE_FORWARD : i2;
    }

    private void l() {
        this.t = 0;
        this.w = 0;
    }

    private c m(SparseArray<c> sparseArray, int i) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (c) com.google.common.base.p.s(sparseArray.get(i));
    }

    private static DrmInitData n(List<a6.d.c> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            a6.d.c cVar = list.get(i);
            if (((a6.d) cVar).a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrF = cVar.b.f();
                UUID uuidF = s.f(bArrF);
                if (uuidF == null) {
                    z5.v.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidF, "video/mp4", bArrF));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private static b o(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            b bVarValueAt = sparseArray.valueAt(i);
            if ((bVarValueAt.m || bVarValueAt.f != bVarValueAt.d.b) && (!bVarValueAt.m || bVarValueAt.h != bVarValueAt.b.e)) {
                long jD = bVarValueAt.d();
                if (jD < j) {
                    bVar = bVarValueAt;
                    j = jD;
                }
            }
        }
        return bVar;
    }

    private void q() {
        int i;
        u0[] u0VarArr = new u0[2];
        this.K = u0VarArr;
        u0 u0Var = this.q;
        int i2 = 0;
        if (u0Var != null) {
            u0VarArr[0] = u0Var;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.b & 4) != 0) {
            u0VarArr[i] = this.J.d(100, 5);
            i3 = 101;
            i++;
        }
        u0[] u0VarArr2 = (u0[]) t0.a1(this.K, i);
        this.K = u0VarArr2;
        for (u0 u0Var2 : u0VarArr2) {
            u0Var2.g(R);
        }
        this.L = new u0[this.d.size()];
        while (i2 < this.L.length) {
            u0 u0VarD = this.J.d(i3, 3);
            u0VarD.g(this.d.get(i2));
            this.L[i2] = u0VarD;
            i2++;
            i3++;
        }
    }

    private static boolean r(w wVar) {
        long[] jArr = wVar.i;
        if (jArr != null && jArr.length == 1 && wVar.j != null) {
            long j = jArr[0];
            if (j == 0 || t0.k1(j, 1000000L, wVar.d) + t0.k1(wVar.j[0], 1000000L, wVar.c) >= wVar.e) {
                return true;
            }
        }
        return false;
    }

    private void s(e7.r rVar) throws IOException {
        this.j.b0(8);
        rVar.f(this.j.f(), 0, 8);
        y7.b.g(this.j);
        rVar.o(this.j.g());
        rVar.i();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void u(a6.d.b bVar) throws x5.w {
        int i = ((a6.d) bVar).a;
        if (i == 1836019574) {
            y(bVar);
        } else if (i == 1836019558) {
            x(bVar);
        } else {
            if (this.n.isEmpty()) {
                return;
            }
            this.n.peek().b(bVar);
        }
    }

    private void v(e0 e0Var) {
        String str;
        String str2;
        long jK1;
        long jK2;
        long jS;
        long jA;
        if (this.K.length == 0) {
            return;
        }
        e0Var.f0(8);
        int iQ = y7.b.q(e0Var.z());
        if (iQ == 0) {
            str = (String) com.google.common.base.p.s(e0Var.K());
            str2 = (String) com.google.common.base.p.s(e0Var.K());
            long jS2 = e0Var.S();
            jK1 = t0.k1(e0Var.S(), 1000000L, jS2);
            long j = this.C;
            long j2 = j != -9223372036854775807L ? j + jK1 : -9223372036854775807L;
            jK2 = t0.k1(e0Var.S(), 1000L, jS2);
            jS = e0Var.S();
            jA = j2;
        } else {
            if (iQ != 1) {
                z5.v.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iQ);
                return;
            }
            long jS3 = e0Var.S();
            jA = t0.k1(e0Var.X(), 1000000L, jS3);
            long jK3 = t0.k1(e0Var.S(), 1000L, jS3);
            long jS4 = e0Var.S();
            str = (String) com.google.common.base.p.s(e0Var.K());
            str2 = (String) com.google.common.base.p.s(e0Var.K());
            jK2 = jK3;
            jS = jS4;
            jK1 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[e0Var.a()];
        e0Var.u(bArr, 0, e0Var.a());
        e0 e0Var2 = new e0(this.l.a(new p7.a(str3, str4, jK2, jS, bArr)));
        int iA = e0Var2.a();
        for (u0 u0Var : this.K) {
            e0Var2.f0(0);
            u0Var.a(e0Var2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.o.addLast(new a(jK1, true, iA));
            this.z += iA;
            return;
        }
        if (!this.o.isEmpty()) {
            this.o.addLast(new a(jA, false, iA));
            this.z += iA;
            return;
        }
        o0 o0Var = this.k;
        if (o0Var != null && !o0Var.g()) {
            this.o.addLast(new a(jA, false, iA));
            this.z += iA;
            return;
        }
        o0 o0Var2 = this.k;
        if (o0Var2 != null) {
            jA = o0Var2.a(jA);
        }
        long j3 = jA;
        for (u0 u0Var2 : this.K) {
            u0Var2.b(j3, 1, iA, 0, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void w(a6.d.c cVar, e7.r rVar) throws x5.w, IOException {
        if (!this.n.isEmpty()) {
            this.n.peek().c(cVar);
            return;
        }
        int i = ((a6.d) cVar).a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                v(cVar.b);
                return;
            }
            return;
        }
        Pair<Long, e7.g> pairH = H(cVar.b, rVar.getPosition());
        this.r.a((e7.g) pairH.second);
        if (!this.M) {
            this.C = ((Long) pairH.first).longValue();
            this.J.k((n0) pairH.second);
            this.M = true;
        } else {
            if ((this.b & 256) == 0 || this.N || this.r.c() <= 1) {
                return;
            }
            this.O = rVar.getPosition();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void x(a6.d.b bVar) throws x5.w {
        B(bVar, this.e, this.c != null, this.b, this.i);
        DrmInitData drmInitDataN = n(bVar.c);
        if (drmInitDataN != null) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).n(drmInitDataN);
            }
        }
        if (this.A != -9223372036854775807L) {
            int size2 = this.e.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.e.valueAt(i2).l(this.A);
            }
            this.A = -9223372036854775807L;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void y(a6.d.b bVar) throws x5.w {
        int i = 0;
        com.google.common.base.p.z(this.c == null, "Unexpected moov box.");
        DrmInitData drmInitDataN = n(bVar.c);
        a6.d.b bVar2 = (a6.d.b) com.google.common.base.p.s(bVar.d(1836475768));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = bVar2.c.size();
        long jA = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            a6.d.c cVar = (a6.d.c) bVar2.c.get(i2);
            int i3 = ((a6.d) cVar).a;
            if (i3 == 1953654136) {
                Pair<Integer, c> pairL = L(cVar.b);
                sparseArray.put(((Integer) pairL.first).intValue(), (c) pairL.second);
            } else if (i3 == 1835362404) {
                jA = A(cVar.b);
            }
        }
        a6.d.b bVarD = bVar.d(1835365473);
        x5.u uVarI = null;
        x5.u uVarU = bVarD != null ? y7.b.u(bVarD) : null;
        f0 f0Var = new f0();
        a6.d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            uVarI = y7.b.I(cVarE);
            f0Var.e(uVarI);
        }
        x5.u uVar = uVarI;
        x5.u uVar2 = new x5.u(new x5.u.a[]{y7.b.w(((a6.d.c) com.google.common.base.p.s(bVar.e(1836476516))).b)});
        List<z> listH = y7.b.H(bVar, f0Var, jA, drmInitDataN, (this.b & 16) != 0, false, new com.google.common.base.h() { // from class: y7.e
            public final Object apply(Object obj) {
                return this.a.t((w) obj);
            }
        }, false);
        int size2 = listH.size();
        if (this.e.size() != 0) {
            com.google.common.base.p.y(this.e.size() == size2);
            while (i < size2) {
                z zVar = listH.get(i);
                w wVar = zVar.a;
                this.e.get(wVar.a).j(zVar, m(sparseArray, wVar.a));
                i++;
            }
            return;
        }
        String strB = k.b(listH);
        while (i < size2) {
            z zVar2 = listH.get(i);
            w wVar2 = zVar2.a;
            u0 u0VarD = this.J.d(i, wVar2.b);
            u0VarD.e(wVar2.e);
            androidx.media3.common.a.b bVarB = wVar2.g.b();
            bVarB.W(strB);
            j.k(wVar2.b, f0Var, bVarB);
            j.l(wVar2.b, uVarU, bVarB, wVar2.g.l, uVar, uVar2);
            this.e.put(wVar2.a, new b(u0VarD, zVar2, m(sparseArray, wVar2.a), bVarB.P()));
            this.B = Math.max(this.B, wVar2.e);
            i++;
            f0Var = f0Var;
        }
        this.J.p();
    }

    private void z(long j) {
        while (!this.o.isEmpty()) {
            a aVarRemoveFirst = this.o.removeFirst();
            this.z -= aVarRemoveFirst.c;
            long jA = aVarRemoveFirst.a;
            if (aVarRemoveFirst.b) {
                jA += j;
            }
            o0 o0Var = this.k;
            if (o0Var != null) {
                jA = o0Var.a(jA);
            }
            long j2 = jA;
            for (u0 u0Var : this.K) {
                u0Var.b(j2, 1, aVarRemoveFirst.c, this.z, null);
            }
        }
    }

    @Override // e7.q
    public void a(long j, long j2) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.valueAt(i).k();
        }
        this.o.clear();
        this.z = 0;
        this.p.b();
        this.A = j2;
        this.n.clear();
        l();
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.J = (this.b & 32) == 0 ? new b8.t(sVar, this.a) : sVar;
        l();
        q();
        w wVar = this.c;
        if (wVar != null) {
            androidx.media3.common.a.b bVarB = wVar.g.b();
            bVarB.W(k.a(this.c.g));
            this.e.put(0, new b(this.J.d(0, this.c.b), new z(this.c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new c(0, 0, 0, 0), bVarB.P()));
            this.J.p();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(e7.r rVar, m0 m0Var) throws x5.w, IOException {
        while (true) {
            int i = this.t;
            if (i != 0) {
                if (i == 1) {
                    R(rVar);
                } else if (i == 2) {
                    S(rVar);
                } else if (T(rVar)) {
                    return 0;
                }
            } else if (!Q(rVar)) {
                long j = this.O;
                if (j == -1) {
                    this.p.d();
                    return -1;
                }
                m0Var.a = j;
                this.O = -1L;
                this.J.k(this.r.b());
                this.N = true;
                return 1;
            }
        }
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        r0 r0VarB = v.b(rVar);
        this.s = r0VarB != null ? j0.x(r0VarB) : j0.w();
        return r0VarB == null;
    }

    @Override // e7.q
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public j0<r0> e() {
        return this.s;
    }

    @Override // e7.q
    public void release() {
    }

    protected w t(w wVar) {
        return wVar;
    }

    public h(b8.s.a aVar, int i, o0 o0Var, w wVar, List<androidx.media3.common.a> list, u0 u0Var) {
        this.a = aVar;
        this.b = i;
        this.k = o0Var;
        this.c = wVar;
        this.d = Collections.unmodifiableList(list);
        this.q = u0Var;
        this.l = new p7.c();
        this.m = new e0(16);
        this.f = new e0(a6.g.a);
        this.g = new e0(6);
        this.h = new e0();
        byte[] bArr = new byte[16];
        this.i = bArr;
        this.j = new e0(bArr);
        this.n = new ArrayDeque<>();
        this.o = new ArrayDeque<>();
        this.e = new SparseArray<>();
        this.s = j0.w();
        this.B = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.J = e7.s.r0;
        this.K = new u0[0];
        this.L = new u0[0];
        this.p = new a6.j(new a6.j.b() { // from class: y7.g
            public final void a(long j, e0 e0Var) {
                e7.f.a(j, e0Var, this.a.L);
            }
        });
        this.r = new e7.h();
        this.O = -1L;
    }
}
