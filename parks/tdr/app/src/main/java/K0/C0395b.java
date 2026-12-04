package K0;

import N0.C0574a;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: K0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0395b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0395b f1746g = new C0395b(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f1747h = new a(0).i(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1748i = N0.G.y0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f1749j = N0.G.y0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1750k = N0.G.y0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1751l = N0.G.y0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f1757f;

    /* JADX INFO: renamed from: K0.b$a */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f1758j = N0.G.y0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f1759k = N0.G.y0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f1760l = N0.G.y0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f1761m = N0.G.y0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f1762n = N0.G.y0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f1763o = N0.G.y0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f1764p = N0.G.y0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f1765q = N0.G.y0(7);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String f1766r = N0.G.y0(8);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f1770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final u[] f1771e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f1772f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f1773g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f1774h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f1775i;

        public a(long j5) {
            this(j5, -1, -1, new int[0], new u[0], new long[0], 0L, false);
        }

        private static long[] b(long[] jArr, int i5) {
            int length = jArr.length;
            int iMax = Math.max(i5, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i5) {
            int length = iArr.length;
            int iMax = Math.max(i5, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            return this.f1775i && this.f1767a == Long.MIN_VALUE && this.f1768b == -1;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i5) {
            int i6;
            int i7 = i5 + 1;
            while (true) {
                int[] iArr = this.f1772f;
                if (i7 >= iArr.length || this.f1775i || (i6 = iArr[i7]) == 0 || i6 == 1) {
                    break;
                }
                i7++;
            }
            return i7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f1767a == aVar.f1767a && this.f1768b == aVar.f1768b && this.f1769c == aVar.f1769c && Arrays.equals(this.f1771e, aVar.f1771e) && Arrays.equals(this.f1772f, aVar.f1772f) && Arrays.equals(this.f1773g, aVar.f1773g) && this.f1774h == aVar.f1774h && this.f1775i == aVar.f1775i) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            if (this.f1768b == -1) {
                return true;
            }
            for (int i5 = 0; i5 < this.f1768b; i5++) {
                int i6 = this.f1772f[i5];
                if (i6 == 0 || i6 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean h() {
            return this.f1768b == -1 || d() < this.f1768b;
        }

        public int hashCode() {
            int i5 = ((this.f1768b * 31) + this.f1769c) * 31;
            long j5 = this.f1767a;
            int iHashCode = (((((((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + Arrays.hashCode(this.f1771e)) * 31) + Arrays.hashCode(this.f1772f)) * 31) + Arrays.hashCode(this.f1773g)) * 31;
            long j6 = this.f1774h;
            return ((iHashCode + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f1775i ? 1 : 0);
        }

        public a i(int i5) {
            int[] iArrC = c(this.f1772f, i5);
            long[] jArrB = b(this.f1773g, i5);
            return new a(this.f1767a, i5, this.f1769c, iArrC, (u[]) Arrays.copyOf(this.f1771e, i5), jArrB, this.f1774h, this.f1775i);
        }

        private a(long j5, int i5, int i6, int[] iArr, u[] uVarArr, long[] jArr, long j6, boolean z4) {
            int i7 = 0;
            C0574a.a(iArr.length == uVarArr.length);
            this.f1767a = j5;
            this.f1768b = i5;
            this.f1769c = i6;
            this.f1772f = iArr;
            this.f1771e = uVarArr;
            this.f1773g = jArr;
            this.f1774h = j6;
            this.f1775i = z4;
            this.f1770d = new Uri[uVarArr.length];
            while (true) {
                Uri[] uriArr = this.f1770d;
                if (i7 >= uriArr.length) {
                    return;
                }
                u uVar = uVarArr[i7];
                uriArr[i7] = uVar == null ? null : ((u.h) C0574a.e(uVar.f1979b)).f2071a;
                i7++;
            }
        }
    }

    private C0395b(Object obj, a[] aVarArr, long j5, long j6, int i5) {
        this.f1752a = obj;
        this.f1754c = j5;
        this.f1755d = j6;
        this.f1753b = aVarArr.length + i5;
        this.f1757f = aVarArr;
        this.f1756e = i5;
    }

    private boolean e(long j5, long j6, int i5) {
        if (j5 == Long.MIN_VALUE) {
            return false;
        }
        a aVarA = a(i5);
        long j7 = aVarA.f1767a;
        if (j7 == Long.MIN_VALUE) {
            return j6 == -9223372036854775807L || (aVarA.f1775i && aVarA.f1768b == -1) || j5 < j6;
        }
        return j5 < j7;
    }

    public a a(int i5) {
        int i6 = this.f1756e;
        return i5 < i6 ? f1747h : this.f1757f[i5 - i6];
    }

    public int b(long j5, long j6) {
        if (j5 != Long.MIN_VALUE && (j6 == -9223372036854775807L || j5 < j6)) {
            int i5 = this.f1756e;
            while (i5 < this.f1753b && ((a(i5).f1767a != Long.MIN_VALUE && a(i5).f1767a <= j5) || !a(i5).h())) {
                i5++;
            }
            if (i5 < this.f1753b) {
                return i5;
            }
        }
        return -1;
    }

    public int c(long j5, long j6) {
        C0395b c0395b;
        int i5 = this.f1753b - 1;
        int i6 = i5 - (d(i5) ? 1 : 0);
        while (true) {
            c0395b = this;
            if (i6 < 0) {
                break;
            }
            long j7 = j5;
            long j8 = j6;
            if (!c0395b.e(j7, j8, i6)) {
                break;
            }
            i6--;
            this = c0395b;
            j5 = j7;
            j6 = j8;
        }
        if (i6 < 0 || !c0395b.a(i6).f()) {
            return -1;
        }
        return i6;
    }

    public boolean d(int i5) {
        return i5 == this.f1753b - 1 && a(i5).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0395b.class == obj.getClass()) {
            C0395b c0395b = (C0395b) obj;
            if (N0.G.c(this.f1752a, c0395b.f1752a) && this.f1753b == c0395b.f1753b && this.f1754c == c0395b.f1754c && this.f1755d == c0395b.f1755d && this.f1756e == c0395b.f1756e && Arrays.equals(this.f1757f, c0395b.f1757f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = this.f1753b * 31;
        Object obj = this.f1752a;
        return ((((((((i5 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f1754c)) * 31) + ((int) this.f1755d)) * 31) + this.f1756e) * 31) + Arrays.hashCode(this.f1757f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f1752a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f1754c);
        sb.append(", adGroups=[");
        for (int i5 = 0; i5 < this.f1757f.length; i5++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f1757f[i5].f1767a);
            sb.append(", ads=[");
            for (int i6 = 0; i6 < this.f1757f[i5].f1772f.length; i6++) {
                sb.append("ad(state=");
                int i7 = this.f1757f[i5].f1772f[i6];
                if (i7 == 0) {
                    sb.append('_');
                } else if (i7 == 1) {
                    sb.append('R');
                } else if (i7 == 2) {
                    sb.append('S');
                } else if (i7 == 3) {
                    sb.append('P');
                } else if (i7 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f1757f[i5].f1773g[i6]);
                sb.append(')');
                if (i6 < this.f1757f[i5].f1772f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i5 < this.f1757f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
