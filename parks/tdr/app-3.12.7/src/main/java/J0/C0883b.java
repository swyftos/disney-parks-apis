package J0;

import M0.C1466a;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: J0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0883b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0883b f3301g = new C0883b(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f3302h = new a(0).i(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3303i = M0.G.y0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3304j = M0.G.y0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3305k = M0.G.y0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3306l = M0.G.y0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f3312f;

    /* JADX INFO: renamed from: J0.b$a */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3313j = M0.G.y0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3314k = M0.G.y0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3315l = M0.G.y0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f3316m = M0.G.y0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f3317n = M0.G.y0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f3318o = M0.G.y0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f3319p = M0.G.y0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f3320q = M0.G.y0(7);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String f3321r = M0.G.y0(8);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f3325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final u[] f3326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f3327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f3328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f3329h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f3330i;

        public a(long j10) {
            this(j10, -1, -1, new int[0], new u[0], new long[0], 0L, false);
        }

        private static long[] b(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            return this.f3330i && this.f3322a == Long.MIN_VALUE && this.f3323b == -1;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f3327f;
                if (i12 >= iArr.length || this.f3330i || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f3322a == aVar.f3322a && this.f3323b == aVar.f3323b && this.f3324c == aVar.f3324c && Arrays.equals(this.f3326e, aVar.f3326e) && Arrays.equals(this.f3327f, aVar.f3327f) && Arrays.equals(this.f3328g, aVar.f3328g) && this.f3329h == aVar.f3329h && this.f3330i == aVar.f3330i) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            if (this.f3323b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f3323b; i10++) {
                int i11 = this.f3327f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean h() {
            return this.f3323b == -1 || d() < this.f3323b;
        }

        public int hashCode() {
            int i10 = ((this.f3323b * 31) + this.f3324c) * 31;
            long j10 = this.f3322a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f3326e)) * 31) + Arrays.hashCode(this.f3327f)) * 31) + Arrays.hashCode(this.f3328g)) * 31;
            long j11 = this.f3329h;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f3330i ? 1 : 0);
        }

        public a i(int i10) {
            int[] iArrC = c(this.f3327f, i10);
            long[] jArrB = b(this.f3328g, i10);
            return new a(this.f3322a, i10, this.f3324c, iArrC, (u[]) Arrays.copyOf(this.f3326e, i10), jArrB, this.f3329h, this.f3330i);
        }

        private a(long j10, int i10, int i11, int[] iArr, u[] uVarArr, long[] jArr, long j11, boolean z10) {
            int i12 = 0;
            C1466a.a(iArr.length == uVarArr.length);
            this.f3322a = j10;
            this.f3323b = i10;
            this.f3324c = i11;
            this.f3327f = iArr;
            this.f3326e = uVarArr;
            this.f3328g = jArr;
            this.f3329h = j11;
            this.f3330i = z10;
            this.f3325d = new Uri[uVarArr.length];
            while (true) {
                Uri[] uriArr = this.f3325d;
                if (i12 >= uriArr.length) {
                    return;
                }
                u uVar = uVarArr[i12];
                uriArr[i12] = uVar == null ? null : ((u.h) C1466a.e(uVar.f3534b)).f3626a;
                i12++;
            }
        }
    }

    private C0883b(Object obj, a[] aVarArr, long j10, long j11, int i10) {
        this.f3307a = obj;
        this.f3309c = j10;
        this.f3310d = j11;
        this.f3308b = aVarArr.length + i10;
        this.f3312f = aVarArr;
        this.f3311e = i10;
    }

    private boolean e(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        a aVarA = a(i10);
        long j12 = aVarA.f3322a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || (aVarA.f3330i && aVarA.f3323b == -1) || j10 < j11;
        }
        return j10 < j12;
    }

    public a a(int i10) {
        int i11 = this.f3311e;
        return i10 < i11 ? f3302h : this.f3312f[i10 - i11];
    }

    public int b(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.f3311e;
            while (i10 < this.f3308b && ((a(i10).f3322a != Long.MIN_VALUE && a(i10).f3322a <= j10) || !a(i10).h())) {
                i10++;
            }
            if (i10 < this.f3308b) {
                return i10;
            }
        }
        return -1;
    }

    public int c(long j10, long j11) {
        C0883b c0883b;
        int i10 = this.f3308b - 1;
        int i11 = i10 - (d(i10) ? 1 : 0);
        while (true) {
            c0883b = this;
            if (i11 < 0) {
                break;
            }
            long j12 = j10;
            long j13 = j11;
            if (!c0883b.e(j12, j13, i11)) {
                break;
            }
            i11--;
            this = c0883b;
            j10 = j12;
            j11 = j13;
        }
        if (i11 < 0 || !c0883b.a(i11).f()) {
            return -1;
        }
        return i11;
    }

    public boolean d(int i10) {
        return i10 == this.f3308b - 1 && a(i10).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0883b.class == obj.getClass()) {
            C0883b c0883b = (C0883b) obj;
            if (M0.G.c(this.f3307a, c0883b.f3307a) && this.f3308b == c0883b.f3308b && this.f3309c == c0883b.f3309c && this.f3310d == c0883b.f3310d && this.f3311e == c0883b.f3311e && Arrays.equals(this.f3312f, c0883b.f3312f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f3308b * 31;
        Object obj = this.f3307a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f3309c)) * 31) + ((int) this.f3310d)) * 31) + this.f3311e) * 31) + Arrays.hashCode(this.f3312f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f3307a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f3309c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f3312f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f3312f[i10].f3322a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f3312f[i10].f3327f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f3312f[i10].f3327f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f3312f[i10].f3328g[i11]);
                sb2.append(')');
                if (i11 < this.f3312f[i10].f3327f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f3312f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }
}
