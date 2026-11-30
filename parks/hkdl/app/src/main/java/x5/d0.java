package x5;

import android.net.Uri;
import android.util.Pair;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f22970a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f22971b = t0.F0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f22972c = t0.F0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22973d = t0.F0(2);

    class a extends d0 {
        a() {
        }

        @Override // x5.d0
        public int b(Object obj) {
            return -1;
        }

        @Override // x5.d0
        public b g(int i6, b bVar, boolean z6) {
            throw new IndexOutOfBoundsException();
        }

        @Override // x5.d0
        public int i() {
            return 0;
        }

        @Override // x5.d0
        public Object m(int i6) {
            throw new IndexOutOfBoundsException();
        }

        @Override // x5.d0
        public c o(int i6, c cVar, long j6) {
            throw new IndexOutOfBoundsException();
        }

        @Override // x5.d0
        public int p() {
            return 0;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f22974h = t0.F0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f22975i = t0.F0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f22976j = t0.F0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f22977k = t0.F0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f22978l = t0.F0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f22979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f22980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f22982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f22983e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f22984f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public x5.b f22985g = x5.b.f22898g;

        public int a(int i6) {
            return this.f22985g.a(i6).f22923b;
        }

        public long b(int i6, int i7) {
            x5.b.a aVarA = this.f22985g.a(i6);
            if (aVarA.f22923b != -1) {
                return aVarA.f22928g[i7];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f22985g.f22905b;
        }

        public int d(long j6) {
            return this.f22985g.b(j6, this.f22982d);
        }

        public int e(long j6) {
            return this.f22985g.c(j6, this.f22982d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f22979a, bVar.f22979a) && Objects.equals(this.f22980b, bVar.f22980b) && this.f22981c == bVar.f22981c && this.f22982d == bVar.f22982d && this.f22983e == bVar.f22983e && this.f22984f == bVar.f22984f && Objects.equals(this.f22985g, bVar.f22985g)) {
                    return true;
                }
            }
            return false;
        }

        public long f(int i6) {
            return this.f22985g.a(i6).f22922a;
        }

        public long g() {
            return this.f22985g.f22906c;
        }

        public int h(int i6, int i7) {
            x5.b.a aVarA = this.f22985g.a(i6);
            if (aVarA.f22923b != -1) {
                return aVarA.f22927f[i7];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f22979a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f22980b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f22981c) * 31;
            long j6 = this.f22982d;
            int i6 = (iHashCode2 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f22983e;
            return ((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f22984f ? 1 : 0)) * 31) + this.f22985g.hashCode();
        }

        public long i(int i6) {
            return this.f22985g.a(i6).f22931j;
        }

        public long j() {
            return t0.F1(this.f22982d);
        }

        public long k() {
            return this.f22982d;
        }

        public int l(int i6) {
            return this.f22985g.a(i6).d();
        }

        public int m(int i6, int i7) {
            return this.f22985g.a(i6).e(i7);
        }

        public long n() {
            return t0.F1(this.f22983e);
        }

        public long o() {
            return this.f22983e;
        }

        public int p() {
            return this.f22985g.f22908e;
        }

        public boolean q(int i6) {
            return !this.f22985g.a(i6).f();
        }

        public boolean r(int i6) {
            return i6 == c() - 1 && this.f22985g.d(i6);
        }

        public boolean s(int i6) {
            return this.f22985g.a(i6).f22932k;
        }

        public b t(Object obj, Object obj2, int i6, long j6, long j7) {
            return u(obj, obj2, i6, j6, j7, x5.b.f22898g, false);
        }

        public b u(Object obj, Object obj2, int i6, long j6, long j7, x5.b bVar, boolean z6) {
            this.f22979a = obj;
            this.f22980b = obj2;
            this.f22981c = i6;
            this.f22982d = j6;
            this.f22983e = j7;
            this.f22985g = bVar;
            this.f22984f = z6;
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f22997b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f22999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f23000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f23001f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f23002g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23003h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f23004i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public r.g f23005j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f23006k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f23007l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f23008m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f23009n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f23010o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f23011p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f22986q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f22987r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final r f22988s = new r.c().d("androidx.media3.common.Timeline").i(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f22989t = t0.F0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f22990u = t0.F0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f22991v = t0.F0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f22992w = t0.F0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f22993x = t0.F0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f22994y = t0.F0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f22995z = t0.F0(7);
        private static final String A = t0.F0(8);
        private static final String B = t0.F0(9);
        private static final String C = t0.F0(10);
        private static final String D = t0.F0(11);
        private static final String E = t0.F0(12);
        private static final String F = t0.F0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f22996a = f22986q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r f22998c = f22988s;

        public long a() {
            return t0.j0(this.f23002g);
        }

        public long b() {
            return t0.F1(this.f23007l);
        }

        public long c() {
            return this.f23007l;
        }

        public long d() {
            return t0.F1(this.f23008m);
        }

        public long e() {
            return this.f23011p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (Objects.equals(this.f22996a, cVar.f22996a) && Objects.equals(this.f22998c, cVar.f22998c) && Objects.equals(this.f22999d, cVar.f22999d) && Objects.equals(this.f23005j, cVar.f23005j) && this.f23000e == cVar.f23000e && this.f23001f == cVar.f23001f && this.f23002g == cVar.f23002g && this.f23003h == cVar.f23003h && this.f23004i == cVar.f23004i && this.f23006k == cVar.f23006k && this.f23007l == cVar.f23007l && this.f23008m == cVar.f23008m && this.f23009n == cVar.f23009n && this.f23010o == cVar.f23010o && this.f23011p == cVar.f23011p) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.f23005j != null;
        }

        public c g(Object obj, r rVar, Object obj2, long j6, long j7, long j8, boolean z6, boolean z7, r.g gVar, long j9, long j10, int i6, int i7, long j11) {
            r.h hVar;
            this.f22996a = obj;
            this.f22998c = rVar != null ? rVar : f22988s;
            this.f22997b = (rVar == null || (hVar = rVar.f23189b) == null) ? null : hVar.f23291h;
            this.f22999d = obj2;
            this.f23000e = j6;
            this.f23001f = j7;
            this.f23002g = j8;
            this.f23003h = z6;
            this.f23004i = z7;
            this.f23005j = gVar;
            this.f23007l = j9;
            this.f23008m = j10;
            this.f23009n = i6;
            this.f23010o = i7;
            this.f23011p = j11;
            this.f23006k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f22996a.hashCode()) * 31) + this.f22998c.hashCode()) * 31;
            Object obj = this.f22999d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            r.g gVar = this.f23005j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j6 = this.f23000e;
            int i6 = (iHashCode3 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f23001f;
            int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.f23002g;
            int i8 = (((((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f23003h ? 1 : 0)) * 31) + (this.f23004i ? 1 : 0)) * 31) + (this.f23006k ? 1 : 0)) * 31;
            long j9 = this.f23007l;
            int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f23008m;
            int i10 = (((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f23009n) * 31) + this.f23010o) * 31;
            long j11 = this.f23011p;
            return i10 + ((int) (j11 ^ (j11 >>> 32)));
        }
    }

    protected d0() {
    }

    public int a(boolean z6) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z6) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i6, b bVar, c cVar, int i7, boolean z6) {
        int i8 = f(i6, bVar).f22981c;
        if (n(i8, cVar).f23010o != i6) {
            return i6 + 1;
        }
        int iE = e(i8, i7, z6);
        if (iE == -1) {
            return -1;
        }
        return n(iE, cVar).f23009n;
    }

    public int e(int i6, int i7, boolean z6) {
        if (i7 == 0) {
            if (i6 == c(z6)) {
                return -1;
            }
            return i6 + 1;
        }
        if (i7 == 1) {
            return i6;
        }
        if (i7 == 2) {
            return i6 == c(z6) ? a(z6) : i6 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (d0Var.p() != p() || d0Var.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i6 = 0; i6 < p(); i6++) {
            if (!n(i6, cVar).equals(d0Var.n(i6, cVar2))) {
                return false;
            }
        }
        for (int i7 = 0; i7 < i(); i7++) {
            if (!g(i7, bVar, true).equals(d0Var.g(i7, bVar2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != d0Var.a(true) || (iC = c(true)) != d0Var.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != d0Var.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final b f(int i6, b bVar) {
        return g(i6, bVar, false);
    }

    public abstract b g(int i6, b bVar, boolean z6);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i6 = 0; i6 < p(); i6++) {
            iP = (iP * 31) + n(i6, cVar).hashCode();
        }
        int i7 = (iP * 31) + i();
        for (int i8 = 0; i8 < i(); i8++) {
            i7 = (i7 * 31) + g(i8, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i7 = (i7 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i7;
    }

    public abstract int i();

    public final Pair<Object, Long> j(c cVar, b bVar, int i6, long j6) {
        return (Pair) com.google.common.base.p.s(k(cVar, bVar, i6, j6, 0L));
    }

    public final Pair<Object, Long> k(c cVar, b bVar, int i6, long j6, long j7) {
        com.google.common.base.p.q(i6, p());
        o(i6, cVar, j7);
        if (j6 == -9223372036854775807L) {
            j6 = cVar.c();
            if (j6 == -9223372036854775807L) {
                return null;
            }
        }
        int i7 = cVar.f23009n;
        f(i7, bVar);
        while (i7 < cVar.f23010o && bVar.f22983e != j6) {
            int i8 = i7 + 1;
            if (f(i8, bVar).f22983e > j6) {
                break;
            }
            i7 = i8;
        }
        g(i7, bVar, true);
        long jMin = j6 - bVar.f22983e;
        long j8 = bVar.f22982d;
        if (j8 != -9223372036854775807L) {
            jMin = Math.min(jMin, j8 - 1);
        }
        return Pair.create(com.google.common.base.p.s(bVar.f22980b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i6, int i7, boolean z6) {
        if (i7 == 0) {
            if (i6 == a(z6)) {
                return -1;
            }
            return i6 - 1;
        }
        if (i7 == 1) {
            return i6;
        }
        if (i7 == 2) {
            return i6 == a(z6) ? c(z6) : i6 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i6);

    public final c n(int i6, c cVar) {
        return o(i6, cVar, 0L);
    }

    public abstract c o(int i6, c cVar, long j6);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i6, b bVar, c cVar, int i7, boolean z6) {
        return d(i6, bVar, cVar, i7, z6) == -1;
    }
}
