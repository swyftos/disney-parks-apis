package C1;

import B1.k;
import B1.o;
import B1.p;
import N0.C0574a;
import N0.m;
import N0.v;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f289l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<M0.a> f292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<M0.a> f293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f299v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f302y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f284z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f277A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f278B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int[] f279C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f280D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f281E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f282F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final boolean[] f283G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f285h = new v();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList<C0002a> f290m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0002a f291n = new C0002a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f300w = 0;

    /* JADX INFO: renamed from: C1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    private static final class C0002a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0003a> f303a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f304b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f305c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f310h;

        /* JADX INFO: renamed from: C1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        private static class C0003a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f311a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f312b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f313c;

            public C0003a(int i5, boolean z4, int i6) {
                this.f311a = i5;
                this.f312b = z4;
                this.f313c = i6;
            }
        }

        public C0002a(int i5, int i6) {
            j(i5);
            this.f310h = i6;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f305c);
            int length = spannableStringBuilder.length();
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = 0;
            int i10 = 0;
            boolean z4 = false;
            while (i9 < this.f303a.size()) {
                C0003a c0003a = this.f303a.get(i9);
                boolean z5 = c0003a.f312b;
                int i11 = c0003a.f311a;
                if (i11 != 8) {
                    boolean z6 = i11 == 7;
                    if (i11 != 7) {
                        i8 = a.f278B[i11];
                    }
                    z4 = z6;
                }
                int i12 = c0003a.f313c;
                i9++;
                if (i12 != (i9 < this.f303a.size() ? this.f303a.get(i9).f313c : length)) {
                    if (i5 != -1 && !z5) {
                        q(spannableStringBuilder, i5, i12);
                        i5 = -1;
                    } else if (i5 == -1 && z5) {
                        i5 = i12;
                    }
                    if (i6 != -1 && !z4) {
                        o(spannableStringBuilder, i6, i12);
                        i6 = -1;
                    } else if (i6 == -1 && z4) {
                        i6 = i12;
                    }
                    if (i8 != i7) {
                        n(spannableStringBuilder, i10, i12, i7);
                        i7 = i8;
                        i10 = i12;
                    }
                }
            }
            if (i5 != -1 && i5 != length) {
                q(spannableStringBuilder, i5, length);
            }
            if (i6 != -1 && i6 != length) {
                o(spannableStringBuilder, i6, length);
            }
            if (i10 != length) {
                n(spannableStringBuilder, i10, length, i7);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i5, int i6, int i7) {
            if (i7 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i7), i5, i6, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i5, int i6) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i5, i6, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i5, int i6) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i6, 33);
        }

        public void e(char c5) {
            if (this.f305c.length() < 32) {
                this.f305c.append(c5);
            }
        }

        public void f() {
            int length = this.f305c.length();
            if (length > 0) {
                this.f305c.delete(length - 1, length);
                for (int size = this.f303a.size() - 1; size >= 0; size--) {
                    C0003a c0003a = this.f303a.get(size);
                    int i5 = c0003a.f313c;
                    if (i5 != length) {
                        return;
                    }
                    c0003a.f313c = i5 - 1;
                }
            }
        }

        public M0.a g(int i5) {
            float f5;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i6 = 0; i6 < this.f304b.size(); i6++) {
                spannableStringBuilder.append((CharSequence) this.f304b.get(i6));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i7 = this.f307e + this.f308f;
            int length = (32 - i7) - spannableStringBuilder.length();
            int i8 = i7 - length;
            if (i5 == Integer.MIN_VALUE) {
                i5 = (this.f309g != 2 || (Math.abs(i8) >= 3 && length >= 0)) ? (this.f309g != 2 || i8 <= 0) ? 0 : 2 : 1;
            }
            if (i5 != 1) {
                if (i5 == 2) {
                    i7 = 32 - length;
                }
                f5 = ((i7 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f5 = 0.5f;
            }
            int i9 = this.f306d;
            if (i9 > 7) {
                i9 -= 17;
            } else if (this.f309g == 1) {
                i9 -= this.f310h - 1;
            }
            return new M0.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i9, 1).k(f5).l(i5).a();
        }

        public boolean i() {
            return this.f303a.isEmpty() && this.f304b.isEmpty() && this.f305c.length() == 0;
        }

        public void j(int i5) {
            this.f309g = i5;
            this.f303a.clear();
            this.f304b.clear();
            this.f305c.setLength(0);
            this.f306d = 15;
            this.f307e = 0;
            this.f308f = 0;
        }

        public void k() {
            this.f304b.add(h());
            this.f305c.setLength(0);
            this.f303a.clear();
            int iMin = Math.min(this.f310h, this.f306d);
            while (this.f304b.size() >= iMin) {
                this.f304b.remove(0);
            }
        }

        public void l(int i5) {
            this.f309g = i5;
        }

        public void m(int i5) {
            this.f310h = i5;
        }

        public void p(int i5, boolean z4) {
            this.f303a.add(new C0003a(i5, z4, this.f305c.length()));
        }
    }

    public a(String str, int i5, long j5) {
        if (j5 != -9223372036854775807L) {
            C0574a.a(j5 >= 16000);
            this.f289l = j5 * 1000;
        } else {
            this.f289l = -9223372036854775807L;
        }
        this.f286i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i5 == 1) {
            this.f288k = 0;
            this.f287j = 0;
        } else if (i5 == 2) {
            this.f288k = 1;
            this.f287j = 0;
        } else if (i5 == 3) {
            this.f288k = 0;
            this.f287j = 1;
        } else if (i5 != 4) {
            m.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f288k = 0;
            this.f287j = 0;
        } else {
            this.f288k = 1;
            this.f287j = 1;
        }
        P(0);
        O();
        this.f301x = true;
        this.f302y = -9223372036854775807L;
    }

    private void A(byte b5) {
        if (b5 == 32) {
            P(2);
            return;
        }
        if (b5 == 41) {
            P(3);
            return;
        }
        switch (b5) {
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
                int i5 = this.f294q;
                if (i5 != 0) {
                    if (b5 != 33) {
                        switch (b5) {
                            case 44:
                                this.f292o = Collections.EMPTY_LIST;
                                if (i5 == 1 || i5 == 3) {
                                    O();
                                }
                                break;
                            case 45:
                                if (i5 == 1 && !this.f291n.i()) {
                                    this.f291n.k();
                                    break;
                                }
                                break;
                            case 46:
                                O();
                                break;
                            case 47:
                                this.f292o = u();
                                O();
                                break;
                        }
                    } else {
                        this.f291n.f();
                        break;
                    }
                }
                break;
        }
    }

    private void B(byte b5, byte b6) {
        int i5 = f284z[b5 & 7];
        if ((b6 & 32) != 0) {
            i5++;
        }
        if (i5 != this.f291n.f306d) {
            if (this.f294q != 1 && !this.f291n.i()) {
                C0002a c0002a = new C0002a(this.f294q, this.f295r);
                this.f291n = c0002a;
                this.f290m.add(c0002a);
            }
            this.f291n.f306d = i5;
        }
        boolean z4 = (b6 & 16) == 16;
        boolean z5 = (b6 & 1) == 1;
        int i6 = (b6 >> 1) & 7;
        this.f291n.p(z4 ? 8 : i6, z5);
        if (z4) {
            this.f291n.f307e = f277A[i6];
        }
    }

    private static boolean C(byte b5) {
        return (b5 & 224) == 0;
    }

    private static boolean D(byte b5, byte b6) {
        return (b5 & 246) == 18 && (b6 & 224) == 32;
    }

    private static boolean E(byte b5, byte b6) {
        return (b5 & 247) == 17 && (b6 & 240) == 32;
    }

    private static boolean F(byte b5, byte b6) {
        return (b5 & 246) == 20 && (b6 & 240) == 32;
    }

    private static boolean G(byte b5, byte b6) {
        return (b5 & 240) == 16 && (b6 & 192) == 64;
    }

    private static boolean H(byte b5) {
        return (b5 & 240) == 16;
    }

    private boolean I(boolean z4, byte b5, byte b6) {
        if (!z4 || !H(b5)) {
            this.f297t = false;
        } else {
            if (this.f297t && this.f298u == b5 && this.f299v == b6) {
                this.f297t = false;
                return true;
            }
            this.f297t = true;
            this.f298u = b5;
            this.f299v = b6;
        }
        return false;
    }

    private static boolean J(byte b5) {
        return (b5 & 246) == 20;
    }

    private static boolean K(byte b5, byte b6) {
        return (b5 & 247) == 17 && (b6 & 240) == 48;
    }

    private static boolean L(byte b5, byte b6) {
        return (b5 & 247) == 23 && b6 >= 33 && b6 <= 35;
    }

    private static boolean M(byte b5) {
        return 1 <= b5 && b5 <= 15;
    }

    private void N(byte b5, byte b6) {
        if (M(b5)) {
            this.f301x = false;
            return;
        }
        if (J(b5)) {
            if (b6 != 32 && b6 != 47) {
                switch (b6) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b6) {
                            case 42:
                            case 43:
                                this.f301x = false;
                                break;
                        }
                        return;
                }
            }
            this.f301x = true;
        }
    }

    private void O() {
        this.f291n.j(this.f294q);
        this.f290m.clear();
        this.f290m.add(this.f291n);
    }

    private void P(int i5) {
        int i6 = this.f294q;
        if (i6 == i5) {
            return;
        }
        this.f294q = i5;
        if (i5 == 3) {
            for (int i7 = 0; i7 < this.f290m.size(); i7++) {
                this.f290m.get(i7).l(i5);
            }
            return;
        }
        O();
        if (i6 == 3 || i5 == 1 || i5 == 0) {
            this.f292o = Collections.EMPTY_LIST;
        }
    }

    private void Q(int i5) {
        this.f295r = i5;
        this.f291n.m(i5);
    }

    private boolean R() {
        return (this.f289l == -9223372036854775807L || this.f302y == -9223372036854775807L || m() - this.f302y < this.f289l) ? false : true;
    }

    private boolean S(byte b5) {
        if (C(b5)) {
            this.f300w = t(b5);
        }
        return this.f300w == this.f288k;
    }

    private static char s(byte b5) {
        return (char) f279C[(b5 & 127) - 32];
    }

    private static int t(byte b5) {
        return (b5 >> 3) & 1;
    }

    private List<M0.a> u() {
        int size = this.f290m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i5 = 0; i5 < size; i5++) {
            M0.a aVarG = this.f290m.get(i5).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f2797i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            M0.a aVar = (M0.a) arrayList.get(i6);
            if (aVar != null) {
                if (aVar.f2797i != iMin) {
                    aVar = (M0.a) C0574a.e(this.f290m.get(i6).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char v(byte b5) {
        return (char) f281E[b5 & 31];
    }

    private static char w(byte b5) {
        return (char) f282F[b5 & 31];
    }

    private static char x(byte b5, byte b6) {
        return (b5 & 1) == 0 ? v(b6) : w(b6);
    }

    private static char y(byte b5) {
        return (char) f280D[b5 & 15];
    }

    private void z(byte b5) {
        this.f291n.e(' ');
        this.f291n.p((b5 >> 1) & 7, (b5 & 1) == 1);
    }

    @Override // C1.e, B1.l
    public /* bridge */ /* synthetic */ void c(long j5) {
        super.c(j5);
    }

    @Override // C1.e, Q0.d
    public void flush() {
        super.flush();
        this.f292o = null;
        this.f293p = null;
        P(0);
        Q(4);
        O();
        this.f296s = false;
        this.f297t = false;
        this.f298u = (byte) 0;
        this.f299v = (byte) 0;
        this.f300w = 0;
        this.f301x = true;
        this.f302y = -9223372036854775807L;
    }

    @Override // C1.e
    protected k h() {
        List<M0.a> list = this.f292o;
        this.f293p = list;
        return new f((List) C0574a.e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // C1.e
    protected void i(o oVar) {
        boolean z4;
        ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(oVar.f9966d);
        this.f285h.S(byteBuffer.array(), byteBuffer.limit());
        boolean z5 = false;
        while (true) {
            int iA = this.f285h.a();
            int i5 = this.f286i;
            if (iA < i5) {
                break;
            }
            int iH = i5 == 2 ? -4 : this.f285h.H();
            int iH2 = this.f285h.H();
            int iH3 = this.f285h.H();
            if ((iH & 2) == 0 && (iH & 1) == this.f287j) {
                byte b5 = (byte) (iH2 & 127);
                byte b6 = (byte) (iH3 & 127);
                if (b5 != 0 || b6 != 0) {
                    boolean z6 = this.f296s;
                    if ((iH & 4) == 4) {
                        boolean[] zArr = f283G;
                        if (zArr[iH2] && zArr[iH3]) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    this.f296s = z4;
                    if (!I(z4, b5, b6)) {
                        if (this.f296s) {
                            N(b5, b6);
                            if (this.f301x && S(b5)) {
                                if (!C(b5)) {
                                    this.f291n.e(s(b5));
                                    if ((b6 & 224) != 0) {
                                        this.f291n.e(s(b6));
                                    }
                                } else if (K(b5, b6)) {
                                    this.f291n.e(y(b6));
                                } else if (D(b5, b6)) {
                                    this.f291n.f();
                                    this.f291n.e(x(b5, b6));
                                } else if (E(b5, b6)) {
                                    z(b6);
                                } else if (G(b5, b6)) {
                                    B(b5, b6);
                                } else if (L(b5, b6)) {
                                    this.f291n.f308f = b6 - 32;
                                } else if (F(b5, b6)) {
                                    A(b6);
                                }
                                z5 = true;
                            }
                        } else if (z6) {
                            O();
                            z5 = true;
                        }
                    }
                }
            }
        }
        if (z5) {
            int i6 = this.f294q;
            if (i6 == 1 || i6 == 3) {
                this.f292o = u();
                this.f302y = m();
            }
        }
    }

    @Override // C1.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o f() throws SubtitleDecoderException {
        return super.f();
    }

    @Override // C1.e, Q0.d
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
        this.f292o = Collections.EMPTY_LIST;
        this.f302y = -9223372036854775807L;
        pVarL.t(m(), h(), Long.MAX_VALUE);
        return pVarL;
    }

    @Override // C1.e
    protected boolean n() {
        return this.f292o != this.f293p;
    }

    @Override // C1.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) throws SubtitleDecoderException {
        super.d(oVar);
    }

    @Override // C1.e, Q0.d
    public void a() {
    }
}
