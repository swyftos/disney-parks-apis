package K0;

import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: K0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0401h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0401h f1802h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0401h f1803i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f1804j = N0.G.y0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1805k = N0.G.y0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1806l = N0.G.y0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1807m = N0.G.y0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f1808n = N0.G.y0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f1809o = N0.G.y0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f1813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1816g;

    /* JADX INFO: renamed from: K0.h$b */
    /* JADX INFO: compiled from: ColorInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f1820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1821e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1822f;

        public C0401h a() {
            return new C0401h(this.f1817a, this.f1818b, this.f1819c, this.f1820d, this.f1821e, this.f1822f);
        }

        public b b(int i5) {
            this.f1822f = i5;
            return this;
        }

        public b c(int i5) {
            this.f1818b = i5;
            return this;
        }

        public b d(int i5) {
            this.f1817a = i5;
            return this;
        }

        public b e(int i5) {
            this.f1819c = i5;
            return this;
        }

        public b f(byte[] bArr) {
            this.f1820d = bArr;
            return this;
        }

        public b g(int i5) {
            this.f1821e = i5;
            return this;
        }

        public b() {
            this.f1817a = -1;
            this.f1818b = -1;
            this.f1819c = -1;
            this.f1821e = -1;
            this.f1822f = -1;
        }

        private b(C0401h c0401h) {
            this.f1817a = c0401h.f1810a;
            this.f1818b = c0401h.f1811b;
            this.f1819c = c0401h.f1812c;
            this.f1820d = c0401h.f1813d;
            this.f1821e = c0401h.f1814e;
            this.f1822f = c0401h.f1815f;
        }
    }

    private static String b(int i5) {
        if (i5 == -1) {
            return "NA";
        }
        return i5 + "bit Chroma";
    }

    private static String c(int i5) {
        if (i5 == -1) {
            return "Unset color range";
        }
        if (i5 == 1) {
            return "Full range";
        }
        if (i5 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i5;
    }

    private static String d(int i5) {
        if (i5 == -1) {
            return "Unset color space";
        }
        if (i5 == 6) {
            return "BT2020";
        }
        if (i5 == 1) {
            return "BT709";
        }
        if (i5 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i5;
    }

    private static String e(int i5) {
        if (i5 == -1) {
            return "Unset color transfer";
        }
        if (i5 == 10) {
            return "Gamma 2.2";
        }
        if (i5 == 1) {
            return "Linear";
        }
        if (i5 == 2) {
            return "sRGB";
        }
        if (i5 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i5 == 6) {
            return "ST2084 PQ";
        }
        if (i5 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i5;
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = BuildConfig.DEBUG)
    public static boolean h(C0401h c0401h) {
        if (c0401h == null) {
            return true;
        }
        int i5 = c0401h.f1810a;
        if (i5 != -1 && i5 != 1 && i5 != 2) {
            return false;
        }
        int i6 = c0401h.f1811b;
        if (i6 != -1 && i6 != 2) {
            return false;
        }
        int i7 = c0401h.f1812c;
        if ((i7 != -1 && i7 != 3) || c0401h.f1813d != null) {
            return false;
        }
        int i8 = c0401h.f1815f;
        if (i8 != -1 && i8 != 8) {
            return false;
        }
        int i9 = c0401h.f1814e;
        return i9 == -1 || i9 == 8;
    }

    @Pure
    public static int j(int i5) {
        if (i5 == 1) {
            return 1;
        }
        if (i5 != 9) {
            return (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) ? 2 : -1;
        }
        return 6;
    }

    @Pure
    public static int k(int i5) {
        if (i5 == 1) {
            return 3;
        }
        if (i5 == 4) {
            return 10;
        }
        if (i5 == 13) {
            return 2;
        }
        if (i5 == 16) {
            return 6;
        }
        if (i5 != 18) {
            return (i5 == 6 || i5 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String l(int i5) {
        if (i5 == -1) {
            return "NA";
        }
        return i5 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0401h.class == obj.getClass()) {
            C0401h c0401h = (C0401h) obj;
            if (this.f1810a == c0401h.f1810a && this.f1811b == c0401h.f1811b && this.f1812c == c0401h.f1812c && Arrays.equals(this.f1813d, c0401h.f1813d) && this.f1814e == c0401h.f1814e && this.f1815f == c0401h.f1815f) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return (this.f1814e == -1 || this.f1815f == -1) ? false : true;
    }

    public boolean g() {
        return (this.f1810a == -1 || this.f1811b == -1 || this.f1812c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f1816g == 0) {
            this.f1816g = ((((((((((527 + this.f1810a) * 31) + this.f1811b) * 31) + this.f1812c) * 31) + Arrays.hashCode(this.f1813d)) * 31) + this.f1814e) * 31) + this.f1815f;
        }
        return this.f1816g;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String strF = g() ? N0.G.F("%s/%s/%s", d(this.f1810a), c(this.f1811b), e(this.f1812c)) : "NA/NA/NA";
        if (f()) {
            str = this.f1814e + "/" + this.f1815f;
        } else {
            str = "NA/NA";
        }
        return strF + "/" + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(d(this.f1810a));
        sb.append(", ");
        sb.append(c(this.f1811b));
        sb.append(", ");
        sb.append(e(this.f1812c));
        sb.append(", ");
        sb.append(this.f1813d != null);
        sb.append(", ");
        sb.append(l(this.f1814e));
        sb.append(", ");
        sb.append(b(this.f1815f));
        sb.append(")");
        return sb.toString();
    }

    private C0401h(int i5, int i6, int i7, byte[] bArr, int i8, int i9) {
        this.f1810a = i5;
        this.f1811b = i6;
        this.f1812c = i7;
        this.f1813d = bArr;
        this.f1814e = i8;
        this.f1815f = i9;
    }
}
