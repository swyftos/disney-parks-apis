package c8;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import b8.k;
import b8.q;
import com.baidu.mapapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import z5.d0;
import z5.e0;
import z5.j;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends e {
    private final e0 h = new e0();
    private final d0 i = new d0();
    private int j = -1;
    private final boolean k;
    private final int l;
    private final b[] m;
    private b n;
    private List<y5.a> o;
    private List<y5.a> p;
    private C0067c q;
    private int r;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private static final Comparator<a> c = new Comparator() { // from class: c8.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((c.a) obj2).b, ((c.a) obj).b);
            }
        };
        public final y5.a a;
        public final int b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            y5.a.b bVarN = new y5.a.b().o(charSequence).p(alignment).h(f, i).i(i2).k(f2).l(i3).n(f3);
            if (z) {
                bVarN.s(i4);
            }
            this.a = bVarN.a();
            this.b = i5;
        }
    }

    private static final class b {
        private static final int[] A;
        private static final boolean[] B;
        private static final int[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;
        public static final int v = h(2, 2, 2, 0);
        public static final int w;
        public static final int x;
        private static final int[] y;
        private static final int[] z;
        private final List<SpannableString> a = new ArrayList();
        private final SpannableStringBuilder b = new SpannableStringBuilder();
        private boolean c;
        private boolean d;
        private int e;
        private boolean f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private int s;
        private int t;
        private int u;

        static {
            int iH = h(0, 0, 0, 0);
            w = iH;
            int iH2 = h(0, 0, 0, 3);
            x = iH2;
            y = new int[]{0, 0, 0, 0, 0, 2, 0};
            z = new int[]{0, 0, 0, 0, 0, 0, 2};
            A = new int[]{3, 3, 3, 3, 3, 3, 1};
            B = new boolean[]{false, false, false, true, true, true, false};
            C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            D = new int[]{0, 1, 2, 3, 4, 3, 4};
            E = new int[]{0, 0, 0, 0, 0, 3, 3};
            F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i, int i2, int i3) {
            return h(i, i2, i3, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i, int i2, int i3, int i4) {
            int i5;
            p.q(i, 4);
            p.q(i2, 4);
            p.q(i3, 4);
            p.q(i4, 4);
            if (i4 == 0 || i4 == 1) {
                i5 = 255;
            } else if (i4 == 2) {
                i5 = 127;
            } else if (i4 != 3) {
                i5 = 255;
            } else {
                i5 = 0;
            }
            return Color.argb(i5, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0);
        }

        public void a(char c) {
            if (c != '\n') {
                this.b.append(c);
                return;
            }
            this.a.add(d());
            this.b.clear();
            if (this.o != -1) {
                this.o = 0;
            }
            if (this.p != -1) {
                this.p = 0;
            }
            if (this.q != -1) {
                this.q = 0;
            }
            if (this.s != -1) {
                this.s = 0;
            }
            while (true) {
                if (this.a.size() < this.j && this.a.size() < 15) {
                    this.u = this.a.size();
                    return;
                }
                this.a.remove(0);
            }
        }

        public void b() {
            int length = this.b.length();
            if (length > 0) {
                this.b.delete(length - 1, length);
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
        public c8.c.a c() {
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
                java.util.List<android.text.SpannableString> r3 = r12.a
                int r3 = r3.size()
                if (r2 >= r3) goto L2a
                java.util.List<android.text.SpannableString> r3 = r12.a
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
                int r2 = r12.k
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
                int r12 = r12.k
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
                boolean r6 = r12.f
                if (r6 == 0) goto L6f
                int r6 = r12.h
                float r6 = (float) r6
                r7 = 1120272384(0x42c60000, float:99.0)
                float r6 = r6 / r7
                int r8 = r12.g
                float r8 = (float) r8
                float r8 = r8 / r7
                goto L7c
            L6f:
                int r6 = r12.h
                float r6 = (float) r6
                r7 = 1129381888(0x43510000, float:209.0)
                float r6 = r6 / r7
                int r7 = r12.g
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
                int r7 = r12.i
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
                int r3 = r12.n
                int r4 = c8.c.b.w
                if (r3 == r4) goto Laa
                goto Lab
            Laa:
                r9 = r0
            Lab:
                c8.c$a r0 = new c8.c$a
                int r10 = r12.n
                int r11 = r12.e
                r4 = 0
                r3 = r8
                r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: c8.c.b.c():c8.c$a");
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.o, length, 33);
                }
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.r), this.q, length, 33);
                }
                if (this.s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.t), this.s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.a.clear();
            this.b.clear();
            this.o = -1;
            this.p = -1;
            this.q = -1;
            this.s = -1;
            this.u = 0;
        }

        public void f(boolean z2, int i, boolean z3, int i2, int i3, int i4, int i5, int i10, int i11) {
            this.c = true;
            this.d = z2;
            this.e = i;
            this.f = z3;
            this.g = i2;
            this.h = i3;
            this.i = i5;
            int i12 = i4 + 1;
            if (this.j != i12) {
                this.j = i12;
                while (true) {
                    if (this.a.size() < this.j && this.a.size() < 15) {
                        break;
                    } else {
                        this.a.remove(0);
                    }
                }
            }
            if (i10 != 0 && this.l != i10) {
                this.l = i10;
                int i13 = i10 - 1;
                q(C[i13], x, B[i13], 0, z[i13], A[i13], y[i13]);
            }
            if (i11 == 0 || this.m == i11) {
                return;
            }
            this.m = i11;
            int i14 = i11 - 1;
            m(0, 1, 1, false, false, E[i14], D[i14]);
            n(v, F[i14], w);
        }

        public boolean i() {
            return this.c;
        }

        public boolean j() {
            if (i()) {
                return this.a.isEmpty() && this.b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.d;
        }

        public void l() {
            e();
            this.c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = 0;
            this.l = 0;
            this.m = 0;
            int i = w;
            this.n = i;
            this.r = v;
            this.t = i;
        }

        public void m(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.o != -1) {
                if (!z2) {
                    this.b.setSpan(new StyleSpan(2), this.o, this.b.length(), 33);
                    this.o = -1;
                }
            } else if (z2) {
                this.o = this.b.length();
            }
            if (this.p == -1) {
                if (z3) {
                    this.p = this.b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.b.setSpan(new UnderlineSpan(), this.p, this.b.length(), 33);
                this.p = -1;
            }
        }

        public void n(int i, int i2, int i3) {
            if (this.q != -1 && this.r != i) {
                this.b.setSpan(new ForegroundColorSpan(this.r), this.q, this.b.length(), 33);
            }
            if (i != v) {
                this.q = this.b.length();
                this.r = i;
            }
            if (this.s != -1 && this.t != i2) {
                this.b.setSpan(new BackgroundColorSpan(this.t), this.s, this.b.length(), 33);
            }
            if (i2 != w) {
                this.s = this.b.length();
                this.t = i2;
            }
        }

        public void o(int i, int i2) {
            if (this.u != i) {
                a('\n');
            }
            this.u = i;
        }

        public void p(boolean z2) {
            this.d = z2;
        }

        public void q(int i, int i2, boolean z2, int i3, int i4, int i5, int i10) {
            this.n = i;
            this.k = i10;
        }
    }

    /* JADX INFO: renamed from: c8.c$c, reason: collision with other inner class name */
    private static final class C0067c {
        public final int a;
        public final int b;
        public final byte[] c;
        int d = 0;

        public C0067c(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    public c(int i, List<byte[]> list) {
        this.l = i == -1 ? 1 : i;
        this.k = list != null && j.F(list);
        this.m = new b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.m[i2] = new b();
        }
        this.n = this.m[0];
    }

    private void A(int i) {
        if (i == 160) {
            this.n.a((char) 13252);
            return;
        }
        v.h("Cea708Decoder", "Invalid G3 character: " + i);
        this.n.a('_');
    }

    private void B() {
        this.n.m(this.i.h(4), this.i.h(2), this.i.h(2), this.i.g(), this.i.g(), this.i.h(3), this.i.h(3));
    }

    private void C() {
        int iH = b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        int iH2 = b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        this.i.r(2);
        this.n.n(iH, iH2, b.g(this.i.h(2), this.i.h(2), this.i.h(2)));
    }

    private void D() {
        this.i.r(4);
        int iH = this.i.h(4);
        this.i.r(2);
        this.n.o(iH, this.i.h(6));
    }

    private void E() {
        int iH = b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        int iH2 = this.i.h(2);
        int iG = b.g(this.i.h(2), this.i.h(2), this.i.h(2));
        if (this.i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.i.g();
        int iH3 = this.i.h(2);
        int iH4 = this.i.h(2);
        int iH5 = this.i.h(2);
        this.i.r(8);
        this.n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void F() {
        C0067c c0067c = this.q;
        if (c0067c.d != (c0067c.b * 2) - 1) {
            v.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.q.b * 2) - 1) + ", but current index is " + this.q.d + " (sequence number " + this.q.a + ");");
        }
        d0 d0Var = this.i;
        C0067c c0067c2 = this.q;
        d0Var.o(c0067c2.c, c0067c2.d);
        boolean z = false;
        while (this.i.b() > 0) {
            int iH = this.i.h(3);
            int iH2 = this.i.h(5);
            if (iH == 7) {
                this.i.r(2);
                iH = this.i.h(6);
                if (iH < 7) {
                    v.h("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                v.h("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            if (iH != this.l) {
                this.i.s(iH2);
            } else {
                int iE = this.i.e() + (iH2 * 8);
                while (this.i.e() < iE) {
                    int iH3 = this.i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.i.h(8);
                        if (iH4 <= 31) {
                            u(iH4);
                        } else {
                            if (iH4 <= 127) {
                                z(iH4);
                            } else if (iH4 <= 159) {
                                v(iH4);
                            } else if (iH4 <= 255) {
                                A(iH4);
                            } else {
                                v.h("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z = true;
                        }
                    } else if (iH3 <= 31) {
                        s(iH3);
                    } else {
                        if (iH3 <= 127) {
                            x(iH3);
                        } else if (iH3 <= 159) {
                            t(iH3);
                        } else if (iH3 <= 255) {
                            y(iH3);
                        } else {
                            v.h("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            this.o = r();
        }
    }

    private void G() {
        for (int i = 0; i < 8; i++) {
            this.m[i].l();
        }
    }

    private void q() {
        if (this.q == null) {
            return;
        }
        F();
        this.q = null;
    }

    private List<y5.a> r() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.m[i].j() && this.m[i].k() && (aVarC = this.m[i].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((a) arrayList.get(i2)).a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i) {
        if (i != 0) {
            if (i == 3) {
                this.o = r();
                return;
            }
            if (i == 8) {
                this.n.b();
                return;
            }
            switch (i) {
                case 12:
                    G();
                    break;
                case 13:
                    this.n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        v.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.i.r(8);
                    } else if (i >= 24 && i <= 31) {
                        v.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.i.r(16);
                    } else {
                        v.h("Cea708Decoder", "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void t(int i) {
        int i2 = 1;
        switch (i) {
            case BmTrackAnimation.TRACK_MOVE_FORWARD /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.r != i3) {
                    this.r = i3;
                    this.n = this.m[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].e();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.i.g()) {
                        this.m[8 - i4].p(true);
                    }
                }
                break;
            case 138:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].p(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.i.g()) {
                        b bVar = this.m[8 - i5];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].l();
                    }
                    i2++;
                }
                break;
            case 141:
                this.i.r(8);
                break;
            case 142:
                break;
            case 143:
                G();
                break;
            case 144:
                if (this.n.i()) {
                    B();
                } else {
                    this.i.r(16);
                }
                break;
            case 145:
                if (this.n.i()) {
                    C();
                } else {
                    this.i.r(24);
                }
                break;
            case 146:
                if (this.n.i()) {
                    D();
                } else {
                    this.i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                v.h("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.n.i()) {
                    E();
                } else {
                    this.i.r(32);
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
                int i10 = i - 152;
                w(i10);
                if (this.r != i10) {
                    this.r = i10;
                    this.n = this.m[i10];
                }
                break;
        }
    }

    private void u(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.i.r(8);
        } else if (i <= 23) {
            this.i.r(16);
        } else if (i <= 31) {
            this.i.r(24);
        }
    }

    private void v(int i) {
        if (i <= 135) {
            this.i.r(32);
            return;
        }
        if (i <= 143) {
            this.i.r(40);
        } else if (i <= 159) {
            this.i.r(2);
            this.i.r(this.i.h(6) * 8);
        }
    }

    private void w(int i) {
        b bVar = this.m[i];
        this.i.r(2);
        boolean zG = this.i.g();
        this.i.r(2);
        int iH = this.i.h(3);
        boolean zG2 = this.i.g();
        int iH2 = this.i.h(7);
        int iH3 = this.i.h(8);
        int iH4 = this.i.h(4);
        int iH5 = this.i.h(4);
        this.i.r(2);
        this.i.r(6);
        this.i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.i.h(3), this.i.h(3));
    }

    private void x(int i) {
        if (i == 127) {
            this.n.a((char) 9835);
        } else {
            this.n.a((char) (i & 255));
        }
    }

    private void y(int i) {
        this.n.a((char) (i & 255));
    }

    private void z(int i) {
        if (i == 32) {
            this.n.a(' ');
            return;
        }
        if (i == 33) {
            this.n.a((char) 160);
            return;
        }
        if (i == 37) {
            this.n.a((char) 8230);
            return;
        }
        if (i == 42) {
            this.n.a((char) 352);
            return;
        }
        if (i == 44) {
            this.n.a((char) 338);
            return;
        }
        if (i == 63) {
            this.n.a((char) 376);
            return;
        }
        if (i == 57) {
            this.n.a((char) 8482);
            return;
        }
        if (i == 58) {
            this.n.a((char) 353);
            return;
        }
        if (i == 60) {
            this.n.a((char) 339);
            return;
        }
        if (i == 61) {
            this.n.a((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.n.a((char) 9608);
                break;
            case UIMsg.k_event.V_WM_STREET_JUMP /* 49 */:
                this.n.a((char) 8216);
                break;
            case com.baidu.platform.comapi.UIMsg.MsgDefine.V_WM_BASEINDOORMAPMODE /* 50 */:
                this.n.a((char) 8217);
                break;
            case com.baidu.platform.comapi.UIMsg.MsgDefine.V_WM_LONGLINKNETSTATE /* 51 */:
                this.n.a((char) 8220);
                break;
            case 52:
                this.n.a((char) 8221);
                break;
            case 53:
                this.n.a((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.n.a((char) 8539);
                        break;
                    case 119:
                        this.n.a((char) 8540);
                        break;
                    case 120:
                        this.n.a((char) 8541);
                        break;
                    case 121:
                        this.n.a((char) 8542);
                        break;
                    case 122:
                        this.n.a((char) 9474);
                        break;
                    case 123:
                        this.n.a((char) 9488);
                        break;
                    case 124:
                        this.n.a((char) 9492);
                        break;
                    case 125:
                        this.n.a((char) 9472);
                        break;
                    case 126:
                        this.n.a((char) 9496);
                        break;
                    case 127:
                        this.n.a((char) 9484);
                        break;
                    default:
                        v.h("Cea708Decoder", "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }

    @Override // c8.e, b8.l
    public /* bridge */ /* synthetic */ void f(long j) {
        super.f(j);
    }

    @Override // c8.e
    public void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        this.r = 0;
        this.n = this.m[0];
        G();
        this.q = null;
    }

    @Override // c8.e
    protected k g() {
        List<y5.a> list = this.o;
        this.p = list;
        return new f((List) p.s(list));
    }

    public String getName() {
        return "Cea708Decoder";
    }

    @Override // c8.e
    protected void h(b8.p pVar) {
        ByteBuffer byteBuffer = (ByteBuffer) p.s(((e6.f) pVar).d);
        this.h.d0(byteBuffer.array(), byteBuffer.limit());
        while (this.h.a() >= 3) {
            int iQ = this.h.Q();
            int i = iQ & 3;
            boolean z = (iQ & 4) == 4;
            byte bQ = (byte) this.h.Q();
            byte bQ2 = (byte) this.h.Q();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        q();
                        int i2 = (bQ & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            G();
                            v.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bQ & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        C0067c c0067c = new C0067c(i2, i4);
                        this.q = c0067c;
                        byte[] bArr = c0067c.c;
                        int i5 = c0067c.d;
                        c0067c.d = i5 + 1;
                        bArr[i5] = bQ2;
                    } else {
                        p.d(i == 2);
                        C0067c c0067c2 = this.q;
                        if (c0067c2 == null) {
                            v.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0067c2.c;
                            int i10 = c0067c2.d;
                            int i11 = i10 + 1;
                            c0067c2.d = i11;
                            bArr2[i10] = bQ;
                            c0067c2.d = i10 + 2;
                            bArr2[i11] = bQ2;
                        }
                    }
                    C0067c c0067c3 = this.q;
                    if (c0067c3.d == (c0067c3.b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ b8.p d() {
        return super.d();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ q a() {
        return super.a();
    }

    @Override // c8.e
    protected boolean m() {
        return this.o != this.p;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // c8.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void b(b8.p pVar) {
        super.b(pVar);
    }

    @Override // c8.e
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
