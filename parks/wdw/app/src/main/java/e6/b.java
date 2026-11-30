package e6;

import android.net.Uri;
import h6.q0;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    public static final b g = new b(null, new a[0], 0, -9223372036854775807L, 0);
    private static final a h = new a(0).i(0);
    private static final String i = q0.F0(1);
    private static final String j = q0.F0(2);
    private static final String k = q0.F0(3);
    private static final String l = q0.F0(4);
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    private final a[] f;

    public static final class a {
        private static final String m = q0.F0(0);
        private static final String n = q0.F0(1);
        private static final String o = q0.F0(2);
        private static final String p = q0.F0(3);
        private static final String q = q0.F0(4);
        private static final String r = q0.F0(5);
        private static final String s = q0.F0(6);
        private static final String t = q0.F0(7);
        static final String u = q0.F0(8);
        static final String v = q0.F0(9);
        static final String w = q0.F0(10);
        private static final String x = q0.F0(11);
        public final long a;
        public final int b;
        public final int c;

        @Deprecated
        public final Uri[] d;
        public final r[] e;
        public final int[] f;
        public final long[] g;
        public final String[] h;
        public final C0186b[] i;
        public final long j;
        public final boolean k;
        public final boolean l;

        public a(long j) {
            this(j, -1, -1, new int[0], new r[0], new long[0], 0L, false, new String[0], new C0186b[0], false);
        }

        private static long[] a(long[] jArr, int i) {
            int length = jArr.length;
            int iMax = Math.max(i, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static C0186b[] b(C0186b[] c0186bArr, int i) {
            return (C0186b[]) Arrays.copyOf(c0186bArr, Math.max(i, c0186bArr.length));
        }

        private static int[] c(int[] iArr, int i) {
            int length = iArr.length;
            int iMax = Math.max(i, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.f;
                if (i3 >= iArr.length || this.k || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && Arrays.equals(this.e, aVar.e) && Arrays.equals(this.f, aVar.f) && Arrays.equals(this.g, aVar.g) && this.j == aVar.j && this.k == aVar.k && Arrays.equals(this.h, aVar.h) && Arrays.equals(this.i, aVar.i) && this.l == aVar.l) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            if (this.b == -1) {
                return true;
            }
            for (int i = 0; i < this.b; i++) {
                int i2 = this.f[i];
                if (i2 == 0 || i2 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean g() {
            return this.l && this.a == Long.MIN_VALUE && this.b == -1;
        }

        public boolean h() {
            return this.b == -1 || d() < this.b;
        }

        public int hashCode() {
            int i = ((this.b * 31) + this.c) * 31;
            long j = this.a;
            int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.g)) * 31;
            long j2 = this.j;
            return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.k ? 1 : 0)) * 31) + Arrays.hashCode(this.h)) * 31) + Arrays.hashCode(this.i)) * 31) + (this.l ? 1 : 0);
        }

        public a i(int i) {
            int[] iArrC = c(this.f, i);
            long[] jArrA = a(this.g, i);
            return new a(this.a, i, this.c, iArrC, (r[]) Arrays.copyOf(this.e, i), jArrA, this.j, this.k, (String[]) Arrays.copyOf(this.h, i), b(this.i, i), this.l);
        }

        private a(long j, int i, int i2, int[] iArr, r[] rVarArr, long[] jArr, long j2, boolean z, String[] strArr, C0186b[] c0186bArr, boolean z2) {
            int i3 = 0;
            com.google.common.base.s.d(iArr.length == rVarArr.length);
            com.google.common.base.s.d(iArr.length == c0186bArr.length);
            this.a = j;
            this.b = i;
            this.c = i2;
            this.f = iArr;
            this.e = rVarArr;
            this.g = jArr;
            this.j = j2;
            this.k = z;
            this.d = new Uri[rVarArr.length];
            while (true) {
                Uri[] uriArr = this.d;
                if (i3 >= uriArr.length) {
                    this.h = strArr;
                    this.i = c0186bArr;
                    this.l = z2;
                    return;
                } else {
                    r rVar = rVarArr[i3];
                    uriArr[i3] = rVar == null ? null : ((r.h) com.google.common.base.s.s(rVar.b)).a;
                    i3++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e6.b$b, reason: collision with other inner class name */
    public static final class C0186b {
        private static final String d = q0.F0(0);
        private static final String e = q0.F0(1);
        private static final String f = q0.F0(2);
        public final long a;
        public final long b;
        public final String c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0186b.class == obj.getClass()) {
                C0186b c0186b = (C0186b) obj;
                if (this.a == c0186b.a && this.b == c0186b.b && Objects.equals(this.c, c0186b.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), this.c);
        }
    }

    private b(Object obj, a[] aVarArr, long j2, long j3, int i2) {
        this.a = obj;
        this.c = j2;
        this.d = j3;
        this.b = aVarArr.length + i2;
        this.f = aVarArr;
        this.e = i2;
    }

    private boolean e(long j2, long j3, int i2) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        a aVarA = a(i2);
        long j4 = aVarA.a;
        if (j4 == Long.MIN_VALUE) {
            return j3 == -9223372036854775807L || aVarA.g() || j2 < j3;
        }
        return j2 < j4;
    }

    public a a(int i2) {
        int i3 = this.e;
        return i2 < i3 ? h : this.f[i2 - i3];
    }

    public int b(long j2, long j3) {
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i2 = this.e;
            while (i2 < this.b && ((a(i2).a != Long.MIN_VALUE && a(i2).a <= j2) || !a(i2).h())) {
                i2++;
            }
            if (i2 < this.b && (j3 == -9223372036854775807L || a(i2).a <= j3)) {
                return i2;
            }
        }
        return -1;
    }

    public int c(long j2, long j3) {
        b bVar;
        int i2 = this.b - 1;
        int i3 = i2 - (d(i2) ? 1 : 0);
        while (true) {
            bVar = this;
            if (i3 < 0) {
                break;
            }
            long j4 = j2;
            long j5 = j3;
            if (!bVar.e(j4, j5, i3)) {
                break;
            }
            i3--;
            this = bVar;
            j2 = j4;
            j3 = j5;
        }
        if (i3 < 0 || !bVar.a(i3).f()) {
            return -1;
        }
        return i3;
    }

    public boolean d(int i2) {
        return i2 == this.b - 1 && a(i2).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (Objects.equals(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && Arrays.equals(this.f, bVar.f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.b * 31;
        Object obj = this.a;
        return ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + this.e) * 31) + Arrays.hashCode(this.f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.a);
        sb.append(", adResumePositionUs=");
        sb.append(this.c);
        sb.append(", adGroups=[");
        for (int i2 = 0; i2 < this.f.length; i2++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < this.f[i2].f.length; i3++) {
                sb.append("ad(state=");
                int i4 = this.f[i2].f[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f[i2].g[i3]);
                sb.append(')');
                if (i3 < this.f[i2].f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < this.f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
