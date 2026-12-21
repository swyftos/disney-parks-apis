package B1;

import A1.k;
import A1.o;
import A1.p;
import M0.C1466a;
import M0.m;
import M0.v;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Cea608Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f449l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<L0.a> f452o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<L0.a> f453p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f454q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f455r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f456s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f457t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f458u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f459v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f461x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f462y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f444z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f437A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f438B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int[] f439C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f440D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f441E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f442F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final boolean[] f443G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f445h = new v();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList<C0007a> f450m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0007a f451n = new C0007a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f460w = 0;

    /* JADX INFO: renamed from: B1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    private static final class C0007a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0008a> f463a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f464b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f465c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f469g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f470h;

        /* JADX INFO: renamed from: B1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        private static class C0008a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f471a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f472b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f473c;

            public C0008a(int i10, boolean z10, int i11) {
                this.f471a = i10;
                this.f472b = z10;
                this.f473c = i11;
            }
        }

        public C0007a(int i10, int i11) {
            j(i10);
            this.f470h = i11;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f465c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f463a.size()) {
                C0008a c0008a = this.f463a.get(i14);
                boolean z11 = c0008a.f472b;
                int i16 = c0008a.f471a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.f438B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0008a.f473c;
                i14++;
                if (i17 != (i14 < this.f463a.size() ? this.f463a.get(i14).f473c : length)) {
                    if (i10 != -1 && !z11) {
                        q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void e(char c10) {
            if (this.f465c.length() < 32) {
                this.f465c.append(c10);
            }
        }

        public void f() {
            int length = this.f465c.length();
            if (length > 0) {
                this.f465c.delete(length - 1, length);
                for (int size = this.f463a.size() - 1; size >= 0; size--) {
                    C0008a c0008a = this.f463a.get(size);
                    int i10 = c0008a.f473c;
                    if (i10 != length) {
                        return;
                    }
                    c0008a.f473c = i10 - 1;
                }
            }
        }

        public L0.a g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f464b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f464b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f467e + this.f468f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f469g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f469g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f466d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f469g == 1) {
                i14 -= this.f470h - 1;
            }
            return new L0.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i14, 1).k(f10).l(i10).a();
        }

        public boolean i() {
            return this.f463a.isEmpty() && this.f464b.isEmpty() && this.f465c.length() == 0;
        }

        public void j(int i10) {
            this.f469g = i10;
            this.f463a.clear();
            this.f464b.clear();
            this.f465c.setLength(0);
            this.f466d = 15;
            this.f467e = 0;
            this.f468f = 0;
        }

        public void k() {
            this.f464b.add(h());
            this.f465c.setLength(0);
            this.f463a.clear();
            int iMin = Math.min(this.f470h, this.f466d);
            while (this.f464b.size() >= iMin) {
                this.f464b.remove(0);
            }
        }

        public void l(int i10) {
            this.f469g = i10;
        }

        public void m(int i10) {
            this.f470h = i10;
        }

        public void p(int i10, boolean z10) {
            this.f463a.add(new C0008a(i10, z10, this.f465c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            C1466a.a(j10 >= 16000);
            this.f449l = j10 * 1000;
        } else {
            this.f449l = -9223372036854775807L;
        }
        this.f446i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f448k = 0;
            this.f447j = 0;
        } else if (i10 == 2) {
            this.f448k = 1;
            this.f447j = 0;
        } else if (i10 == 3) {
            this.f448k = 0;
            this.f447j = 1;
        } else if (i10 != 4) {
            m.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f448k = 0;
            this.f447j = 0;
        } else {
            this.f448k = 1;
            this.f447j = 1;
        }
        P(0);
        O();
        this.f461x = true;
        this.f462y = -9223372036854775807L;
    }

    private void A(byte b10) {
        if (b10 == 32) {
            P(2);
            return;
        }
        if (b10 == 41) {
            P(3);
            return;
        }
        switch (b10) {
            case 37:
                P(1);
                Q(2);
                break;
            case 38:
                P(1);
                Q(3);
                break;
            case 39:
                P(1);
                Q(4);
                break;
            default:
                int i10 = this.f454q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f452o = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    O();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f451n.i()) {
                                    this.f451n.k();
                                    break;
                                }
                                break;
                            case 46:
                                O();
                                break;
                            case 47:
                                this.f452o = u();
                                O();
                                break;
                        }
                    } else {
                        this.f451n.f();
                        break;
                    }
                }
                break;
        }
    }

    private void B(byte b10, byte b11) {
        int i10 = f444z[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f451n.f466d) {
            if (this.f454q != 1 && !this.f451n.i()) {
                C0007a c0007a = new C0007a(this.f454q, this.f455r);
                this.f451n = c0007a;
                this.f450m.add(c0007a);
            }
            this.f451n.f466d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f451n.p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f451n.f467e = f437A[i11];
        }
    }

    private static boolean C(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean D(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean E(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean F(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean G(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean H(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean I(boolean z10, byte b10, byte b11) {
        if (!z10 || !H(b10)) {
            this.f457t = false;
        } else {
            if (this.f457t && this.f458u == b10 && this.f459v == b11) {
                this.f457t = false;
                return true;
            }
            this.f457t = true;
            this.f458u = b10;
            this.f459v = b11;
        }
        return false;
    }

    private static boolean J(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean K(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean L(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean M(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void N(byte b10, byte b11) {
        if (M(b10)) {
            this.f461x = false;
            return;
        }
        if (J(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f461x = false;
                                break;
                        }
                        return;
                }
            }
            this.f461x = true;
        }
    }

    private void O() {
        this.f451n.j(this.f454q);
        this.f450m.clear();
        this.f450m.add(this.f451n);
    }

    private void P(int i10) {
        int i11 = this.f454q;
        if (i11 == i10) {
            return;
        }
        this.f454q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f450m.size(); i12++) {
                this.f450m.get(i12).l(i10);
            }
            return;
        }
        O();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f452o = Collections.EMPTY_LIST;
        }
    }

    private void Q(int i10) {
        this.f455r = i10;
        this.f451n.m(i10);
    }

    private boolean R() {
        return (this.f449l == -9223372036854775807L || this.f462y == -9223372036854775807L || m() - this.f462y < this.f449l) ? false : true;
    }

    private boolean S(byte b10) {
        if (C(b10)) {
            this.f460w = t(b10);
        }
        return this.f460w == this.f448k;
    }

    private static char s(byte b10) {
        return (char) f439C[(b10 & 127) - 32];
    }

    private static int t(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List<L0.a> u() {
        int size = this.f450m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            L0.a aVarG = this.f450m.get(i10).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f5120i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            L0.a aVar = (L0.a) arrayList.get(i11);
            if (aVar != null) {
                if (aVar.f5120i != iMin) {
                    aVar = (L0.a) C1466a.e(this.f450m.get(i11).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char v(byte b10) {
        return (char) f441E[b10 & 31];
    }

    private static char w(byte b10) {
        return (char) f442F[b10 & 31];
    }

    private static char x(byte b10, byte b11) {
        return (b10 & 1) == 0 ? v(b11) : w(b11);
    }

    private static char y(byte b10) {
        return (char) f440D[b10 & 15];
    }

    private void z(byte b10) {
        this.f451n.e(' ');
        this.f451n.p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    @Override // B1.e, A1.l
    public /* bridge */ /* synthetic */ void c(long j10) {
        super.c(j10);
    }

    @Override // B1.e, P0.d
    public void flush() {
        super.flush();
        this.f452o = null;
        this.f453p = null;
        P(0);
        Q(4);
        O();
        this.f456s = false;
        this.f457t = false;
        this.f458u = (byte) 0;
        this.f459v = (byte) 0;
        this.f460w = 0;
        this.f461x = true;
        this.f462y = -9223372036854775807L;
    }

    @Override // B1.e
    protected k h() {
        List<L0.a> list = this.f452o;
        this.f453p = list;
        return new f((List) C1466a.e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // B1.e
    protected void i(o oVar) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(oVar.f19318d);
        this.f445h.S(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iA = this.f445h.a();
            int i10 = this.f446i;
            if (iA < i10) {
                break;
            }
            int iH = i10 == 2 ? -4 : this.f445h.H();
            int iH2 = this.f445h.H();
            int iH3 = this.f445h.H();
            if ((iH & 2) == 0 && (iH & 1) == this.f447j) {
                byte b10 = (byte) (iH2 & 127);
                byte b11 = (byte) (iH3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f456s;
                    if ((iH & 4) == 4) {
                        boolean[] zArr = f443G;
                        if (zArr[iH2] && zArr[iH3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f456s = z10;
                    if (!I(z10, b10, b11)) {
                        if (this.f456s) {
                            N(b10, b11);
                            if (this.f461x && S(b10)) {
                                if (!C(b10)) {
                                    this.f451n.e(s(b10));
                                    if ((b11 & 224) != 0) {
                                        this.f451n.e(s(b11));
                                    }
                                } else if (K(b10, b11)) {
                                    this.f451n.e(y(b11));
                                } else if (D(b10, b11)) {
                                    this.f451n.f();
                                    this.f451n.e(x(b10, b11));
                                } else if (E(b10, b11)) {
                                    z(b11);
                                } else if (G(b10, b11)) {
                                    B(b10, b11);
                                } else if (L(b10, b11)) {
                                    this.f451n.f468f = b11 - 32;
                                } else if (F(b10, b11)) {
                                    A(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            O();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f454q;
            if (i11 == 1 || i11 == 3) {
                this.f452o = u();
                this.f462y = m();
            }
        }
    }

    @Override // B1.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o f() throws SubtitleDecoderException {
        return super.f();
    }

    @Override // B1.e, P0.d
    /* JADX INFO: renamed from: k */
    public p b() throws SubtitleDecoderException {
        p pVarL;
        p pVarB = super.b();
        if (pVarB != null) {
            return pVarB;
        }
        if (!R() || (pVarL = l()) == null) {
            return null;
        }
        this.f452o = Collections.EMPTY_LIST;
        this.f462y = -9223372036854775807L;
        pVarL.t(m(), h(), Long.MAX_VALUE);
        return pVarL;
    }

    @Override // B1.e
    protected boolean n() {
        return this.f452o != this.f453p;
    }

    @Override // B1.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) throws SubtitleDecoderException {
        super.d(oVar);
    }

    @Override // B1.e, P0.d
    public void a() {
    }
}
