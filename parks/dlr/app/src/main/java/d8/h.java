package d8;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.collect.v0;
import h6.c0;
import h6.l0;
import h6.q0;
import j7.f0;
import j7.m0;
import j7.n0;
import j7.r0;
import j7.u0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public class h implements j7.q {

    @Deprecated
    public static final j7.v P = new j7.v() { // from class: d8.f
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return h.a();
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
    private j7.s J;
    private u0[] K;
    private u0[] L;
    private boolean M;
    private boolean N;
    private long O;
    private final g8.s.a a;
    private final int b;
    private final w c;
    private final List<androidx.media3.common.a> d;
    private final SparseArray<b> e;
    private final c0 f;
    private final c0 g;
    private final c0 h;
    private final byte[] i;
    private final c0 j;
    private final l0 k;
    private final u7.c l;
    private final c0 m;
    private final ArrayDeque<i6.d.b> n;
    private final ArrayDeque<a> o;
    private final i6.j p;
    private final u0 q;
    private final j7.h r;
    private v0<r0> s;
    private int t;
    private int u;
    private long v;
    private int w;
    private c0 x;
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
        public final c0 c = new c0();
        private final c0 k = new c0(1);
        private final c0 l = new c0();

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
            int i = ((c) q0.i(this.b.a)).a;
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
            c0 c0Var;
            x xVarG = g();
            if (xVarG == null) {
                return 0;
            }
            int length = xVarG.d;
            if (length != 0) {
                c0Var = this.b.o;
            } else {
                byte[] bArr = (byte[]) q0.i(xVarG.e);
                this.l.d0(bArr, bArr.length);
                c0 c0Var2 = this.l;
                length = bArr.length;
                c0Var = c0Var2;
            }
            boolean zG = this.b.g(this.f);
            boolean z = zG || i2 != 0;
            this.k.f()[0] = (byte) ((z ? 128 : 0) | length);
            this.k.f0(0);
            this.a.a(this.k, 1, 1);
            this.a.a(c0Var, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zG) {
                this.c.b0(8);
                byte[] bArrF = this.c.f();
                bArrF[0] = 0;
                bArrF[1] = 1;
                bArrF[2] = (byte) ((i2 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[3] = (byte) (i2 & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[4] = (byte) ((i >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[5] = (byte) ((i >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[6] = (byte) ((i >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF[7] = (byte) (i & ApduCommand.APDU_DATA_MAX_LENGTH);
                this.a.a(this.c, 8, 1);
                return length + 9;
            }
            c0 c0Var3 = this.b.o;
            int iY = c0Var3.Y();
            c0Var3.g0(-2);
            int i3 = (iY * 6) + 2;
            if (i2 != 0) {
                this.c.b0(i3);
                byte[] bArrF2 = this.c.f();
                c0Var3.u(bArrF2, 0, i3);
                int i4 = (((bArrF2[2] & 255) << 8) | (bArrF2[3] & 255)) + i2;
                bArrF2[2] = (byte) ((i4 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
                bArrF2[3] = (byte) (i4 & ApduCommand.APDU_DATA_MAX_LENGTH);
                c0Var3 = this.c;
            }
            this.a.a(c0Var3, i3, 1);
            return length + 1 + i3;
        }

        public void j(z zVar, c cVar) {
            this.d = zVar;
            this.e = cVar;
            this.a.d(this.j);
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
            c0 c0Var = this.b.o;
            int i = xVarG.d;
            if (i != 0) {
                c0Var.g0(i);
            }
            if (this.b.g(this.f)) {
                c0Var.g0(c0Var.Y() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            x xVarB = this.d.a.b(((c) q0.i(this.b.a)).a);
            this.a.d(this.j.b().c0(drmInitData.c(xVarB != null ? xVarB.b : null)).P());
        }
    }

    public h(g8.s.a aVar, int i) {
        this(aVar, i, null, null, v0.y(), null);
    }

    private static void A(i6.d.b bVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws e6.w {
        int size = bVar.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            i6.d.b bVar2 = bVar.d.get(i2);
            if (bVar2.a == 1953653094) {
                J(bVar2, sparseArray, z, i, bArr);
            }
        }
    }

    private static void B(c0 c0Var, y yVar) throws e6.w {
        c0Var.f0(8);
        int iZ = c0Var.z();
        if ((d8.b.p(iZ) & 1) == 1) {
            c0Var.g0(8);
        }
        int iU = c0Var.U();
        if (iU == 1) {
            yVar.d += d8.b.q(iZ) == 0 ? c0Var.S() : c0Var.X();
        } else {
            throw e6.w.a("Unexpected saio entry count: " + iU, null);
        }
    }

    private static void C(x xVar, c0 c0Var, y yVar) throws e6.w {
        int i;
        int i2 = xVar.d;
        c0Var.f0(8);
        if ((d8.b.p(c0Var.z()) & 1) == 1) {
            c0Var.g0(8);
        }
        int iQ = c0Var.Q();
        int iU = c0Var.U();
        if (iU > yVar.f) {
            throw e6.w.a("Saiz sample count " + iU + " is greater than fragment sample count" + yVar.f, null);
        }
        if (iQ == 0) {
            boolean[] zArr = yVar.m;
            i = 0;
            for (int i3 = 0; i3 < iU; i3++) {
                int iQ2 = c0Var.Q();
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

    private static void D(i6.d.b bVar, String str, y yVar) throws e6.w {
        byte[] bArr = null;
        c0 c0Var = null;
        c0 c0Var2 = null;
        for (int i = 0; i < bVar.c.size(); i++) {
            i6.d.c cVar = bVar.c.get(i);
            c0 c0Var3 = cVar.b;
            int i2 = cVar.a;
            if (i2 == 1935828848) {
                c0Var3.f0(12);
                if (c0Var3.z() == 1936025959) {
                    c0Var = c0Var3;
                }
            } else if (i2 == 1936158820) {
                c0Var3.f0(12);
                if (c0Var3.z() == 1936025959) {
                    c0Var2 = c0Var3;
                }
            }
        }
        if (c0Var == null || c0Var2 == null) {
            return;
        }
        c0Var.f0(8);
        int iQ = d8.b.q(c0Var.z());
        c0Var.g0(4);
        if (iQ == 1) {
            c0Var.g0(4);
        }
        if (c0Var.z() != 1) {
            throw e6.w.e("Entry count in sbgp != 1 (unsupported).");
        }
        c0Var2.f0(8);
        int iQ2 = d8.b.q(c0Var2.z());
        c0Var2.g0(4);
        if (iQ2 == 1) {
            if (c0Var2.S() == 0) {
                throw e6.w.e("Variable length description in sgpd found (unsupported)");
            }
        } else if (iQ2 >= 2) {
            c0Var2.g0(4);
        }
        if (c0Var2.S() != 1) {
            throw e6.w.e("Entry count in sgpd != 1 (unsupported).");
        }
        c0Var2.g0(1);
        int iQ3 = c0Var2.Q();
        int i3 = (iQ3 & 240) >> 4;
        int i4 = iQ3 & 15;
        boolean z = c0Var2.Q() == 1;
        if (z) {
            int iQ4 = c0Var2.Q();
            byte[] bArr2 = new byte[16];
            c0Var2.u(bArr2, 0, 16);
            if (iQ4 == 0) {
                int iQ5 = c0Var2.Q();
                bArr = new byte[iQ5];
                c0Var2.u(bArr, 0, iQ5);
            }
            yVar.l = true;
            yVar.n = new x(z, str, iQ4, bArr2, i3, i4, bArr);
        }
    }

    private static void E(c0 c0Var, int i, y yVar) throws e6.w {
        c0Var.f0(i + 8);
        int iP = d8.b.p(c0Var.z());
        if ((iP & 1) != 0) {
            throw e6.w.e("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iP & 2) != 0;
        int iU = c0Var.U();
        if (iU == 0) {
            Arrays.fill(yVar.m, 0, yVar.f, false);
            return;
        }
        if (iU == yVar.f) {
            Arrays.fill(yVar.m, 0, iU, z);
            yVar.d(c0Var.a());
            yVar.a(c0Var);
        } else {
            throw e6.w.a("Senc sample count " + iU + " is different from fragment sample count" + yVar.f, null);
        }
    }

    private static void F(c0 c0Var, y yVar) throws e6.w {
        E(c0Var, 0, yVar);
    }

    private static Pair<Long, j7.g> G(c0 c0Var, long j) throws e6.w {
        long jX;
        long jX2;
        c0Var.f0(8);
        int iQ = d8.b.q(c0Var.z());
        c0Var.g0(4);
        long jS = c0Var.S();
        if (iQ == 0) {
            jX = c0Var.S();
            jX2 = c0Var.S();
        } else {
            jX = c0Var.X();
            jX2 = c0Var.X();
        }
        long j2 = j + jX2;
        long jJ1 = q0.j1(jX, 1000000L, jS);
        c0Var.g0(2);
        int iY = c0Var.Y();
        int[] iArr = new int[iY];
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        long[] jArr3 = new long[iY];
        long j3 = j2;
        long jJ2 = jJ1;
        int i = 0;
        while (i < iY) {
            int iZ = c0Var.z();
            if ((Integer.MIN_VALUE & iZ) != 0) {
                throw e6.w.a("Unhandled indirect reference", null);
            }
            long jS2 = c0Var.S();
            iArr[i] = iZ & Preference.DEFAULT_ORDER;
            jArr[i] = j3;
            jArr3[i] = jJ2;
            jX += jS2;
            long[] jArr4 = jArr3;
            jJ2 = q0.j1(jX, 1000000L, jS);
            jArr2[i] = jJ2 - jArr4[i];
            c0Var.g0(4);
            j3 += (long) iArr[i];
            i++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jJ1), new j7.g(iArr, jArr, jArr2, jArr3));
    }

    private static long H(c0 c0Var) {
        c0Var.f0(8);
        return d8.b.q(c0Var.z()) == 1 ? c0Var.X() : c0Var.S();
    }

    private static b I(c0 c0Var, SparseArray<b> sparseArray, boolean z) {
        c0Var.f0(8);
        int iP = d8.b.p(c0Var.z());
        b bVarValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(c0Var.z());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iP & 1) != 0) {
            long jX = c0Var.X();
            y yVar = bVarValueAt.b;
            yVar.c = jX;
            yVar.d = jX;
        }
        c cVar = bVarValueAt.e;
        bVarValueAt.b.a = new c((iP & 2) != 0 ? c0Var.z() - 1 : cVar.a, (iP & 8) != 0 ? c0Var.z() : cVar.b, (iP & 16) != 0 ? c0Var.z() : cVar.c, (iP & 32) != 0 ? c0Var.z() : cVar.d);
        return bVarValueAt;
    }

    private static void J(i6.d.b bVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws e6.w {
        b bVarI = I(((i6.d.c) com.google.common.base.s.s(bVar.e(1952868452))).b, sparseArray, z);
        if (bVarI == null) {
            return;
        }
        y yVar = bVarI.b;
        long j = yVar.q;
        boolean z2 = yVar.r;
        bVarI.k();
        bVarI.m = true;
        i6.d.c cVarE = bVar.e(1952867444);
        if (cVarE == null || (i & 2) != 0) {
            yVar.q = j;
            yVar.r = z2;
        } else {
            yVar.q = H(cVarE.b);
            yVar.r = true;
        }
        M(bVar, bVarI, i);
        x xVarB = bVarI.d.a.b(((c) com.google.common.base.s.s(yVar.a)).a);
        i6.d.c cVarE2 = bVar.e(1935763834);
        if (cVarE2 != null) {
            C((x) com.google.common.base.s.s(xVarB), cVarE2.b, yVar);
        }
        i6.d.c cVarE3 = bVar.e(1935763823);
        if (cVarE3 != null) {
            B(cVarE3.b, yVar);
        }
        i6.d.c cVarE4 = bVar.e(1936027235);
        if (cVarE4 != null) {
            F(cVarE4.b, yVar);
        }
        D(bVar, xVarB != null ? xVarB.b : null, yVar);
        int size = bVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            i6.d.c cVar = bVar.c.get(i2);
            if (cVar.a == 1970628964) {
                N(cVar.b, yVar, bArr);
            }
        }
    }

    private static Pair<Integer, c> K(c0 c0Var) {
        c0Var.f0(12);
        return Pair.create(Integer.valueOf(c0Var.z()), new c(c0Var.z() - 1, c0Var.z(), c0Var.z(), c0Var.z()));
    }

    private static int L(b bVar, int i, int i2, c0 c0Var, int i3) throws e6.w {
        int iZ;
        c0Var.f0(8);
        int iP = d8.b.p(c0Var.z());
        w wVar = bVar.d.a;
        y yVar = bVar.b;
        c cVar = (c) q0.i(yVar.a);
        yVar.h[i] = c0Var.U();
        long[] jArr = yVar.g;
        long j = yVar.c;
        jArr[i] = j;
        if ((iP & 1) != 0) {
            jArr[i] = j + ((long) c0Var.z());
        }
        boolean z = (iP & 4) != 0;
        int iZ2 = cVar.d;
        if (z) {
            iZ2 = c0Var.z();
        }
        boolean z2 = (iP & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        boolean z3 = (iP & 512) != 0;
        boolean z4 = (iP & 1024) != 0;
        boolean z10 = (iP & RecyclerView.n.FLAG_MOVED) != 0;
        long j2 = q(wVar) ? ((long[]) q0.i(wVar.j))[0] : 0L;
        int[] iArr = yVar.i;
        long[] jArr2 = yVar.j;
        boolean[] zArr = yVar.k;
        boolean z11 = z10;
        boolean z12 = wVar.b == 2 && (i2 & 1) != 0;
        int i4 = i3 + yVar.h[i];
        boolean z13 = z;
        long j3 = wVar.c;
        long j4 = yVar.q;
        int i5 = i3;
        while (i5 < i4) {
            int i10 = i(z2 ? c0Var.z() : cVar.b);
            int i11 = i(z3 ? c0Var.z() : cVar.c);
            if (z4) {
                iZ = c0Var.z();
            } else {
                iZ = (i5 == 0 && z13) ? iZ2 : cVar.d;
            }
            int i12 = i5;
            long jJ1 = q0.j1((((long) (z11 ? c0Var.z() : 0)) + j4) - j2, 1000000L, j3);
            jArr2[i12] = jJ1;
            if (!yVar.r) {
                jArr2[i12] = jJ1 + bVar.d.i;
            }
            iArr[i12] = i11;
            zArr[i12] = ((iZ >> 16) & 1) == 0 && (!z12 || i12 == 0);
            j4 += (long) i10;
            i5 = i12 + 1;
            i4 = i4;
            z12 = z12;
        }
        int i13 = i4;
        yVar.q = j4;
        return i13;
    }

    private static void M(i6.d.b bVar, b bVar2, int i) throws e6.w {
        List<i6.d.c> list = bVar.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i6.d.c cVar = list.get(i4);
            if (cVar.a == 1953658222) {
                c0 c0Var = cVar.b;
                c0Var.f0(12);
                int iU = c0Var.U();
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
        int iL = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i6.d.c cVar2 = list.get(i10);
            if (cVar2.a == 1953658222) {
                iL = L(bVar2, i5, i, cVar2.b, iL);
                i5++;
            }
        }
    }

    private static void N(c0 c0Var, y yVar, byte[] bArr) throws e6.w {
        c0Var.f0(8);
        c0Var.u(bArr, 0, 16);
        if (Arrays.equals(bArr, Q)) {
            E(c0Var, 16, yVar);
        }
    }

    private void O(long j) throws e6.w {
        while (!this.n.isEmpty() && this.n.peek().b == j) {
            t(this.n.pop());
        }
        k();
    }

    private boolean P(j7.r rVar) throws IOException {
        if (this.w == 0) {
            if (!rVar.readFully(this.m.f(), 0, 8, true)) {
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
                throw e6.w.e("Atom size less than header length (unsupported).");
            }
            this.v = i;
        }
        if (this.O != -1) {
            if (this.u == 1936286840) {
                this.j.b0((int) this.v);
                System.arraycopy(this.m.f(), 0, this.j.f(), 0, 8);
                rVar.readFully(this.j.f(), 8, (int) (this.v - ((long) this.w)));
                this.r.a((j7.g) G(new i6.d.c(1936286840, this.j).b, rVar.getPeekPosition()).second);
            } else {
                rVar.skipFully((int) (this.v - ((long) i)), true);
            }
            k();
            return true;
        }
        long position = rVar.getPosition() - ((long) this.w);
        int i2 = this.u;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.M) {
            this.J.e(new n0.b(this.B, position));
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
        if (T(i4)) {
            long position2 = rVar.getPosition();
            long j3 = this.v;
            long j4 = (position2 + j3) - 8;
            if (j3 != this.w && this.u == 1835365473) {
                r(rVar);
            }
            this.n.push(new i6.d.b(this.u, j4));
            if (this.v == this.w) {
                O(j4);
            } else {
                k();
            }
        } else if (U(this.u)) {
            if (this.w != 8) {
                throw e6.w.e("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.v > 2147483647L) {
                throw e6.w.e("Leaf atom with length > 2147483647 (unsupported).");
            }
            c0 c0Var = new c0((int) this.v);
            System.arraycopy(this.m.f(), 0, c0Var.f(), 0, 8);
            this.x = c0Var;
            this.t = 1;
        } else {
            if (this.v > 2147483647L) {
                throw e6.w.e("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.x = null;
            this.t = 1;
        }
        return true;
    }

    private void Q(j7.r rVar) throws IOException {
        int i = (int) (this.v - ((long) this.w));
        c0 c0Var = this.x;
        if (c0Var != null) {
            rVar.readFully(c0Var.f(), 8, i);
            v(new i6.d.c(this.u, c0Var), rVar);
        } else {
            rVar.skipFully(i);
        }
        O(rVar.getPosition());
    }

    private void R(j7.r rVar) throws IOException {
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
            throw e6.w.a("Offset to encryption data was negative.", null);
        }
        rVar.skipFully(position);
        bVarValueAt.b.b(rVar);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    private boolean S(j7.r rVar) throws IOException {
        int iG;
        int iP;
        b bVarN = this.D;
        if (bVarN == null) {
            bVarN = n(this.e);
            if (bVarN == null) {
                int position = (int) (this.y - rVar.getPosition());
                if (position < 0) {
                    throw e6.w.a("Offset to end of mdat was negative.", null);
                }
                rVar.skipFully(position);
                k();
                return false;
            }
            int iD = (int) (bVarN.d() - rVar.getPosition());
            if (iD < 0) {
                h6.t.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            rVar.skipFully(iD);
            this.D = bVarN;
        }
        if (this.t == 3) {
            this.E = bVarN.f();
            this.H = !h(bVarN.d.a.g);
            if (bVarN.f < bVarN.i) {
                rVar.skipFully(this.E);
                bVarN.m();
                if (!bVarN.h()) {
                    this.D = null;
                }
                this.t = 3;
                return true;
            }
            if (bVarN.d.a.h == 1) {
                this.E -= 8;
                rVar.skipFully(8);
            }
            if ("audio/ac4".equals(bVarN.d.a.g.o)) {
                this.F = bVarN.i(this.E, 7);
                j7.c.b(this.E, this.j);
                bVarN.a.e(this.j, 7);
                this.F += 7;
            } else {
                this.F = bVarN.i(this.E, 0);
            }
            this.E += this.F;
            this.t = 4;
            this.G = 0;
        }
        w wVar = bVarN.d.a;
        u0 u0Var = bVarN.a;
        long jE = bVarN.e();
        l0 l0Var = this.k;
        if (l0Var != null) {
            jE = l0Var.a(jE);
        }
        if (wVar.k == 0) {
            while (true) {
                int i = this.F;
                int i2 = this.E;
                if (i >= i2) {
                    break;
                }
                this.F += u0Var.g(rVar, i2 - i, false);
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
                        iP = i6.g.p(wVar.g);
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
                        throw e6.w.a("Invalid NAL length", null);
                    }
                    this.G = iZ - iP;
                    this.f.f0(0);
                    u0Var.e(this.f, 4);
                    this.F += 4;
                    this.E += i3;
                    this.I = this.L.length > 0 && iP > 0 && i6.g.o(wVar.g, bArrF[4]);
                    u0Var.e(this.g, iP);
                    this.F += iP;
                    if (iP > 0 && !this.H && i6.g.l(bArrF, 4, iP, wVar.g)) {
                        this.H = true;
                    }
                } else {
                    if (this.I) {
                        this.h.b0(i4);
                        rVar.readFully(this.h.f(), 0, this.G);
                        u0Var.e(this.h, this.G);
                        iG = this.G;
                        int iM = i6.g.M(this.h.f(), this.h.j());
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
                        if ((bVarN.c() & 4) != 0) {
                            this.p.d();
                        }
                    } else {
                        iG = u0Var.g(rVar, i4, false);
                    }
                    this.F += iG;
                    this.G -= iG;
                }
            }
        }
        int iC = bVarN.c();
        if (!this.H) {
            iC |= 67108864;
        }
        int i10 = iC;
        x xVarG = bVarN.g();
        u0Var.c(jE, i10, this.E, 0, xVarG != null ? xVarG.c : null);
        y(jE);
        if (!bVarN.h()) {
            this.D = null;
        }
        this.t = 3;
        return true;
    }

    private static boolean T(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227 || i == 1835365473;
    }

    private static boolean U(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new h(g8.s.a.a, 32)};
    }

    private boolean h(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, "video/avc")) {
            return (this.b & 64) != 0;
        }
        return Objects.equals(aVar.o, "video/hevc") && (this.b & 128) != 0;
    }

    private static int i(int i) throws e6.w {
        if (i >= 0) {
            return i;
        }
        throw e6.w.a("Unexpected negative value: " + i, null);
    }

    public static int j(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    private void k() {
        this.t = 0;
        this.w = 0;
    }

    private c l(SparseArray<c> sparseArray, int i) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (c) com.google.common.base.s.s(sparseArray.get(i));
    }

    private static DrmInitData m(List<i6.d.c> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            i6.d.c cVar = list.get(i);
            if (cVar.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrF = cVar.b.f();
                UUID uuidF = s.f(bArrF);
                if (uuidF == null) {
                    h6.t.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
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

    private static b n(SparseArray<b> sparseArray) {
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

    private void p() {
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
            u0VarArr[i] = this.J.track(100, 5);
            i3 = 101;
            i++;
        }
        u0[] u0VarArr2 = (u0[]) q0.a1(this.K, i);
        this.K = u0VarArr2;
        for (u0 u0Var2 : u0VarArr2) {
            u0Var2.d(R);
        }
        this.L = new u0[this.d.size()];
        while (i2 < this.L.length) {
            u0 u0VarTrack = this.J.track(i3, 3);
            u0VarTrack.d(this.d.get(i2));
            this.L[i2] = u0VarTrack;
            i2++;
            i3++;
        }
    }

    private static boolean q(w wVar) {
        long[] jArr = wVar.i;
        if (jArr != null && jArr.length == 1 && wVar.j != null) {
            long j = jArr[0];
            if (j == 0 || q0.j1(j, 1000000L, wVar.d) + q0.j1(wVar.j[0], 1000000L, wVar.c) >= wVar.e) {
                return true;
            }
        }
        return false;
    }

    private void r(j7.r rVar) throws IOException {
        this.j.b0(8);
        rVar.peekFully(this.j.f(), 0, 8);
        d8.b.g(this.j);
        rVar.skipFully(this.j.g());
        rVar.resetPeekPosition();
    }

    private void t(i6.d.b bVar) throws e6.w {
        int i = bVar.a;
        if (i == 1836019574) {
            x(bVar);
        } else if (i == 1836019558) {
            w(bVar);
        } else {
            if (this.n.isEmpty()) {
                return;
            }
            this.n.peek().b(bVar);
        }
    }

    private void u(c0 c0Var) {
        String str;
        String str2;
        long jJ1;
        long jJ2;
        long jS;
        long jA;
        if (this.K.length == 0) {
            return;
        }
        c0Var.f0(8);
        int iQ = d8.b.q(c0Var.z());
        if (iQ == 0) {
            str = (String) com.google.common.base.s.s(c0Var.K());
            str2 = (String) com.google.common.base.s.s(c0Var.K());
            long jS2 = c0Var.S();
            jJ1 = q0.j1(c0Var.S(), 1000000L, jS2);
            long j = this.C;
            long j2 = j != -9223372036854775807L ? j + jJ1 : -9223372036854775807L;
            jJ2 = q0.j1(c0Var.S(), 1000L, jS2);
            jS = c0Var.S();
            jA = j2;
        } else {
            if (iQ != 1) {
                h6.t.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iQ);
                return;
            }
            long jS3 = c0Var.S();
            jA = q0.j1(c0Var.X(), 1000000L, jS3);
            long jJ3 = q0.j1(c0Var.S(), 1000L, jS3);
            long jS4 = c0Var.S();
            str = (String) com.google.common.base.s.s(c0Var.K());
            str2 = (String) com.google.common.base.s.s(c0Var.K());
            jJ2 = jJ3;
            jS = jS4;
            jJ1 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[c0Var.a()];
        c0Var.u(bArr, 0, c0Var.a());
        c0 c0Var2 = new c0(this.l.a(new u7.a(str3, str4, jJ2, jS, bArr)));
        int iA = c0Var2.a();
        for (u0 u0Var : this.K) {
            c0Var2.f0(0);
            u0Var.e(c0Var2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.o.addLast(new a(jJ1, true, iA));
            this.z += iA;
            return;
        }
        if (!this.o.isEmpty()) {
            this.o.addLast(new a(jA, false, iA));
            this.z += iA;
            return;
        }
        l0 l0Var = this.k;
        if (l0Var != null && !l0Var.g()) {
            this.o.addLast(new a(jA, false, iA));
            this.z += iA;
            return;
        }
        l0 l0Var2 = this.k;
        if (l0Var2 != null) {
            jA = l0Var2.a(jA);
        }
        long j3 = jA;
        for (u0 u0Var2 : this.K) {
            u0Var2.c(j3, 1, iA, 0, null);
        }
    }

    private void v(i6.d.c cVar, j7.r rVar) throws IOException {
        if (!this.n.isEmpty()) {
            this.n.peek().c(cVar);
            return;
        }
        int i = cVar.a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                u(cVar.b);
                return;
            }
            return;
        }
        Pair<Long, j7.g> pairG = G(cVar.b, rVar.getPosition());
        this.r.a((j7.g) pairG.second);
        if (!this.M) {
            this.C = ((Long) pairG.first).longValue();
            this.J.e((n0) pairG.second);
            this.M = true;
        } else {
            if ((this.b & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0 || this.N || this.r.c() <= 1) {
                return;
            }
            this.O = rVar.getPosition();
        }
    }

    private void w(i6.d.b bVar) throws e6.w {
        A(bVar, this.e, this.c != null, this.b, this.i);
        DrmInitData drmInitDataM = m(bVar.c);
        if (drmInitDataM != null) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).n(drmInitDataM);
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

    private void x(i6.d.b bVar) throws e6.w {
        int i = 0;
        com.google.common.base.s.z(this.c == null, "Unexpected moov box.");
        DrmInitData drmInitDataM = m(bVar.c);
        i6.d.b bVar2 = (i6.d.b) com.google.common.base.s.s(bVar.d(1836475768));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = bVar2.c.size();
        long jZ = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            i6.d.c cVar = bVar2.c.get(i2);
            int i3 = cVar.a;
            if (i3 == 1953654136) {
                Pair<Integer, c> pairK = K(cVar.b);
                sparseArray.put(((Integer) pairK.first).intValue(), (c) pairK.second);
            } else if (i3 == 1835362404) {
                jZ = z(cVar.b);
            }
        }
        i6.d.b bVarD = bVar.d(1835365473);
        e6.u uVarI = null;
        e6.u uVarU = bVarD != null ? d8.b.u(bVarD) : null;
        f0 f0Var = new f0();
        i6.d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            uVarI = d8.b.I(cVarE);
            f0Var.e(uVarI);
        }
        e6.u uVar = uVarI;
        e6.u uVar2 = new e6.u(d8.b.w(((i6.d.c) com.google.common.base.s.s(bVar.e(1836476516))).b));
        List<z> listH = d8.b.H(bVar, f0Var, jZ, drmInitDataM, (this.b & 16) != 0, false, new com.google.common.base.k() { // from class: d8.e
            public final Object apply(Object obj) {
                return this.a.s((w) obj);
            }
        }, false);
        int size2 = listH.size();
        if (this.e.size() != 0) {
            com.google.common.base.s.y(this.e.size() == size2);
            while (i < size2) {
                z zVar = listH.get(i);
                w wVar = zVar.a;
                this.e.get(wVar.a).j(zVar, l(sparseArray, wVar.a));
                i++;
            }
            return;
        }
        String strB = k.b(listH);
        while (i < size2) {
            z zVar2 = listH.get(i);
            w wVar2 = zVar2.a;
            u0 u0VarTrack = this.J.track(i, wVar2.b);
            u0VarTrack.b(wVar2.e);
            androidx.media3.common.a.b bVarB = wVar2.g.b();
            bVarB.W(strB);
            j.k(wVar2.b, f0Var, bVarB);
            j.l(wVar2.b, uVarU, bVarB, wVar2.g.l, uVar, uVar2);
            this.e.put(wVar2.a, new b(u0VarTrack, zVar2, l(sparseArray, wVar2.a), bVarB.P()));
            this.B = Math.max(this.B, wVar2.e);
            i++;
            f0Var = f0Var;
        }
        this.J.endTracks();
    }

    private void y(long j) {
        while (!this.o.isEmpty()) {
            a aVarRemoveFirst = this.o.removeFirst();
            this.z -= aVarRemoveFirst.c;
            long jA = aVarRemoveFirst.a;
            if (aVarRemoveFirst.b) {
                jA += j;
            }
            l0 l0Var = this.k;
            if (l0Var != null) {
                jA = l0Var.a(jA);
            }
            long j2 = jA;
            for (u0 u0Var : this.K) {
                u0Var.c(j2, 1, aVarRemoveFirst.c, this.z, null);
            }
        }
    }

    private static long z(c0 c0Var) {
        c0Var.f0(8);
        return d8.b.q(c0Var.z()) == 0 ? c0Var.S() : c0Var.X();
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.J = (this.b & 32) == 0 ? new g8.t(sVar, this.a) : sVar;
        k();
        p();
        w wVar = this.c;
        if (wVar != null) {
            androidx.media3.common.a.b bVarB = wVar.g.b();
            bVarB.W(k.a(this.c.g));
            this.e.put(0, new b(this.J.track(0, this.c.b), new z(this.c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new c(0, 0, 0, 0), bVarB.P()));
            this.J.endTracks();
        }
    }

    @Override // j7.q
    public int e(j7.r rVar, m0 m0Var) throws IOException {
        while (true) {
            int i = this.t;
            if (i != 0) {
                if (i == 1) {
                    Q(rVar);
                } else if (i == 2) {
                    R(rVar);
                } else if (S(rVar)) {
                    return 0;
                }
            } else if (!P(rVar)) {
                long j = this.O;
                if (j == -1) {
                    this.p.d();
                    return -1;
                }
                m0Var.a = j;
                this.O = -1L;
                this.J.e(this.r.b());
                this.N = true;
                return 1;
            }
        }
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        r0 r0VarB = v.b(rVar);
        this.s = r0VarB != null ? v0.z(r0VarB) : v0.y();
        return r0VarB == null;
    }

    @Override // j7.q
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public v0<r0> d() {
        return this.s;
    }

    @Override // j7.q
    public void release() {
    }

    protected w s(w wVar) {
        return wVar;
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.valueAt(i).k();
        }
        this.o.clear();
        this.z = 0;
        this.p.b();
        this.A = j2;
        this.n.clear();
        k();
    }

    public h(g8.s.a aVar, int i, l0 l0Var, w wVar, List<androidx.media3.common.a> list, u0 u0Var) {
        this.a = aVar;
        this.b = i;
        this.k = l0Var;
        this.c = wVar;
        this.d = Collections.unmodifiableList(list);
        this.q = u0Var;
        this.l = new u7.c();
        this.m = new c0(16);
        this.f = new c0(i6.g.a);
        this.g = new c0(6);
        this.h = new c0();
        byte[] bArr = new byte[16];
        this.i = bArr;
        this.j = new c0(bArr);
        this.n = new ArrayDeque<>();
        this.o = new ArrayDeque<>();
        this.e = new SparseArray<>();
        this.s = v0.y();
        this.B = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.J = j7.s.d0;
        this.K = new u0[0];
        this.L = new u0[0];
        this.p = new i6.j(new i6.j.b() { // from class: d8.g
            @Override // i6.j.b
            public final void a(long j, c0 c0Var) {
                j7.f.a(j, c0Var, this.a.L);
            }
        });
        this.r = new j7.h();
        this.O = -1L;
    }
}
