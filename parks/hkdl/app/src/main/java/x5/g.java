package x5;

import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f23029h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f23030i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f23031j = t0.F0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f23032k = t0.F0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f23033l = t0.F0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f23034m = t0.F0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f23035n = t0.F0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f23036o = t0.F0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f23040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23043g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f23047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f23048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f23049f;

        public g a() {
            return new g(this.f23044a, this.f23045b, this.f23046c, this.f23047d, this.f23048e, this.f23049f);
        }

        public b b(int i6) {
            this.f23049f = i6;
            return this;
        }

        public b c(int i6) {
            this.f23045b = i6;
            return this;
        }

        public b d(int i6) {
            this.f23044a = i6;
            return this;
        }

        public b e(int i6) {
            this.f23046c = i6;
            return this;
        }

        public b f(byte[] bArr) {
            this.f23047d = bArr;
            return this;
        }

        public b g(int i6) {
            this.f23048e = i6;
            return this;
        }

        public b() {
            this.f23044a = -1;
            this.f23045b = -1;
            this.f23046c = -1;
            this.f23048e = -1;
            this.f23049f = -1;
        }

        private b(g gVar) {
            this.f23044a = gVar.f23037a;
            this.f23045b = gVar.f23038b;
            this.f23046c = gVar.f23039c;
            this.f23047d = gVar.f23040d;
            this.f23048e = gVar.f23041e;
            this.f23049f = gVar.f23042f;
        }
    }

    private static String b(int i6) {
        if (i6 == -1) {
            return "NA";
        }
        return i6 + "bit Chroma";
    }

    private static String c(int i6) {
        if (i6 == -1) {
            return "Unset color range";
        }
        if (i6 == 1) {
            return "Full range";
        }
        if (i6 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i6;
    }

    private static String d(int i6) {
        if (i6 == -1) {
            return "Unset color space";
        }
        if (i6 == 6) {
            return "BT2020";
        }
        if (i6 == 1) {
            return "BT709";
        }
        if (i6 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i6;
    }

    private static String e(int i6) {
        if (i6 == -1) {
            return "Unset color transfer";
        }
        if (i6 == 10) {
            return "Gamma 2.2";
        }
        if (i6 == 1) {
            return "Linear";
        }
        if (i6 == 2) {
            return "sRGB";
        }
        if (i6 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i6 == 6) {
            return "ST2084 PQ";
        }
        if (i6 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i6;
    }

    public static boolean h(g gVar) {
        if (gVar == null) {
            return true;
        }
        int i6 = gVar.f23037a;
        if (i6 != -1 && i6 != 1 && i6 != 2) {
            return false;
        }
        int i7 = gVar.f23038b;
        if (i7 != -1 && i7 != 2) {
            return false;
        }
        int i8 = gVar.f23039c;
        if ((i8 != -1 && i8 != 3) || gVar.f23040d != null) {
            return false;
        }
        int i9 = gVar.f23042f;
        if (i9 != -1 && i9 != 8) {
            return false;
        }
        int i10 = gVar.f23041e;
        return i10 == -1 || i10 == 8;
    }

    public static int j(int i6) {
        if (i6 == 1) {
            return 1;
        }
        if (i6 != 9) {
            return (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int k(int i6) {
        if (i6 == 1) {
            return 3;
        }
        if (i6 == 4) {
            return 10;
        }
        if (i6 == 13) {
            return 2;
        }
        if (i6 == 16) {
            return 6;
        }
        if (i6 != 18) {
            return (i6 == 6 || i6 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String l(int i6) {
        if (i6 == -1) {
            return "NA";
        }
        return i6 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f23037a == gVar.f23037a && this.f23038b == gVar.f23038b && this.f23039c == gVar.f23039c && Arrays.equals(this.f23040d, gVar.f23040d) && this.f23041e == gVar.f23041e && this.f23042f == gVar.f23042f) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return (this.f23041e == -1 || this.f23042f == -1) ? false : true;
    }

    public boolean g() {
        return (this.f23037a == -1 || this.f23038b == -1 || this.f23039c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f23043g == 0) {
            this.f23043g = ((((((((((527 + this.f23037a) * 31) + this.f23038b) * 31) + this.f23039c) * 31) + Arrays.hashCode(this.f23040d)) * 31) + this.f23041e) * 31) + this.f23042f;
        }
        return this.f23043g;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String strG = g() ? t0.G("%s/%s/%s", d(this.f23037a), c(this.f23038b), e(this.f23039c)) : "NA/NA/NA";
        if (f()) {
            str = this.f23041e + "/" + this.f23042f;
        } else {
            str = "NA/NA";
        }
        return strG + "/" + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(d(this.f23037a));
        sb.append(", ");
        sb.append(c(this.f23038b));
        sb.append(", ");
        sb.append(e(this.f23039c));
        sb.append(", ");
        sb.append(this.f23040d != null);
        sb.append(", ");
        sb.append(l(this.f23041e));
        sb.append(", ");
        sb.append(b(this.f23042f));
        sb.append(")");
        return sb.toString();
    }

    private g(int i6, int i7, int i8, byte[] bArr, int i9, int i10) {
        this.f23037a = i6;
        this.f23038b = i7;
        this.f23039c = i8;
        this.f23040d = bArr;
        this.f23041e = i9;
        this.f23042f = i10;
    }
}
