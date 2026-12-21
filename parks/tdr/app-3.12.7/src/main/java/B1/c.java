package B1;

import A1.k;
import A1.o;
import A1.p;
import M0.C1466a;
import M0.C1469d;
import M0.m;
import M0.u;
import M0.v;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: Cea708Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f474h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f475i = new u();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f476j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b[] f479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<L0.a> f481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<L0.a> f482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0009c f483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f484r;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f485c = new Comparator() { // from class: B1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((c.a) obj2).f487b, ((c.a) obj).f487b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final L0.a f486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f487b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            L0.a.b bVarN = new L0.a.b().o(charSequence).p(alignment).h(f10, i10).i(i11).k(f11).l(i12).n(f12);
            if (z10) {
                bVarN.s(i13);
            }
            this.f486a = bVarN.a();
            this.f487b = i14;
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final int[] f488A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final boolean[] f489B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final int[] f490C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final int[] f491D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final int[] f492E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final int[] f493F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f494v = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f495w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f496x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f497y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f498z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f499a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f500b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f505g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f506h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f507i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f508j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f509k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f510l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f511m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f512n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f513o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f514p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f515q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f516r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f517s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f518t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f519u;

        static {
            int iH = h(0, 0, 0, 0);
            f495w = iH;
            int iH2 = h(0, 0, 0, 3);
            f496x = iH2;
            f497y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f498z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f488A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f489B = new boolean[]{false, false, false, true, true, true, false};
            f490C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            f491D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f492E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f493F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i10, int i11, int i12) {
            return h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i10, int i11, int i12, int i13) {
            int i14;
            C1466a.c(i10, 0, 4);
            C1466a.c(i11, 0, 4);
            C1466a.c(i12, 0, 4);
            C1466a.c(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void a(char c10) {
            if (c10 != '\n') {
                this.f500b.append(c10);
                return;
            }
            this.f499a.add(d());
            this.f500b.clear();
            if (this.f513o != -1) {
                this.f513o = 0;
            }
            if (this.f514p != -1) {
                this.f514p = 0;
            }
            if (this.f515q != -1) {
                this.f515q = 0;
            }
            if (this.f517s != -1) {
                this.f517s = 0;
            }
            while (true) {
                if (this.f499a.size() < this.f508j && this.f499a.size() < 15) {
                    this.f519u = this.f499a.size();
                    return;
                }
                this.f499a.remove(0);
            }
        }

        public void b() {
            int length = this.f500b.length();
            if (length > 0) {
                this.f500b.delete(length - 1, length);
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: LoopRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: No SSA var for result arg: (r9 I:??) from 0x00ab: PHI (r9 I:??) = (r9v7 boolean) binds: [B:42:0x00aa] A[DONT_GENERATE, DONT_INLINE, REMOVE]
            	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
            	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
            	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:517)
            	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:96)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:134)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.processIfRequested(IfRegionVisitor.java:36)
            	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:56)
            */
        public B1.c.a c() {
            /*
                r12 = this;
                boolean r0 = r12.j()
                if (r0 == 0) goto L8
                r12 = 0
                return r12
            L8:
                android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
                r1.<init>()
                r0 = 0
                r2 = r0
            Lf:
                java.util.List<android.text.SpannableString> r3 = r12.f499a
                int r3 = r3.size()
                if (r2 >= r3) goto L2a
                java.util.List<android.text.SpannableString> r3 = r12.f499a
                java.lang.Object r3 = r3.get(r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                r1.append(r3)
                r3 = 10
                r1.append(r3)
                int r2 = r2 + 1
                goto Lf
            L2a:
                android.text.SpannableString r2 = r12.d()
                r1.append(r2)
                int r2 = r12.f509k
                r3 = 2
                r4 = 3
                r5 = 1
                if (r2 == 0) goto L5e
                if (r2 == r5) goto L5b
                if (r2 == r3) goto L58
                if (r2 != r4) goto L3f
                goto L5e
            L3f:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Unexpected justification value: "
                r1.append(r2)
                int r12 = r12.f509k
                r1.append(r12)
                java.lang.String r12 = r1.toString()
                r0.<init>(r12)
                throw r0
            L58:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
                goto L60
            L5b:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
                goto L60
            L5e:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            L60:
                boolean r6 = r12.f504f
                if (r6 == 0) goto L6f
                int r6 = r12.f506h
                float r6 = (float) r6
                r7 = 1120272384(0x42c60000, float:99.0)
                float r6 = r6 / r7
                int r8 = r12.f505g
                float r8 = (float) r8
                float r8 = r8 / r7
                goto L7c
            L6f:
                int r6 = r12.f506h
                float r6 = (float) r6
                r7 = 1129381888(0x43510000, float:209.0)
                float r6 = r6 / r7
                int r7 = r12.f505g
                float r7 = (float) r7
                r8 = 1116995584(0x42940000, float:74.0)
                float r8 = r7 / r8
            L7c:
                r7 = 1063675494(0x3f666666, float:0.9)
                float r6 = r6 * r7
                r9 = 1028443341(0x3d4ccccd, float:0.05)
                float r6 = r6 + r9
                float r8 = r8 * r7
                float r8 = r8 + r9
                int r7 = r12.f507i
                int r9 = r7 / 3
                if (r9 != 0) goto L8f
                r9 = r5
                r5 = r0
                goto L97
            L8f:
                int r9 = r7 / 3
                if (r9 != r5) goto L95
                r9 = r5
                goto L97
            L95:
                r9 = r5
                r5 = r3
            L97:
                int r10 = r7 % 3
                if (r10 != 0) goto L9d
                r7 = r0
                goto La3
            L9d:
                int r7 = r7 % r4
                if (r7 != r9) goto La2
                r7 = r9
                goto La3
            La2:
                r7 = r3
            La3:
                int r3 = r12.f512n
                int r4 = B1.c.b.f495w
                if (r3 == r4) goto Laa
                goto Lab
            Laa:
                r9 = r0
            Lab:
                B1.c$a r0 = new B1.c$a
                int r10 = r12.f512n
                int r11 = r12.f503e
                r4 = 0
                r3 = r8
                r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: B1.c.b.c():B1.c$a");
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f500b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f513o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f513o, length, 33);
                }
                if (this.f514p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f514p, length, 33);
                }
                if (this.f515q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f516r), this.f515q, length, 33);
                }
                if (this.f517s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f518t), this.f517s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f499a.clear();
            this.f500b.clear();
            this.f513o = -1;
            this.f514p = -1;
            this.f515q = -1;
            this.f517s = -1;
            this.f519u = 0;
        }

        public void f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f501c = true;
            this.f502d = z10;
            this.f503e = i10;
            this.f504f = z11;
            this.f505g = i11;
            this.f506h = i12;
            this.f507i = i14;
            int i17 = i13 + 1;
            if (this.f508j != i17) {
                this.f508j = i17;
                while (true) {
                    if (this.f499a.size() < this.f508j && this.f499a.size() < 15) {
                        break;
                    } else {
                        this.f499a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f510l != i15) {
                this.f510l = i15;
                int i18 = i15 - 1;
                q(f490C[i18], f496x, f489B[i18], 0, f498z[i18], f488A[i18], f497y[i18]);
            }
            if (i16 == 0 || this.f511m == i16) {
                return;
            }
            this.f511m = i16;
            int i19 = i16 - 1;
            m(0, 1, 1, false, false, f492E[i19], f491D[i19]);
            n(f494v, f493F[i19], f495w);
        }

        public boolean i() {
            return this.f501c;
        }

        public boolean j() {
            if (i()) {
                return this.f499a.isEmpty() && this.f500b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.f502d;
        }

        public void l() {
            e();
            this.f501c = false;
            this.f502d = false;
            this.f503e = 4;
            this.f504f = false;
            this.f505g = 0;
            this.f506h = 0;
            this.f507i = 0;
            this.f508j = 15;
            this.f509k = 0;
            this.f510l = 0;
            this.f511m = 0;
            int i10 = f495w;
            this.f512n = i10;
            this.f516r = f494v;
            this.f518t = i10;
        }

        public void m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f513o != -1) {
                if (!z10) {
                    this.f500b.setSpan(new StyleSpan(2), this.f513o, this.f500b.length(), 33);
                    this.f513o = -1;
                }
            } else if (z10) {
                this.f513o = this.f500b.length();
            }
            if (this.f514p == -1) {
                if (z11) {
                    this.f514p = this.f500b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f500b.setSpan(new UnderlineSpan(), this.f514p, this.f500b.length(), 33);
                this.f514p = -1;
            }
        }

        public void n(int i10, int i11, int i12) {
            if (this.f515q != -1 && this.f516r != i10) {
                this.f500b.setSpan(new ForegroundColorSpan(this.f516r), this.f515q, this.f500b.length(), 33);
            }
            if (i10 != f494v) {
                this.f515q = this.f500b.length();
                this.f516r = i10;
            }
            if (this.f517s != -1 && this.f518t != i11) {
                this.f500b.setSpan(new BackgroundColorSpan(this.f518t), this.f517s, this.f500b.length(), 33);
            }
            if (i11 != f495w) {
                this.f517s = this.f500b.length();
                this.f518t = i11;
            }
        }

        public void o(int i10, int i11) {
            if (this.f519u != i10) {
                a('\n');
            }
            this.f519u = i10;
        }

        public void p(boolean z10) {
            this.f502d = z10;
        }

        public void q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f512n = i10;
            this.f509k = i15;
        }
    }

    /* JADX INFO: renamed from: B1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class C0009c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f523d = 0;

        public C0009c(int i10, int i11) {
            this.f520a = i10;
            this.f521b = i11;
            this.f522c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, List<byte[]> list) {
        this.f478l = i10 == -1 ? 1 : i10;
        this.f477k = list != null && C1469d.f(list);
        this.f479m = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f479m[i11] = new b();
        }
        this.f480n = this.f479m[0];
    }

    private void A(int i10) {
        if (i10 == 32) {
            this.f480n.a(' ');
            return;
        }
        if (i10 == 33) {
            this.f480n.a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f480n.a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f480n.a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f480n.a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f480n.a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f480n.a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f480n.a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f480n.a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f480n.a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f480n.a((char) 9608);
                break;
            case 49:
                this.f480n.a((char) 8216);
                break;
            case 50:
                this.f480n.a((char) 8217);
                break;
            case 51:
                this.f480n.a((char) 8220);
                break;
            case 52:
                this.f480n.a((char) 8221);
                break;
            case 53:
                this.f480n.a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f480n.a((char) 8539);
                        break;
                    case 119:
                        this.f480n.a((char) 8540);
                        break;
                    case 120:
                        this.f480n.a((char) 8541);
                        break;
                    case 121:
                        this.f480n.a((char) 8542);
                        break;
                    case 122:
                        this.f480n.a((char) 9474);
                        break;
                    case 123:
                        this.f480n.a((char) 9488);
                        break;
                    case 124:
                        this.f480n.a((char) 9492);
                        break;
                    case 125:
                        this.f480n.a((char) 9472);
                        break;
                    case 126:
                        this.f480n.a((char) 9496);
                        break;
                    case 127:
                        this.f480n.a((char) 9484);
                        break;
                    default:
                        m.h("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }

    private void B(int i10) {
        if (i10 == 160) {
            this.f480n.a((char) 13252);
            return;
        }
        m.h("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f480n.a('_');
    }

    private void C() {
        this.f480n.m(this.f475i.h(4), this.f475i.h(2), this.f475i.h(2), this.f475i.g(), this.f475i.g(), this.f475i.h(3), this.f475i.h(3));
    }

    private void D() {
        int iH = b.h(this.f475i.h(2), this.f475i.h(2), this.f475i.h(2), this.f475i.h(2));
        int iH2 = b.h(this.f475i.h(2), this.f475i.h(2), this.f475i.h(2), this.f475i.h(2));
        this.f475i.r(2);
        this.f480n.n(iH, iH2, b.g(this.f475i.h(2), this.f475i.h(2), this.f475i.h(2)));
    }

    private void E() {
        this.f475i.r(4);
        int iH = this.f475i.h(4);
        this.f475i.r(2);
        this.f480n.o(iH, this.f475i.h(6));
    }

    private void F() {
        int iH = b.h(this.f475i.h(2), this.f475i.h(2), this.f475i.h(2), this.f475i.h(2));
        int iH2 = this.f475i.h(2);
        int iG = b.g(this.f475i.h(2), this.f475i.h(2), this.f475i.h(2));
        if (this.f475i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f475i.g();
        int iH3 = this.f475i.h(2);
        int iH4 = this.f475i.h(2);
        int iH5 = this.f475i.h(2);
        this.f475i.r(8);
        this.f480n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    private void G() {
        C0009c c0009c = this.f483q;
        if (c0009c.f523d != (c0009c.f521b * 2) - 1) {
            m.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f483q.f521b * 2) - 1) + ", but current index is " + this.f483q.f523d + " (sequence number " + this.f483q.f520a + ");");
        }
        u uVar = this.f475i;
        C0009c c0009c2 = this.f483q;
        uVar.o(c0009c2.f522c, c0009c2.f523d);
        boolean z10 = false;
        while (this.f475i.b() > 0) {
            int iH = this.f475i.h(3);
            int iH2 = this.f475i.h(5);
            if (iH == 7) {
                this.f475i.r(2);
                iH = this.f475i.h(6);
                if (iH < 7) {
                    m.h("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                m.h("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            if (iH != this.f478l) {
                this.f475i.s(iH2);
            } else {
                int iE = this.f475i.e() + (iH2 * 8);
                while (this.f475i.e() < iE) {
                    int iH3 = this.f475i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f475i.h(8);
                        if (iH4 <= 31) {
                            v(iH4);
                        } else {
                            if (iH4 <= 127) {
                                A(iH4);
                            } else if (iH4 <= 159) {
                                w(iH4);
                            } else if (iH4 <= 255) {
                                B(iH4);
                            } else {
                                m.h("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z10 = true;
                        }
                    } else if (iH3 <= 31) {
                        t(iH3);
                    } else {
                        if (iH3 <= 127) {
                            y(iH3);
                        } else if (iH3 <= 159) {
                            u(iH3);
                        } else if (iH3 <= 255) {
                            z(iH3);
                        } else {
                            m.h("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f481o = s();
        }
    }

    private void H() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f479m[i10].l();
        }
    }

    private void r() {
        if (this.f483q == null) {
            return;
        }
        G();
        this.f483q = null;
    }

    private List<L0.a> s() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f479m[i10].j() && this.f479m[i10].k() && (aVarC = this.f479m[i10].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f485c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f486a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void t(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f481o = s();
                return;
            }
            if (i10 == 8) {
                this.f480n.b();
                return;
            }
            switch (i10) {
                case 12:
                    H();
                    break;
                case 13:
                    this.f480n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        m.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f475i.r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        m.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f475i.r(16);
                    } else {
                        m.h("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void u(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 - 128;
                if (this.f484r != i12) {
                    this.f484r = i12;
                    this.f480n = this.f479m[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f475i.g()) {
                        this.f479m[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f475i.g()) {
                        this.f479m[8 - i13].p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f475i.g()) {
                        this.f479m[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f475i.g()) {
                        b bVar = this.f479m[8 - i14];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f475i.g()) {
                        this.f479m[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f475i.r(8);
                break;
            case 142:
                break;
            case 143:
                H();
                break;
            case 144:
                if (this.f480n.i()) {
                    C();
                } else {
                    this.f475i.r(16);
                }
                break;
            case 145:
                if (this.f480n.i()) {
                    D();
                } else {
                    this.f475i.r(24);
                }
                break;
            case 146:
                if (this.f480n.i()) {
                    E();
                } else {
                    this.f475i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                m.h("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f480n.i()) {
                    F();
                } else {
                    this.f475i.r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                x(i15);
                if (this.f484r != i15) {
                    this.f484r = i15;
                    this.f480n = this.f479m[i15];
                }
                break;
        }
    }

    private void v(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f475i.r(8);
        } else if (i10 <= 23) {
            this.f475i.r(16);
        } else if (i10 <= 31) {
            this.f475i.r(24);
        }
    }

    private void w(int i10) {
        if (i10 <= 135) {
            this.f475i.r(32);
            return;
        }
        if (i10 <= 143) {
            this.f475i.r(40);
        } else if (i10 <= 159) {
            this.f475i.r(2);
            this.f475i.r(this.f475i.h(6) * 8);
        }
    }

    private void x(int i10) {
        b bVar = this.f479m[i10];
        this.f475i.r(2);
        boolean zG = this.f475i.g();
        this.f475i.r(2);
        int iH = this.f475i.h(3);
        boolean zG2 = this.f475i.g();
        int iH2 = this.f475i.h(7);
        int iH3 = this.f475i.h(8);
        int iH4 = this.f475i.h(4);
        int iH5 = this.f475i.h(4);
        this.f475i.r(2);
        this.f475i.r(6);
        this.f475i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f475i.h(3), this.f475i.h(3));
    }

    private void y(int i10) {
        if (i10 == 127) {
            this.f480n.a((char) 9835);
        } else {
            this.f480n.a((char) (i10 & 255));
        }
    }

    private void z(int i10) {
        this.f480n.a((char) (i10 & 255));
    }

    @Override // B1.e, P0.d
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // B1.e, A1.l
    public /* bridge */ /* synthetic */ void c(long j10) {
        super.c(j10);
    }

    @Override // B1.e, P0.d
    public void flush() {
        super.flush();
        this.f481o = null;
        this.f482p = null;
        this.f484r = 0;
        this.f480n = this.f479m[0];
        H();
        this.f483q = null;
    }

    @Override // B1.e
    protected k h() {
        List<L0.a> list = this.f481o;
        this.f482p = list;
        return new f((List) C1466a.e(list));
    }

    @Override // B1.e
    protected void i(o oVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(oVar.f19318d);
        this.f474h.S(byteBuffer.array(), byteBuffer.limit());
        while (this.f474h.a() >= 3) {
            int iH = this.f474h.H();
            int i10 = iH & 3;
            boolean z10 = (iH & 4) == 4;
            byte bH = (byte) this.f474h.H();
            byte bH2 = (byte) this.f474h.H();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        r();
                        int i11 = (bH & 192) >> 6;
                        int i12 = this.f476j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            H();
                            m.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f476j + " current=" + i11);
                        }
                        this.f476j = i11;
                        int i13 = bH & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        C0009c c0009c = new C0009c(i11, i13);
                        this.f483q = c0009c;
                        byte[] bArr = c0009c.f522c;
                        int i14 = c0009c.f523d;
                        c0009c.f523d = i14 + 1;
                        bArr[i14] = bH2;
                    } else {
                        C1466a.a(i10 == 2);
                        C0009c c0009c2 = this.f483q;
                        if (c0009c2 == null) {
                            m.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0009c2.f522c;
                            int i15 = c0009c2.f523d;
                            int i16 = i15 + 1;
                            c0009c2.f523d = i16;
                            bArr2[i15] = bH;
                            c0009c2.f523d = i15 + 2;
                            bArr2[i16] = bH2;
                        }
                    }
                    C0009c c0009c3 = this.f483q;
                    if (c0009c3.f523d == (c0009c3.f521b * 2) - 1) {
                        r();
                    }
                }
            }
        }
    }

    @Override // B1.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o f() throws SubtitleDecoderException {
        return super.f();
    }

    @Override // B1.e
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ p b() throws SubtitleDecoderException {
        return super.b();
    }

    @Override // B1.e
    protected boolean n() {
        return this.f481o != this.f482p;
    }

    @Override // B1.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) throws SubtitleDecoderException {
        super.d(oVar);
    }
}
