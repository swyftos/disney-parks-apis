package J0;

import M0.C1466a;
import android.net.Uri;
import android.util.Pair;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f3116a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3117b = M0.G.y0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3118c = M0.G.y0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3119d = M0.G.y0(2);

    /* JADX INFO: compiled from: Timeline.java */
    class a extends E {
        a() {
        }

        @Override // J0.E
        public int b(Object obj) {
            return -1;
        }

        @Override // J0.E
        public b g(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // J0.E
        public int i() {
            return 0;
        }

        @Override // J0.E
        public Object m(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // J0.E
        public c o(int i10, c cVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // J0.E
        public int p() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f3120h = M0.G.y0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3121i = M0.G.y0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3122j = M0.G.y0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3123k = M0.G.y0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3124l = M0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f3126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3130f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C0883b f3131g = C0883b.f3301g;

        public int a(int i10) {
            return this.f3131g.a(i10).f3323b;
        }

        public long b(int i10, int i11) {
            C0883b.a aVarA = this.f3131g.a(i10);
            if (aVarA.f3323b != -1) {
                return aVarA.f3328g[i11];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f3131g.f3308b;
        }

        public int d(long j10) {
            return this.f3131g.b(j10, this.f3128d);
        }

        public int e(long j10) {
            return this.f3131g.c(j10, this.f3128d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (M0.G.c(this.f3125a, bVar.f3125a) && M0.G.c(this.f3126b, bVar.f3126b) && this.f3127c == bVar.f3127c && this.f3128d == bVar.f3128d && this.f3129e == bVar.f3129e && this.f3130f == bVar.f3130f && M0.G.c(this.f3131g, bVar.f3131g)) {
                    return true;
                }
            }
            return false;
        }

        public long f(int i10) {
            return this.f3131g.a(i10).f3322a;
        }

        public long g() {
            return this.f3131g.f3309c;
        }

        public int h(int i10, int i11) {
            C0883b.a aVarA = this.f3131g.a(i10);
            if (aVarA.f3323b != -1) {
                return aVarA.f3327f[i11];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f3125a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f3126b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f3127c) * 31;
            long j10 = this.f3128d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f3129e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f3130f ? 1 : 0)) * 31) + this.f3131g.hashCode();
        }

        public long i(int i10) {
            return this.f3131g.a(i10).f3329h;
        }

        public long j() {
            return this.f3128d;
        }

        public int k(int i10) {
            return this.f3131g.a(i10).d();
        }

        public int l(int i10, int i11) {
            return this.f3131g.a(i10).e(i11);
        }

        public long m() {
            return M0.G.h1(this.f3129e);
        }

        public long n() {
            return this.f3129e;
        }

        public int o() {
            return this.f3131g.f3311e;
        }

        public boolean p(int i10) {
            return !this.f3131g.a(i10).f();
        }

        public boolean q(int i10) {
            return i10 == c() - 1 && this.f3131g.d(i10);
        }

        public boolean r(int i10) {
            return this.f3131g.a(i10).f3330i;
        }

        public b s(Object obj, Object obj2, int i10, long j10, long j11) {
            return t(obj, obj2, i10, j10, j11, C0883b.f3301g, false);
        }

        public b t(Object obj, Object obj2, int i10, long j10, long j11, C0883b c0883b, boolean z10) {
            this.f3125a = obj;
            this.f3126b = obj2;
            this.f3127c = i10;
            this.f3128d = j10;
            this.f3129e = j11;
            this.f3131g = c0883b;
            this.f3130f = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f3149b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f3151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3154g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3155h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3156i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public u.g f3157j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3158k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f3159l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f3160m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3161n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3162o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f3163p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f3138q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f3139r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final u f3140s = new u.c().c("androidx.media3.common.Timeline").f(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f3141t = M0.G.y0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f3142u = M0.G.y0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f3143v = M0.G.y0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f3144w = M0.G.y0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f3145x = M0.G.y0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f3146y = M0.G.y0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f3147z = M0.G.y0(7);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String f3132A = M0.G.y0(8);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f3133B = M0.G.y0(9);

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f3134C = M0.G.y0(10);

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String f3135D = M0.G.y0(11);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final String f3136E = M0.G.y0(12);

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f3137F = M0.G.y0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3148a = f3138q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public u f3150c = f3140s;

        public long a() {
            return M0.G.c0(this.f3154g);
        }

        public long b() {
            return M0.G.h1(this.f3159l);
        }

        public long c() {
            return this.f3159l;
        }

        public long d() {
            return M0.G.h1(this.f3160m);
        }

        public long e() {
            return this.f3163p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (M0.G.c(this.f3148a, cVar.f3148a) && M0.G.c(this.f3150c, cVar.f3150c) && M0.G.c(this.f3151d, cVar.f3151d) && M0.G.c(this.f3157j, cVar.f3157j) && this.f3152e == cVar.f3152e && this.f3153f == cVar.f3153f && this.f3154g == cVar.f3154g && this.f3155h == cVar.f3155h && this.f3156i == cVar.f3156i && this.f3158k == cVar.f3158k && this.f3159l == cVar.f3159l && this.f3160m == cVar.f3160m && this.f3161n == cVar.f3161n && this.f3162o == cVar.f3162o && this.f3163p == cVar.f3163p) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.f3157j != null;
        }

        public c g(Object obj, u uVar, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, u.g gVar, long j13, long j14, int i10, int i11, long j15) {
            u.h hVar;
            this.f3148a = obj;
            this.f3150c = uVar != null ? uVar : f3140s;
            this.f3149b = (uVar == null || (hVar = uVar.f3534b) == null) ? null : hVar.f3633h;
            this.f3151d = obj2;
            this.f3152e = j10;
            this.f3153f = j11;
            this.f3154g = j12;
            this.f3155h = z10;
            this.f3156i = z11;
            this.f3157j = gVar;
            this.f3159l = j13;
            this.f3160m = j14;
            this.f3161n = i10;
            this.f3162o = i11;
            this.f3163p = j15;
            this.f3158k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f3148a.hashCode()) * 31) + this.f3150c.hashCode()) * 31;
            Object obj = this.f3151d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            u.g gVar = this.f3157j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f3152e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f3153f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f3154g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f3155h ? 1 : 0)) * 31) + (this.f3156i ? 1 : 0)) * 31) + (this.f3158k ? 1 : 0)) * 31;
            long j13 = this.f3159l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f3160m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f3161n) * 31) + this.f3162o) * 31;
            long j15 = this.f3163p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }
    }

    protected E() {
    }

    public int a(boolean z10) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i10, b bVar, c cVar, int i11, boolean z10) {
        int i12 = f(i10, bVar).f3127c;
        if (n(i12, cVar).f3162o != i10) {
            return i10 + 1;
        }
        int iE = e(i12, i11, z10);
        if (iE == -1) {
            return -1;
        }
        return n(iE, cVar).f3161n;
    }

    public int e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == c(z10) ? a(z10) : i10 + 1;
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
        E e10 = (E) obj;
        if (e10.p() != p() || e10.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i10 = 0; i10 < p(); i10++) {
            if (!n(i10, cVar).equals(e10.n(i10, cVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < i(); i11++) {
            if (!g(i11, bVar, true).equals(e10.g(i11, bVar2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != e10.a(true) || (iC = c(true)) != e10.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != e10.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final b f(int i10, b bVar) {
        return g(i10, bVar, false);
    }

    public abstract b g(int i10, b bVar, boolean z10);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i10 = 0; i10 < p(); i10++) {
            iP = (iP * 31) + n(i10, cVar).hashCode();
        }
        int i11 = (iP * 31) + i();
        for (int i12 = 0; i12 < i(); i12++) {
            i11 = (i11 * 31) + g(i12, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i11 = (i11 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i11;
    }

    public abstract int i();

    public final Pair<Object, Long> j(c cVar, b bVar, int i10, long j10) {
        return (Pair) C1466a.e(k(cVar, bVar, i10, j10, 0L));
    }

    public final Pair<Object, Long> k(c cVar, b bVar, int i10, long j10, long j11) {
        C1466a.c(i10, 0, p());
        o(i10, cVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = cVar.c();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = cVar.f3161n;
        f(i11, bVar);
        while (i11 < cVar.f3162o && bVar.f3129e != j10) {
            int i12 = i11 + 1;
            if (f(i12, bVar).f3129e > j10) {
                break;
            }
            i11 = i12;
        }
        g(i11, bVar, true);
        long jMin = j10 - bVar.f3129e;
        long j12 = bVar.f3128d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(C1466a.e(bVar.f3126b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == a(z10) ? c(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i10);

    public final c n(int i10, c cVar) {
        return o(i10, cVar, 0L);
    }

    public abstract c o(int i10, c cVar, long j10);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i10, b bVar, c cVar, int i11, boolean z10) {
        return d(i10, bVar, cVar, i11, z10) == -1;
    }
}
