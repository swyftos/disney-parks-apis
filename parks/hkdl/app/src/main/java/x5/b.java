package x5;

import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f22898g = new b(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f22899h = new a(0).i(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f22900i = t0.F0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f22901j = t0.F0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f22902k = t0.F0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f22903l = t0.F0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f22909f;

    public static final class a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f22910m = t0.F0(0);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f22911n = t0.F0(1);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f22912o = t0.F0(2);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f22913p = t0.F0(3);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f22914q = t0.F0(4);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f22915r = t0.F0(5);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f22916s = t0.F0(6);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f22917t = t0.F0(7);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final String f22918u = t0.F0(8);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String f22919v = t0.F0(9);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final String f22920w = t0.F0(10);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f22921x = t0.F0(11);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f22925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final r[] f22926e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f22927f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f22928g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String[] f22929h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C0300b[] f22930i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f22931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f22932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f22933l;

        public a(long j6) {
            this(j6, -1, -1, new int[0], new r[0], new long[0], 0L, false, new String[0], new C0300b[0], false);
        }

        private static long[] a(long[] jArr, int i6) {
            int length = jArr.length;
            int iMax = Math.max(i6, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static C0300b[] b(C0300b[] c0300bArr, int i6) {
            return (C0300b[]) Arrays.copyOf(c0300bArr, Math.max(i6, c0300bArr.length));
        }

        private static int[] c(int[] iArr, int i6) {
            int length = iArr.length;
            int iMax = Math.max(i6, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i6) {
            int i7;
            int i8 = i6 + 1;
            while (true) {
                int[] iArr = this.f22927f;
                if (i8 >= iArr.length || this.f22932k || (i7 = iArr[i8]) == 0 || i7 == 1) {
                    break;
                }
                i8++;
            }
            return i8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f22922a == aVar.f22922a && this.f22923b == aVar.f22923b && this.f22924c == aVar.f22924c && Arrays.equals(this.f22926e, aVar.f22926e) && Arrays.equals(this.f22927f, aVar.f22927f) && Arrays.equals(this.f22928g, aVar.f22928g) && this.f22931j == aVar.f22931j && this.f22932k == aVar.f22932k && Arrays.equals(this.f22929h, aVar.f22929h) && Arrays.equals(this.f22930i, aVar.f22930i) && this.f22933l == aVar.f22933l) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            if (this.f22923b == -1) {
                return true;
            }
            for (int i6 = 0; i6 < this.f22923b; i6++) {
                int i7 = this.f22927f[i6];
                if (i7 == 0 || i7 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean g() {
            return this.f22933l && this.f22922a == Long.MIN_VALUE && this.f22923b == -1;
        }

        public boolean h() {
            return this.f22923b == -1 || d() < this.f22923b;
        }

        public int hashCode() {
            int i6 = ((this.f22923b * 31) + this.f22924c) * 31;
            long j6 = this.f22922a;
            int iHashCode = (((((((i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + Arrays.hashCode(this.f22926e)) * 31) + Arrays.hashCode(this.f22927f)) * 31) + Arrays.hashCode(this.f22928g)) * 31;
            long j7 = this.f22931j;
            return ((((((((iHashCode + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f22932k ? 1 : 0)) * 31) + Arrays.hashCode(this.f22929h)) * 31) + Arrays.hashCode(this.f22930i)) * 31) + (this.f22933l ? 1 : 0);
        }

        public a i(int i6) {
            int[] iArrC = c(this.f22927f, i6);
            long[] jArrA = a(this.f22928g, i6);
            return new a(this.f22922a, i6, this.f22924c, iArrC, (r[]) Arrays.copyOf(this.f22926e, i6), jArrA, this.f22931j, this.f22932k, (String[]) Arrays.copyOf(this.f22929h, i6), b(this.f22930i, i6), this.f22933l);
        }

        private a(long j6, int i6, int i7, int[] iArr, r[] rVarArr, long[] jArr, long j7, boolean z6, String[] strArr, C0300b[] c0300bArr, boolean z7) {
            int i8 = 0;
            com.google.common.base.p.d(iArr.length == rVarArr.length);
            com.google.common.base.p.d(iArr.length == c0300bArr.length);
            this.f22922a = j6;
            this.f22923b = i6;
            this.f22924c = i7;
            this.f22927f = iArr;
            this.f22926e = rVarArr;
            this.f22928g = jArr;
            this.f22931j = j7;
            this.f22932k = z6;
            this.f22925d = new Uri[rVarArr.length];
            while (true) {
                Uri[] uriArr = this.f22925d;
                if (i8 >= uriArr.length) {
                    this.f22929h = strArr;
                    this.f22930i = c0300bArr;
                    this.f22933l = z7;
                    return;
                } else {
                    r rVar = rVarArr[i8];
                    uriArr[i8] = rVar == null ? null : ((r.h) com.google.common.base.p.s(rVar.f23189b)).f23284a;
                    i8++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x5.b$b, reason: collision with other inner class name */
    public static final class C0300b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f22934d = t0.F0(0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f22935e = t0.F0(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f22936f = t0.F0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f22939c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0300b.class == obj.getClass()) {
                C0300b c0300b = (C0300b) obj;
                if (this.f22937a == c0300b.f22937a && this.f22938b == c0300b.f22938b && Objects.equals(this.f22939c, c0300b.f22939c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f22937a), Long.valueOf(this.f22938b), this.f22939c);
        }
    }

    private b(Object obj, a[] aVarArr, long j6, long j7, int i6) {
        this.f22904a = obj;
        this.f22906c = j6;
        this.f22907d = j7;
        this.f22905b = aVarArr.length + i6;
        this.f22909f = aVarArr;
        this.f22908e = i6;
    }

    private boolean e(long j6, long j7, int i6) {
        if (j6 == Long.MIN_VALUE) {
            return false;
        }
        a aVarA = a(i6);
        long j8 = aVarA.f22922a;
        if (j8 == Long.MIN_VALUE) {
            return j7 == -9223372036854775807L || aVarA.g() || j6 < j7;
        }
        return j6 < j8;
    }

    public a a(int i6) {
        int i7 = this.f22908e;
        return i6 < i7 ? f22899h : this.f22909f[i6 - i7];
    }

    public int b(long j6, long j7) {
        if (j6 != Long.MIN_VALUE && (j7 == -9223372036854775807L || j6 < j7)) {
            int i6 = this.f22908e;
            while (i6 < this.f22905b && ((a(i6).f22922a != Long.MIN_VALUE && a(i6).f22922a <= j6) || !a(i6).h())) {
                i6++;
            }
            if (i6 < this.f22905b && (j7 == -9223372036854775807L || a(i6).f22922a <= j7)) {
                return i6;
            }
        }
        return -1;
    }

    public int c(long j6, long j7) {
        b bVar;
        int i6 = this.f22905b - 1;
        int i7 = i6 - (d(i6) ? 1 : 0);
        while (true) {
            bVar = this;
            if (i7 < 0) {
                break;
            }
            long j8 = j6;
            long j9 = j7;
            if (!bVar.e(j8, j9, i7)) {
                break;
            }
            i7--;
            this = bVar;
            j6 = j8;
            j7 = j9;
        }
        if (i7 < 0 || !bVar.a(i7).f()) {
            return -1;
        }
        return i7;
    }

    public boolean d(int i6) {
        return i6 == this.f22905b - 1 && a(i6).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (Objects.equals(this.f22904a, bVar.f22904a) && this.f22905b == bVar.f22905b && this.f22906c == bVar.f22906c && this.f22907d == bVar.f22907d && this.f22908e == bVar.f22908e && Arrays.equals(this.f22909f, bVar.f22909f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6 = this.f22905b * 31;
        Object obj = this.f22904a;
        return ((((((((i6 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f22906c)) * 31) + ((int) this.f22907d)) * 31) + this.f22908e) * 31) + Arrays.hashCode(this.f22909f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f22904a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f22906c);
        sb.append(", adGroups=[");
        for (int i6 = 0; i6 < this.f22909f.length; i6++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f22909f[i6].f22922a);
            sb.append(", ads=[");
            for (int i7 = 0; i7 < this.f22909f[i6].f22927f.length; i7++) {
                sb.append("ad(state=");
                int i8 = this.f22909f[i6].f22927f[i7];
                if (i8 == 0) {
                    sb.append('_');
                } else if (i8 == 1) {
                    sb.append('R');
                } else if (i8 == 2) {
                    sb.append('S');
                } else if (i8 == 3) {
                    sb.append('P');
                } else if (i8 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f22909f[i6].f22928g[i7]);
                sb.append(')');
                if (i7 < this.f22909f[i6].f22927f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i6 < this.f22909f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
