package J0;

import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: J0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0889h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0889h f3357h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0889h f3358i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3359j = M0.G.y0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3360k = M0.G.y0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3361l = M0.G.y0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f3362m = M0.G.y0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f3363n = M0.G.y0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f3364o = M0.G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3371g;

    /* JADX INFO: renamed from: J0.h$b */
    /* JADX INFO: compiled from: ColorInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3377f;

        public C0889h a() {
            return new C0889h(this.f3372a, this.f3373b, this.f3374c, this.f3375d, this.f3376e, this.f3377f);
        }

        public b b(int i10) {
            this.f3377f = i10;
            return this;
        }

        public b c(int i10) {
            this.f3373b = i10;
            return this;
        }

        public b d(int i10) {
            this.f3372a = i10;
            return this;
        }

        public b e(int i10) {
            this.f3374c = i10;
            return this;
        }

        public b f(byte[] bArr) {
            this.f3375d = bArr;
            return this;
        }

        public b g(int i10) {
            this.f3376e = i10;
            return this;
        }

        public b() {
            this.f3372a = -1;
            this.f3373b = -1;
            this.f3374c = -1;
            this.f3376e = -1;
            this.f3377f = -1;
        }

        private b(C0889h c0889h) {
            this.f3372a = c0889h.f3365a;
            this.f3373b = c0889h.f3366b;
            this.f3374c = c0889h.f3367c;
            this.f3375d = c0889h.f3368d;
            this.f3376e = c0889h.f3369e;
            this.f3377f = c0889h.f3370f;
        }
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String c(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    private static String d(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    private static String e(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = BuildConfig.DEBUG)
    public static boolean h(C0889h c0889h) {
        if (c0889h == null) {
            return true;
        }
        int i10 = c0889h.f3365a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c0889h.f3366b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c0889h.f3367c;
        if ((i12 != -1 && i12 != 3) || c0889h.f3368d != null) {
            return false;
        }
        int i13 = c0889h.f3370f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c0889h.f3369e;
        return i14 == -1 || i14 == 8;
    }

    @Pure
    public static int j(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    @Pure
    public static int k(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String l(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0889h.class == obj.getClass()) {
            C0889h c0889h = (C0889h) obj;
            if (this.f3365a == c0889h.f3365a && this.f3366b == c0889h.f3366b && this.f3367c == c0889h.f3367c && Arrays.equals(this.f3368d, c0889h.f3368d) && this.f3369e == c0889h.f3369e && this.f3370f == c0889h.f3370f) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return (this.f3369e == -1 || this.f3370f == -1) ? false : true;
    }

    public boolean g() {
        return (this.f3365a == -1 || this.f3366b == -1 || this.f3367c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f3371g == 0) {
            this.f3371g = ((((((((((527 + this.f3365a) * 31) + this.f3366b) * 31) + this.f3367c) * 31) + Arrays.hashCode(this.f3368d)) * 31) + this.f3369e) * 31) + this.f3370f;
        }
        return this.f3371g;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String strF = g() ? M0.G.F("%s/%s/%s", d(this.f3365a), c(this.f3366b), e(this.f3367c)) : "NA/NA/NA";
        if (f()) {
            str = this.f3369e + "/" + this.f3370f;
        } else {
            str = "NA/NA";
        }
        return strF + "/" + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(d(this.f3365a));
        sb2.append(", ");
        sb2.append(c(this.f3366b));
        sb2.append(", ");
        sb2.append(e(this.f3367c));
        sb2.append(", ");
        sb2.append(this.f3368d != null);
        sb2.append(", ");
        sb2.append(l(this.f3369e));
        sb2.append(", ");
        sb2.append(b(this.f3370f));
        sb2.append(")");
        return sb2.toString();
    }

    private C0889h(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f3365a = i10;
        this.f3366b = i11;
        this.f3367c = i12;
        this.f3368d = bArr;
        this.f3369e = i13;
        this.f3370f = i14;
    }
}
