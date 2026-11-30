package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.core.impl.ImageFormatConstants;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.app.NotificationCompat;
import e4.j;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f6934h = {0, 4, 8};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SparseIntArray f6935i = new SparseIntArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f6936j = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6939c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6940d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f6941e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6942f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<Integer, a> f6943g = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f6945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6946c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0086c f6947d = new C0086c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f6948e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f6949f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f6950g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0085a f6951h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        static class C0085a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f6952a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f6953b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6954c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f6955d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f6956e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6957f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f6958g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f6959h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f6960i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f6961j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f6962k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f6963l = 0;

            C0085a() {
            }

            void a(int i6, float f6) {
                int i7 = this.f6957f;
                int[] iArr = this.f6955d;
                if (i7 >= iArr.length) {
                    this.f6955d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f6956e;
                    this.f6956e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f6955d;
                int i8 = this.f6957f;
                iArr2[i8] = i6;
                float[] fArr2 = this.f6956e;
                this.f6957f = i8 + 1;
                fArr2[i8] = f6;
            }

            void b(int i6, int i7) {
                int i8 = this.f6954c;
                int[] iArr = this.f6952a;
                if (i8 >= iArr.length) {
                    this.f6952a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f6953b;
                    this.f6953b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f6952a;
                int i9 = this.f6954c;
                iArr3[i9] = i6;
                int[] iArr4 = this.f6953b;
                this.f6954c = i9 + 1;
                iArr4[i9] = i7;
            }

            void c(int i6, String str) {
                int i7 = this.f6960i;
                int[] iArr = this.f6958g;
                if (i7 >= iArr.length) {
                    this.f6958g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f6959h;
                    this.f6959h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f6958g;
                int i8 = this.f6960i;
                iArr2[i8] = i6;
                String[] strArr2 = this.f6959h;
                this.f6960i = i8 + 1;
                strArr2[i8] = str;
            }

            void d(int i6, boolean z5) {
                int i7 = this.f6963l;
                int[] iArr = this.f6961j;
                if (i7 >= iArr.length) {
                    this.f6961j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f6962k;
                    this.f6962k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f6961j;
                int i8 = this.f6963l;
                iArr2[i8] = i6;
                boolean[] zArr2 = this.f6962k;
                this.f6963l = i8 + 1;
                zArr2[i8] = z5;
            }

            void e(a aVar) {
                for (int i6 = 0; i6 < this.f6954c; i6++) {
                    c.T(aVar, this.f6952a[i6], this.f6953b[i6]);
                }
                for (int i7 = 0; i7 < this.f6957f; i7++) {
                    c.S(aVar, this.f6955d[i7], this.f6956e[i7]);
                }
                for (int i8 = 0; i8 < this.f6960i; i8++) {
                    c.U(aVar, this.f6958g[i8], this.f6959h[i8]);
                }
                for (int i9 = 0; i9 < this.f6963l; i9++) {
                    c.V(aVar, this.f6961j[i9], this.f6962k[i9]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i6, ConstraintLayout.b bVar) {
            this.f6944a = i6;
            b bVar2 = this.f6948e;
            bVar2.f6983j = bVar.f6849e;
            bVar2.f6985k = bVar.f6851f;
            bVar2.f6987l = bVar.f6853g;
            bVar2.f6989m = bVar.f6855h;
            bVar2.f6991n = bVar.f6857i;
            bVar2.f6993o = bVar.f6859j;
            bVar2.f6995p = bVar.f6861k;
            bVar2.f6997q = bVar.f6863l;
            bVar2.f6999r = bVar.f6865m;
            bVar2.f7000s = bVar.f6867n;
            bVar2.f7001t = bVar.f6869o;
            bVar2.f7002u = bVar.f6877s;
            bVar2.f7003v = bVar.f6879t;
            bVar2.f7004w = bVar.f6881u;
            bVar2.f7005x = bVar.f6883v;
            bVar2.f7006y = bVar.G;
            bVar2.f7007z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f6871p;
            bVar2.C = bVar.f6873q;
            bVar2.D = bVar.f6875r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f6979h = bVar.f6845c;
            bVar2.f6975f = bVar.f6841a;
            bVar2.f6977g = bVar.f6843b;
            bVar2.f6971d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f6973e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f6992n0 = bVar.f6842a0;
            bVar2.f6994o0 = bVar.f6844b0;
            bVar2.Z = bVar.P;
            bVar2.f6966a0 = bVar.Q;
            bVar2.f6968b0 = bVar.T;
            bVar2.f6970c0 = bVar.U;
            bVar2.f6972d0 = bVar.R;
            bVar2.f6974e0 = bVar.S;
            bVar2.f6976f0 = bVar.V;
            bVar2.f6978g0 = bVar.W;
            bVar2.f6990m0 = bVar.f6846c0;
            bVar2.P = bVar.f6887x;
            bVar2.R = bVar.f6889z;
            bVar2.O = bVar.f6885w;
            bVar2.Q = bVar.f6888y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f6998q0 = bVar.f6848d0;
            bVar2.L = bVar.getMarginEnd();
            this.f6948e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i6, Constraints.a aVar) {
            g(i6, aVar);
            this.f6946c.f7026d = aVar.f6900x0;
            e eVar = this.f6949f;
            eVar.f7030b = aVar.A0;
            eVar.f7031c = aVar.B0;
            eVar.f7032d = aVar.C0;
            eVar.f7033e = aVar.D0;
            eVar.f7034f = aVar.E0;
            eVar.f7035g = aVar.F0;
            eVar.f7036h = aVar.G0;
            eVar.f7038j = aVar.H0;
            eVar.f7039k = aVar.I0;
            eVar.f7040l = aVar.J0;
            eVar.f7042n = aVar.f6902z0;
            eVar.f7041m = aVar.f6901y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i6, Constraints.a aVar) {
            h(i6, aVar);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f6948e;
                bVar.f6984j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f6980h0 = barrier.getType();
                this.f6948e.f6986k0 = barrier.getReferencedIds();
                this.f6948e.f6982i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0085a c0085a = this.f6951h;
            if (c0085a != null) {
                c0085a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.f6948e;
            bVar.f6849e = bVar2.f6983j;
            bVar.f6851f = bVar2.f6985k;
            bVar.f6853g = bVar2.f6987l;
            bVar.f6855h = bVar2.f6989m;
            bVar.f6857i = bVar2.f6991n;
            bVar.f6859j = bVar2.f6993o;
            bVar.f6861k = bVar2.f6995p;
            bVar.f6863l = bVar2.f6997q;
            bVar.f6865m = bVar2.f6999r;
            bVar.f6867n = bVar2.f7000s;
            bVar.f6869o = bVar2.f7001t;
            bVar.f6877s = bVar2.f7002u;
            bVar.f6879t = bVar2.f7003v;
            bVar.f6881u = bVar2.f7004w;
            bVar.f6883v = bVar2.f7005x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f6887x = bVar2.P;
            bVar.f6889z = bVar2.R;
            bVar.G = bVar2.f7006y;
            bVar.H = bVar2.f7007z;
            bVar.f6871p = bVar2.B;
            bVar.f6873q = bVar2.C;
            bVar.f6875r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f6842a0 = bVar2.f6992n0;
            bVar.f6844b0 = bVar2.f6994o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f6966a0;
            bVar.T = bVar2.f6968b0;
            bVar.U = bVar2.f6970c0;
            bVar.R = bVar2.f6972d0;
            bVar.S = bVar2.f6974e0;
            bVar.V = bVar2.f6976f0;
            bVar.W = bVar2.f6978g0;
            bVar.Z = bVar2.G;
            bVar.f6845c = bVar2.f6979h;
            bVar.f6841a = bVar2.f6975f;
            bVar.f6843b = bVar2.f6977g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f6971d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f6973e;
            String str = bVar2.f6990m0;
            if (str != null) {
                bVar.f6846c0 = str;
            }
            bVar.f6848d0 = bVar2.f6998q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f6948e.L);
            bVar.b();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f6948e.a(this.f6948e);
            aVar.f6947d.a(this.f6947d);
            aVar.f6946c.a(this.f6946c);
            aVar.f6949f.a(this.f6949f);
            aVar.f6944a = this.f6944a;
            aVar.f6951h = this.f6951h;
            return aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f6964r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6973e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f6986k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f6988l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f6990m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6965a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6967b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6969c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6975f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6977g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6979h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6981i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6983j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6985k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6987l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6989m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f6991n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6993o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6995p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f6997q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f6999r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f7000s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7001t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f7002u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f7003v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f7004w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f7005x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f7006y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f7007z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = androidx.customview.widget.a.INVALID_ID;
        public int P = androidx.customview.widget.a.INVALID_ID;
        public int Q = androidx.customview.widget.a.INVALID_ID;
        public int R = androidx.customview.widget.a.INVALID_ID;
        public int S = androidx.customview.widget.a.INVALID_ID;
        public int T = androidx.customview.widget.a.INVALID_ID;
        public int U = androidx.customview.widget.a.INVALID_ID;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f6966a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f6968b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f6970c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f6972d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f6974e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f6976f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f6978g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f6980h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f6982i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f6984j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f6992n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f6994o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f6996p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f6998q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6964r0 = sparseIntArray;
            sparseIntArray.append(f.Layout_layout_constraintLeft_toLeftOf, 24);
            f6964r0.append(f.Layout_layout_constraintLeft_toRightOf, 25);
            f6964r0.append(f.Layout_layout_constraintRight_toLeftOf, 28);
            f6964r0.append(f.Layout_layout_constraintRight_toRightOf, 29);
            f6964r0.append(f.Layout_layout_constraintTop_toTopOf, 35);
            f6964r0.append(f.Layout_layout_constraintTop_toBottomOf, 34);
            f6964r0.append(f.Layout_layout_constraintBottom_toTopOf, 4);
            f6964r0.append(f.Layout_layout_constraintBottom_toBottomOf, 3);
            f6964r0.append(f.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f6964r0.append(f.Layout_layout_editor_absoluteX, 6);
            f6964r0.append(f.Layout_layout_editor_absoluteY, 7);
            f6964r0.append(f.Layout_layout_constraintGuide_begin, 17);
            f6964r0.append(f.Layout_layout_constraintGuide_end, 18);
            f6964r0.append(f.Layout_layout_constraintGuide_percent, 19);
            f6964r0.append(f.Layout_guidelineUseRtl, 90);
            f6964r0.append(f.Layout_android_orientation, 26);
            f6964r0.append(f.Layout_layout_constraintStart_toEndOf, 31);
            f6964r0.append(f.Layout_layout_constraintStart_toStartOf, 32);
            f6964r0.append(f.Layout_layout_constraintEnd_toStartOf, 10);
            f6964r0.append(f.Layout_layout_constraintEnd_toEndOf, 9);
            f6964r0.append(f.Layout_layout_goneMarginLeft, 13);
            f6964r0.append(f.Layout_layout_goneMarginTop, 16);
            f6964r0.append(f.Layout_layout_goneMarginRight, 14);
            f6964r0.append(f.Layout_layout_goneMarginBottom, 11);
            f6964r0.append(f.Layout_layout_goneMarginStart, 15);
            f6964r0.append(f.Layout_layout_goneMarginEnd, 12);
            f6964r0.append(f.Layout_layout_constraintVertical_weight, 38);
            f6964r0.append(f.Layout_layout_constraintHorizontal_weight, 37);
            f6964r0.append(f.Layout_layout_constraintHorizontal_chainStyle, 39);
            f6964r0.append(f.Layout_layout_constraintVertical_chainStyle, 40);
            f6964r0.append(f.Layout_layout_constraintHorizontal_bias, 20);
            f6964r0.append(f.Layout_layout_constraintVertical_bias, 36);
            f6964r0.append(f.Layout_layout_constraintDimensionRatio, 5);
            f6964r0.append(f.Layout_layout_constraintLeft_creator, 91);
            f6964r0.append(f.Layout_layout_constraintTop_creator, 91);
            f6964r0.append(f.Layout_layout_constraintRight_creator, 91);
            f6964r0.append(f.Layout_layout_constraintBottom_creator, 91);
            f6964r0.append(f.Layout_layout_constraintBaseline_creator, 91);
            f6964r0.append(f.Layout_android_layout_marginLeft, 23);
            f6964r0.append(f.Layout_android_layout_marginRight, 27);
            f6964r0.append(f.Layout_android_layout_marginStart, 30);
            f6964r0.append(f.Layout_android_layout_marginEnd, 8);
            f6964r0.append(f.Layout_android_layout_marginTop, 33);
            f6964r0.append(f.Layout_android_layout_marginBottom, 2);
            f6964r0.append(f.Layout_android_layout_width, 22);
            f6964r0.append(f.Layout_android_layout_height, 21);
            f6964r0.append(f.Layout_layout_constraintWidth, 41);
            f6964r0.append(f.Layout_layout_constraintHeight, 42);
            f6964r0.append(f.Layout_layout_constrainedWidth, 41);
            f6964r0.append(f.Layout_layout_constrainedHeight, 42);
            f6964r0.append(f.Layout_layout_wrapBehaviorInParent, 76);
            f6964r0.append(f.Layout_layout_constraintCircle, 61);
            f6964r0.append(f.Layout_layout_constraintCircleRadius, 62);
            f6964r0.append(f.Layout_layout_constraintCircleAngle, 63);
            f6964r0.append(f.Layout_layout_constraintWidth_percent, 69);
            f6964r0.append(f.Layout_layout_constraintHeight_percent, 70);
            f6964r0.append(f.Layout_chainUseRtl, 71);
            f6964r0.append(f.Layout_barrierDirection, 72);
            f6964r0.append(f.Layout_barrierMargin, 73);
            f6964r0.append(f.Layout_constraint_referenced_ids, 74);
            f6964r0.append(f.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.f6965a = bVar.f6965a;
            this.f6971d = bVar.f6971d;
            this.f6967b = bVar.f6967b;
            this.f6973e = bVar.f6973e;
            this.f6975f = bVar.f6975f;
            this.f6977g = bVar.f6977g;
            this.f6979h = bVar.f6979h;
            this.f6981i = bVar.f6981i;
            this.f6983j = bVar.f6983j;
            this.f6985k = bVar.f6985k;
            this.f6987l = bVar.f6987l;
            this.f6989m = bVar.f6989m;
            this.f6991n = bVar.f6991n;
            this.f6993o = bVar.f6993o;
            this.f6995p = bVar.f6995p;
            this.f6997q = bVar.f6997q;
            this.f6999r = bVar.f6999r;
            this.f7000s = bVar.f7000s;
            this.f7001t = bVar.f7001t;
            this.f7002u = bVar.f7002u;
            this.f7003v = bVar.f7003v;
            this.f7004w = bVar.f7004w;
            this.f7005x = bVar.f7005x;
            this.f7006y = bVar.f7006y;
            this.f7007z = bVar.f7007z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f6966a0 = bVar.f6966a0;
            this.f6968b0 = bVar.f6968b0;
            this.f6970c0 = bVar.f6970c0;
            this.f6972d0 = bVar.f6972d0;
            this.f6974e0 = bVar.f6974e0;
            this.f6976f0 = bVar.f6976f0;
            this.f6978g0 = bVar.f6978g0;
            this.f6980h0 = bVar.f6980h0;
            this.f6982i0 = bVar.f6982i0;
            this.f6984j0 = bVar.f6984j0;
            this.f6990m0 = bVar.f6990m0;
            int[] iArr = bVar.f6986k0;
            if (iArr == null || bVar.f6988l0 != null) {
                this.f6986k0 = null;
            } else {
                this.f6986k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f6988l0 = bVar.f6988l0;
            this.f6992n0 = bVar.f6992n0;
            this.f6994o0 = bVar.f6994o0;
            this.f6996p0 = bVar.f6996p0;
            this.f6998q0 = bVar.f6998q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.Layout);
            this.f6967b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                int i7 = f6964r0.get(index);
                switch (i7) {
                    case 1:
                        this.f6999r = c.K(typedArrayObtainStyledAttributes, index, this.f6999r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f6997q = c.K(typedArrayObtainStyledAttributes, index, this.f6997q);
                        break;
                    case 4:
                        this.f6995p = c.K(typedArrayObtainStyledAttributes, index, this.f6995p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        this.f7005x = c.K(typedArrayObtainStyledAttributes, index, this.f7005x);
                        break;
                    case 10:
                        this.f7004w = c.K(typedArrayObtainStyledAttributes, index, this.f7004w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f6975f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6975f);
                        break;
                    case 18:
                        this.f6977g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6977g);
                        break;
                    case 19:
                        this.f6979h = typedArrayObtainStyledAttributes.getFloat(index, this.f6979h);
                        break;
                    case 20:
                        this.f7006y = typedArrayObtainStyledAttributes.getFloat(index, this.f7006y);
                        break;
                    case 21:
                        this.f6973e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6973e);
                        break;
                    case 22:
                        this.f6971d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6971d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f6983j = c.K(typedArrayObtainStyledAttributes, index, this.f6983j);
                        break;
                    case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                        this.f6985k = c.K(typedArrayObtainStyledAttributes, index, this.f6985k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f6987l = c.K(typedArrayObtainStyledAttributes, index, this.f6987l);
                        break;
                    case 29:
                        this.f6989m = c.K(typedArrayObtainStyledAttributes, index, this.f6989m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f7002u = c.K(typedArrayObtainStyledAttributes, index, this.f7002u);
                        break;
                    case 32:
                        this.f7003v = c.K(typedArrayObtainStyledAttributes, index, this.f7003v);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                        this.f6993o = c.K(typedArrayObtainStyledAttributes, index, this.f6993o);
                        break;
                    case 35:
                        this.f6991n = c.K(typedArrayObtainStyledAttributes, index, this.f6991n);
                        break;
                    case 36:
                        this.f7007z = typedArrayObtainStyledAttributes.getFloat(index, this.f7007z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        c.L(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        c.L(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i7) {
                            case 61:
                                this.B = c.K(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i7) {
                                    case 69:
                                        this.f6976f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f6978g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f6980h0 = typedArrayObtainStyledAttributes.getInt(index, this.f6980h0);
                                        break;
                                    case 73:
                                        this.f6982i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6982i0);
                                        break;
                                    case 74:
                                        this.f6988l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f6996p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6996p0);
                                        break;
                                    case 76:
                                        this.f6998q0 = typedArrayObtainStyledAttributes.getInt(index, this.f6998q0);
                                        break;
                                    case 77:
                                        this.f7000s = c.K(typedArrayObtainStyledAttributes, index, this.f7000s);
                                        break;
                                    case 78:
                                        this.f7001t = c.K(typedArrayObtainStyledAttributes, index, this.f7001t);
                                        break;
                                    case 79:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f6966a0 = typedArrayObtainStyledAttributes.getInt(index, this.f6966a0);
                                        break;
                                    case 83:
                                        this.f6970c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6970c0);
                                        break;
                                    case 84:
                                        this.f6968b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6968b0);
                                        break;
                                    case 85:
                                        this.f6974e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6974e0);
                                        break;
                                    case 86:
                                        this.f6972d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6972d0);
                                        break;
                                    case 87:
                                        this.f6992n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6992n0);
                                        break;
                                    case 88:
                                        this.f6994o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6994o0);
                                        break;
                                    case 89:
                                        this.f6990m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f6981i = typedArrayObtainStyledAttributes.getBoolean(index, this.f6981i);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        f6964r0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f6964r0.get(index);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$c, reason: collision with other inner class name */
    public static class C0086c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f7008o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7009a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7010b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7011c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f7012d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f7013e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f7014f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f7015g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7016h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f7017i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f7018j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7019k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f7020l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f7021m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f7022n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7008o = sparseIntArray;
            sparseIntArray.append(f.Motion_motionPathRotate, 1);
            f7008o.append(f.Motion_pathMotionArc, 2);
            f7008o.append(f.Motion_transitionEasing, 3);
            f7008o.append(f.Motion_drawPath, 4);
            f7008o.append(f.Motion_animateRelativeTo, 5);
            f7008o.append(f.Motion_animateCircleAngleTo, 6);
            f7008o.append(f.Motion_motionStagger, 7);
            f7008o.append(f.Motion_quantizeMotionSteps, 8);
            f7008o.append(f.Motion_quantizeMotionPhase, 9);
            f7008o.append(f.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(C0086c c0086c) {
            this.f7009a = c0086c.f7009a;
            this.f7010b = c0086c.f7010b;
            this.f7012d = c0086c.f7012d;
            this.f7013e = c0086c.f7013e;
            this.f7014f = c0086c.f7014f;
            this.f7017i = c0086c.f7017i;
            this.f7015g = c0086c.f7015g;
            this.f7016h = c0086c.f7016h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.Motion);
            this.f7009a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f7008o.get(index)) {
                    case 1:
                        this.f7017i = typedArrayObtainStyledAttributes.getFloat(index, this.f7017i);
                        break;
                    case 2:
                        this.f7013e = typedArrayObtainStyledAttributes.getInt(index, this.f7013e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f7012d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f7012d = c4.c.f10107c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f7014f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f7010b = c.K(typedArrayObtainStyledAttributes, index, this.f7010b);
                        break;
                    case 6:
                        this.f7011c = typedArrayObtainStyledAttributes.getInteger(index, this.f7011c);
                        break;
                    case 7:
                        this.f7015g = typedArrayObtainStyledAttributes.getFloat(index, this.f7015g);
                        break;
                    case 8:
                        this.f7019k = typedArrayObtainStyledAttributes.getInteger(index, this.f7019k);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        this.f7018j = typedArrayObtainStyledAttributes.getFloat(index, this.f7018j);
                        break;
                    case 10:
                        int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i7 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f7022n = resourceId;
                            if (resourceId != -1) {
                                this.f7021m = -2;
                            }
                        } else if (i7 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f7020l = string;
                            if (string.indexOf("/") > 0) {
                                this.f7022n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f7021m = -2;
                            } else {
                                this.f7021m = -1;
                            }
                        } else {
                            this.f7021m = typedArrayObtainStyledAttributes.getInteger(index, this.f7022n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7023a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7024b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7025c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f7026d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f7027e = Float.NaN;

        public void a(d dVar) {
            this.f7023a = dVar.f7023a;
            this.f7024b = dVar.f7024b;
            this.f7026d = dVar.f7026d;
            this.f7027e = dVar.f7027e;
            this.f7025c = dVar.f7025c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.PropertySet);
            this.f7023a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.PropertySet_android_alpha) {
                    this.f7026d = typedArrayObtainStyledAttributes.getFloat(index, this.f7026d);
                } else if (index == f.PropertySet_android_visibility) {
                    this.f7024b = typedArrayObtainStyledAttributes.getInt(index, this.f7024b);
                    this.f7024b = c.f6934h[this.f7024b];
                } else if (index == f.PropertySet_visibilityMode) {
                    this.f7025c = typedArrayObtainStyledAttributes.getInt(index, this.f7025c);
                } else if (index == f.PropertySet_motionProgress) {
                    this.f7027e = typedArrayObtainStyledAttributes.getFloat(index, this.f7027e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f7028o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7029a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7030b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7031c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f7032d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f7033e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f7034f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f7035g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f7036h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f7037i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f7038j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f7039k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f7040l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f7041m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f7042n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7028o = sparseIntArray;
            sparseIntArray.append(f.Transform_android_rotation, 1);
            f7028o.append(f.Transform_android_rotationX, 2);
            f7028o.append(f.Transform_android_rotationY, 3);
            f7028o.append(f.Transform_android_scaleX, 4);
            f7028o.append(f.Transform_android_scaleY, 5);
            f7028o.append(f.Transform_android_transformPivotX, 6);
            f7028o.append(f.Transform_android_transformPivotY, 7);
            f7028o.append(f.Transform_android_translationX, 8);
            f7028o.append(f.Transform_android_translationY, 9);
            f7028o.append(f.Transform_android_translationZ, 10);
            f7028o.append(f.Transform_android_elevation, 11);
            f7028o.append(f.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.f7029a = eVar.f7029a;
            this.f7030b = eVar.f7030b;
            this.f7031c = eVar.f7031c;
            this.f7032d = eVar.f7032d;
            this.f7033e = eVar.f7033e;
            this.f7034f = eVar.f7034f;
            this.f7035g = eVar.f7035g;
            this.f7036h = eVar.f7036h;
            this.f7037i = eVar.f7037i;
            this.f7038j = eVar.f7038j;
            this.f7039k = eVar.f7039k;
            this.f7040l = eVar.f7040l;
            this.f7041m = eVar.f7041m;
            this.f7042n = eVar.f7042n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.Transform);
            this.f7029a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f7028o.get(index)) {
                    case 1:
                        this.f7030b = typedArrayObtainStyledAttributes.getFloat(index, this.f7030b);
                        break;
                    case 2:
                        this.f7031c = typedArrayObtainStyledAttributes.getFloat(index, this.f7031c);
                        break;
                    case 3:
                        this.f7032d = typedArrayObtainStyledAttributes.getFloat(index, this.f7032d);
                        break;
                    case 4:
                        this.f7033e = typedArrayObtainStyledAttributes.getFloat(index, this.f7033e);
                        break;
                    case 5:
                        this.f7034f = typedArrayObtainStyledAttributes.getFloat(index, this.f7034f);
                        break;
                    case 6:
                        this.f7035g = typedArrayObtainStyledAttributes.getDimension(index, this.f7035g);
                        break;
                    case 7:
                        this.f7036h = typedArrayObtainStyledAttributes.getDimension(index, this.f7036h);
                        break;
                    case 8:
                        this.f7038j = typedArrayObtainStyledAttributes.getDimension(index, this.f7038j);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        this.f7039k = typedArrayObtainStyledAttributes.getDimension(index, this.f7039k);
                        break;
                    case 10:
                        this.f7040l = typedArrayObtainStyledAttributes.getDimension(index, this.f7040l);
                        break;
                    case 11:
                        this.f7041m = true;
                        this.f7042n = typedArrayObtainStyledAttributes.getDimension(index, this.f7042n);
                        break;
                    case 12:
                        this.f7037i = c.K(typedArrayObtainStyledAttributes, index, this.f7037i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f6935i.append(f.Constraint_layout_constraintLeft_toLeftOf, 25);
        f6935i.append(f.Constraint_layout_constraintLeft_toRightOf, 26);
        f6935i.append(f.Constraint_layout_constraintRight_toLeftOf, 29);
        f6935i.append(f.Constraint_layout_constraintRight_toRightOf, 30);
        f6935i.append(f.Constraint_layout_constraintTop_toTopOf, 36);
        f6935i.append(f.Constraint_layout_constraintTop_toBottomOf, 35);
        f6935i.append(f.Constraint_layout_constraintBottom_toTopOf, 4);
        f6935i.append(f.Constraint_layout_constraintBottom_toBottomOf, 3);
        f6935i.append(f.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f6935i.append(f.Constraint_layout_constraintBaseline_toTopOf, 91);
        f6935i.append(f.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f6935i.append(f.Constraint_layout_editor_absoluteX, 6);
        f6935i.append(f.Constraint_layout_editor_absoluteY, 7);
        f6935i.append(f.Constraint_layout_constraintGuide_begin, 17);
        f6935i.append(f.Constraint_layout_constraintGuide_end, 18);
        f6935i.append(f.Constraint_layout_constraintGuide_percent, 19);
        f6935i.append(f.Constraint_guidelineUseRtl, 99);
        f6935i.append(f.Constraint_android_orientation, 27);
        f6935i.append(f.Constraint_layout_constraintStart_toEndOf, 32);
        f6935i.append(f.Constraint_layout_constraintStart_toStartOf, 33);
        f6935i.append(f.Constraint_layout_constraintEnd_toStartOf, 10);
        f6935i.append(f.Constraint_layout_constraintEnd_toEndOf, 9);
        f6935i.append(f.Constraint_layout_goneMarginLeft, 13);
        f6935i.append(f.Constraint_layout_goneMarginTop, 16);
        f6935i.append(f.Constraint_layout_goneMarginRight, 14);
        f6935i.append(f.Constraint_layout_goneMarginBottom, 11);
        f6935i.append(f.Constraint_layout_goneMarginStart, 15);
        f6935i.append(f.Constraint_layout_goneMarginEnd, 12);
        f6935i.append(f.Constraint_layout_constraintVertical_weight, 40);
        f6935i.append(f.Constraint_layout_constraintHorizontal_weight, 39);
        f6935i.append(f.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f6935i.append(f.Constraint_layout_constraintVertical_chainStyle, 42);
        f6935i.append(f.Constraint_layout_constraintHorizontal_bias, 20);
        f6935i.append(f.Constraint_layout_constraintVertical_bias, 37);
        f6935i.append(f.Constraint_layout_constraintDimensionRatio, 5);
        f6935i.append(f.Constraint_layout_constraintLeft_creator, 87);
        f6935i.append(f.Constraint_layout_constraintTop_creator, 87);
        f6935i.append(f.Constraint_layout_constraintRight_creator, 87);
        f6935i.append(f.Constraint_layout_constraintBottom_creator, 87);
        f6935i.append(f.Constraint_layout_constraintBaseline_creator, 87);
        f6935i.append(f.Constraint_android_layout_marginLeft, 24);
        f6935i.append(f.Constraint_android_layout_marginRight, 28);
        f6935i.append(f.Constraint_android_layout_marginStart, 31);
        f6935i.append(f.Constraint_android_layout_marginEnd, 8);
        f6935i.append(f.Constraint_android_layout_marginTop, 34);
        f6935i.append(f.Constraint_android_layout_marginBottom, 2);
        f6935i.append(f.Constraint_android_layout_width, 23);
        f6935i.append(f.Constraint_android_layout_height, 21);
        f6935i.append(f.Constraint_layout_constraintWidth, 95);
        f6935i.append(f.Constraint_layout_constraintHeight, 96);
        f6935i.append(f.Constraint_android_visibility, 22);
        f6935i.append(f.Constraint_android_alpha, 43);
        f6935i.append(f.Constraint_android_elevation, 44);
        f6935i.append(f.Constraint_android_rotationX, 45);
        f6935i.append(f.Constraint_android_rotationY, 46);
        f6935i.append(f.Constraint_android_rotation, 60);
        f6935i.append(f.Constraint_android_scaleX, 47);
        f6935i.append(f.Constraint_android_scaleY, 48);
        f6935i.append(f.Constraint_android_transformPivotX, 49);
        f6935i.append(f.Constraint_android_transformPivotY, 50);
        f6935i.append(f.Constraint_android_translationX, 51);
        f6935i.append(f.Constraint_android_translationY, 52);
        f6935i.append(f.Constraint_android_translationZ, 53);
        f6935i.append(f.Constraint_layout_constraintWidth_default, 54);
        f6935i.append(f.Constraint_layout_constraintHeight_default, 55);
        f6935i.append(f.Constraint_layout_constraintWidth_max, 56);
        f6935i.append(f.Constraint_layout_constraintHeight_max, 57);
        f6935i.append(f.Constraint_layout_constraintWidth_min, 58);
        f6935i.append(f.Constraint_layout_constraintHeight_min, 59);
        f6935i.append(f.Constraint_layout_constraintCircle, 61);
        f6935i.append(f.Constraint_layout_constraintCircleRadius, 62);
        f6935i.append(f.Constraint_layout_constraintCircleAngle, 63);
        f6935i.append(f.Constraint_animateRelativeTo, 64);
        f6935i.append(f.Constraint_transitionEasing, 65);
        f6935i.append(f.Constraint_drawPath, 66);
        f6935i.append(f.Constraint_transitionPathRotate, 67);
        f6935i.append(f.Constraint_motionStagger, 79);
        f6935i.append(f.Constraint_android_id, 38);
        f6935i.append(f.Constraint_motionProgress, 68);
        f6935i.append(f.Constraint_layout_constraintWidth_percent, 69);
        f6935i.append(f.Constraint_layout_constraintHeight_percent, 70);
        f6935i.append(f.Constraint_layout_wrapBehaviorInParent, 97);
        f6935i.append(f.Constraint_chainUseRtl, 71);
        f6935i.append(f.Constraint_barrierDirection, 72);
        f6935i.append(f.Constraint_barrierMargin, 73);
        f6935i.append(f.Constraint_constraint_referenced_ids, 74);
        f6935i.append(f.Constraint_barrierAllowsGoneWidgets, 75);
        f6935i.append(f.Constraint_pathMotionArc, 76);
        f6935i.append(f.Constraint_layout_constraintTag, 77);
        f6935i.append(f.Constraint_visibilityMode, 78);
        f6935i.append(f.Constraint_layout_constrainedWidth, 80);
        f6935i.append(f.Constraint_layout_constrainedHeight, 81);
        f6935i.append(f.Constraint_polarRelativeTo, 82);
        f6935i.append(f.Constraint_transformPivotTarget, 83);
        f6935i.append(f.Constraint_quantizeMotionSteps, 84);
        f6935i.append(f.Constraint_quantizeMotionPhase, 85);
        f6935i.append(f.Constraint_quantizeMotionInterpolator, 86);
        f6936j.append(f.ConstraintOverride_layout_editor_absoluteY, 6);
        f6936j.append(f.ConstraintOverride_layout_editor_absoluteY, 7);
        f6936j.append(f.ConstraintOverride_android_orientation, 27);
        f6936j.append(f.ConstraintOverride_layout_goneMarginLeft, 13);
        f6936j.append(f.ConstraintOverride_layout_goneMarginTop, 16);
        f6936j.append(f.ConstraintOverride_layout_goneMarginRight, 14);
        f6936j.append(f.ConstraintOverride_layout_goneMarginBottom, 11);
        f6936j.append(f.ConstraintOverride_layout_goneMarginStart, 15);
        f6936j.append(f.ConstraintOverride_layout_goneMarginEnd, 12);
        f6936j.append(f.ConstraintOverride_layout_constraintVertical_weight, 40);
        f6936j.append(f.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f6936j.append(f.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f6936j.append(f.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f6936j.append(f.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f6936j.append(f.ConstraintOverride_layout_constraintVertical_bias, 37);
        f6936j.append(f.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f6936j.append(f.ConstraintOverride_layout_constraintLeft_creator, 87);
        f6936j.append(f.ConstraintOverride_layout_constraintTop_creator, 87);
        f6936j.append(f.ConstraintOverride_layout_constraintRight_creator, 87);
        f6936j.append(f.ConstraintOverride_layout_constraintBottom_creator, 87);
        f6936j.append(f.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f6936j.append(f.ConstraintOverride_android_layout_marginLeft, 24);
        f6936j.append(f.ConstraintOverride_android_layout_marginRight, 28);
        f6936j.append(f.ConstraintOverride_android_layout_marginStart, 31);
        f6936j.append(f.ConstraintOverride_android_layout_marginEnd, 8);
        f6936j.append(f.ConstraintOverride_android_layout_marginTop, 34);
        f6936j.append(f.ConstraintOverride_android_layout_marginBottom, 2);
        f6936j.append(f.ConstraintOverride_android_layout_width, 23);
        f6936j.append(f.ConstraintOverride_android_layout_height, 21);
        f6936j.append(f.ConstraintOverride_layout_constraintWidth, 95);
        f6936j.append(f.ConstraintOverride_layout_constraintHeight, 96);
        f6936j.append(f.ConstraintOverride_android_visibility, 22);
        f6936j.append(f.ConstraintOverride_android_alpha, 43);
        f6936j.append(f.ConstraintOverride_android_elevation, 44);
        f6936j.append(f.ConstraintOverride_android_rotationX, 45);
        f6936j.append(f.ConstraintOverride_android_rotationY, 46);
        f6936j.append(f.ConstraintOverride_android_rotation, 60);
        f6936j.append(f.ConstraintOverride_android_scaleX, 47);
        f6936j.append(f.ConstraintOverride_android_scaleY, 48);
        f6936j.append(f.ConstraintOverride_android_transformPivotX, 49);
        f6936j.append(f.ConstraintOverride_android_transformPivotY, 50);
        f6936j.append(f.ConstraintOverride_android_translationX, 51);
        f6936j.append(f.ConstraintOverride_android_translationY, 52);
        f6936j.append(f.ConstraintOverride_android_translationZ, 53);
        f6936j.append(f.ConstraintOverride_layout_constraintWidth_default, 54);
        f6936j.append(f.ConstraintOverride_layout_constraintHeight_default, 55);
        f6936j.append(f.ConstraintOverride_layout_constraintWidth_max, 56);
        f6936j.append(f.ConstraintOverride_layout_constraintHeight_max, 57);
        f6936j.append(f.ConstraintOverride_layout_constraintWidth_min, 58);
        f6936j.append(f.ConstraintOverride_layout_constraintHeight_min, 59);
        f6936j.append(f.ConstraintOverride_layout_constraintCircleRadius, 62);
        f6936j.append(f.ConstraintOverride_layout_constraintCircleAngle, 63);
        f6936j.append(f.ConstraintOverride_animateRelativeTo, 64);
        f6936j.append(f.ConstraintOverride_transitionEasing, 65);
        f6936j.append(f.ConstraintOverride_drawPath, 66);
        f6936j.append(f.ConstraintOverride_transitionPathRotate, 67);
        f6936j.append(f.ConstraintOverride_motionStagger, 79);
        f6936j.append(f.ConstraintOverride_android_id, 38);
        f6936j.append(f.ConstraintOverride_motionTarget, 98);
        f6936j.append(f.ConstraintOverride_motionProgress, 68);
        f6936j.append(f.ConstraintOverride_layout_constraintWidth_percent, 69);
        f6936j.append(f.ConstraintOverride_layout_constraintHeight_percent, 70);
        f6936j.append(f.ConstraintOverride_chainUseRtl, 71);
        f6936j.append(f.ConstraintOverride_barrierDirection, 72);
        f6936j.append(f.ConstraintOverride_barrierMargin, 73);
        f6936j.append(f.ConstraintOverride_constraint_referenced_ids, 74);
        f6936j.append(f.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f6936j.append(f.ConstraintOverride_pathMotionArc, 76);
        f6936j.append(f.ConstraintOverride_layout_constraintTag, 77);
        f6936j.append(f.ConstraintOverride_visibilityMode, 78);
        f6936j.append(f.ConstraintOverride_layout_constrainedWidth, 80);
        f6936j.append(f.ConstraintOverride_layout_constrainedHeight, 81);
        f6936j.append(f.ConstraintOverride_polarRelativeTo, 82);
        f6936j.append(f.ConstraintOverride_transformPivotTarget, 83);
        f6936j.append(f.ConstraintOverride_quantizeMotionSteps, 84);
        f6936j.append(f.ConstraintOverride_quantizeMotionPhase, 85);
        f6936j.append(f.ConstraintOverride_quantizeMotionInterpolator, 86);
        f6936j.append(f.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private a A(int i6) {
        if (!this.f6943g.containsKey(Integer.valueOf(i6))) {
            this.f6943g.put(Integer.valueOf(i6), new a());
        }
        return this.f6943g.get(Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int K(TypedArray typedArray, int i6, int i7) {
        int resourceId = typedArray.getResourceId(i6, i7);
        return resourceId == -1 ? typedArray.getInt(i6, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    static void L(Object obj, TypedArray typedArray, int i6, int i7) {
        int dimensionPixelSize;
        boolean z5;
        a.C0085a c0085a;
        b bVar;
        ConstraintLayout.b bVar2;
        if (obj == null) {
            return;
        }
        int i8 = typedArray.peekValue(i6).type;
        if (i8 == 3) {
            M(obj, typedArray.getString(i6), i7);
            return;
        }
        int i9 = 0;
        if (i8 != 5) {
            dimensionPixelSize = typedArray.getInt(i6, 0);
            if (dimensionPixelSize == -4) {
                z5 = true;
                i9 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z5 = false;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i7 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i9;
                    bVar2.f6842a0 = z5;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                    bVar2.f6844b0 = z5;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i7 == 0) {
                    bVar.f6971d = i9;
                    bVar.f6992n0 = z5;
                    return;
                } else {
                    bVar.f6973e = i9;
                    bVar.f6994o0 = z5;
                    return;
                }
            }
            if (obj instanceof a.C0085a) {
                c0085a = (a.C0085a) obj;
                if (i7 == 0) {
                    c0085a.b(23, i9);
                    c0085a.d(80, z5);
                } else {
                    c0085a.b(21, i9);
                    c0085a.d(81, z5);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i6, 0);
        i9 = dimensionPixelSize;
        z5 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) obj;
            if (i7 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i9;
                bVar2.f6842a0 = z5;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                bVar2.f6844b0 = z5;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i7 == 0) {
                bVar.f6971d = i9;
                bVar.f6992n0 = z5;
                return;
            } else {
                bVar.f6973e = i9;
                bVar.f6994o0 = z5;
                return;
            }
        }
        if (obj instanceof a.C0085a) {
            c0085a = (a.C0085a) obj;
            if (i7 == 0) {
                c0085a.b(23, i9);
                c0085a.d(80, z5);
            } else {
                c0085a.b(21, i9);
                c0085a.d(81, z5);
            }
        }
    }

    static void M(Object obj, String str, int i6) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i6 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    N(bVar, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0085a) {
                        ((a.C0085a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f6 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i6 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.L = f6;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.M = f6;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i6 == 0) {
                            bVar3.f6971d = 0;
                            bVar3.W = f6;
                            return;
                        } else {
                            bVar3.f6973e = 0;
                            bVar3.V = f6;
                            return;
                        }
                    }
                    if (obj instanceof a.C0085a) {
                        a.C0085a c0085a = (a.C0085a) obj;
                        if (i6 == 0) {
                            c0085a.b(23, 0);
                            c0085a.a(39, f6);
                            return;
                        } else {
                            c0085a.b(21, 0);
                            c0085a.a(40, f6);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i6 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.V = fMax;
                            bVar4.P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.W = fMax;
                            bVar4.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i6 == 0) {
                            bVar5.f6971d = 0;
                            bVar5.f6976f0 = fMax;
                            bVar5.Z = 2;
                            return;
                        } else {
                            bVar5.f6973e = 0;
                            bVar5.f6978g0 = fMax;
                            bVar5.f6966a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0085a) {
                        a.C0085a c0085a2 = (a.C0085a) obj;
                        if (i6 == 0) {
                            c0085a2.b(23, 0);
                            c0085a2.b(54, 2);
                        } else {
                            c0085a2.b(21, 0);
                            c0085a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void N(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i6 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i7 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i6 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i6 = 1;
                }
                i7 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i7);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i7, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f6 = Float.parseFloat(strSubstring3);
                        float f7 = Float.parseFloat(strSubstring4);
                        if (f6 > 0.0f && f7 > 0.0f) {
                            fAbs = i6 == 1 ? Math.abs(f7 / f6) : Math.abs(f6 / f7);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = fAbs;
        bVar.K = i6;
    }

    private void O(Context context, a aVar, TypedArray typedArray, boolean z5) {
        if (z5) {
            P(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index != f.Constraint_android_id && f.Constraint_android_layout_marginStart != index && f.Constraint_android_layout_marginEnd != index) {
                aVar.f6947d.f7009a = true;
                aVar.f6948e.f6967b = true;
                aVar.f6946c.f7023a = true;
                aVar.f6949f.f7029a = true;
            }
            switch (f6935i.get(index)) {
                case 1:
                    b bVar = aVar.f6948e;
                    bVar.f6999r = K(typedArray, index, bVar.f6999r);
                    break;
                case 2:
                    b bVar2 = aVar.f6948e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f6948e;
                    bVar3.f6997q = K(typedArray, index, bVar3.f6997q);
                    break;
                case 4:
                    b bVar4 = aVar.f6948e;
                    bVar4.f6995p = K(typedArray, index, bVar4.f6995p);
                    break;
                case 5:
                    aVar.f6948e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f6948e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f6948e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f6948e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                    b bVar8 = aVar.f6948e;
                    bVar8.f7005x = K(typedArray, index, bVar8.f7005x);
                    break;
                case 10:
                    b bVar9 = aVar.f6948e;
                    bVar9.f7004w = K(typedArray, index, bVar9.f7004w);
                    break;
                case 11:
                    b bVar10 = aVar.f6948e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f6948e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f6948e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f6948e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f6948e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f6948e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f6948e;
                    bVar16.f6975f = typedArray.getDimensionPixelOffset(index, bVar16.f6975f);
                    break;
                case 18:
                    b bVar17 = aVar.f6948e;
                    bVar17.f6977g = typedArray.getDimensionPixelOffset(index, bVar17.f6977g);
                    break;
                case 19:
                    b bVar18 = aVar.f6948e;
                    bVar18.f6979h = typedArray.getFloat(index, bVar18.f6979h);
                    break;
                case 20:
                    b bVar19 = aVar.f6948e;
                    bVar19.f7006y = typedArray.getFloat(index, bVar19.f7006y);
                    break;
                case 21:
                    b bVar20 = aVar.f6948e;
                    bVar20.f6973e = typedArray.getLayoutDimension(index, bVar20.f6973e);
                    break;
                case 22:
                    d dVar = aVar.f6946c;
                    dVar.f7024b = typedArray.getInt(index, dVar.f7024b);
                    d dVar2 = aVar.f6946c;
                    dVar2.f7024b = f6934h[dVar2.f7024b];
                    break;
                case 23:
                    b bVar21 = aVar.f6948e;
                    bVar21.f6971d = typedArray.getLayoutDimension(index, bVar21.f6971d);
                    break;
                case 24:
                    b bVar22 = aVar.f6948e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                    b bVar23 = aVar.f6948e;
                    bVar23.f6983j = K(typedArray, index, bVar23.f6983j);
                    break;
                case 26:
                    b bVar24 = aVar.f6948e;
                    bVar24.f6985k = K(typedArray, index, bVar24.f6985k);
                    break;
                case 27:
                    b bVar25 = aVar.f6948e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f6948e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f6948e;
                    bVar27.f6987l = K(typedArray, index, bVar27.f6987l);
                    break;
                case 30:
                    b bVar28 = aVar.f6948e;
                    bVar28.f6989m = K(typedArray, index, bVar28.f6989m);
                    break;
                case 31:
                    b bVar29 = aVar.f6948e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f6948e;
                    bVar30.f7002u = K(typedArray, index, bVar30.f7002u);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    b bVar31 = aVar.f6948e;
                    bVar31.f7003v = K(typedArray, index, bVar31.f7003v);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    b bVar32 = aVar.f6948e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f6948e;
                    bVar33.f6993o = K(typedArray, index, bVar33.f6993o);
                    break;
                case 36:
                    b bVar34 = aVar.f6948e;
                    bVar34.f6991n = K(typedArray, index, bVar34.f6991n);
                    break;
                case 37:
                    b bVar35 = aVar.f6948e;
                    bVar35.f7007z = typedArray.getFloat(index, bVar35.f7007z);
                    break;
                case 38:
                    aVar.f6944a = typedArray.getResourceId(index, aVar.f6944a);
                    break;
                case 39:
                    b bVar36 = aVar.f6948e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f6948e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f6948e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f6948e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f6946c;
                    dVar3.f7026d = typedArray.getFloat(index, dVar3.f7026d);
                    break;
                case 44:
                    e eVar = aVar.f6949f;
                    eVar.f7041m = true;
                    eVar.f7042n = typedArray.getDimension(index, eVar.f7042n);
                    break;
                case 45:
                    e eVar2 = aVar.f6949f;
                    eVar2.f7031c = typedArray.getFloat(index, eVar2.f7031c);
                    break;
                case 46:
                    e eVar3 = aVar.f6949f;
                    eVar3.f7032d = typedArray.getFloat(index, eVar3.f7032d);
                    break;
                case 47:
                    e eVar4 = aVar.f6949f;
                    eVar4.f7033e = typedArray.getFloat(index, eVar4.f7033e);
                    break;
                case 48:
                    e eVar5 = aVar.f6949f;
                    eVar5.f7034f = typedArray.getFloat(index, eVar5.f7034f);
                    break;
                case 49:
                    e eVar6 = aVar.f6949f;
                    eVar6.f7035g = typedArray.getDimension(index, eVar6.f7035g);
                    break;
                case 50:
                    e eVar7 = aVar.f6949f;
                    eVar7.f7036h = typedArray.getDimension(index, eVar7.f7036h);
                    break;
                case 51:
                    e eVar8 = aVar.f6949f;
                    eVar8.f7038j = typedArray.getDimension(index, eVar8.f7038j);
                    break;
                case 52:
                    e eVar9 = aVar.f6949f;
                    eVar9.f7039k = typedArray.getDimension(index, eVar9.f7039k);
                    break;
                case 53:
                    e eVar10 = aVar.f6949f;
                    eVar10.f7040l = typedArray.getDimension(index, eVar10.f7040l);
                    break;
                case 54:
                    b bVar40 = aVar.f6948e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f6948e;
                    bVar41.f6966a0 = typedArray.getInt(index, bVar41.f6966a0);
                    break;
                case 56:
                    b bVar42 = aVar.f6948e;
                    bVar42.f6968b0 = typedArray.getDimensionPixelSize(index, bVar42.f6968b0);
                    break;
                case 57:
                    b bVar43 = aVar.f6948e;
                    bVar43.f6970c0 = typedArray.getDimensionPixelSize(index, bVar43.f6970c0);
                    break;
                case 58:
                    b bVar44 = aVar.f6948e;
                    bVar44.f6972d0 = typedArray.getDimensionPixelSize(index, bVar44.f6972d0);
                    break;
                case 59:
                    b bVar45 = aVar.f6948e;
                    bVar45.f6974e0 = typedArray.getDimensionPixelSize(index, bVar45.f6974e0);
                    break;
                case 60:
                    e eVar11 = aVar.f6949f;
                    eVar11.f7030b = typedArray.getFloat(index, eVar11.f7030b);
                    break;
                case 61:
                    b bVar46 = aVar.f6948e;
                    bVar46.B = K(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f6948e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f6948e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    C0086c c0086c = aVar.f6947d;
                    c0086c.f7010b = K(typedArray, index, c0086c.f7010b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f6947d.f7012d = typedArray.getString(index);
                    } else {
                        aVar.f6947d.f7012d = c4.c.f10107c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f6947d.f7014f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    C0086c c0086c2 = aVar.f6947d;
                    c0086c2.f7017i = typedArray.getFloat(index, c0086c2.f7017i);
                    break;
                case 68:
                    d dVar4 = aVar.f6946c;
                    dVar4.f7027e = typedArray.getFloat(index, dVar4.f7027e);
                    break;
                case 69:
                    aVar.f6948e.f6976f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f6948e.f6978g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    b bVar49 = aVar.f6948e;
                    bVar49.f6980h0 = typedArray.getInt(index, bVar49.f6980h0);
                    break;
                case 73:
                    b bVar50 = aVar.f6948e;
                    bVar50.f6982i0 = typedArray.getDimensionPixelSize(index, bVar50.f6982i0);
                    break;
                case 74:
                    aVar.f6948e.f6988l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f6948e;
                    bVar51.f6996p0 = typedArray.getBoolean(index, bVar51.f6996p0);
                    break;
                case 76:
                    C0086c c0086c3 = aVar.f6947d;
                    c0086c3.f7013e = typedArray.getInt(index, c0086c3.f7013e);
                    break;
                case 77:
                    aVar.f6948e.f6990m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f6946c;
                    dVar5.f7025c = typedArray.getInt(index, dVar5.f7025c);
                    break;
                case 79:
                    C0086c c0086c4 = aVar.f6947d;
                    c0086c4.f7015g = typedArray.getFloat(index, c0086c4.f7015g);
                    break;
                case 80:
                    b bVar52 = aVar.f6948e;
                    bVar52.f6992n0 = typedArray.getBoolean(index, bVar52.f6992n0);
                    break;
                case 81:
                    b bVar53 = aVar.f6948e;
                    bVar53.f6994o0 = typedArray.getBoolean(index, bVar53.f6994o0);
                    break;
                case 82:
                    C0086c c0086c5 = aVar.f6947d;
                    c0086c5.f7011c = typedArray.getInteger(index, c0086c5.f7011c);
                    break;
                case 83:
                    e eVar12 = aVar.f6949f;
                    eVar12.f7037i = K(typedArray, index, eVar12.f7037i);
                    break;
                case 84:
                    C0086c c0086c6 = aVar.f6947d;
                    c0086c6.f7019k = typedArray.getInteger(index, c0086c6.f7019k);
                    break;
                case 85:
                    C0086c c0086c7 = aVar.f6947d;
                    c0086c7.f7018j = typedArray.getFloat(index, c0086c7.f7018j);
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6947d.f7022n = typedArray.getResourceId(index, -1);
                        C0086c c0086c8 = aVar.f6947d;
                        if (c0086c8.f7022n != -1) {
                            c0086c8.f7021m = -2;
                        }
                    } else if (i7 == 3) {
                        aVar.f6947d.f7020l = typedArray.getString(index);
                        if (aVar.f6947d.f7020l.indexOf("/") > 0) {
                            aVar.f6947d.f7022n = typedArray.getResourceId(index, -1);
                            aVar.f6947d.f7021m = -2;
                        } else {
                            aVar.f6947d.f7021m = -1;
                        }
                    } else {
                        C0086c c0086c9 = aVar.f6947d;
                        c0086c9.f7021m = typedArray.getInteger(index, c0086c9.f7022n);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6935i.get(index);
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Integer.toHexString(index);
                    f6935i.get(index);
                    break;
                case 91:
                    b bVar54 = aVar.f6948e;
                    bVar54.f7000s = K(typedArray, index, bVar54.f7000s);
                    break;
                case 92:
                    b bVar55 = aVar.f6948e;
                    bVar55.f7001t = K(typedArray, index, bVar55.f7001t);
                    break;
                case 93:
                    b bVar56 = aVar.f6948e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f6948e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    L(aVar.f6948e, typedArray, index, 0);
                    break;
                case 96:
                    L(aVar.f6948e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f6948e;
                    bVar58.f6998q0 = typedArray.getInt(index, bVar58.f6998q0);
                    break;
            }
        }
        b bVar59 = aVar.f6948e;
        if (bVar59.f6988l0 != null) {
            bVar59.f6986k0 = null;
        }
    }

    private static void P(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0085a c0085a = new a.C0085a();
        aVar.f6951h = c0085a;
        aVar.f6947d.f7009a = false;
        aVar.f6948e.f6967b = false;
        aVar.f6946c.f7023a = false;
        aVar.f6949f.f7029a = false;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            switch (f6936j.get(index)) {
                case 2:
                    c0085a.b(2, typedArray.getDimensionPixelSize(index, aVar.f6948e.K));
                    break;
                case 3:
                case 4:
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                case 10:
                case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                case 26:
                case 29:
                case 30:
                case 32:
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    f6935i.get(index);
                    break;
                case 5:
                    c0085a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0085a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f6948e.E));
                    break;
                case 7:
                    c0085a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f6948e.F));
                    break;
                case 8:
                    c0085a.b(8, typedArray.getDimensionPixelSize(index, aVar.f6948e.L));
                    break;
                case 11:
                    c0085a.b(11, typedArray.getDimensionPixelSize(index, aVar.f6948e.R));
                    break;
                case 12:
                    c0085a.b(12, typedArray.getDimensionPixelSize(index, aVar.f6948e.S));
                    break;
                case 13:
                    c0085a.b(13, typedArray.getDimensionPixelSize(index, aVar.f6948e.O));
                    break;
                case 14:
                    c0085a.b(14, typedArray.getDimensionPixelSize(index, aVar.f6948e.Q));
                    break;
                case 15:
                    c0085a.b(15, typedArray.getDimensionPixelSize(index, aVar.f6948e.T));
                    break;
                case 16:
                    c0085a.b(16, typedArray.getDimensionPixelSize(index, aVar.f6948e.P));
                    break;
                case 17:
                    c0085a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f6948e.f6975f));
                    break;
                case 18:
                    c0085a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f6948e.f6977g));
                    break;
                case 19:
                    c0085a.a(19, typedArray.getFloat(index, aVar.f6948e.f6979h));
                    break;
                case 20:
                    c0085a.a(20, typedArray.getFloat(index, aVar.f6948e.f7006y));
                    break;
                case 21:
                    c0085a.b(21, typedArray.getLayoutDimension(index, aVar.f6948e.f6973e));
                    break;
                case 22:
                    c0085a.b(22, f6934h[typedArray.getInt(index, aVar.f6946c.f7024b)]);
                    break;
                case 23:
                    c0085a.b(23, typedArray.getLayoutDimension(index, aVar.f6948e.f6971d));
                    break;
                case 24:
                    c0085a.b(24, typedArray.getDimensionPixelSize(index, aVar.f6948e.H));
                    break;
                case 27:
                    c0085a.b(27, typedArray.getInt(index, aVar.f6948e.G));
                    break;
                case 28:
                    c0085a.b(28, typedArray.getDimensionPixelSize(index, aVar.f6948e.I));
                    break;
                case 31:
                    c0085a.b(31, typedArray.getDimensionPixelSize(index, aVar.f6948e.M));
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    c0085a.b(34, typedArray.getDimensionPixelSize(index, aVar.f6948e.J));
                    break;
                case 37:
                    c0085a.a(37, typedArray.getFloat(index, aVar.f6948e.f7007z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f6944a);
                    aVar.f6944a = resourceId;
                    c0085a.b(38, resourceId);
                    break;
                case 39:
                    c0085a.a(39, typedArray.getFloat(index, aVar.f6948e.W));
                    break;
                case 40:
                    c0085a.a(40, typedArray.getFloat(index, aVar.f6948e.V));
                    break;
                case 41:
                    c0085a.b(41, typedArray.getInt(index, aVar.f6948e.X));
                    break;
                case 42:
                    c0085a.b(42, typedArray.getInt(index, aVar.f6948e.Y));
                    break;
                case 43:
                    c0085a.a(43, typedArray.getFloat(index, aVar.f6946c.f7026d));
                    break;
                case 44:
                    c0085a.d(44, true);
                    c0085a.a(44, typedArray.getDimension(index, aVar.f6949f.f7042n));
                    break;
                case 45:
                    c0085a.a(45, typedArray.getFloat(index, aVar.f6949f.f7031c));
                    break;
                case 46:
                    c0085a.a(46, typedArray.getFloat(index, aVar.f6949f.f7032d));
                    break;
                case 47:
                    c0085a.a(47, typedArray.getFloat(index, aVar.f6949f.f7033e));
                    break;
                case 48:
                    c0085a.a(48, typedArray.getFloat(index, aVar.f6949f.f7034f));
                    break;
                case 49:
                    c0085a.a(49, typedArray.getDimension(index, aVar.f6949f.f7035g));
                    break;
                case 50:
                    c0085a.a(50, typedArray.getDimension(index, aVar.f6949f.f7036h));
                    break;
                case 51:
                    c0085a.a(51, typedArray.getDimension(index, aVar.f6949f.f7038j));
                    break;
                case 52:
                    c0085a.a(52, typedArray.getDimension(index, aVar.f6949f.f7039k));
                    break;
                case 53:
                    c0085a.a(53, typedArray.getDimension(index, aVar.f6949f.f7040l));
                    break;
                case 54:
                    c0085a.b(54, typedArray.getInt(index, aVar.f6948e.Z));
                    break;
                case 55:
                    c0085a.b(55, typedArray.getInt(index, aVar.f6948e.f6966a0));
                    break;
                case 56:
                    c0085a.b(56, typedArray.getDimensionPixelSize(index, aVar.f6948e.f6968b0));
                    break;
                case 57:
                    c0085a.b(57, typedArray.getDimensionPixelSize(index, aVar.f6948e.f6970c0));
                    break;
                case 58:
                    c0085a.b(58, typedArray.getDimensionPixelSize(index, aVar.f6948e.f6972d0));
                    break;
                case 59:
                    c0085a.b(59, typedArray.getDimensionPixelSize(index, aVar.f6948e.f6974e0));
                    break;
                case 60:
                    c0085a.a(60, typedArray.getFloat(index, aVar.f6949f.f7030b));
                    break;
                case 62:
                    c0085a.b(62, typedArray.getDimensionPixelSize(index, aVar.f6948e.C));
                    break;
                case 63:
                    c0085a.a(63, typedArray.getFloat(index, aVar.f6948e.D));
                    break;
                case 64:
                    c0085a.b(64, K(typedArray, index, aVar.f6947d.f7010b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0085a.c(65, typedArray.getString(index));
                    } else {
                        c0085a.c(65, c4.c.f10107c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0085a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0085a.a(67, typedArray.getFloat(index, aVar.f6947d.f7017i));
                    break;
                case 68:
                    c0085a.a(68, typedArray.getFloat(index, aVar.f6946c.f7027e));
                    break;
                case 69:
                    c0085a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0085a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    break;
                case 72:
                    c0085a.b(72, typedArray.getInt(index, aVar.f6948e.f6980h0));
                    break;
                case 73:
                    c0085a.b(73, typedArray.getDimensionPixelSize(index, aVar.f6948e.f6982i0));
                    break;
                case 74:
                    c0085a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0085a.d(75, typedArray.getBoolean(index, aVar.f6948e.f6996p0));
                    break;
                case 76:
                    c0085a.b(76, typedArray.getInt(index, aVar.f6947d.f7013e));
                    break;
                case 77:
                    c0085a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0085a.b(78, typedArray.getInt(index, aVar.f6946c.f7025c));
                    break;
                case 79:
                    c0085a.a(79, typedArray.getFloat(index, aVar.f6947d.f7015g));
                    break;
                case 80:
                    c0085a.d(80, typedArray.getBoolean(index, aVar.f6948e.f6992n0));
                    break;
                case 81:
                    c0085a.d(81, typedArray.getBoolean(index, aVar.f6948e.f6994o0));
                    break;
                case 82:
                    c0085a.b(82, typedArray.getInteger(index, aVar.f6947d.f7011c));
                    break;
                case 83:
                    c0085a.b(83, K(typedArray, index, aVar.f6949f.f7037i));
                    break;
                case 84:
                    c0085a.b(84, typedArray.getInteger(index, aVar.f6947d.f7019k));
                    break;
                case 85:
                    c0085a.a(85, typedArray.getFloat(index, aVar.f6947d.f7018j));
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6947d.f7022n = typedArray.getResourceId(index, -1);
                        c0085a.b(89, aVar.f6947d.f7022n);
                        C0086c c0086c = aVar.f6947d;
                        if (c0086c.f7022n != -1) {
                            c0086c.f7021m = -2;
                            c0085a.b(88, -2);
                        }
                    } else if (i7 == 3) {
                        aVar.f6947d.f7020l = typedArray.getString(index);
                        c0085a.c(90, aVar.f6947d.f7020l);
                        if (aVar.f6947d.f7020l.indexOf("/") > 0) {
                            aVar.f6947d.f7022n = typedArray.getResourceId(index, -1);
                            c0085a.b(89, aVar.f6947d.f7022n);
                            aVar.f6947d.f7021m = -2;
                            c0085a.b(88, -2);
                        } else {
                            aVar.f6947d.f7021m = -1;
                            c0085a.b(88, -1);
                        }
                    } else {
                        C0086c c0086c2 = aVar.f6947d;
                        c0086c2.f7021m = typedArray.getInteger(index, c0086c2.f7022n);
                        c0085a.b(88, aVar.f6947d.f7021m);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6935i.get(index);
                    break;
                case 93:
                    c0085a.b(93, typedArray.getDimensionPixelSize(index, aVar.f6948e.N));
                    break;
                case 94:
                    c0085a.b(94, typedArray.getDimensionPixelSize(index, aVar.f6948e.U));
                    break;
                case 95:
                    L(c0085a, typedArray, index, 0);
                    break;
                case 96:
                    L(c0085a, typedArray, index, 1);
                    break;
                case 97:
                    c0085a.b(97, typedArray.getInt(index, aVar.f6948e.f6998q0));
                    break;
                case 98:
                    if (MotionLayout.R0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f6944a);
                        aVar.f6944a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f6945b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f6945b = typedArray.getString(index);
                    } else {
                        aVar.f6944a = typedArray.getResourceId(index, aVar.f6944a);
                    }
                    break;
                case 99:
                    c0085a.d(99, typedArray.getBoolean(index, aVar.f6948e.f6981i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(a aVar, int i6, float f6) {
        if (i6 == 19) {
            aVar.f6948e.f6979h = f6;
            return;
        }
        if (i6 == 20) {
            aVar.f6948e.f7006y = f6;
            return;
        }
        if (i6 == 37) {
            aVar.f6948e.f7007z = f6;
            return;
        }
        if (i6 == 60) {
            aVar.f6949f.f7030b = f6;
            return;
        }
        if (i6 == 63) {
            aVar.f6948e.D = f6;
            return;
        }
        if (i6 == 79) {
            aVar.f6947d.f7015g = f6;
            return;
        }
        if (i6 == 85) {
            aVar.f6947d.f7018j = f6;
            return;
        }
        if (i6 == 39) {
            aVar.f6948e.W = f6;
            return;
        }
        if (i6 == 40) {
            aVar.f6948e.V = f6;
            return;
        }
        switch (i6) {
            case 43:
                aVar.f6946c.f7026d = f6;
                break;
            case 44:
                e eVar = aVar.f6949f;
                eVar.f7042n = f6;
                eVar.f7041m = true;
                break;
            case 45:
                aVar.f6949f.f7031c = f6;
                break;
            case 46:
                aVar.f6949f.f7032d = f6;
                break;
            case 47:
                aVar.f6949f.f7033e = f6;
                break;
            case 48:
                aVar.f6949f.f7034f = f6;
                break;
            case 49:
                aVar.f6949f.f7035g = f6;
                break;
            case 50:
                aVar.f6949f.f7036h = f6;
                break;
            case 51:
                aVar.f6949f.f7038j = f6;
                break;
            case 52:
                aVar.f6949f.f7039k = f6;
                break;
            case 53:
                aVar.f6949f.f7040l = f6;
                break;
            default:
                switch (i6) {
                    case 67:
                        aVar.f6947d.f7017i = f6;
                        break;
                    case 68:
                        aVar.f6946c.f7027e = f6;
                        break;
                    case 69:
                        aVar.f6948e.f6976f0 = f6;
                        break;
                    case 70:
                        aVar.f6948e.f6978g0 = f6;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void T(a aVar, int i6, int i7) {
        if (i6 == 6) {
            aVar.f6948e.E = i7;
            return;
        }
        if (i6 == 7) {
            aVar.f6948e.F = i7;
            return;
        }
        if (i6 == 8) {
            aVar.f6948e.L = i7;
            return;
        }
        if (i6 == 27) {
            aVar.f6948e.G = i7;
            return;
        }
        if (i6 == 28) {
            aVar.f6948e.I = i7;
            return;
        }
        if (i6 == 41) {
            aVar.f6948e.X = i7;
            return;
        }
        if (i6 == 42) {
            aVar.f6948e.Y = i7;
            return;
        }
        if (i6 == 61) {
            aVar.f6948e.B = i7;
            return;
        }
        if (i6 == 62) {
            aVar.f6948e.C = i7;
            return;
        }
        if (i6 == 72) {
            aVar.f6948e.f6980h0 = i7;
            return;
        }
        if (i6 == 73) {
            aVar.f6948e.f6982i0 = i7;
            return;
        }
        if (i6 == 88) {
            aVar.f6947d.f7021m = i7;
            return;
        }
        if (i6 == 89) {
            aVar.f6947d.f7022n = i7;
            return;
        }
        switch (i6) {
            case 2:
                aVar.f6948e.K = i7;
                break;
            case 11:
                aVar.f6948e.R = i7;
                break;
            case 12:
                aVar.f6948e.S = i7;
                break;
            case 13:
                aVar.f6948e.O = i7;
                break;
            case 14:
                aVar.f6948e.Q = i7;
                break;
            case 15:
                aVar.f6948e.T = i7;
                break;
            case 16:
                aVar.f6948e.P = i7;
                break;
            case 17:
                aVar.f6948e.f6975f = i7;
                break;
            case 18:
                aVar.f6948e.f6977g = i7;
                break;
            case 31:
                aVar.f6948e.M = i7;
                break;
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                aVar.f6948e.J = i7;
                break;
            case 38:
                aVar.f6944a = i7;
                break;
            case 64:
                aVar.f6947d.f7010b = i7;
                break;
            case 66:
                aVar.f6947d.f7014f = i7;
                break;
            case 76:
                aVar.f6947d.f7013e = i7;
                break;
            case 78:
                aVar.f6946c.f7025c = i7;
                break;
            case 93:
                aVar.f6948e.N = i7;
                break;
            case 94:
                aVar.f6948e.U = i7;
                break;
            case 97:
                aVar.f6948e.f6998q0 = i7;
                break;
            default:
                switch (i6) {
                    case 21:
                        aVar.f6948e.f6973e = i7;
                        break;
                    case 22:
                        aVar.f6946c.f7024b = i7;
                        break;
                    case 23:
                        aVar.f6948e.f6971d = i7;
                        break;
                    case 24:
                        aVar.f6948e.H = i7;
                        break;
                    default:
                        switch (i6) {
                            case 54:
                                aVar.f6948e.Z = i7;
                                break;
                            case 55:
                                aVar.f6948e.f6966a0 = i7;
                                break;
                            case 56:
                                aVar.f6948e.f6968b0 = i7;
                                break;
                            case 57:
                                aVar.f6948e.f6970c0 = i7;
                                break;
                            case 58:
                                aVar.f6948e.f6972d0 = i7;
                                break;
                            case 59:
                                aVar.f6948e.f6974e0 = i7;
                                break;
                            default:
                                switch (i6) {
                                    case 82:
                                        aVar.f6947d.f7011c = i7;
                                        break;
                                    case 83:
                                        aVar.f6949f.f7037i = i7;
                                        break;
                                    case 84:
                                        aVar.f6947d.f7019k = i7;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void U(a aVar, int i6, String str) {
        if (i6 == 5) {
            aVar.f6948e.A = str;
            return;
        }
        if (i6 == 65) {
            aVar.f6947d.f7012d = str;
            return;
        }
        if (i6 == 74) {
            b bVar = aVar.f6948e;
            bVar.f6988l0 = str;
            bVar.f6986k0 = null;
        } else if (i6 == 77) {
            aVar.f6948e.f6990m0 = str;
        } else {
            if (i6 != 90) {
                return;
            }
            aVar.f6947d.f7020l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(a aVar, int i6, boolean z5) {
        if (i6 == 44) {
            aVar.f6949f.f7041m = z5;
            return;
        }
        if (i6 == 75) {
            aVar.f6948e.f6996p0 = z5;
        } else if (i6 == 80) {
            aVar.f6948e.f6992n0 = z5;
        } else {
            if (i6 != 81) {
                return;
            }
            aVar.f6948e.f6994o0 = z5;
        }
    }

    private String d0(int i6) {
        switch (i6) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public static a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, f.ConstraintOverride);
        P(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] x(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i6 = 0;
        int i7 = 0;
        while (i6 < strArrSplit.length) {
            String strTrim = strArrSplit[i6].trim();
            try {
                iIntValue = androidx.constraintlayout.widget.e.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i7] = iIntValue;
            i6++;
            i7++;
        }
        return i7 != strArrSplit.length ? Arrays.copyOf(iArr, i7) : iArr;
    }

    private a z(Context context, AttributeSet attributeSet, boolean z5) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z5 ? f.ConstraintOverride : f.Constraint);
        O(context, aVar, typedArrayObtainStyledAttributes, z5);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public a B(int i6) {
        if (this.f6943g.containsKey(Integer.valueOf(i6))) {
            return this.f6943g.get(Integer.valueOf(i6));
        }
        return null;
    }

    public int C(int i6) {
        return A(i6).f6948e.f6973e;
    }

    public int[] D() {
        Integer[] numArr = (Integer[]) this.f6943g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6] = numArr[i6].intValue();
        }
        return iArr;
    }

    public a E(int i6) {
        return A(i6);
    }

    public int F(int i6) {
        return A(i6).f6946c.f7024b;
    }

    public int G(int i6) {
        return A(i6).f6946c.f7025c;
    }

    public int H(int i6) {
        return A(i6).f6948e.f6971d;
    }

    public void I(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarZ = z(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarZ.f6948e.f6965a = true;
                    }
                    this.f6943g.put(Integer.valueOf(aVarZ.f6944a), aVarZ);
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void J(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarZ = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6948e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6947d.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6946c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6949f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarZ.f6948e;
                                bVar.f6965a = true;
                                bVar.f6967b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarZ.f6948e.f6984j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarZ == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    androidx.constraintlayout.widget.a.i(context, xmlPullParser, aVarZ.f6950g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f6943g.put(Integer.valueOf(aVarZ.f6944a), aVarZ);
                    aVarZ = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    public void Q(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6942f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6943g.containsKey(Integer.valueOf(id))) {
                this.f6943g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6943g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f6948e.f6967b) {
                    aVar.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f6948e.f6986k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f6948e.f6996p0 = barrier.getAllowsGoneWidget();
                            aVar.f6948e.f6980h0 = barrier.getType();
                            aVar.f6948e.f6982i0 = barrier.getMargin();
                        }
                    }
                    aVar.f6948e.f6967b = true;
                }
                d dVar = aVar.f6946c;
                if (!dVar.f7023a) {
                    dVar.f7024b = childAt.getVisibility();
                    aVar.f6946c.f7026d = childAt.getAlpha();
                    aVar.f6946c.f7023a = true;
                }
                e eVar = aVar.f6949f;
                if (!eVar.f7029a) {
                    eVar.f7029a = true;
                    eVar.f7030b = childAt.getRotation();
                    aVar.f6949f.f7031c = childAt.getRotationX();
                    aVar.f6949f.f7032d = childAt.getRotationY();
                    aVar.f6949f.f7033e = childAt.getScaleX();
                    aVar.f6949f.f7034f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f6949f;
                        eVar2.f7035g = pivotX;
                        eVar2.f7036h = pivotY;
                    }
                    aVar.f6949f.f7038j = childAt.getTranslationX();
                    aVar.f6949f.f7039k = childAt.getTranslationY();
                    aVar.f6949f.f7040l = childAt.getTranslationZ();
                    e eVar3 = aVar.f6949f;
                    if (eVar3.f7041m) {
                        eVar3.f7042n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void R(c cVar) {
        for (Integer num : cVar.f6943g.keySet()) {
            num.intValue();
            a aVar = cVar.f6943g.get(num);
            if (!this.f6943g.containsKey(num)) {
                this.f6943g.put(num, new a());
            }
            a aVar2 = this.f6943g.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f6948e;
                if (!bVar.f6967b) {
                    bVar.a(aVar.f6948e);
                }
                d dVar = aVar2.f6946c;
                if (!dVar.f7023a) {
                    dVar.a(aVar.f6946c);
                }
                e eVar = aVar2.f6949f;
                if (!eVar.f7029a) {
                    eVar.a(aVar.f6949f);
                }
                C0086c c0086c = aVar2.f6947d;
                if (!c0086c.f7009a) {
                    c0086c.a(aVar.f6947d);
                }
                for (String str : aVar.f6950g.keySet()) {
                    if (!aVar2.f6950g.containsKey(str)) {
                        aVar2.f6950g.put(str, aVar.f6950g.get(str));
                    }
                }
            }
        }
    }

    public void W(int i6, String str) {
        A(i6).f6948e.A = str;
    }

    public void X(boolean z5) {
        this.f6942f = z5;
    }

    public void Y(int i6, int i7) {
        A(i6).f6948e.f6975f = i7;
        A(i6).f6948e.f6977g = -1;
        A(i6).f6948e.f6979h = -1.0f;
    }

    public void Z(int i6, int i7) {
        A(i6).f6948e.f6977g = i7;
        A(i6).f6948e.f6975f = -1;
        A(i6).f6948e.f6979h = -1.0f;
    }

    public void a0(int i6, float f6) {
        A(i6).f6948e.f6979h = f6;
        A(i6).f6948e.f6977g = -1;
        A(i6).f6948e.f6975f = -1;
    }

    public void b0(boolean z5) {
        this.f6937a = z5;
    }

    public void c0(int i6, float f6) {
        A(i6).f6948e.f7007z = f6;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6943g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6942f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f6943g.containsKey(Integer.valueOf(id)) && (aVar = this.f6943g.get(Integer.valueOf(id))) != null) {
                    androidx.constraintlayout.widget.a.j(childAt, aVar.f6950g);
                }
            }
        }
    }

    public void h(c cVar) {
        for (a aVar : cVar.f6943g.values()) {
            if (aVar.f6951h != null) {
                if (aVar.f6945b != null) {
                    Iterator<Integer> it = this.f6943g.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarB = B(it.next().intValue());
                        String str = aVarB.f6948e.f6990m0;
                        if (str != null && aVar.f6945b.matches(str)) {
                            aVar.f6951h.e(aVarB);
                            aVarB.f6950g.putAll((HashMap) aVar.f6950g.clone());
                        }
                    }
                } else {
                    aVar.f6951h.e(B(aVar.f6944a));
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(ConstraintHelper constraintHelper, e4.e eVar, ConstraintLayout.b bVar, SparseArray<e4.e> sparseArray) {
        a aVar;
        int id = constraintHelper.getId();
        if (this.f6943g.containsKey(Integer.valueOf(id)) && (aVar = this.f6943g.get(Integer.valueOf(id))) != null && (eVar instanceof j)) {
            constraintHelper.q(aVar, (j) eVar, bVar, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z5) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f6943g.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6943g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6942f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f6943g.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = this.f6943g.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f6948e.f6984j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f6948e.f6980h0);
                            barrier.setMargin(aVar.f6948e.f6982i0);
                            barrier.setAllowsGoneWidget(aVar.f6948e.f6996p0);
                            b bVar = aVar.f6948e;
                            int[] iArr = bVar.f6986k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f6988l0;
                                if (str != null) {
                                    bVar.f6986k0 = x(barrier, str);
                                    barrier.setReferencedIds(aVar.f6948e.f6986k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.b();
                        aVar.e(bVar2);
                        if (z5) {
                            androidx.constraintlayout.widget.a.j(childAt, aVar.f6950g);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f6946c;
                        if (dVar.f7025c == 0) {
                            childAt.setVisibility(dVar.f7024b);
                        }
                        childAt.setAlpha(aVar.f6946c.f7026d);
                        childAt.setRotation(aVar.f6949f.f7030b);
                        childAt.setRotationX(aVar.f6949f.f7031c);
                        childAt.setRotationY(aVar.f6949f.f7032d);
                        childAt.setScaleX(aVar.f6949f.f7033e);
                        childAt.setScaleY(aVar.f6949f.f7034f);
                        e eVar = aVar.f6949f;
                        if (eVar.f7037i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f6949f.f7037i);
                            if (viewFindViewById != null) {
                                float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left2 = left - childAt.getLeft();
                                    float top2 = top - childAt.getTop();
                                    childAt.setPivotX(left2);
                                    childAt.setPivotY(top2);
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f7035g)) {
                                childAt.setPivotX(aVar.f6949f.f7035g);
                            }
                            if (!Float.isNaN(aVar.f6949f.f7036h)) {
                                childAt.setPivotY(aVar.f6949f.f7036h);
                            }
                        }
                        childAt.setTranslationX(aVar.f6949f.f7038j);
                        childAt.setTranslationY(aVar.f6949f.f7039k);
                        childAt.setTranslationZ(aVar.f6949f.f7040l);
                        e eVar2 = aVar.f6949f;
                        if (eVar2.f7041m) {
                            childAt.setElevation(eVar2.f7042n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f6943g.get(num);
            if (aVar2 != null) {
                if (aVar2.f6948e.f6984j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f6948e;
                    int[] iArr2 = bVar3.f6986k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f6988l0;
                        if (str2 != null) {
                            bVar3.f6986k0 = x(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f6948e.f6986k0);
                        }
                    }
                    barrier2.setType(aVar2.f6948e.f6980h0);
                    barrier2.setMargin(aVar2.f6948e.f6982i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.x();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f6948e.f6965a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.e(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = constraintLayout.getChildAt(i7);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).k(constraintLayout);
            }
        }
    }

    public void l(int i6, ConstraintLayout.b bVar) {
        a aVar;
        if (!this.f6943g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6943g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(int i6, int i7) {
        a aVar;
        if (!this.f6943g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6943g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        switch (i7) {
            case 1:
                b bVar = aVar.f6948e;
                bVar.f6985k = -1;
                bVar.f6983j = -1;
                bVar.H = -1;
                bVar.O = androidx.customview.widget.a.INVALID_ID;
                return;
            case 2:
                b bVar2 = aVar.f6948e;
                bVar2.f6989m = -1;
                bVar2.f6987l = -1;
                bVar2.I = -1;
                bVar2.Q = androidx.customview.widget.a.INVALID_ID;
                return;
            case 3:
                b bVar3 = aVar.f6948e;
                bVar3.f6993o = -1;
                bVar3.f6991n = -1;
                bVar3.J = 0;
                bVar3.P = androidx.customview.widget.a.INVALID_ID;
                return;
            case 4:
                b bVar4 = aVar.f6948e;
                bVar4.f6995p = -1;
                bVar4.f6997q = -1;
                bVar4.K = 0;
                bVar4.R = androidx.customview.widget.a.INVALID_ID;
                return;
            case 5:
                b bVar5 = aVar.f6948e;
                bVar5.f6999r = -1;
                bVar5.f7000s = -1;
                bVar5.f7001t = -1;
                bVar5.N = 0;
                bVar5.U = androidx.customview.widget.a.INVALID_ID;
                return;
            case 6:
                b bVar6 = aVar.f6948e;
                bVar6.f7002u = -1;
                bVar6.f7003v = -1;
                bVar6.M = 0;
                bVar6.T = androidx.customview.widget.a.INVALID_ID;
                return;
            case 7:
                b bVar7 = aVar.f6948e;
                bVar7.f7004w = -1;
                bVar7.f7005x = -1;
                bVar7.L = 0;
                bVar7.S = androidx.customview.widget.a.INVALID_ID;
                return;
            case 8:
                b bVar8 = aVar.f6948e;
                bVar8.D = -1.0f;
                bVar8.C = -1;
                bVar8.B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o(Context context, int i6) {
        p((ConstraintLayout) LayoutInflater.from(context).inflate(i6, (ViewGroup) null));
    }

    public void p(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f6943g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6942f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6943g.containsKey(Integer.valueOf(id))) {
                this.f6943g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6943g.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f6950g = androidx.constraintlayout.widget.a.b(this.f6941e, childAt);
                aVar.g(id, bVar);
                aVar.f6946c.f7024b = childAt.getVisibility();
                aVar.f6946c.f7026d = childAt.getAlpha();
                aVar.f6949f.f7030b = childAt.getRotation();
                aVar.f6949f.f7031c = childAt.getRotationX();
                aVar.f6949f.f7032d = childAt.getRotationY();
                aVar.f6949f.f7033e = childAt.getScaleX();
                aVar.f6949f.f7034f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f6949f;
                    eVar.f7035g = pivotX;
                    eVar.f7036h = pivotY;
                }
                aVar.f6949f.f7038j = childAt.getTranslationX();
                aVar.f6949f.f7039k = childAt.getTranslationY();
                aVar.f6949f.f7040l = childAt.getTranslationZ();
                e eVar2 = aVar.f6949f;
                if (eVar2.f7041m) {
                    eVar2.f7042n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f6948e.f6996p0 = barrier.getAllowsGoneWidget();
                    aVar.f6948e.f6986k0 = barrier.getReferencedIds();
                    aVar.f6948e.f6980h0 = barrier.getType();
                    aVar.f6948e.f6982i0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(c cVar) {
        this.f6943g.clear();
        for (Integer num : cVar.f6943g.keySet()) {
            a aVar = cVar.f6943g.get(num);
            if (aVar != null) {
                this.f6943g.put(num, aVar.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f6943g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraints.getChildAt(i6);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6942f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6943g.containsKey(Integer.valueOf(id))) {
                this.f6943g.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f6943g.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.i((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.h(id, aVar);
            }
        }
    }

    public void s(int i6, int i7, int i8, int i9) {
        if (!this.f6943g.containsKey(Integer.valueOf(i6))) {
            this.f6943g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6943g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6948e;
                    bVar.f6983j = i8;
                    bVar.f6985k = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar2 = aVar.f6948e;
                    bVar2.f6985k = i8;
                    bVar2.f6983j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + d0(i9) + " undefined");
                }
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6948e;
                    bVar3.f6987l = i8;
                    bVar3.f6989m = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar4 = aVar.f6948e;
                    bVar4.f6989m = i8;
                    bVar4.f6987l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6948e;
                    bVar5.f6991n = i8;
                    bVar5.f6993o = -1;
                    bVar5.f6999r = -1;
                    bVar5.f7000s = -1;
                    bVar5.f7001t = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar6 = aVar.f6948e;
                bVar6.f6993o = i8;
                bVar6.f6991n = -1;
                bVar6.f6999r = -1;
                bVar6.f7000s = -1;
                bVar6.f7001t = -1;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6948e;
                    bVar7.f6997q = i8;
                    bVar7.f6995p = -1;
                    bVar7.f6999r = -1;
                    bVar7.f7000s = -1;
                    bVar7.f7001t = -1;
                    return;
                }
                if (i9 != 3) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar8 = aVar.f6948e;
                bVar8.f6995p = i8;
                bVar8.f6997q = -1;
                bVar8.f6999r = -1;
                bVar8.f7000s = -1;
                bVar8.f7001t = -1;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6948e;
                    bVar9.f6999r = i8;
                    bVar9.f6997q = -1;
                    bVar9.f6995p = -1;
                    bVar9.f6991n = -1;
                    bVar9.f6993o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6948e;
                    bVar10.f7000s = i8;
                    bVar10.f6997q = -1;
                    bVar10.f6995p = -1;
                    bVar10.f6991n = -1;
                    bVar10.f6993o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar11 = aVar.f6948e;
                bVar11.f7001t = i8;
                bVar11.f6997q = -1;
                bVar11.f6995p = -1;
                bVar11.f6991n = -1;
                bVar11.f6993o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6948e;
                    bVar12.f7003v = i8;
                    bVar12.f7002u = -1;
                    return;
                } else if (i9 == 7) {
                    b bVar13 = aVar.f6948e;
                    bVar13.f7002u = i8;
                    bVar13.f7003v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6948e;
                    bVar14.f7005x = i8;
                    bVar14.f7004w = -1;
                    return;
                } else if (i9 == 6) {
                    b bVar15 = aVar.f6948e;
                    bVar15.f7004w = i8;
                    bVar15.f7005x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            default:
                throw new IllegalArgumentException(d0(i7) + " to " + d0(i9) + " unknown");
        }
    }

    public void t(int i6, int i7, int i8, int i9, int i10) {
        if (!this.f6943g.containsKey(Integer.valueOf(i6))) {
            this.f6943g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6943g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6948e;
                    bVar.f6983j = i8;
                    bVar.f6985k = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("Left to " + d0(i9) + " undefined");
                    }
                    b bVar2 = aVar.f6948e;
                    bVar2.f6985k = i8;
                    bVar2.f6983j = -1;
                }
                aVar.f6948e.H = i10;
                return;
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6948e;
                    bVar3.f6987l = i8;
                    bVar3.f6989m = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar4 = aVar.f6948e;
                    bVar4.f6989m = i8;
                    bVar4.f6987l = -1;
                }
                aVar.f6948e.I = i10;
                return;
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6948e;
                    bVar5.f6991n = i8;
                    bVar5.f6993o = -1;
                    bVar5.f6999r = -1;
                    bVar5.f7000s = -1;
                    bVar5.f7001t = -1;
                } else {
                    if (i9 != 4) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar6 = aVar.f6948e;
                    bVar6.f6993o = i8;
                    bVar6.f6991n = -1;
                    bVar6.f6999r = -1;
                    bVar6.f7000s = -1;
                    bVar6.f7001t = -1;
                }
                aVar.f6948e.J = i10;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6948e;
                    bVar7.f6997q = i8;
                    bVar7.f6995p = -1;
                    bVar7.f6999r = -1;
                    bVar7.f7000s = -1;
                    bVar7.f7001t = -1;
                } else {
                    if (i9 != 3) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar8 = aVar.f6948e;
                    bVar8.f6995p = i8;
                    bVar8.f6997q = -1;
                    bVar8.f6999r = -1;
                    bVar8.f7000s = -1;
                    bVar8.f7001t = -1;
                }
                aVar.f6948e.K = i10;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6948e;
                    bVar9.f6999r = i8;
                    bVar9.f6997q = -1;
                    bVar9.f6995p = -1;
                    bVar9.f6991n = -1;
                    bVar9.f6993o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6948e;
                    bVar10.f7000s = i8;
                    bVar10.f6997q = -1;
                    bVar10.f6995p = -1;
                    bVar10.f6991n = -1;
                    bVar10.f6993o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar11 = aVar.f6948e;
                bVar11.f7001t = i8;
                bVar11.f6997q = -1;
                bVar11.f6995p = -1;
                bVar11.f6991n = -1;
                bVar11.f6993o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6948e;
                    bVar12.f7003v = i8;
                    bVar12.f7002u = -1;
                } else {
                    if (i9 != 7) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar13 = aVar.f6948e;
                    bVar13.f7002u = i8;
                    bVar13.f7003v = -1;
                }
                aVar.f6948e.M = i10;
                return;
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6948e;
                    bVar14.f7005x = i8;
                    bVar14.f7004w = -1;
                } else {
                    if (i9 != 6) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar15 = aVar.f6948e;
                    bVar15.f7004w = i8;
                    bVar15.f7005x = -1;
                }
                aVar.f6948e.L = i10;
                return;
            default:
                throw new IllegalArgumentException(d0(i7) + " to " + d0(i9) + " unknown");
        }
    }

    public void u(int i6, int i7, int i8, float f6) {
        b bVar = A(i6).f6948e;
        bVar.B = i7;
        bVar.C = i8;
        bVar.D = f6;
    }

    public void v(int i6, int i7) {
        A(i6).f6948e.f6973e = i7;
    }

    public void w(int i6, int i7) {
        A(i6).f6948e.f6971d = i7;
    }

    public void y(int i6, int i7, int i8, int i9, int[] iArr, float[] fArr, int i10) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            A(iArr[0]).f6948e.V = fArr[0];
        }
        A(iArr[0]).f6948e.Y = i10;
        t(iArr[0], 3, i6, i7, 0);
        for (int i11 = 1; i11 < iArr.length; i11++) {
            int i12 = i11 - 1;
            t(iArr[i11], 3, iArr[i12], 4, 0);
            t(iArr[i12], 4, iArr[i11], 3, 0);
            if (fArr != null) {
                A(iArr[i11]).f6948e.V = fArr[i11];
            }
        }
        t(iArr[iArr.length - 1], 4, i8, i9, 0);
    }
}
