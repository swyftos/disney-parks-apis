package b7;

import androidx.media3.common.DrmInitData;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public class a1 implements j7.u0 {
    private androidx.media3.common.a A;
    private androidx.media3.common.a B;
    private long C;
    private boolean E;
    private long F;
    private boolean G;
    private final y0 a;
    private final q6.u d;
    private final q6.t.a e;
    private d f;
    private androidx.media3.common.a g;
    private q6.m h;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean w;
    private boolean z;
    private final b b = new b();
    private int i = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
    private long[] j = new long[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private long[] k = new long[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private long[] n = new long[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private int[] m = new int[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private int[] l = new int[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private j7.u0.a[] o = new j7.u0.a[ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT];
    private final h1<c> c = new h1<>(new h6.k() { // from class: b7.z0
        @Override // h6.k
        public final void accept(Object obj) {
            ((a1.c) obj).b.release();
        }
    });
    private long t = Long.MIN_VALUE;
    private long u = Long.MIN_VALUE;
    private long v = Long.MIN_VALUE;
    private boolean y = true;
    private boolean x = true;
    private boolean D = true;

    static final class b {
        public int a;
        public long b;
        public j7.u0.a c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {
        public final androidx.media3.common.a a;
        public final q6.u.b b;

        private c(androidx.media3.common.a aVar, q6.u.b bVar) {
            this.a = aVar;
            this.b = bVar;
        }
    }

    public interface d {
        void h(androidx.media3.common.a aVar);
    }

    protected a1(f7.b bVar, q6.u uVar, q6.t.a aVar) {
        this.d = uVar;
        this.e = aVar;
        this.a = new y0(bVar);
    }

    private long E(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iG = G(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iG]);
            if ((this.m[iG] & 1) != 0) {
                return jMax;
            }
            iG--;
            if (iG == -1) {
                iG = this.i - 1;
            }
        }
        return jMax;
    }

    private int G(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    private boolean K() {
        return this.s != this.p;
    }

    private boolean O(int i) {
        q6.m mVar = this.h;
        if (mVar == null || mVar.getState() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.playClearSamplesWithoutKeys();
    }

    private void Q(androidx.media3.common.a aVar, l6.y yVar) {
        androidx.media3.common.a aVar2 = this.g;
        boolean z = aVar2 == null;
        DrmInitData drmInitData = aVar2 == null ? null : aVar2.s;
        this.g = aVar;
        DrmInitData drmInitData2 = aVar.s;
        q6.u uVar = this.d;
        yVar.b = uVar != null ? aVar.c(uVar.b(aVar)) : aVar;
        yVar.a = this.h;
        if (this.d == null) {
            return;
        }
        if (z || !Objects.equals(drmInitData, drmInitData2)) {
            q6.m mVar = this.h;
            q6.m mVarD = this.d.d(this.e, aVar);
            this.h = mVarD;
            yVar.a = mVarD;
            if (mVar != null) {
                mVar.c(this.e);
            }
        }
    }

    private synchronized int R(l6.y yVar, k6.f fVar, boolean z, boolean z2, b bVar) {
        try {
            fVar.e = false;
            if (!K()) {
                if (!z2 && !this.w) {
                    androidx.media3.common.a aVar = this.B;
                    if (aVar == null || (!z && aVar == this.g)) {
                        return -3;
                    }
                    Q((androidx.media3.common.a) com.google.common.base.s.s(aVar), yVar);
                    return -5;
                }
                fVar.k(4);
                fVar.f = Long.MIN_VALUE;
                return -4;
            }
            androidx.media3.common.a aVar2 = this.c.e(F()).a;
            if (!z && aVar2 == this.g) {
                int iG = G(this.s);
                if (!O(iG)) {
                    fVar.e = true;
                    return -3;
                }
                fVar.k(this.m[iG]);
                if (this.s == this.p - 1 && (z2 || this.w)) {
                    fVar.a(536870912);
                }
                fVar.f = this.n[iG];
                bVar.a = this.l[iG];
                bVar.b = this.k[iG];
                bVar.c = this.o[iG];
                return -4;
            }
            Q(aVar2, yVar);
            return -5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void W() {
        q6.m mVar = this.h;
        if (mVar != null) {
            mVar.c(this.e);
            this.h = null;
            this.g = null;
        }
    }

    private synchronized void Z() {
        this.s = 0;
        this.a.o();
    }

    private synchronized boolean e0(androidx.media3.common.a aVar) {
        try {
            this.y = false;
            if (Objects.equals(aVar, this.B)) {
                return false;
            }
            if (this.c.g() || !this.c.f().a.equals(aVar)) {
                this.B = aVar;
            } else {
                this.B = this.c.f().a;
            }
            boolean z = this.D;
            androidx.media3.common.a aVar2 = this.B;
            this.D = z & e6.v.a(aVar2.o, aVar2.k);
            this.E = false;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private synchronized boolean i(long j) {
        if (this.p == 0) {
            return j > this.u;
        }
        if (D() >= j) {
            return false;
        }
        v(this.q + k(j));
        return true;
    }

    private synchronized void j(long j, int i, long j2, int i2, j7.u0.a aVar) {
        try {
            int i3 = this.p;
            if (i3 > 0) {
                int iG = G(i3 - 1);
                com.google.common.base.s.d(this.k[iG] + ((long) this.l[iG]) <= j2);
            }
            this.w = (536870912 & i) != 0;
            this.v = Math.max(this.v, j);
            int iG2 = G(this.p);
            this.n[iG2] = j;
            this.k[iG2] = j2;
            this.l[iG2] = i2;
            this.m[iG2] = i;
            this.o[iG2] = aVar;
            this.j[iG2] = this.C;
            if (this.c.g() || !this.c.f().a.equals(this.B)) {
                androidx.media3.common.a aVar2 = (androidx.media3.common.a) com.google.common.base.s.s(this.B);
                q6.u uVar = this.d;
                this.c.a(J(), new c(aVar2, uVar != null ? uVar.a(this.e, aVar2) : q6.u.b.a));
            }
            int i4 = this.p + 1;
            this.p = i4;
            int i5 = this.i;
            if (i4 == i5) {
                int i10 = i5 + ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
                long[] jArr = new long[i10];
                long[] jArr2 = new long[i10];
                long[] jArr3 = new long[i10];
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                j7.u0.a[] aVarArr = new j7.u0.a[i10];
                int i11 = this.r;
                int i12 = i5 - i11;
                System.arraycopy(this.k, i11, jArr2, 0, i12);
                System.arraycopy(this.n, this.r, jArr3, 0, i12);
                System.arraycopy(this.m, this.r, iArr, 0, i12);
                System.arraycopy(this.l, this.r, iArr2, 0, i12);
                System.arraycopy(this.o, this.r, aVarArr, 0, i12);
                System.arraycopy(this.j, this.r, jArr, 0, i12);
                int i13 = this.r;
                System.arraycopy(this.k, 0, jArr2, i12, i13);
                System.arraycopy(this.n, 0, jArr3, i12, i13);
                System.arraycopy(this.m, 0, iArr, i12, i13);
                System.arraycopy(this.l, 0, iArr2, i12, i13);
                System.arraycopy(this.o, 0, aVarArr, i12, i13);
                System.arraycopy(this.j, 0, jArr, i12, i13);
                this.k = jArr2;
                this.n = jArr3;
                this.m = iArr;
                this.l = iArr2;
                this.o = aVarArr;
                this.j = jArr;
                this.r = 0;
                this.i = i10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private int k(long j) {
        int i = this.p;
        int iG = G(i - 1);
        while (i > this.s && this.n[iG] >= j) {
            i--;
            iG--;
            if (iG == -1) {
                iG = this.i - 1;
            }
        }
        return i;
    }

    public static a1 l(f7.b bVar, q6.u uVar, q6.t.a aVar) {
        return new a1(bVar, (q6.u) com.google.common.base.s.s(uVar), (q6.t.a) com.google.common.base.s.s(aVar));
    }

    public static a1 m(f7.b bVar) {
        return new a1(bVar, null, null);
    }

    private synchronized long n(long j, boolean z, boolean z2) throws Throwable {
        Throwable th2;
        try {
            try {
                int i = this.p;
                if (i != 0) {
                    long[] jArr = this.n;
                    int i2 = this.r;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.s;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        int iY = y(i2, i, j, z);
                        if (iY == -1) {
                            return -1L;
                        }
                        return q(iY);
                    }
                }
                return -1L;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    private synchronized long o() {
        int i = this.p;
        if (i == 0) {
            return -1L;
        }
        return q(i);
    }

    private long q(int i) {
        this.u = Math.max(this.u, E(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        if (i5 < 0) {
            this.s = 0;
        }
        this.c.d(i2);
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i10 = this.r;
        if (i10 == 0) {
            i10 = this.i;
        }
        int i11 = i10 - 1;
        return this.k[i11] + ((long) this.l[i11]);
    }

    private long v(int i) {
        int iJ = J() - i;
        boolean z = false;
        com.google.common.base.s.d(iJ >= 0 && iJ <= this.p - this.s);
        int i2 = this.p - iJ;
        this.p = i2;
        this.v = Math.max(this.u, E(i2));
        if (iJ == 0 && this.w) {
            z = true;
        }
        this.w = z;
        this.c.c(i);
        int i3 = this.p;
        if (i3 == 0) {
            return 0L;
        }
        int iG = G(i3 - 1);
        return this.k[iG] + ((long) this.l[iG]);
    }

    private int x(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.n[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    private int y(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public final int A() {
        return this.q;
    }

    public final synchronized long B() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long C() {
        return this.v;
    }

    public final synchronized long D() {
        return Math.max(this.u, E(this.s));
    }

    public final int F() {
        return this.q + this.s;
    }

    public final synchronized int H(long j, boolean z) throws Throwable {
        Throwable th2;
        try {
            try {
                int iG = G(this.s);
                if (!K() || j < this.n[iG]) {
                    return 0;
                }
                if (j <= this.v || !z) {
                    int iY = y(iG, this.p - this.s, j, true);
                    if (iY == -1) {
                        return 0;
                    }
                    return iY;
                }
                try {
                    return this.p - this.s;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    public final synchronized androidx.media3.common.a I() {
        return this.y ? null : this.B;
    }

    public final int J() {
        return this.q + this.p;
    }

    protected final void L() {
        this.z = true;
    }

    public final synchronized boolean M() {
        return this.w;
    }

    public synchronized boolean N(boolean z) {
        androidx.media3.common.a aVar;
        boolean z2 = true;
        if (K()) {
            if (this.c.e(F()).a != this.g) {
                return true;
            }
            return O(G(this.s));
        }
        if (!z && !this.w && ((aVar = this.B) == null || aVar == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public void P() throws IOException {
        q6.m mVar = this.h;
        if (mVar != null && mVar.getState() == 1) {
            throw ((q6.m.a) com.google.common.base.s.s(this.h.getError()));
        }
    }

    public final synchronized long S() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return K() ? this.j[G(this.s)] : this.C;
    }

    public void T() {
        s();
        W();
    }

    public int U(l6.y yVar, k6.f fVar, int i, boolean z) {
        int iR = R(yVar, fVar, (i & 2) != 0, z, this.b);
        if (iR == -4 && !fVar.f()) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z2) {
                    this.a.f(fVar, this.b);
                } else {
                    this.a.m(fVar, this.b);
                }
            }
            if (!z2) {
                this.s++;
            }
        }
        return iR;
    }

    public void V() {
        Y(true);
        W();
    }

    public final void X() {
        Y(false);
    }

    public void Y(boolean z) {
        this.a.n();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        this.c.b();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }

    @Override // j7.u0
    public final void a(h6.c0 c0Var, int i, int i2) {
        this.a.q(c0Var, i);
    }

    public final synchronized boolean a0(int i) {
        Z();
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    public final synchronized boolean b0(long j, boolean z) throws Throwable {
        a1 a1Var;
        long j2;
        int iY;
        try {
            try {
                Z();
                int iG = G(this.s);
                if (!K() || j < this.n[iG] || (j > this.v && !z)) {
                    return false;
                }
                if (this.D) {
                    a1Var = this;
                    j2 = j;
                    iY = a1Var.x(iG, this.p - this.s, j2, z);
                } else {
                    a1Var = this;
                    j2 = j;
                    iY = a1Var.y(iG, a1Var.p - a1Var.s, j2, true);
                }
                if (iY == -1) {
                    return false;
                }
                a1Var.t = j2;
                a1Var.s += iY;
                return true;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // j7.u0
    public void c(long j, int i, int i2, int i3, j7.u0.a aVar) {
        int i4;
        if (this.z) {
            d((androidx.media3.common.a) com.google.common.base.s.s(this.A));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.x) {
            if (!z) {
                return;
            } else {
                this.x = false;
            }
        }
        long j2 = this.F + j;
        if (!this.D) {
            i4 = i;
        } else {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.E) {
                    h6.t.h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.G) {
            if (!z || !i(j2)) {
                return;
            } else {
                this.G = false;
            }
        }
        j(j2, i4, (this.a.e() - ((long) i2)) - ((long) i3), i2, aVar);
    }

    public final void c0(long j) {
        if (this.F != j) {
            this.F = j;
            L();
        }
    }

    @Override // j7.u0
    public final void d(androidx.media3.common.a aVar) {
        androidx.media3.common.a aVarZ = z(aVar);
        this.z = false;
        this.A = aVar;
        boolean zE0 = e0(aVarZ);
        d dVar = this.f;
        if (dVar == null || !zE0) {
            return;
        }
        dVar.h(aVarZ);
    }

    public final void d0(long j) {
        this.t = j;
    }

    @Override // j7.u0
    public final int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
        return this.a.p(hVar, i, z);
    }

    public final void f0(d dVar) {
        this.f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void g0(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.s + i <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z = false;
        }
        com.google.common.base.s.d(z);
        this.s += i;
    }

    public final void h0(long j) {
        this.C = j;
    }

    public final void i0() {
        this.G = true;
    }

    public synchronized long p() {
        int i = this.s;
        if (i == 0) {
            return -1L;
        }
        return q(i);
    }

    public final void r(long j, boolean z, boolean z2) {
        this.a.b(n(j, z, z2));
    }

    public final void s() {
        this.a.b(o());
    }

    public final void t() {
        this.a.b(p());
    }

    public final void u(long j) {
        if (this.p == 0) {
            return;
        }
        com.google.common.base.s.d(j > D());
        w(this.q + k(j));
    }

    public final void w(int i) {
        this.a.c(v(i));
    }

    protected androidx.media3.common.a z(androidx.media3.common.a aVar) {
        return (this.F == 0 || aVar.t == Long.MAX_VALUE) ? aVar : aVar.b().C0(aVar.t + this.F).P();
    }
}
