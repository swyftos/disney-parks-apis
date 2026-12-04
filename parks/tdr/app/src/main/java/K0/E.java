package K0;

import N0.C0574a;
import android.net.Uri;
import android.util.Pair;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f1561a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1562b = N0.G.y0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1563c = N0.G.y0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1564d = N0.G.y0(2);

    /* JADX INFO: compiled from: Timeline.java */
    class a extends E {
        a() {
        }

        @Override // K0.E
        public int b(Object obj) {
            return -1;
        }

        @Override // K0.E
        public b g(int i5, b bVar, boolean z4) {
            throw new IndexOutOfBoundsException();
        }

        @Override // K0.E
        public int i() {
            return 0;
        }

        @Override // K0.E
        public Object m(int i5) {
            throw new IndexOutOfBoundsException();
        }

        @Override // K0.E
        public c o(int i5, c cVar, long j5) {
            throw new IndexOutOfBoundsException();
        }

        @Override // K0.E
        public int p() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f1565h = N0.G.y0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f1566i = N0.G.y0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f1567j = N0.G.y0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f1568k = N0.G.y0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f1569l = N0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1574e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1575f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C0395b f1576g = C0395b.f1746g;

        public int a(int i5) {
            return this.f1576g.a(i5).f1768b;
        }

        public long b(int i5, int i6) {
            C0395b.a aVarA = this.f1576g.a(i5);
            if (aVarA.f1768b != -1) {
                return aVarA.f1773g[i6];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f1576g.f1753b;
        }

        public int d(long j5) {
            return this.f1576g.b(j5, this.f1573d);
        }

        public int e(long j5) {
            return this.f1576g.c(j5, this.f1573d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (N0.G.c(this.f1570a, bVar.f1570a) && N0.G.c(this.f1571b, bVar.f1571b) && this.f1572c == bVar.f1572c && this.f1573d == bVar.f1573d && this.f1574e == bVar.f1574e && this.f1575f == bVar.f1575f && N0.G.c(this.f1576g, bVar.f1576g)) {
                    return true;
                }
            }
            return false;
        }

        public long f(int i5) {
            return this.f1576g.a(i5).f1767a;
        }

        public long g() {
            return this.f1576g.f1754c;
        }

        public int h(int i5, int i6) {
            C0395b.a aVarA = this.f1576g.a(i5);
            if (aVarA.f1768b != -1) {
                return aVarA.f1772f[i6];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f1570a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f1571b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f1572c) * 31;
            long j5 = this.f1573d;
            int i5 = (iHashCode2 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f1574e;
            return ((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f1575f ? 1 : 0)) * 31) + this.f1576g.hashCode();
        }

        public long i(int i5) {
            return this.f1576g.a(i5).f1774h;
        }

        public long j() {
            return this.f1573d;
        }

        public int k(int i5) {
            return this.f1576g.a(i5).d();
        }

        public int l(int i5, int i6) {
            return this.f1576g.a(i5).e(i6);
        }

        public long m() {
            return N0.G.h1(this.f1574e);
        }

        public long n() {
            return this.f1574e;
        }

        public int o() {
            return this.f1576g.f1756e;
        }

        public boolean p(int i5) {
            return !this.f1576g.a(i5).f();
        }

        public boolean q(int i5) {
            return i5 == c() - 1 && this.f1576g.d(i5);
        }

        public boolean r(int i5) {
            return this.f1576g.a(i5).f1775i;
        }

        public b s(Object obj, Object obj2, int i5, long j5, long j6) {
            return t(obj, obj2, i5, j5, j6, C0395b.f1746g, false);
        }

        public b t(Object obj, Object obj2, int i5, long j5, long j6, C0395b c0395b, boolean z4) {
            this.f1570a = obj;
            this.f1571b = obj2;
            this.f1572c = i5;
            this.f1573d = j5;
            this.f1574e = j6;
            this.f1576g = c0395b;
            this.f1575f = z4;
            return this;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f1594b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f1596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1597e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1598f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1599g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1600h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1601i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public u.g f1602j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1603k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f1604l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f1605m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1606n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1607o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f1608p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f1583q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f1584r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final u f1585s = new u.c().c("androidx.media3.common.Timeline").f(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f1586t = N0.G.y0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f1587u = N0.G.y0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f1588v = N0.G.y0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f1589w = N0.G.y0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f1590x = N0.G.y0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f1591y = N0.G.y0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f1592z = N0.G.y0(7);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String f1577A = N0.G.y0(8);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f1578B = N0.G.y0(9);

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f1579C = N0.G.y0(10);

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String f1580D = N0.G.y0(11);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final String f1581E = N0.G.y0(12);

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f1582F = N0.G.y0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1593a = f1583q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public u f1595c = f1585s;

        public long a() {
            return N0.G.c0(this.f1599g);
        }

        public long b() {
            return N0.G.h1(this.f1604l);
        }

        public long c() {
            return this.f1604l;
        }

        public long d() {
            return N0.G.h1(this.f1605m);
        }

        public long e() {
            return this.f1608p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (N0.G.c(this.f1593a, cVar.f1593a) && N0.G.c(this.f1595c, cVar.f1595c) && N0.G.c(this.f1596d, cVar.f1596d) && N0.G.c(this.f1602j, cVar.f1602j) && this.f1597e == cVar.f1597e && this.f1598f == cVar.f1598f && this.f1599g == cVar.f1599g && this.f1600h == cVar.f1600h && this.f1601i == cVar.f1601i && this.f1603k == cVar.f1603k && this.f1604l == cVar.f1604l && this.f1605m == cVar.f1605m && this.f1606n == cVar.f1606n && this.f1607o == cVar.f1607o && this.f1608p == cVar.f1608p) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.f1602j != null;
        }

        public c g(Object obj, u uVar, Object obj2, long j5, long j6, long j7, boolean z4, boolean z5, u.g gVar, long j8, long j9, int i5, int i6, long j10) {
            u.h hVar;
            this.f1593a = obj;
            this.f1595c = uVar != null ? uVar : f1585s;
            this.f1594b = (uVar == null || (hVar = uVar.f1979b) == null) ? null : hVar.f2078h;
            this.f1596d = obj2;
            this.f1597e = j5;
            this.f1598f = j6;
            this.f1599g = j7;
            this.f1600h = z4;
            this.f1601i = z5;
            this.f1602j = gVar;
            this.f1604l = j8;
            this.f1605m = j9;
            this.f1606n = i5;
            this.f1607o = i6;
            this.f1608p = j10;
            this.f1603k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f1593a.hashCode()) * 31) + this.f1595c.hashCode()) * 31;
            Object obj = this.f1596d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            u.g gVar = this.f1602j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j5 = this.f1597e;
            int i5 = (iHashCode3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f1598f;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f1599g;
            int i7 = (((((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f1600h ? 1 : 0)) * 31) + (this.f1601i ? 1 : 0)) * 31) + (this.f1603k ? 1 : 0)) * 31;
            long j8 = this.f1604l;
            int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f1605m;
            int i9 = (((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f1606n) * 31) + this.f1607o) * 31;
            long j10 = this.f1608p;
            return i9 + ((int) (j10 ^ (j10 >>> 32)));
        }
    }

    protected E() {
    }

    public int a(boolean z4) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z4) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i5, b bVar, c cVar, int i6, boolean z4) {
        int i7 = f(i5, bVar).f1572c;
        if (n(i7, cVar).f1607o != i5) {
            return i5 + 1;
        }
        int iE = e(i7, i6, z4);
        if (iE == -1) {
            return -1;
        }
        return n(iE, cVar).f1606n;
    }

    public int e(int i5, int i6, boolean z4) {
        if (i6 == 0) {
            if (i5 == c(z4)) {
                return -1;
            }
            return i5 + 1;
        }
        if (i6 == 1) {
            return i5;
        }
        if (i6 == 2) {
            return i5 == c(z4) ? a(z4) : i5 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e5 = (E) obj;
        if (e5.p() != p() || e5.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i5 = 0; i5 < p(); i5++) {
            if (!n(i5, cVar).equals(e5.n(i5, cVar2))) {
                return false;
            }
        }
        for (int i6 = 0; i6 < i(); i6++) {
            if (!g(i6, bVar, true).equals(e5.g(i6, bVar2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != e5.a(true) || (iC = c(true)) != e5.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != e5.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final b f(int i5, b bVar) {
        return g(i5, bVar, false);
    }

    public abstract b g(int i5, b bVar, boolean z4);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i5 = 0; i5 < p(); i5++) {
            iP = (iP * 31) + n(i5, cVar).hashCode();
        }
        int i6 = (iP * 31) + i();
        for (int i7 = 0; i7 < i(); i7++) {
            i6 = (i6 * 31) + g(i7, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i6 = (i6 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i6;
    }

    public abstract int i();

    public final Pair<Object, Long> j(c cVar, b bVar, int i5, long j5) {
        return (Pair) C0574a.e(k(cVar, bVar, i5, j5, 0L));
    }

    public final Pair<Object, Long> k(c cVar, b bVar, int i5, long j5, long j6) {
        C0574a.c(i5, 0, p());
        o(i5, cVar, j6);
        if (j5 == -9223372036854775807L) {
            j5 = cVar.c();
            if (j5 == -9223372036854775807L) {
                return null;
            }
        }
        int i6 = cVar.f1606n;
        f(i6, bVar);
        while (i6 < cVar.f1607o && bVar.f1574e != j5) {
            int i7 = i6 + 1;
            if (f(i7, bVar).f1574e > j5) {
                break;
            }
            i6 = i7;
        }
        g(i6, bVar, true);
        long jMin = j5 - bVar.f1574e;
        long j7 = bVar.f1573d;
        if (j7 != -9223372036854775807L) {
            jMin = Math.min(jMin, j7 - 1);
        }
        return Pair.create(C0574a.e(bVar.f1571b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i5, int i6, boolean z4) {
        if (i6 == 0) {
            if (i5 == a(z4)) {
                return -1;
            }
            return i5 - 1;
        }
        if (i6 == 1) {
            return i5;
        }
        if (i6 == 2) {
            return i5 == a(z4) ? c(z4) : i5 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i5);

    public final c n(int i5, c cVar) {
        return o(i5, cVar, 0L);
    }

    public abstract c o(int i5, c cVar, long j5);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i5, b bVar, c cVar, int i6, boolean z4) {
        return d(i5, bVar, cVar, i6, z4) == -1;
    }
}
