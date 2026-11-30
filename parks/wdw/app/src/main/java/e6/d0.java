package e6;

import android.net.Uri;
import android.util.Pair;
import h6.q0;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d0 {
    public static final d0 a = new a();
    private static final String b = q0.F0(0);
    private static final String c = q0.F0(1);
    private static final String d = q0.F0(2);

    class a extends d0 {
        a() {
        }

        @Override // e6.d0
        public int b(Object obj) {
            return -1;
        }

        @Override // e6.d0
        public b g(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // e6.d0
        public int i() {
            return 0;
        }

        @Override // e6.d0
        public Object m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // e6.d0
        public c o(int i, c cVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // e6.d0
        public int p() {
            return 0;
        }
    }

    public static final class b {
        private static final String h = q0.F0(0);
        private static final String i = q0.F0(1);
        private static final String j = q0.F0(2);
        private static final String k = q0.F0(3);
        private static final String l = q0.F0(4);
        public Object a;
        public Object b;
        public int c;
        public long d;
        public long e;
        public boolean f;
        public e6.b g = e6.b.g;

        public int a(int i2) {
            return this.g.a(i2).b;
        }

        public long b(int i2, int i3) {
            e6.b.a aVarA = this.g.a(i2);
            if (aVarA.b != -1) {
                return aVarA.g[i3];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.g.b;
        }

        public int d(long j2) {
            return this.g.b(j2, this.d);
        }

        public int e(long j2) {
            return this.g.c(j2, this.d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && Objects.equals(this.g, bVar.g)) {
                    return true;
                }
            }
            return false;
        }

        public long f(int i2) {
            return this.g.a(i2).a;
        }

        public long g() {
            return this.g.c;
        }

        public int h(int i2, int i3) {
            e6.b.a aVarA = this.g.a(i2);
            if (aVarA.b != -1) {
                return aVarA.f[i3];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
            long j2 = this.d;
            int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.e;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + this.g.hashCode();
        }

        public long i(int i2) {
            return this.g.a(i2).j;
        }

        public long j() {
            return q0.A1(this.d);
        }

        public long k() {
            return this.d;
        }

        public int l(int i2) {
            return this.g.a(i2).d();
        }

        public int m(int i2, int i3) {
            return this.g.a(i2).e(i3);
        }

        public long n() {
            return q0.A1(this.e);
        }

        public long o() {
            return this.e;
        }

        public int p() {
            return this.g.e;
        }

        public boolean q(int i2) {
            return !this.g.a(i2).f();
        }

        public boolean r(int i2) {
            return i2 == c() - 1 && this.g.d(i2);
        }

        public boolean s(int i2) {
            return this.g.a(i2).k;
        }

        public b t(Object obj, Object obj2, int i2, long j2, long j3) {
            return u(obj, obj2, i2, j2, j3, e6.b.g, false);
        }

        public b u(Object obj, Object obj2, int i2, long j2, long j3, e6.b bVar, boolean z) {
            this.a = obj;
            this.b = obj2;
            this.c = i2;
            this.d = j2;
            this.e = j3;
            this.g = bVar;
            this.f = z;
            return this;
        }
    }

    public static final class c {

        @Deprecated
        public Object b;
        public Object d;
        public long e;
        public long f;
        public long g;
        public boolean h;
        public boolean i;
        public r.g j;
        public boolean k;
        public long l;
        public long m;
        public int n;
        public int o;
        public long p;
        public static final Object q = new Object();
        private static final Object r = new Object();
        private static final r s = new r.c().c("androidx.media3.common.Timeline").g(Uri.EMPTY).a();
        private static final String t = q0.F0(1);
        private static final String u = q0.F0(2);
        private static final String v = q0.F0(3);
        private static final String w = q0.F0(4);
        private static final String x = q0.F0(5);
        private static final String y = q0.F0(6);
        private static final String z = q0.F0(7);
        private static final String A = q0.F0(8);
        private static final String B = q0.F0(9);
        private static final String C = q0.F0(10);
        private static final String D = q0.F0(11);
        private static final String E = q0.F0(12);
        private static final String F = q0.F0(13);
        public Object a = q;
        public r c = s;

        public long a() {
            return q0.j0(this.g);
        }

        public long b() {
            return q0.A1(this.l);
        }

        public long c() {
            return this.l;
        }

        public long d() {
            return q0.A1(this.m);
        }

        public long e() {
            return this.p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (Objects.equals(this.a, cVar.a) && Objects.equals(this.c, cVar.c) && Objects.equals(this.d, cVar.d) && Objects.equals(this.j, cVar.j) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && this.o == cVar.o && this.p == cVar.p) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.j != null;
        }

        public c g(Object obj, r rVar, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, r.g gVar, long j4, long j5, int i, int i2, long j10) {
            r.h hVar;
            this.a = obj;
            this.c = rVar != null ? rVar : s;
            this.b = (rVar == null || (hVar = rVar.b) == null) ? null : hVar.h;
            this.d = obj2;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = z2;
            this.i = z3;
            this.j = gVar;
            this.l = j4;
            this.m = j5;
            this.n = i;
            this.o = i2;
            this.p = j10;
            this.k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31;
            Object obj = this.d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            r.g gVar = this.j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j = this.e;
            int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.g;
            int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
            long j4 = this.l;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.m;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.n) * 31) + this.o) * 31;
            long j10 = this.p;
            return i5 + ((int) (j10 ^ (j10 >>> 32)));
        }
    }

    protected d0() {
    }

    public int a(boolean z) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = f(i, bVar).c;
        if (n(i3, cVar).o != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return n(iE, cVar).n;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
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
        for (int i = 0; i < p(); i++) {
            if (!n(i, cVar).equals(d0Var.n(i, cVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, bVar, true).equals(d0Var.g(i2, bVar2, true))) {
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

    public final b f(int i, b bVar) {
        return g(i, bVar, false);
    }

    public abstract b g(int i, b bVar, boolean z);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i = 0; i < p(); i++) {
            iP = (iP * 31) + n(i, cVar).hashCode();
        }
        int i2 = (iP * 31) + i();
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i2 = (i2 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i2;
    }

    public abstract int i();

    public final Pair<Object, Long> j(c cVar, b bVar, int i, long j) {
        return (Pair) com.google.common.base.s.s(k(cVar, bVar, i, j, 0L));
    }

    public final Pair<Object, Long> k(c cVar, b bVar, int i, long j, long j2) {
        com.google.common.base.s.q(i, p());
        o(i, cVar, j2);
        if (j == -9223372036854775807L) {
            j = cVar.c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.n;
        f(i2, bVar);
        while (i2 < cVar.o && bVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, bVar).e > j) {
                break;
            }
            i2 = i3;
        }
        g(i2, bVar, true);
        long jMin = j - bVar.e;
        long j3 = bVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        return Pair.create(com.google.common.base.s.s(bVar.b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i);

    public final c n(int i, c cVar) {
        return o(i, cVar, 0L);
    }

    public abstract c o(int i, c cVar, long j);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i, b bVar, c cVar, int i2, boolean z) {
        return d(i, bVar, cVar, i2, z) == -1;
    }
}
