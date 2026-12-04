package C1;

import B1.k;
import B1.o;
import B1.p;
import N0.C0574a;
import N0.C0577d;
import N0.m;
import N0.u;
import N0.v;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f314h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f315i = new u();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f316j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b[] f319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<M0.a> f321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<M0.a> f322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0004c f323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f324r;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f325c = new Comparator() { // from class: C1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((c.a) obj2).f327b, ((c.a) obj).f327b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M0.a f326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f327b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f5, int i5, int i6, float f6, int i7, float f7, boolean z4, int i8, int i9) {
            M0.a.b bVarN = new M0.a.b().o(charSequence).p(alignment).h(f5, i5).i(i6).k(f6).l(i7).n(f7);
            if (z4) {
                bVarN.s(i8);
            }
            this.f326a = bVarN.a();
            this.f327b = i9;
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final int[] f328A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final boolean[] f329B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final int[] f330C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final int[] f331D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final int[] f332E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final int[] f333F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f334v = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f335w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f336x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f337y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f338z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f339a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f340b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f345g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f346h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f347i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f348j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f349k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f350l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f351m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f352n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f353o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f354p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f355q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f356r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f357s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f358t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f359u;

        static {
            int iH = h(0, 0, 0, 0);
            f335w = iH;
            int iH2 = h(0, 0, 0, 3);
            f336x = iH2;
            f337y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f338z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f328A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f329B = new boolean[]{false, false, false, true, true, true, false};
            f330C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            f331D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f332E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f333F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i5, int i6, int i7) {
            return h(i5, i6, i7, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i5, int i6, int i7, int i8) {
            int i9;
            C0574a.c(i5, 0, 4);
            C0574a.c(i6, 0, 4);
            C0574a.c(i7, 0, 4);
            C0574a.c(i8, 0, 4);
            if (i8 == 0 || i8 == 1) {
                i9 = 255;
            } else if (i8 == 2) {
                i9 = 127;
            } else if (i8 != 3) {
                i9 = 255;
            } else {
                i9 = 0;
            }
            return Color.argb(i9, i5 > 1 ? 255 : 0, i6 > 1 ? 255 : 0, i7 > 1 ? 255 : 0);
        }

        public void a(char c5) {
            if (c5 != '\n') {
                this.f340b.append(c5);
                return;
            }
            this.f339a.add(d());
            this.f340b.clear();
            if (this.f353o != -1) {
                this.f353o = 0;
            }
            if (this.f354p != -1) {
                this.f354p = 0;
            }
            if (this.f355q != -1) {
                this.f355q = 0;
            }
            if (this.f357s != -1) {
                this.f357s = 0;
            }
            while (true) {
                if (this.f339a.size() < this.f348j && this.f339a.size() < 15) {
                    this.f359u = this.f339a.size();
                    return;
                }
                this.f339a.remove(0);
            }
        }

        public void b() {
            int length = this.f340b.length();
            if (length > 0) {
                this.f340b.delete(length - 1, length);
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
        public C1.c.a c() {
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
                java.util.List<android.text.SpannableString> r3 = r12.f339a
                int r3 = r3.size()
                if (r2 >= r3) goto L2a
                java.util.List<android.text.SpannableString> r3 = r12.f339a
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
                int r2 = r12.f349k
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
                int r12 = r12.f349k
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
                boolean r6 = r12.f344f
                if (r6 == 0) goto L6f
                int r6 = r12.f346h
                float r6 = (float) r6
                r7 = 1120272384(0x42c60000, float:99.0)
                float r6 = r6 / r7
                int r8 = r12.f345g
                float r8 = (float) r8
                float r8 = r8 / r7
                goto L7c
            L6f:
                int r6 = r12.f346h
                float r6 = (float) r6
                r7 = 1129381888(0x43510000, float:209.0)
                float r6 = r6 / r7
                int r7 = r12.f345g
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
                int r7 = r12.f347i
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
                int r3 = r12.f352n
                int r4 = C1.c.b.f335w
                if (r3 == r4) goto Laa
                goto Lab
            Laa:
                r9 = r0
            Lab:
                C1.c$a r0 = new C1.c$a
                int r10 = r12.f352n
                int r11 = r12.f343e
                r4 = 0
                r3 = r8
                r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: C1.c.b.c():C1.c$a");
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f340b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f353o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f353o, length, 33);
                }
                if (this.f354p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f354p, length, 33);
                }
                if (this.f355q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f356r), this.f355q, length, 33);
                }
                if (this.f357s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f358t), this.f357s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f339a.clear();
            this.f340b.clear();
            this.f353o = -1;
            this.f354p = -1;
            this.f355q = -1;
            this.f357s = -1;
            this.f359u = 0;
        }

        public void f(boolean z4, int i5, boolean z5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f341c = true;
            this.f342d = z4;
            this.f343e = i5;
            this.f344f = z5;
            this.f345g = i6;
            this.f346h = i7;
            this.f347i = i9;
            int i12 = i8 + 1;
            if (this.f348j != i12) {
                this.f348j = i12;
                while (true) {
                    if (this.f339a.size() < this.f348j && this.f339a.size() < 15) {
                        break;
                    } else {
                        this.f339a.remove(0);
                    }
                }
            }
            if (i10 != 0 && this.f350l != i10) {
                this.f350l = i10;
                int i13 = i10 - 1;
                q(f330C[i13], f336x, f329B[i13], 0, f338z[i13], f328A[i13], f337y[i13]);
            }
            if (i11 == 0 || this.f351m == i11) {
                return;
            }
            this.f351m = i11;
            int i14 = i11 - 1;
            m(0, 1, 1, false, false, f332E[i14], f331D[i14]);
            n(f334v, f333F[i14], f335w);
        }

        public boolean i() {
            return this.f341c;
        }

        public boolean j() {
            if (i()) {
                return this.f339a.isEmpty() && this.f340b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.f342d;
        }

        public void l() {
            e();
            this.f341c = false;
            this.f342d = false;
            this.f343e = 4;
            this.f344f = false;
            this.f345g = 0;
            this.f346h = 0;
            this.f347i = 0;
            this.f348j = 15;
            this.f349k = 0;
            this.f350l = 0;
            this.f351m = 0;
            int i5 = f335w;
            this.f352n = i5;
            this.f356r = f334v;
            this.f358t = i5;
        }

        public void m(int i5, int i6, int i7, boolean z4, boolean z5, int i8, int i9) {
            if (this.f353o != -1) {
                if (!z4) {
                    this.f340b.setSpan(new StyleSpan(2), this.f353o, this.f340b.length(), 33);
                    this.f353o = -1;
                }
            } else if (z4) {
                this.f353o = this.f340b.length();
            }
            if (this.f354p == -1) {
                if (z5) {
                    this.f354p = this.f340b.length();
                }
            } else {
                if (z5) {
                    return;
                }
                this.f340b.setSpan(new UnderlineSpan(), this.f354p, this.f340b.length(), 33);
                this.f354p = -1;
            }
        }

        public void n(int i5, int i6, int i7) {
            if (this.f355q != -1 && this.f356r != i5) {
                this.f340b.setSpan(new ForegroundColorSpan(this.f356r), this.f355q, this.f340b.length(), 33);
            }
            if (i5 != f334v) {
                this.f355q = this.f340b.length();
                this.f356r = i5;
            }
            if (this.f357s != -1 && this.f358t != i6) {
                this.f340b.setSpan(new BackgroundColorSpan(this.f358t), this.f357s, this.f340b.length(), 33);
            }
            if (i6 != f335w) {
                this.f357s = this.f340b.length();
                this.f358t = i6;
            }
        }

        public void o(int i5, int i6) {
            if (this.f359u != i5) {
                a('\n');
            }
            this.f359u = i5;
        }

        public void p(boolean z4) {
            this.f342d = z4;
        }

        public void q(int i5, int i6, boolean z4, int i7, int i8, int i9, int i10) {
            this.f352n = i5;
            this.f349k = i10;
        }
    }

    /* JADX INFO: renamed from: C1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class C0004c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f363d = 0;

        public C0004c(int i5, int i6) {
            this.f360a = i5;
            this.f361b = i6;
            this.f362c = new byte[(i6 * 2) - 1];
        }
    }

    public c(int i5, List<byte[]> list) {
        this.f318l = i5 == -1 ? 1 : i5;
        this.f317k = list != null && C0577d.f(list);
        this.f319m = new b[8];
        for (int i6 = 0; i6 < 8; i6++) {
            this.f319m[i6] = new b();
        }
        this.f320n = this.f319m[0];
    }

    private void A(int i5) {
        if (i5 == 32) {
            this.f320n.a(' ');
            return;
        }
        if (i5 == 33) {
            this.f320n.a((char) 160);
            return;
        }
        if (i5 == 37) {
            this.f320n.a((char) 8230);
            return;
        }
        if (i5 == 42) {
            this.f320n.a((char) 352);
            return;
        }
        if (i5 == 44) {
            this.f320n.a((char) 338);
            return;
        }
        if (i5 == 63) {
            this.f320n.a((char) 376);
            return;
        }
        if (i5 == 57) {
            this.f320n.a((char) 8482);
            return;
        }
        if (i5 == 58) {
            this.f320n.a((char) 353);
            return;
        }
        if (i5 == 60) {
            this.f320n.a((char) 339);
            return;
        }
        if (i5 == 61) {
            this.f320n.a((char) 8480);
            return;
        }
        switch (i5) {
            case 48:
                this.f320n.a((char) 9608);
                break;
            case 49:
                this.f320n.a((char) 8216);
                break;
            case 50:
                this.f320n.a((char) 8217);
                break;
            case 51:
                this.f320n.a((char) 8220);
                break;
            case 52:
                this.f320n.a((char) 8221);
                break;
            case 53:
                this.f320n.a((char) 8226);
                break;
            default:
                switch (i5) {
                    case 118:
                        this.f320n.a((char) 8539);
                        break;
                    case 119:
                        this.f320n.a((char) 8540);
                        break;
                    case 120:
                        this.f320n.a((char) 8541);
                        break;
                    case 121:
                        this.f320n.a((char) 8542);
                        break;
                    case 122:
                        this.f320n.a((char) 9474);
                        break;
                    case 123:
                        this.f320n.a((char) 9488);
                        break;
                    case 124:
                        this.f320n.a((char) 9492);
                        break;
                    case 125:
                        this.f320n.a((char) 9472);
                        break;
                    case 126:
                        this.f320n.a((char) 9496);
                        break;
                    case 127:
                        this.f320n.a((char) 9484);
                        break;
                    default:
                        m.h("Cea708Decoder", "Invalid G2 character: " + i5);
                        break;
                }
                break;
        }
    }

    private void B(int i5) {
        if (i5 == 160) {
            this.f320n.a((char) 13252);
            return;
        }
        m.h("Cea708Decoder", "Invalid G3 character: " + i5);
        this.f320n.a('_');
    }

    private void C() {
        this.f320n.m(this.f315i.h(4), this.f315i.h(2), this.f315i.h(2), this.f315i.g(), this.f315i.g(), this.f315i.h(3), this.f315i.h(3));
    }

    private void D() {
        int iH = b.h(this.f315i.h(2), this.f315i.h(2), this.f315i.h(2), this.f315i.h(2));
        int iH2 = b.h(this.f315i.h(2), this.f315i.h(2), this.f315i.h(2), this.f315i.h(2));
        this.f315i.r(2);
        this.f320n.n(iH, iH2, b.g(this.f315i.h(2), this.f315i.h(2), this.f315i.h(2)));
    }

    private void E() {
        this.f315i.r(4);
        int iH = this.f315i.h(4);
        this.f315i.r(2);
        this.f320n.o(iH, this.f315i.h(6));
    }

    private void F() {
        int iH = b.h(this.f315i.h(2), this.f315i.h(2), this.f315i.h(2), this.f315i.h(2));
        int iH2 = this.f315i.h(2);
        int iG = b.g(this.f315i.h(2), this.f315i.h(2), this.f315i.h(2));
        if (this.f315i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f315i.g();
        int iH3 = this.f315i.h(2);
        int iH4 = this.f315i.h(2);
        int iH5 = this.f315i.h(2);
        this.f315i.r(8);
        this.f320n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    private void G() {
        C0004c c0004c = this.f323q;
        if (c0004c.f363d != (c0004c.f361b * 2) - 1) {
            m.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f323q.f361b * 2) - 1) + ", but current index is " + this.f323q.f363d + " (sequence number " + this.f323q.f360a + ");");
        }
        u uVar = this.f315i;
        C0004c c0004c2 = this.f323q;
        uVar.o(c0004c2.f362c, c0004c2.f363d);
        boolean z4 = false;
        while (this.f315i.b() > 0) {
            int iH = this.f315i.h(3);
            int iH2 = this.f315i.h(5);
            if (iH == 7) {
                this.f315i.r(2);
                iH = this.f315i.h(6);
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
            if (iH != this.f318l) {
                this.f315i.s(iH2);
            } else {
                int iE = this.f315i.e() + (iH2 * 8);
                while (this.f315i.e() < iE) {
                    int iH3 = this.f315i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f315i.h(8);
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
                            z4 = true;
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
                        z4 = true;
                    }
                }
            }
        }
        if (z4) {
            this.f321o = s();
        }
    }

    private void H() {
        for (int i5 = 0; i5 < 8; i5++) {
            this.f319m[i5].l();
        }
    }

    private void r() {
        if (this.f323q == null) {
            return;
        }
        G();
        this.f323q = null;
    }

    private List<M0.a> s() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < 8; i5++) {
            if (!this.f319m[i5].j() && this.f319m[i5].k() && (aVarC = this.f319m[i5].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f325c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            arrayList2.add(((a) arrayList.get(i6)).f326a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void t(int i5) {
        if (i5 != 0) {
            if (i5 == 3) {
                this.f321o = s();
                return;
            }
            if (i5 == 8) {
                this.f320n.b();
                return;
            }
            switch (i5) {
                case 12:
                    H();
                    break;
                case 13:
                    this.f320n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i5 >= 17 && i5 <= 23) {
                        m.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i5);
                        this.f315i.r(8);
                    } else if (i5 >= 24 && i5 <= 31) {
                        m.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i5);
                        this.f315i.r(16);
                    } else {
                        m.h("Cea708Decoder", "Invalid C0 command: " + i5);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void u(int i5) {
        int i6 = 1;
        switch (i5) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i7 = i5 - 128;
                if (this.f324r != i7) {
                    this.f324r = i7;
                    this.f320n = this.f319m[i7];
                }
                break;
            case 136:
                while (i6 <= 8) {
                    if (this.f315i.g()) {
                        this.f319m[8 - i6].e();
                    }
                    i6++;
                }
                break;
            case 137:
                for (int i8 = 1; i8 <= 8; i8++) {
                    if (this.f315i.g()) {
                        this.f319m[8 - i8].p(true);
                    }
                }
                break;
            case 138:
                while (i6 <= 8) {
                    if (this.f315i.g()) {
                        this.f319m[8 - i6].p(false);
                    }
                    i6++;
                }
                break;
            case 139:
                for (int i9 = 1; i9 <= 8; i9++) {
                    if (this.f315i.g()) {
                        b bVar = this.f319m[8 - i9];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i6 <= 8) {
                    if (this.f315i.g()) {
                        this.f319m[8 - i6].l();
                    }
                    i6++;
                }
                break;
            case 141:
                this.f315i.r(8);
                break;
            case 142:
                break;
            case 143:
                H();
                break;
            case 144:
                if (this.f320n.i()) {
                    C();
                } else {
                    this.f315i.r(16);
                }
                break;
            case 145:
                if (this.f320n.i()) {
                    D();
                } else {
                    this.f315i.r(24);
                }
                break;
            case 146:
                if (this.f320n.i()) {
                    E();
                } else {
                    this.f315i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                m.h("Cea708Decoder", "Invalid C1 command: " + i5);
                break;
            case 151:
                if (this.f320n.i()) {
                    F();
                } else {
                    this.f315i.r(32);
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
                int i10 = i5 - 152;
                x(i10);
                if (this.f324r != i10) {
                    this.f324r = i10;
                    this.f320n = this.f319m[i10];
                }
                break;
        }
    }

    private void v(int i5) {
        if (i5 <= 7) {
            return;
        }
        if (i5 <= 15) {
            this.f315i.r(8);
        } else if (i5 <= 23) {
            this.f315i.r(16);
        } else if (i5 <= 31) {
            this.f315i.r(24);
        }
    }

    private void w(int i5) {
        if (i5 <= 135) {
            this.f315i.r(32);
            return;
        }
        if (i5 <= 143) {
            this.f315i.r(40);
        } else if (i5 <= 159) {
            this.f315i.r(2);
            this.f315i.r(this.f315i.h(6) * 8);
        }
    }

    private void x(int i5) {
        b bVar = this.f319m[i5];
        this.f315i.r(2);
        boolean zG = this.f315i.g();
        this.f315i.r(2);
        int iH = this.f315i.h(3);
        boolean zG2 = this.f315i.g();
        int iH2 = this.f315i.h(7);
        int iH3 = this.f315i.h(8);
        int iH4 = this.f315i.h(4);
        int iH5 = this.f315i.h(4);
        this.f315i.r(2);
        this.f315i.r(6);
        this.f315i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f315i.h(3), this.f315i.h(3));
    }

    private void y(int i5) {
        if (i5 == 127) {
            this.f320n.a((char) 9835);
        } else {
            this.f320n.a((char) (i5 & 255));
        }
    }

    private void z(int i5) {
        this.f320n.a((char) (i5 & 255));
    }

    @Override // C1.e, Q0.d
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // C1.e, B1.l
    public /* bridge */ /* synthetic */ void c(long j5) {
        super.c(j5);
    }

    @Override // C1.e, Q0.d
    public void flush() {
        super.flush();
        this.f321o = null;
        this.f322p = null;
        this.f324r = 0;
        this.f320n = this.f319m[0];
        H();
        this.f323q = null;
    }

    @Override // C1.e
    protected k h() {
        List<M0.a> list = this.f321o;
        this.f322p = list;
        return new f((List) C0574a.e(list));
    }

    @Override // C1.e
    protected void i(o oVar) {
        ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(oVar.f9966d);
        this.f314h.S(byteBuffer.array(), byteBuffer.limit());
        while (this.f314h.a() >= 3) {
            int iH = this.f314h.H();
            int i5 = iH & 3;
            boolean z4 = (iH & 4) == 4;
            byte bH = (byte) this.f314h.H();
            byte bH2 = (byte) this.f314h.H();
            if (i5 == 2 || i5 == 3) {
                if (z4) {
                    if (i5 == 3) {
                        r();
                        int i6 = (bH & 192) >> 6;
                        int i7 = this.f316j;
                        if (i7 != -1 && i6 != (i7 + 1) % 4) {
                            H();
                            m.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f316j + " current=" + i6);
                        }
                        this.f316j = i6;
                        int i8 = bH & 63;
                        if (i8 == 0) {
                            i8 = 64;
                        }
                        C0004c c0004c = new C0004c(i6, i8);
                        this.f323q = c0004c;
                        byte[] bArr = c0004c.f362c;
                        int i9 = c0004c.f363d;
                        c0004c.f363d = i9 + 1;
                        bArr[i9] = bH2;
                    } else {
                        C0574a.a(i5 == 2);
                        C0004c c0004c2 = this.f323q;
                        if (c0004c2 == null) {
                            m.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0004c2.f362c;
                            int i10 = c0004c2.f363d;
                            int i11 = i10 + 1;
                            c0004c2.f363d = i11;
                            bArr2[i10] = bH;
                            c0004c2.f363d = i10 + 2;
                            bArr2[i11] = bH2;
                        }
                    }
                    C0004c c0004c3 = this.f323q;
                    if (c0004c3.f363d == (c0004c3.f361b * 2) - 1) {
                        r();
                    }
                }
            }
        }
    }

    @Override // C1.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o f() throws SubtitleDecoderException {
        return super.f();
    }

    @Override // C1.e
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ p b() throws SubtitleDecoderException {
        return super.b();
    }

    @Override // C1.e
    protected boolean n() {
        return this.f321o != this.f322p;
    }

    @Override // C1.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) throws SubtitleDecoderException {
        super.d(oVar);
    }
}
