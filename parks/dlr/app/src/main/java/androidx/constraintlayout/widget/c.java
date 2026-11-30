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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f6940h = {0, 4, 8};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SparseIntArray f6941i = new SparseIntArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f6942j = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6945c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6946d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f6947e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6948f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<Integer, a> f6949g = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f6951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6952c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0086c f6953d = new C0086c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f6954e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f6955f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f6956g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0085a f6957h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        static class C0085a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f6958a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f6959b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6960c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f6961d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f6962e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6963f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f6964g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f6965h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f6966i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f6967j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f6968k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f6969l = 0;

            C0085a() {
            }

            void a(int i6, float f6) {
                int i7 = this.f6963f;
                int[] iArr = this.f6961d;
                if (i7 >= iArr.length) {
                    this.f6961d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f6962e;
                    this.f6962e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f6961d;
                int i8 = this.f6963f;
                iArr2[i8] = i6;
                float[] fArr2 = this.f6962e;
                this.f6963f = i8 + 1;
                fArr2[i8] = f6;
            }

            void b(int i6, int i7) {
                int i8 = this.f6960c;
                int[] iArr = this.f6958a;
                if (i8 >= iArr.length) {
                    this.f6958a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f6959b;
                    this.f6959b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f6958a;
                int i9 = this.f6960c;
                iArr3[i9] = i6;
                int[] iArr4 = this.f6959b;
                this.f6960c = i9 + 1;
                iArr4[i9] = i7;
            }

            void c(int i6, String str) {
                int i7 = this.f6966i;
                int[] iArr = this.f6964g;
                if (i7 >= iArr.length) {
                    this.f6964g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f6965h;
                    this.f6965h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f6964g;
                int i8 = this.f6966i;
                iArr2[i8] = i6;
                String[] strArr2 = this.f6965h;
                this.f6966i = i8 + 1;
                strArr2[i8] = str;
            }

            void d(int i6, boolean z5) {
                int i7 = this.f6969l;
                int[] iArr = this.f6967j;
                if (i7 >= iArr.length) {
                    this.f6967j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f6968k;
                    this.f6968k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f6967j;
                int i8 = this.f6969l;
                iArr2[i8] = i6;
                boolean[] zArr2 = this.f6968k;
                this.f6969l = i8 + 1;
                zArr2[i8] = z5;
            }

            void e(a aVar) {
                for (int i6 = 0; i6 < this.f6960c; i6++) {
                    c.T(aVar, this.f6958a[i6], this.f6959b[i6]);
                }
                for (int i7 = 0; i7 < this.f6963f; i7++) {
                    c.S(aVar, this.f6961d[i7], this.f6962e[i7]);
                }
                for (int i8 = 0; i8 < this.f6966i; i8++) {
                    c.U(aVar, this.f6964g[i8], this.f6965h[i8]);
                }
                for (int i9 = 0; i9 < this.f6969l; i9++) {
                    c.V(aVar, this.f6967j[i9], this.f6968k[i9]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i6, ConstraintLayout.b bVar) {
            this.f6950a = i6;
            b bVar2 = this.f6954e;
            bVar2.f6989j = bVar.f6855e;
            bVar2.f6991k = bVar.f6857f;
            bVar2.f6993l = bVar.f6859g;
            bVar2.f6995m = bVar.f6861h;
            bVar2.f6997n = bVar.f6863i;
            bVar2.f6999o = bVar.f6865j;
            bVar2.f7001p = bVar.f6867k;
            bVar2.f7003q = bVar.f6869l;
            bVar2.f7005r = bVar.f6871m;
            bVar2.f7006s = bVar.f6873n;
            bVar2.f7007t = bVar.f6875o;
            bVar2.f7008u = bVar.f6883s;
            bVar2.f7009v = bVar.f6885t;
            bVar2.f7010w = bVar.f6887u;
            bVar2.f7011x = bVar.f6889v;
            bVar2.f7012y = bVar.G;
            bVar2.f7013z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f6877p;
            bVar2.C = bVar.f6879q;
            bVar2.D = bVar.f6881r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f6985h = bVar.f6851c;
            bVar2.f6981f = bVar.f6847a;
            bVar2.f6983g = bVar.f6849b;
            bVar2.f6977d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f6979e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f6998n0 = bVar.f6848a0;
            bVar2.f7000o0 = bVar.f6850b0;
            bVar2.Z = bVar.P;
            bVar2.f6972a0 = bVar.Q;
            bVar2.f6974b0 = bVar.T;
            bVar2.f6976c0 = bVar.U;
            bVar2.f6978d0 = bVar.R;
            bVar2.f6980e0 = bVar.S;
            bVar2.f6982f0 = bVar.V;
            bVar2.f6984g0 = bVar.W;
            bVar2.f6996m0 = bVar.f6852c0;
            bVar2.P = bVar.f6893x;
            bVar2.R = bVar.f6895z;
            bVar2.O = bVar.f6891w;
            bVar2.Q = bVar.f6894y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f7004q0 = bVar.f6854d0;
            bVar2.L = bVar.getMarginEnd();
            this.f6954e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i6, Constraints.a aVar) {
            g(i6, aVar);
            this.f6952c.f7032d = aVar.f6906x0;
            e eVar = this.f6955f;
            eVar.f7036b = aVar.A0;
            eVar.f7037c = aVar.B0;
            eVar.f7038d = aVar.C0;
            eVar.f7039e = aVar.D0;
            eVar.f7040f = aVar.E0;
            eVar.f7041g = aVar.F0;
            eVar.f7042h = aVar.G0;
            eVar.f7044j = aVar.H0;
            eVar.f7045k = aVar.I0;
            eVar.f7046l = aVar.J0;
            eVar.f7048n = aVar.f6908z0;
            eVar.f7047m = aVar.f6907y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i6, Constraints.a aVar) {
            h(i6, aVar);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f6954e;
                bVar.f6990j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f6986h0 = barrier.getType();
                this.f6954e.f6992k0 = barrier.getReferencedIds();
                this.f6954e.f6988i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0085a c0085a = this.f6957h;
            if (c0085a != null) {
                c0085a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.f6954e;
            bVar.f6855e = bVar2.f6989j;
            bVar.f6857f = bVar2.f6991k;
            bVar.f6859g = bVar2.f6993l;
            bVar.f6861h = bVar2.f6995m;
            bVar.f6863i = bVar2.f6997n;
            bVar.f6865j = bVar2.f6999o;
            bVar.f6867k = bVar2.f7001p;
            bVar.f6869l = bVar2.f7003q;
            bVar.f6871m = bVar2.f7005r;
            bVar.f6873n = bVar2.f7006s;
            bVar.f6875o = bVar2.f7007t;
            bVar.f6883s = bVar2.f7008u;
            bVar.f6885t = bVar2.f7009v;
            bVar.f6887u = bVar2.f7010w;
            bVar.f6889v = bVar2.f7011x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f6893x = bVar2.P;
            bVar.f6895z = bVar2.R;
            bVar.G = bVar2.f7012y;
            bVar.H = bVar2.f7013z;
            bVar.f6877p = bVar2.B;
            bVar.f6879q = bVar2.C;
            bVar.f6881r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f6848a0 = bVar2.f6998n0;
            bVar.f6850b0 = bVar2.f7000o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f6972a0;
            bVar.T = bVar2.f6974b0;
            bVar.U = bVar2.f6976c0;
            bVar.R = bVar2.f6978d0;
            bVar.S = bVar2.f6980e0;
            bVar.V = bVar2.f6982f0;
            bVar.W = bVar2.f6984g0;
            bVar.Z = bVar2.G;
            bVar.f6851c = bVar2.f6985h;
            bVar.f6847a = bVar2.f6981f;
            bVar.f6849b = bVar2.f6983g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f6977d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f6979e;
            String str = bVar2.f6996m0;
            if (str != null) {
                bVar.f6852c0 = str;
            }
            bVar.f6854d0 = bVar2.f7004q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f6954e.L);
            bVar.b();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f6954e.a(this.f6954e);
            aVar.f6953d.a(this.f6953d);
            aVar.f6952c.a(this.f6952c);
            aVar.f6955f.a(this.f6955f);
            aVar.f6950a = this.f6950a;
            aVar.f6957h = this.f6957h;
            return aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f6970r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6979e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f6992k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f6994l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f6996m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6971a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6973b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6975c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6981f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6983g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6985h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6987i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6989j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6991k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6993l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6995m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f6997n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6999o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f7001p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f7003q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f7005r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f7006s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7007t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f7008u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f7009v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f7010w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f7011x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f7012y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f7013z = 0.5f;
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
        public int f6972a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f6974b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f6976c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f6978d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f6980e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f6982f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f6984g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f6986h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f6988i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f6990j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f6998n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f7000o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f7002p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f7004q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6970r0 = sparseIntArray;
            sparseIntArray.append(f.b8, 24);
            f6970r0.append(f.c8, 25);
            f6970r0.append(f.e8, 28);
            f6970r0.append(f.f8, 29);
            f6970r0.append(f.k8, 35);
            f6970r0.append(f.j8, 34);
            f6970r0.append(f.L7, 4);
            f6970r0.append(f.K7, 3);
            f6970r0.append(f.I7, 1);
            f6970r0.append(f.q8, 6);
            f6970r0.append(f.r8, 7);
            f6970r0.append(f.S7, 17);
            f6970r0.append(f.T7, 18);
            f6970r0.append(f.U7, 19);
            f6970r0.append(f.E7, 90);
            f6970r0.append(f.q7, 26);
            f6970r0.append(f.g8, 31);
            f6970r0.append(f.h8, 32);
            f6970r0.append(f.R7, 10);
            f6970r0.append(f.Q7, 9);
            f6970r0.append(f.u8, 13);
            f6970r0.append(f.x8, 16);
            f6970r0.append(f.v8, 14);
            f6970r0.append(f.s8, 11);
            f6970r0.append(f.w8, 15);
            f6970r0.append(f.t8, 12);
            f6970r0.append(f.n8, 38);
            f6970r0.append(f.Z7, 37);
            f6970r0.append(f.Y7, 39);
            f6970r0.append(f.m8, 40);
            f6970r0.append(f.X7, 20);
            f6970r0.append(f.l8, 36);
            f6970r0.append(f.P7, 5);
            f6970r0.append(f.a8, 91);
            f6970r0.append(f.i8, 91);
            f6970r0.append(f.d8, 91);
            f6970r0.append(f.J7, 91);
            f6970r0.append(f.H7, 91);
            f6970r0.append(f.t7, 23);
            f6970r0.append(f.v7, 27);
            f6970r0.append(f.x7, 30);
            f6970r0.append(f.y7, 8);
            f6970r0.append(f.u7, 33);
            f6970r0.append(f.w7, 2);
            f6970r0.append(f.r7, 22);
            f6970r0.append(f.s7, 21);
            f6970r0.append(f.o8, 41);
            f6970r0.append(f.V7, 42);
            f6970r0.append(f.G7, 41);
            f6970r0.append(f.F7, 42);
            f6970r0.append(f.y8, 76);
            f6970r0.append(f.M7, 61);
            f6970r0.append(f.O7, 62);
            f6970r0.append(f.N7, 63);
            f6970r0.append(f.p8, 69);
            f6970r0.append(f.W7, 70);
            f6970r0.append(f.C7, 71);
            f6970r0.append(f.A7, 72);
            f6970r0.append(f.B7, 73);
            f6970r0.append(f.D7, 74);
            f6970r0.append(f.z7, 75);
        }

        public void a(b bVar) {
            this.f6971a = bVar.f6971a;
            this.f6977d = bVar.f6977d;
            this.f6973b = bVar.f6973b;
            this.f6979e = bVar.f6979e;
            this.f6981f = bVar.f6981f;
            this.f6983g = bVar.f6983g;
            this.f6985h = bVar.f6985h;
            this.f6987i = bVar.f6987i;
            this.f6989j = bVar.f6989j;
            this.f6991k = bVar.f6991k;
            this.f6993l = bVar.f6993l;
            this.f6995m = bVar.f6995m;
            this.f6997n = bVar.f6997n;
            this.f6999o = bVar.f6999o;
            this.f7001p = bVar.f7001p;
            this.f7003q = bVar.f7003q;
            this.f7005r = bVar.f7005r;
            this.f7006s = bVar.f7006s;
            this.f7007t = bVar.f7007t;
            this.f7008u = bVar.f7008u;
            this.f7009v = bVar.f7009v;
            this.f7010w = bVar.f7010w;
            this.f7011x = bVar.f7011x;
            this.f7012y = bVar.f7012y;
            this.f7013z = bVar.f7013z;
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
            this.f6972a0 = bVar.f6972a0;
            this.f6974b0 = bVar.f6974b0;
            this.f6976c0 = bVar.f6976c0;
            this.f6978d0 = bVar.f6978d0;
            this.f6980e0 = bVar.f6980e0;
            this.f6982f0 = bVar.f6982f0;
            this.f6984g0 = bVar.f6984g0;
            this.f6986h0 = bVar.f6986h0;
            this.f6988i0 = bVar.f6988i0;
            this.f6990j0 = bVar.f6990j0;
            this.f6996m0 = bVar.f6996m0;
            int[] iArr = bVar.f6992k0;
            if (iArr == null || bVar.f6994l0 != null) {
                this.f6992k0 = null;
            } else {
                this.f6992k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f6994l0 = bVar.f6994l0;
            this.f6998n0 = bVar.f6998n0;
            this.f7000o0 = bVar.f7000o0;
            this.f7002p0 = bVar.f7002p0;
            this.f7004q0 = bVar.f7004q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.p7);
            this.f6973b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                int i7 = f6970r0.get(index);
                switch (i7) {
                    case 1:
                        this.f7005r = c.K(typedArrayObtainStyledAttributes, index, this.f7005r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f7003q = c.K(typedArrayObtainStyledAttributes, index, this.f7003q);
                        break;
                    case 4:
                        this.f7001p = c.K(typedArrayObtainStyledAttributes, index, this.f7001p);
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
                        this.f7011x = c.K(typedArrayObtainStyledAttributes, index, this.f7011x);
                        break;
                    case 10:
                        this.f7010w = c.K(typedArrayObtainStyledAttributes, index, this.f7010w);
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
                        this.f6981f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6981f);
                        break;
                    case 18:
                        this.f6983g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6983g);
                        break;
                    case 19:
                        this.f6985h = typedArrayObtainStyledAttributes.getFloat(index, this.f6985h);
                        break;
                    case 20:
                        this.f7012y = typedArrayObtainStyledAttributes.getFloat(index, this.f7012y);
                        break;
                    case 21:
                        this.f6979e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6979e);
                        break;
                    case 22:
                        this.f6977d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6977d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f6989j = c.K(typedArrayObtainStyledAttributes, index, this.f6989j);
                        break;
                    case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                        this.f6991k = c.K(typedArrayObtainStyledAttributes, index, this.f6991k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f6993l = c.K(typedArrayObtainStyledAttributes, index, this.f6993l);
                        break;
                    case 29:
                        this.f6995m = c.K(typedArrayObtainStyledAttributes, index, this.f6995m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f7008u = c.K(typedArrayObtainStyledAttributes, index, this.f7008u);
                        break;
                    case 32:
                        this.f7009v = c.K(typedArrayObtainStyledAttributes, index, this.f7009v);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                        this.f6999o = c.K(typedArrayObtainStyledAttributes, index, this.f6999o);
                        break;
                    case 35:
                        this.f6997n = c.K(typedArrayObtainStyledAttributes, index, this.f6997n);
                        break;
                    case 36:
                        this.f7013z = typedArrayObtainStyledAttributes.getFloat(index, this.f7013z);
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
                                        this.f6982f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f6984g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f6986h0 = typedArrayObtainStyledAttributes.getInt(index, this.f6986h0);
                                        break;
                                    case 73:
                                        this.f6988i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6988i0);
                                        break;
                                    case 74:
                                        this.f6994l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f7002p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f7002p0);
                                        break;
                                    case 76:
                                        this.f7004q0 = typedArrayObtainStyledAttributes.getInt(index, this.f7004q0);
                                        break;
                                    case 77:
                                        this.f7006s = c.K(typedArrayObtainStyledAttributes, index, this.f7006s);
                                        break;
                                    case 78:
                                        this.f7007t = c.K(typedArrayObtainStyledAttributes, index, this.f7007t);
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
                                        this.f6972a0 = typedArrayObtainStyledAttributes.getInt(index, this.f6972a0);
                                        break;
                                    case 83:
                                        this.f6976c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6976c0);
                                        break;
                                    case 84:
                                        this.f6974b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6974b0);
                                        break;
                                    case 85:
                                        this.f6980e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6980e0);
                                        break;
                                    case 86:
                                        this.f6978d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6978d0);
                                        break;
                                    case 87:
                                        this.f6998n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6998n0);
                                        break;
                                    case 88:
                                        this.f7000o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f7000o0);
                                        break;
                                    case 89:
                                        this.f6996m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f6987i = typedArrayObtainStyledAttributes.getBoolean(index, this.f6987i);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        f6970r0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f6970r0.get(index);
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
        private static SparseIntArray f7014o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7015a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7016b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7017c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f7018d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f7019e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f7020f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f7021g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7022h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f7023i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f7024j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7025k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f7026l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f7027m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f7028n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7014o = sparseIntArray;
            sparseIntArray.append(f.K8, 1);
            f7014o.append(f.M8, 2);
            f7014o.append(f.Q8, 3);
            f7014o.append(f.J8, 4);
            f7014o.append(f.I8, 5);
            f7014o.append(f.H8, 6);
            f7014o.append(f.L8, 7);
            f7014o.append(f.P8, 8);
            f7014o.append(f.O8, 9);
            f7014o.append(f.N8, 10);
        }

        public void a(C0086c c0086c) {
            this.f7015a = c0086c.f7015a;
            this.f7016b = c0086c.f7016b;
            this.f7018d = c0086c.f7018d;
            this.f7019e = c0086c.f7019e;
            this.f7020f = c0086c.f7020f;
            this.f7023i = c0086c.f7023i;
            this.f7021g = c0086c.f7021g;
            this.f7022h = c0086c.f7022h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.G8);
            this.f7015a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f7014o.get(index)) {
                    case 1:
                        this.f7023i = typedArrayObtainStyledAttributes.getFloat(index, this.f7023i);
                        break;
                    case 2:
                        this.f7019e = typedArrayObtainStyledAttributes.getInt(index, this.f7019e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f7018d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f7018d = c4.c.f10338c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f7020f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f7016b = c.K(typedArrayObtainStyledAttributes, index, this.f7016b);
                        break;
                    case 6:
                        this.f7017c = typedArrayObtainStyledAttributes.getInteger(index, this.f7017c);
                        break;
                    case 7:
                        this.f7021g = typedArrayObtainStyledAttributes.getFloat(index, this.f7021g);
                        break;
                    case 8:
                        this.f7025k = typedArrayObtainStyledAttributes.getInteger(index, this.f7025k);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        this.f7024j = typedArrayObtainStyledAttributes.getFloat(index, this.f7024j);
                        break;
                    case 10:
                        int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i7 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f7028n = resourceId;
                            if (resourceId != -1) {
                                this.f7027m = -2;
                            }
                        } else if (i7 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f7026l = string;
                            if (string.indexOf("/") > 0) {
                                this.f7028n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f7027m = -2;
                            } else {
                                this.f7027m = -1;
                            }
                        } else {
                            this.f7027m = typedArrayObtainStyledAttributes.getInteger(index, this.f7028n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7029a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7030b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7031c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f7032d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f7033e = Float.NaN;

        public void a(d dVar) {
            this.f7029a = dVar.f7029a;
            this.f7030b = dVar.f7030b;
            this.f7032d = dVar.f7032d;
            this.f7033e = dVar.f7033e;
            this.f7031c = dVar.f7031c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.G9);
            this.f7029a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.I9) {
                    this.f7032d = typedArrayObtainStyledAttributes.getFloat(index, this.f7032d);
                } else if (index == f.H9) {
                    this.f7030b = typedArrayObtainStyledAttributes.getInt(index, this.f7030b);
                    this.f7030b = c.f6940h[this.f7030b];
                } else if (index == f.K9) {
                    this.f7031c = typedArrayObtainStyledAttributes.getInt(index, this.f7031c);
                } else if (index == f.J9) {
                    this.f7033e = typedArrayObtainStyledAttributes.getFloat(index, this.f7033e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f7034o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7035a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7036b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f7037c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f7038d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f7039e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f7040f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f7041g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f7042h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f7043i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f7044j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f7045k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f7046l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f7047m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f7048n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7034o = sparseIntArray;
            sparseIntArray.append(f.ga, 1);
            f7034o.append(f.ha, 2);
            f7034o.append(f.ia, 3);
            f7034o.append(f.ea, 4);
            f7034o.append(f.fa, 5);
            f7034o.append(f.aa, 6);
            f7034o.append(f.ba, 7);
            f7034o.append(f.ca, 8);
            f7034o.append(f.da, 9);
            f7034o.append(f.ja, 10);
            f7034o.append(f.ka, 11);
            f7034o.append(f.la, 12);
        }

        public void a(e eVar) {
            this.f7035a = eVar.f7035a;
            this.f7036b = eVar.f7036b;
            this.f7037c = eVar.f7037c;
            this.f7038d = eVar.f7038d;
            this.f7039e = eVar.f7039e;
            this.f7040f = eVar.f7040f;
            this.f7041g = eVar.f7041g;
            this.f7042h = eVar.f7042h;
            this.f7043i = eVar.f7043i;
            this.f7044j = eVar.f7044j;
            this.f7045k = eVar.f7045k;
            this.f7046l = eVar.f7046l;
            this.f7047m = eVar.f7047m;
            this.f7048n = eVar.f7048n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.Z9);
            this.f7035a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f7034o.get(index)) {
                    case 1:
                        this.f7036b = typedArrayObtainStyledAttributes.getFloat(index, this.f7036b);
                        break;
                    case 2:
                        this.f7037c = typedArrayObtainStyledAttributes.getFloat(index, this.f7037c);
                        break;
                    case 3:
                        this.f7038d = typedArrayObtainStyledAttributes.getFloat(index, this.f7038d);
                        break;
                    case 4:
                        this.f7039e = typedArrayObtainStyledAttributes.getFloat(index, this.f7039e);
                        break;
                    case 5:
                        this.f7040f = typedArrayObtainStyledAttributes.getFloat(index, this.f7040f);
                        break;
                    case 6:
                        this.f7041g = typedArrayObtainStyledAttributes.getDimension(index, this.f7041g);
                        break;
                    case 7:
                        this.f7042h = typedArrayObtainStyledAttributes.getDimension(index, this.f7042h);
                        break;
                    case 8:
                        this.f7044j = typedArrayObtainStyledAttributes.getDimension(index, this.f7044j);
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        this.f7045k = typedArrayObtainStyledAttributes.getDimension(index, this.f7045k);
                        break;
                    case 10:
                        this.f7046l = typedArrayObtainStyledAttributes.getDimension(index, this.f7046l);
                        break;
                    case 11:
                        this.f7047m = true;
                        this.f7048n = typedArrayObtainStyledAttributes.getDimension(index, this.f7048n);
                        break;
                    case 12:
                        this.f7043i = c.K(typedArrayObtainStyledAttributes, index, this.f7043i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f6941i.append(f.A0, 25);
        f6941i.append(f.B0, 26);
        f6941i.append(f.D0, 29);
        f6941i.append(f.E0, 30);
        f6941i.append(f.K0, 36);
        f6941i.append(f.J0, 35);
        f6941i.append(f.f7101h0, 4);
        f6941i.append(f.f7094g0, 3);
        f6941i.append(f.f7066c0, 1);
        f6941i.append(f.f7080e0, 91);
        f6941i.append(f.f7073d0, 92);
        f6941i.append(f.T0, 6);
        f6941i.append(f.U0, 7);
        f6941i.append(f.f7150o0, 17);
        f6941i.append(f.f7157p0, 18);
        f6941i.append(f.f7164q0, 19);
        f6941i.append(f.Y, 99);
        f6941i.append(f.f7189u, 27);
        f6941i.append(f.F0, 32);
        f6941i.append(f.G0, 33);
        f6941i.append(f.f7143n0, 10);
        f6941i.append(f.f7136m0, 9);
        f6941i.append(f.X0, 13);
        f6941i.append(f.f7053a1, 16);
        f6941i.append(f.Y0, 14);
        f6941i.append(f.V0, 11);
        f6941i.append(f.Z0, 15);
        f6941i.append(f.W0, 12);
        f6941i.append(f.N0, 40);
        f6941i.append(f.f7214y0, 39);
        f6941i.append(f.f7208x0, 41);
        f6941i.append(f.M0, 42);
        f6941i.append(f.f7202w0, 20);
        f6941i.append(f.L0, 37);
        f6941i.append(f.f7129l0, 5);
        f6941i.append(f.f7220z0, 87);
        f6941i.append(f.I0, 87);
        f6941i.append(f.C0, 87);
        f6941i.append(f.f7087f0, 87);
        f6941i.append(f.f7059b0, 87);
        f6941i.append(f.f7219z, 24);
        f6941i.append(f.B, 28);
        f6941i.append(f.N, 31);
        f6941i.append(f.O, 8);
        f6941i.append(f.A, 34);
        f6941i.append(f.C, 2);
        f6941i.append(f.f7207x, 23);
        f6941i.append(f.f7213y, 21);
        f6941i.append(f.O0, 95);
        f6941i.append(f.f7171r0, 96);
        f6941i.append(f.f7201w, 22);
        f6941i.append(f.D, 43);
        f6941i.append(f.Q, 44);
        f6941i.append(f.L, 45);
        f6941i.append(f.M, 46);
        f6941i.append(f.K, 60);
        f6941i.append(f.I, 47);
        f6941i.append(f.J, 48);
        f6941i.append(f.E, 49);
        f6941i.append(f.F, 50);
        f6941i.append(f.G, 51);
        f6941i.append(f.H, 52);
        f6941i.append(f.P, 53);
        f6941i.append(f.P0, 54);
        f6941i.append(f.f7178s0, 55);
        f6941i.append(f.Q0, 56);
        f6941i.append(f.f7184t0, 57);
        f6941i.append(f.R0, 58);
        f6941i.append(f.f7190u0, 59);
        f6941i.append(f.f7108i0, 61);
        f6941i.append(f.f7122k0, 62);
        f6941i.append(f.f7115j0, 63);
        f6941i.append(f.R, 64);
        f6941i.append(f.f7123k1, 65);
        f6941i.append(f.X, 66);
        f6941i.append(f.f7130l1, 67);
        f6941i.append(f.f7074d1, 79);
        f6941i.append(f.f7195v, 38);
        f6941i.append(f.f7067c1, 68);
        f6941i.append(f.S0, 69);
        f6941i.append(f.f7196v0, 70);
        f6941i.append(f.f7060b1, 97);
        f6941i.append(f.V, 71);
        f6941i.append(f.T, 72);
        f6941i.append(f.U, 73);
        f6941i.append(f.W, 74);
        f6941i.append(f.S, 75);
        f6941i.append(f.f7081e1, 76);
        f6941i.append(f.H0, 77);
        f6941i.append(f.f7137m1, 78);
        f6941i.append(f.f7052a0, 80);
        f6941i.append(f.Z, 81);
        f6941i.append(f.f7088f1, 82);
        f6941i.append(f.f7116j1, 83);
        f6941i.append(f.f7109i1, 84);
        f6941i.append(f.f7102h1, 85);
        f6941i.append(f.f7095g1, 86);
        f6942j.append(f.f7168q4, 6);
        f6942j.append(f.f7168q4, 7);
        f6942j.append(f.f7132l3, 27);
        f6942j.append(f.f7188t4, 13);
        f6942j.append(f.f7206w4, 16);
        f6942j.append(f.f7194u4, 14);
        f6942j.append(f.f7175r4, 11);
        f6942j.append(f.f7200v4, 15);
        f6942j.append(f.f7182s4, 12);
        f6942j.append(f.f7126k4, 40);
        f6942j.append(f.f7077d4, 39);
        f6942j.append(f.f7070c4, 41);
        f6942j.append(f.f7119j4, 42);
        f6942j.append(f.f7063b4, 20);
        f6942j.append(f.f7112i4, 37);
        f6942j.append(f.V3, 5);
        f6942j.append(f.f7084e4, 87);
        f6942j.append(f.f7105h4, 87);
        f6942j.append(f.f7091f4, 87);
        f6942j.append(f.S3, 87);
        f6942j.append(f.R3, 87);
        f6942j.append(f.f7167q3, 24);
        f6942j.append(f.f7181s3, 28);
        f6942j.append(f.E3, 31);
        f6942j.append(f.F3, 8);
        f6942j.append(f.f7174r3, 34);
        f6942j.append(f.f7187t3, 2);
        f6942j.append(f.f7153o3, 23);
        f6942j.append(f.f7160p3, 21);
        f6942j.append(f.f7133l4, 95);
        f6942j.append(f.W3, 96);
        f6942j.append(f.f7146n3, 22);
        f6942j.append(f.f7193u3, 43);
        f6942j.append(f.H3, 44);
        f6942j.append(f.C3, 45);
        f6942j.append(f.D3, 46);
        f6942j.append(f.B3, 60);
        f6942j.append(f.f7223z3, 47);
        f6942j.append(f.A3, 48);
        f6942j.append(f.f7199v3, 49);
        f6942j.append(f.f7205w3, 50);
        f6942j.append(f.f7211x3, 51);
        f6942j.append(f.f7217y3, 52);
        f6942j.append(f.G3, 53);
        f6942j.append(f.f7140m4, 54);
        f6942j.append(f.X3, 55);
        f6942j.append(f.f7147n4, 56);
        f6942j.append(f.Y3, 57);
        f6942j.append(f.f7154o4, 58);
        f6942j.append(f.Z3, 59);
        f6942j.append(f.U3, 62);
        f6942j.append(f.T3, 63);
        f6942j.append(f.I3, 64);
        f6942j.append(f.H4, 65);
        f6942j.append(f.O3, 66);
        f6942j.append(f.I4, 67);
        f6942j.append(f.f7224z4, 79);
        f6942j.append(f.f7139m3, 38);
        f6942j.append(f.A4, 98);
        f6942j.append(f.f7218y4, 68);
        f6942j.append(f.f7161p4, 69);
        f6942j.append(f.f7056a4, 70);
        f6942j.append(f.M3, 71);
        f6942j.append(f.K3, 72);
        f6942j.append(f.L3, 73);
        f6942j.append(f.N3, 74);
        f6942j.append(f.J3, 75);
        f6942j.append(f.B4, 76);
        f6942j.append(f.f7098g4, 77);
        f6942j.append(f.J4, 78);
        f6942j.append(f.Q3, 80);
        f6942j.append(f.P3, 81);
        f6942j.append(f.C4, 82);
        f6942j.append(f.G4, 83);
        f6942j.append(f.F4, 84);
        f6942j.append(f.E4, 85);
        f6942j.append(f.D4, 86);
        f6942j.append(f.f7212x4, 97);
    }

    private a A(int i6) {
        if (!this.f6949g.containsKey(Integer.valueOf(i6))) {
            this.f6949g.put(Integer.valueOf(i6), new a());
        }
        return this.f6949g.get(Integer.valueOf(i6));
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
                    bVar2.f6848a0 = z5;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                    bVar2.f6850b0 = z5;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i7 == 0) {
                    bVar.f6977d = i9;
                    bVar.f6998n0 = z5;
                    return;
                } else {
                    bVar.f6979e = i9;
                    bVar.f7000o0 = z5;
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
                bVar2.f6848a0 = z5;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                bVar2.f6850b0 = z5;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i7 == 0) {
                bVar.f6977d = i9;
                bVar.f6998n0 = z5;
                return;
            } else {
                bVar.f6979e = i9;
                bVar.f7000o0 = z5;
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
                            bVar3.f6977d = 0;
                            bVar3.W = f6;
                            return;
                        } else {
                            bVar3.f6979e = 0;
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
                            bVar5.f6977d = 0;
                            bVar5.f6982f0 = fMax;
                            bVar5.Z = 2;
                            return;
                        } else {
                            bVar5.f6979e = 0;
                            bVar5.f6984g0 = fMax;
                            bVar5.f6972a0 = 2;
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
            if (index != f.f7195v && f.N != index && f.O != index) {
                aVar.f6953d.f7015a = true;
                aVar.f6954e.f6973b = true;
                aVar.f6952c.f7029a = true;
                aVar.f6955f.f7035a = true;
            }
            switch (f6941i.get(index)) {
                case 1:
                    b bVar = aVar.f6954e;
                    bVar.f7005r = K(typedArray, index, bVar.f7005r);
                    break;
                case 2:
                    b bVar2 = aVar.f6954e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f6954e;
                    bVar3.f7003q = K(typedArray, index, bVar3.f7003q);
                    break;
                case 4:
                    b bVar4 = aVar.f6954e;
                    bVar4.f7001p = K(typedArray, index, bVar4.f7001p);
                    break;
                case 5:
                    aVar.f6954e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f6954e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f6954e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f6954e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                    b bVar8 = aVar.f6954e;
                    bVar8.f7011x = K(typedArray, index, bVar8.f7011x);
                    break;
                case 10:
                    b bVar9 = aVar.f6954e;
                    bVar9.f7010w = K(typedArray, index, bVar9.f7010w);
                    break;
                case 11:
                    b bVar10 = aVar.f6954e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f6954e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f6954e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f6954e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f6954e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f6954e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f6954e;
                    bVar16.f6981f = typedArray.getDimensionPixelOffset(index, bVar16.f6981f);
                    break;
                case 18:
                    b bVar17 = aVar.f6954e;
                    bVar17.f6983g = typedArray.getDimensionPixelOffset(index, bVar17.f6983g);
                    break;
                case 19:
                    b bVar18 = aVar.f6954e;
                    bVar18.f6985h = typedArray.getFloat(index, bVar18.f6985h);
                    break;
                case 20:
                    b bVar19 = aVar.f6954e;
                    bVar19.f7012y = typedArray.getFloat(index, bVar19.f7012y);
                    break;
                case 21:
                    b bVar20 = aVar.f6954e;
                    bVar20.f6979e = typedArray.getLayoutDimension(index, bVar20.f6979e);
                    break;
                case 22:
                    d dVar = aVar.f6952c;
                    dVar.f7030b = typedArray.getInt(index, dVar.f7030b);
                    d dVar2 = aVar.f6952c;
                    dVar2.f7030b = f6940h[dVar2.f7030b];
                    break;
                case 23:
                    b bVar21 = aVar.f6954e;
                    bVar21.f6977d = typedArray.getLayoutDimension(index, bVar21.f6977d);
                    break;
                case 24:
                    b bVar22 = aVar.f6954e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                    b bVar23 = aVar.f6954e;
                    bVar23.f6989j = K(typedArray, index, bVar23.f6989j);
                    break;
                case 26:
                    b bVar24 = aVar.f6954e;
                    bVar24.f6991k = K(typedArray, index, bVar24.f6991k);
                    break;
                case 27:
                    b bVar25 = aVar.f6954e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f6954e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f6954e;
                    bVar27.f6993l = K(typedArray, index, bVar27.f6993l);
                    break;
                case 30:
                    b bVar28 = aVar.f6954e;
                    bVar28.f6995m = K(typedArray, index, bVar28.f6995m);
                    break;
                case 31:
                    b bVar29 = aVar.f6954e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f6954e;
                    bVar30.f7008u = K(typedArray, index, bVar30.f7008u);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    b bVar31 = aVar.f6954e;
                    bVar31.f7009v = K(typedArray, index, bVar31.f7009v);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    b bVar32 = aVar.f6954e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f6954e;
                    bVar33.f6999o = K(typedArray, index, bVar33.f6999o);
                    break;
                case 36:
                    b bVar34 = aVar.f6954e;
                    bVar34.f6997n = K(typedArray, index, bVar34.f6997n);
                    break;
                case 37:
                    b bVar35 = aVar.f6954e;
                    bVar35.f7013z = typedArray.getFloat(index, bVar35.f7013z);
                    break;
                case 38:
                    aVar.f6950a = typedArray.getResourceId(index, aVar.f6950a);
                    break;
                case 39:
                    b bVar36 = aVar.f6954e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f6954e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f6954e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f6954e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f6952c;
                    dVar3.f7032d = typedArray.getFloat(index, dVar3.f7032d);
                    break;
                case 44:
                    e eVar = aVar.f6955f;
                    eVar.f7047m = true;
                    eVar.f7048n = typedArray.getDimension(index, eVar.f7048n);
                    break;
                case 45:
                    e eVar2 = aVar.f6955f;
                    eVar2.f7037c = typedArray.getFloat(index, eVar2.f7037c);
                    break;
                case 46:
                    e eVar3 = aVar.f6955f;
                    eVar3.f7038d = typedArray.getFloat(index, eVar3.f7038d);
                    break;
                case 47:
                    e eVar4 = aVar.f6955f;
                    eVar4.f7039e = typedArray.getFloat(index, eVar4.f7039e);
                    break;
                case 48:
                    e eVar5 = aVar.f6955f;
                    eVar5.f7040f = typedArray.getFloat(index, eVar5.f7040f);
                    break;
                case 49:
                    e eVar6 = aVar.f6955f;
                    eVar6.f7041g = typedArray.getDimension(index, eVar6.f7041g);
                    break;
                case 50:
                    e eVar7 = aVar.f6955f;
                    eVar7.f7042h = typedArray.getDimension(index, eVar7.f7042h);
                    break;
                case 51:
                    e eVar8 = aVar.f6955f;
                    eVar8.f7044j = typedArray.getDimension(index, eVar8.f7044j);
                    break;
                case 52:
                    e eVar9 = aVar.f6955f;
                    eVar9.f7045k = typedArray.getDimension(index, eVar9.f7045k);
                    break;
                case 53:
                    e eVar10 = aVar.f6955f;
                    eVar10.f7046l = typedArray.getDimension(index, eVar10.f7046l);
                    break;
                case 54:
                    b bVar40 = aVar.f6954e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f6954e;
                    bVar41.f6972a0 = typedArray.getInt(index, bVar41.f6972a0);
                    break;
                case 56:
                    b bVar42 = aVar.f6954e;
                    bVar42.f6974b0 = typedArray.getDimensionPixelSize(index, bVar42.f6974b0);
                    break;
                case 57:
                    b bVar43 = aVar.f6954e;
                    bVar43.f6976c0 = typedArray.getDimensionPixelSize(index, bVar43.f6976c0);
                    break;
                case 58:
                    b bVar44 = aVar.f6954e;
                    bVar44.f6978d0 = typedArray.getDimensionPixelSize(index, bVar44.f6978d0);
                    break;
                case 59:
                    b bVar45 = aVar.f6954e;
                    bVar45.f6980e0 = typedArray.getDimensionPixelSize(index, bVar45.f6980e0);
                    break;
                case 60:
                    e eVar11 = aVar.f6955f;
                    eVar11.f7036b = typedArray.getFloat(index, eVar11.f7036b);
                    break;
                case 61:
                    b bVar46 = aVar.f6954e;
                    bVar46.B = K(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f6954e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f6954e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    C0086c c0086c = aVar.f6953d;
                    c0086c.f7016b = K(typedArray, index, c0086c.f7016b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f6953d.f7018d = typedArray.getString(index);
                    } else {
                        aVar.f6953d.f7018d = c4.c.f10338c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f6953d.f7020f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    C0086c c0086c2 = aVar.f6953d;
                    c0086c2.f7023i = typedArray.getFloat(index, c0086c2.f7023i);
                    break;
                case 68:
                    d dVar4 = aVar.f6952c;
                    dVar4.f7033e = typedArray.getFloat(index, dVar4.f7033e);
                    break;
                case 69:
                    aVar.f6954e.f6982f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f6954e.f6984g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    b bVar49 = aVar.f6954e;
                    bVar49.f6986h0 = typedArray.getInt(index, bVar49.f6986h0);
                    break;
                case 73:
                    b bVar50 = aVar.f6954e;
                    bVar50.f6988i0 = typedArray.getDimensionPixelSize(index, bVar50.f6988i0);
                    break;
                case 74:
                    aVar.f6954e.f6994l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f6954e;
                    bVar51.f7002p0 = typedArray.getBoolean(index, bVar51.f7002p0);
                    break;
                case 76:
                    C0086c c0086c3 = aVar.f6953d;
                    c0086c3.f7019e = typedArray.getInt(index, c0086c3.f7019e);
                    break;
                case 77:
                    aVar.f6954e.f6996m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f6952c;
                    dVar5.f7031c = typedArray.getInt(index, dVar5.f7031c);
                    break;
                case 79:
                    C0086c c0086c4 = aVar.f6953d;
                    c0086c4.f7021g = typedArray.getFloat(index, c0086c4.f7021g);
                    break;
                case 80:
                    b bVar52 = aVar.f6954e;
                    bVar52.f6998n0 = typedArray.getBoolean(index, bVar52.f6998n0);
                    break;
                case 81:
                    b bVar53 = aVar.f6954e;
                    bVar53.f7000o0 = typedArray.getBoolean(index, bVar53.f7000o0);
                    break;
                case 82:
                    C0086c c0086c5 = aVar.f6953d;
                    c0086c5.f7017c = typedArray.getInteger(index, c0086c5.f7017c);
                    break;
                case 83:
                    e eVar12 = aVar.f6955f;
                    eVar12.f7043i = K(typedArray, index, eVar12.f7043i);
                    break;
                case 84:
                    C0086c c0086c6 = aVar.f6953d;
                    c0086c6.f7025k = typedArray.getInteger(index, c0086c6.f7025k);
                    break;
                case 85:
                    C0086c c0086c7 = aVar.f6953d;
                    c0086c7.f7024j = typedArray.getFloat(index, c0086c7.f7024j);
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6953d.f7028n = typedArray.getResourceId(index, -1);
                        C0086c c0086c8 = aVar.f6953d;
                        if (c0086c8.f7028n != -1) {
                            c0086c8.f7027m = -2;
                        }
                    } else if (i7 == 3) {
                        aVar.f6953d.f7026l = typedArray.getString(index);
                        if (aVar.f6953d.f7026l.indexOf("/") > 0) {
                            aVar.f6953d.f7028n = typedArray.getResourceId(index, -1);
                            aVar.f6953d.f7027m = -2;
                        } else {
                            aVar.f6953d.f7027m = -1;
                        }
                    } else {
                        C0086c c0086c9 = aVar.f6953d;
                        c0086c9.f7027m = typedArray.getInteger(index, c0086c9.f7028n);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6941i.get(index);
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Integer.toHexString(index);
                    f6941i.get(index);
                    break;
                case 91:
                    b bVar54 = aVar.f6954e;
                    bVar54.f7006s = K(typedArray, index, bVar54.f7006s);
                    break;
                case 92:
                    b bVar55 = aVar.f6954e;
                    bVar55.f7007t = K(typedArray, index, bVar55.f7007t);
                    break;
                case 93:
                    b bVar56 = aVar.f6954e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f6954e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    L(aVar.f6954e, typedArray, index, 0);
                    break;
                case 96:
                    L(aVar.f6954e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f6954e;
                    bVar58.f7004q0 = typedArray.getInt(index, bVar58.f7004q0);
                    break;
            }
        }
        b bVar59 = aVar.f6954e;
        if (bVar59.f6994l0 != null) {
            bVar59.f6992k0 = null;
        }
    }

    private static void P(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0085a c0085a = new a.C0085a();
        aVar.f6957h = c0085a;
        aVar.f6953d.f7015a = false;
        aVar.f6954e.f6973b = false;
        aVar.f6952c.f7029a = false;
        aVar.f6955f.f7035a = false;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            switch (f6942j.get(index)) {
                case 2:
                    c0085a.b(2, typedArray.getDimensionPixelSize(index, aVar.f6954e.K));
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
                    f6941i.get(index);
                    break;
                case 5:
                    c0085a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0085a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f6954e.E));
                    break;
                case 7:
                    c0085a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f6954e.F));
                    break;
                case 8:
                    c0085a.b(8, typedArray.getDimensionPixelSize(index, aVar.f6954e.L));
                    break;
                case 11:
                    c0085a.b(11, typedArray.getDimensionPixelSize(index, aVar.f6954e.R));
                    break;
                case 12:
                    c0085a.b(12, typedArray.getDimensionPixelSize(index, aVar.f6954e.S));
                    break;
                case 13:
                    c0085a.b(13, typedArray.getDimensionPixelSize(index, aVar.f6954e.O));
                    break;
                case 14:
                    c0085a.b(14, typedArray.getDimensionPixelSize(index, aVar.f6954e.Q));
                    break;
                case 15:
                    c0085a.b(15, typedArray.getDimensionPixelSize(index, aVar.f6954e.T));
                    break;
                case 16:
                    c0085a.b(16, typedArray.getDimensionPixelSize(index, aVar.f6954e.P));
                    break;
                case 17:
                    c0085a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f6954e.f6981f));
                    break;
                case 18:
                    c0085a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f6954e.f6983g));
                    break;
                case 19:
                    c0085a.a(19, typedArray.getFloat(index, aVar.f6954e.f6985h));
                    break;
                case 20:
                    c0085a.a(20, typedArray.getFloat(index, aVar.f6954e.f7012y));
                    break;
                case 21:
                    c0085a.b(21, typedArray.getLayoutDimension(index, aVar.f6954e.f6979e));
                    break;
                case 22:
                    c0085a.b(22, f6940h[typedArray.getInt(index, aVar.f6952c.f7030b)]);
                    break;
                case 23:
                    c0085a.b(23, typedArray.getLayoutDimension(index, aVar.f6954e.f6977d));
                    break;
                case 24:
                    c0085a.b(24, typedArray.getDimensionPixelSize(index, aVar.f6954e.H));
                    break;
                case 27:
                    c0085a.b(27, typedArray.getInt(index, aVar.f6954e.G));
                    break;
                case 28:
                    c0085a.b(28, typedArray.getDimensionPixelSize(index, aVar.f6954e.I));
                    break;
                case 31:
                    c0085a.b(31, typedArray.getDimensionPixelSize(index, aVar.f6954e.M));
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    c0085a.b(34, typedArray.getDimensionPixelSize(index, aVar.f6954e.J));
                    break;
                case 37:
                    c0085a.a(37, typedArray.getFloat(index, aVar.f6954e.f7013z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f6950a);
                    aVar.f6950a = resourceId;
                    c0085a.b(38, resourceId);
                    break;
                case 39:
                    c0085a.a(39, typedArray.getFloat(index, aVar.f6954e.W));
                    break;
                case 40:
                    c0085a.a(40, typedArray.getFloat(index, aVar.f6954e.V));
                    break;
                case 41:
                    c0085a.b(41, typedArray.getInt(index, aVar.f6954e.X));
                    break;
                case 42:
                    c0085a.b(42, typedArray.getInt(index, aVar.f6954e.Y));
                    break;
                case 43:
                    c0085a.a(43, typedArray.getFloat(index, aVar.f6952c.f7032d));
                    break;
                case 44:
                    c0085a.d(44, true);
                    c0085a.a(44, typedArray.getDimension(index, aVar.f6955f.f7048n));
                    break;
                case 45:
                    c0085a.a(45, typedArray.getFloat(index, aVar.f6955f.f7037c));
                    break;
                case 46:
                    c0085a.a(46, typedArray.getFloat(index, aVar.f6955f.f7038d));
                    break;
                case 47:
                    c0085a.a(47, typedArray.getFloat(index, aVar.f6955f.f7039e));
                    break;
                case 48:
                    c0085a.a(48, typedArray.getFloat(index, aVar.f6955f.f7040f));
                    break;
                case 49:
                    c0085a.a(49, typedArray.getDimension(index, aVar.f6955f.f7041g));
                    break;
                case 50:
                    c0085a.a(50, typedArray.getDimension(index, aVar.f6955f.f7042h));
                    break;
                case 51:
                    c0085a.a(51, typedArray.getDimension(index, aVar.f6955f.f7044j));
                    break;
                case 52:
                    c0085a.a(52, typedArray.getDimension(index, aVar.f6955f.f7045k));
                    break;
                case 53:
                    c0085a.a(53, typedArray.getDimension(index, aVar.f6955f.f7046l));
                    break;
                case 54:
                    c0085a.b(54, typedArray.getInt(index, aVar.f6954e.Z));
                    break;
                case 55:
                    c0085a.b(55, typedArray.getInt(index, aVar.f6954e.f6972a0));
                    break;
                case 56:
                    c0085a.b(56, typedArray.getDimensionPixelSize(index, aVar.f6954e.f6974b0));
                    break;
                case 57:
                    c0085a.b(57, typedArray.getDimensionPixelSize(index, aVar.f6954e.f6976c0));
                    break;
                case 58:
                    c0085a.b(58, typedArray.getDimensionPixelSize(index, aVar.f6954e.f6978d0));
                    break;
                case 59:
                    c0085a.b(59, typedArray.getDimensionPixelSize(index, aVar.f6954e.f6980e0));
                    break;
                case 60:
                    c0085a.a(60, typedArray.getFloat(index, aVar.f6955f.f7036b));
                    break;
                case 62:
                    c0085a.b(62, typedArray.getDimensionPixelSize(index, aVar.f6954e.C));
                    break;
                case 63:
                    c0085a.a(63, typedArray.getFloat(index, aVar.f6954e.D));
                    break;
                case 64:
                    c0085a.b(64, K(typedArray, index, aVar.f6953d.f7016b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0085a.c(65, typedArray.getString(index));
                    } else {
                        c0085a.c(65, c4.c.f10338c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0085a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0085a.a(67, typedArray.getFloat(index, aVar.f6953d.f7023i));
                    break;
                case 68:
                    c0085a.a(68, typedArray.getFloat(index, aVar.f6952c.f7033e));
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
                    c0085a.b(72, typedArray.getInt(index, aVar.f6954e.f6986h0));
                    break;
                case 73:
                    c0085a.b(73, typedArray.getDimensionPixelSize(index, aVar.f6954e.f6988i0));
                    break;
                case 74:
                    c0085a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0085a.d(75, typedArray.getBoolean(index, aVar.f6954e.f7002p0));
                    break;
                case 76:
                    c0085a.b(76, typedArray.getInt(index, aVar.f6953d.f7019e));
                    break;
                case 77:
                    c0085a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0085a.b(78, typedArray.getInt(index, aVar.f6952c.f7031c));
                    break;
                case 79:
                    c0085a.a(79, typedArray.getFloat(index, aVar.f6953d.f7021g));
                    break;
                case 80:
                    c0085a.d(80, typedArray.getBoolean(index, aVar.f6954e.f6998n0));
                    break;
                case 81:
                    c0085a.d(81, typedArray.getBoolean(index, aVar.f6954e.f7000o0));
                    break;
                case 82:
                    c0085a.b(82, typedArray.getInteger(index, aVar.f6953d.f7017c));
                    break;
                case 83:
                    c0085a.b(83, K(typedArray, index, aVar.f6955f.f7043i));
                    break;
                case 84:
                    c0085a.b(84, typedArray.getInteger(index, aVar.f6953d.f7025k));
                    break;
                case 85:
                    c0085a.a(85, typedArray.getFloat(index, aVar.f6953d.f7024j));
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6953d.f7028n = typedArray.getResourceId(index, -1);
                        c0085a.b(89, aVar.f6953d.f7028n);
                        C0086c c0086c = aVar.f6953d;
                        if (c0086c.f7028n != -1) {
                            c0086c.f7027m = -2;
                            c0085a.b(88, -2);
                        }
                    } else if (i7 == 3) {
                        aVar.f6953d.f7026l = typedArray.getString(index);
                        c0085a.c(90, aVar.f6953d.f7026l);
                        if (aVar.f6953d.f7026l.indexOf("/") > 0) {
                            aVar.f6953d.f7028n = typedArray.getResourceId(index, -1);
                            c0085a.b(89, aVar.f6953d.f7028n);
                            aVar.f6953d.f7027m = -2;
                            c0085a.b(88, -2);
                        } else {
                            aVar.f6953d.f7027m = -1;
                            c0085a.b(88, -1);
                        }
                    } else {
                        C0086c c0086c2 = aVar.f6953d;
                        c0086c2.f7027m = typedArray.getInteger(index, c0086c2.f7028n);
                        c0085a.b(88, aVar.f6953d.f7027m);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6941i.get(index);
                    break;
                case 93:
                    c0085a.b(93, typedArray.getDimensionPixelSize(index, aVar.f6954e.N));
                    break;
                case 94:
                    c0085a.b(94, typedArray.getDimensionPixelSize(index, aVar.f6954e.U));
                    break;
                case 95:
                    L(c0085a, typedArray, index, 0);
                    break;
                case 96:
                    L(c0085a, typedArray, index, 1);
                    break;
                case 97:
                    c0085a.b(97, typedArray.getInt(index, aVar.f6954e.f7004q0));
                    break;
                case 98:
                    if (MotionLayout.R0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f6950a);
                        aVar.f6950a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f6951b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f6951b = typedArray.getString(index);
                    } else {
                        aVar.f6950a = typedArray.getResourceId(index, aVar.f6950a);
                    }
                    break;
                case 99:
                    c0085a.d(99, typedArray.getBoolean(index, aVar.f6954e.f6987i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(a aVar, int i6, float f6) {
        if (i6 == 19) {
            aVar.f6954e.f6985h = f6;
            return;
        }
        if (i6 == 20) {
            aVar.f6954e.f7012y = f6;
            return;
        }
        if (i6 == 37) {
            aVar.f6954e.f7013z = f6;
            return;
        }
        if (i6 == 60) {
            aVar.f6955f.f7036b = f6;
            return;
        }
        if (i6 == 63) {
            aVar.f6954e.D = f6;
            return;
        }
        if (i6 == 79) {
            aVar.f6953d.f7021g = f6;
            return;
        }
        if (i6 == 85) {
            aVar.f6953d.f7024j = f6;
            return;
        }
        if (i6 == 39) {
            aVar.f6954e.W = f6;
            return;
        }
        if (i6 == 40) {
            aVar.f6954e.V = f6;
            return;
        }
        switch (i6) {
            case 43:
                aVar.f6952c.f7032d = f6;
                break;
            case 44:
                e eVar = aVar.f6955f;
                eVar.f7048n = f6;
                eVar.f7047m = true;
                break;
            case 45:
                aVar.f6955f.f7037c = f6;
                break;
            case 46:
                aVar.f6955f.f7038d = f6;
                break;
            case 47:
                aVar.f6955f.f7039e = f6;
                break;
            case 48:
                aVar.f6955f.f7040f = f6;
                break;
            case 49:
                aVar.f6955f.f7041g = f6;
                break;
            case 50:
                aVar.f6955f.f7042h = f6;
                break;
            case 51:
                aVar.f6955f.f7044j = f6;
                break;
            case 52:
                aVar.f6955f.f7045k = f6;
                break;
            case 53:
                aVar.f6955f.f7046l = f6;
                break;
            default:
                switch (i6) {
                    case 67:
                        aVar.f6953d.f7023i = f6;
                        break;
                    case 68:
                        aVar.f6952c.f7033e = f6;
                        break;
                    case 69:
                        aVar.f6954e.f6982f0 = f6;
                        break;
                    case 70:
                        aVar.f6954e.f6984g0 = f6;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void T(a aVar, int i6, int i7) {
        if (i6 == 6) {
            aVar.f6954e.E = i7;
            return;
        }
        if (i6 == 7) {
            aVar.f6954e.F = i7;
            return;
        }
        if (i6 == 8) {
            aVar.f6954e.L = i7;
            return;
        }
        if (i6 == 27) {
            aVar.f6954e.G = i7;
            return;
        }
        if (i6 == 28) {
            aVar.f6954e.I = i7;
            return;
        }
        if (i6 == 41) {
            aVar.f6954e.X = i7;
            return;
        }
        if (i6 == 42) {
            aVar.f6954e.Y = i7;
            return;
        }
        if (i6 == 61) {
            aVar.f6954e.B = i7;
            return;
        }
        if (i6 == 62) {
            aVar.f6954e.C = i7;
            return;
        }
        if (i6 == 72) {
            aVar.f6954e.f6986h0 = i7;
            return;
        }
        if (i6 == 73) {
            aVar.f6954e.f6988i0 = i7;
            return;
        }
        if (i6 == 88) {
            aVar.f6953d.f7027m = i7;
            return;
        }
        if (i6 == 89) {
            aVar.f6953d.f7028n = i7;
            return;
        }
        switch (i6) {
            case 2:
                aVar.f6954e.K = i7;
                break;
            case 11:
                aVar.f6954e.R = i7;
                break;
            case 12:
                aVar.f6954e.S = i7;
                break;
            case 13:
                aVar.f6954e.O = i7;
                break;
            case 14:
                aVar.f6954e.Q = i7;
                break;
            case 15:
                aVar.f6954e.T = i7;
                break;
            case 16:
                aVar.f6954e.P = i7;
                break;
            case 17:
                aVar.f6954e.f6981f = i7;
                break;
            case 18:
                aVar.f6954e.f6983g = i7;
                break;
            case 31:
                aVar.f6954e.M = i7;
                break;
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                aVar.f6954e.J = i7;
                break;
            case 38:
                aVar.f6950a = i7;
                break;
            case 64:
                aVar.f6953d.f7016b = i7;
                break;
            case 66:
                aVar.f6953d.f7020f = i7;
                break;
            case 76:
                aVar.f6953d.f7019e = i7;
                break;
            case 78:
                aVar.f6952c.f7031c = i7;
                break;
            case 93:
                aVar.f6954e.N = i7;
                break;
            case 94:
                aVar.f6954e.U = i7;
                break;
            case 97:
                aVar.f6954e.f7004q0 = i7;
                break;
            default:
                switch (i6) {
                    case 21:
                        aVar.f6954e.f6979e = i7;
                        break;
                    case 22:
                        aVar.f6952c.f7030b = i7;
                        break;
                    case 23:
                        aVar.f6954e.f6977d = i7;
                        break;
                    case 24:
                        aVar.f6954e.H = i7;
                        break;
                    default:
                        switch (i6) {
                            case 54:
                                aVar.f6954e.Z = i7;
                                break;
                            case 55:
                                aVar.f6954e.f6972a0 = i7;
                                break;
                            case 56:
                                aVar.f6954e.f6974b0 = i7;
                                break;
                            case 57:
                                aVar.f6954e.f6976c0 = i7;
                                break;
                            case 58:
                                aVar.f6954e.f6978d0 = i7;
                                break;
                            case 59:
                                aVar.f6954e.f6980e0 = i7;
                                break;
                            default:
                                switch (i6) {
                                    case 82:
                                        aVar.f6953d.f7017c = i7;
                                        break;
                                    case 83:
                                        aVar.f6955f.f7043i = i7;
                                        break;
                                    case 84:
                                        aVar.f6953d.f7025k = i7;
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
            aVar.f6954e.A = str;
            return;
        }
        if (i6 == 65) {
            aVar.f6953d.f7018d = str;
            return;
        }
        if (i6 == 74) {
            b bVar = aVar.f6954e;
            bVar.f6994l0 = str;
            bVar.f6992k0 = null;
        } else if (i6 == 77) {
            aVar.f6954e.f6996m0 = str;
        } else {
            if (i6 != 90) {
                return;
            }
            aVar.f6953d.f7026l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(a aVar, int i6, boolean z5) {
        if (i6 == 44) {
            aVar.f6955f.f7047m = z5;
            return;
        }
        if (i6 == 75) {
            aVar.f6954e.f7002p0 = z5;
        } else if (i6 == 80) {
            aVar.f6954e.f6998n0 = z5;
        } else {
            if (i6 != 81) {
                return;
            }
            aVar.f6954e.f7000o0 = z5;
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, f.f7125k3);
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z5 ? f.f7125k3 : f.f7183t);
        O(context, aVar, typedArrayObtainStyledAttributes, z5);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public a B(int i6) {
        if (this.f6949g.containsKey(Integer.valueOf(i6))) {
            return this.f6949g.get(Integer.valueOf(i6));
        }
        return null;
    }

    public int C(int i6) {
        return A(i6).f6954e.f6979e;
    }

    public int[] D() {
        Integer[] numArr = (Integer[]) this.f6949g.keySet().toArray(new Integer[0]);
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
        return A(i6).f6952c.f7030b;
    }

    public int G(int i6) {
        return A(i6).f6952c.f7031c;
    }

    public int H(int i6) {
        return A(i6).f6954e.f6977d;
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
                        aVarZ.f6954e.f6971a = true;
                    }
                    this.f6949g.put(Integer.valueOf(aVarZ.f6950a), aVarZ);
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
                                aVarZ.f6954e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6953d.b(context, Xml.asAttributeSet(xmlPullParser));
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
                                aVarZ.f6952c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6955f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarZ.f6954e;
                                bVar.f6971a = true;
                                bVar.f6973b = true;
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
                                aVarZ.f6954e.f6990j0 = 1;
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
                    androidx.constraintlayout.widget.a.i(context, xmlPullParser, aVarZ.f6956g);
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
                    this.f6949g.put(Integer.valueOf(aVarZ.f6950a), aVarZ);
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
            if (this.f6948f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6949g.containsKey(Integer.valueOf(id))) {
                this.f6949g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6949g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f6954e.f6973b) {
                    aVar.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f6954e.f6992k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f6954e.f7002p0 = barrier.getAllowsGoneWidget();
                            aVar.f6954e.f6986h0 = barrier.getType();
                            aVar.f6954e.f6988i0 = barrier.getMargin();
                        }
                    }
                    aVar.f6954e.f6973b = true;
                }
                d dVar = aVar.f6952c;
                if (!dVar.f7029a) {
                    dVar.f7030b = childAt.getVisibility();
                    aVar.f6952c.f7032d = childAt.getAlpha();
                    aVar.f6952c.f7029a = true;
                }
                e eVar = aVar.f6955f;
                if (!eVar.f7035a) {
                    eVar.f7035a = true;
                    eVar.f7036b = childAt.getRotation();
                    aVar.f6955f.f7037c = childAt.getRotationX();
                    aVar.f6955f.f7038d = childAt.getRotationY();
                    aVar.f6955f.f7039e = childAt.getScaleX();
                    aVar.f6955f.f7040f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f6955f;
                        eVar2.f7041g = pivotX;
                        eVar2.f7042h = pivotY;
                    }
                    aVar.f6955f.f7044j = childAt.getTranslationX();
                    aVar.f6955f.f7045k = childAt.getTranslationY();
                    aVar.f6955f.f7046l = childAt.getTranslationZ();
                    e eVar3 = aVar.f6955f;
                    if (eVar3.f7047m) {
                        eVar3.f7048n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void R(c cVar) {
        for (Integer num : cVar.f6949g.keySet()) {
            num.intValue();
            a aVar = cVar.f6949g.get(num);
            if (!this.f6949g.containsKey(num)) {
                this.f6949g.put(num, new a());
            }
            a aVar2 = this.f6949g.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f6954e;
                if (!bVar.f6973b) {
                    bVar.a(aVar.f6954e);
                }
                d dVar = aVar2.f6952c;
                if (!dVar.f7029a) {
                    dVar.a(aVar.f6952c);
                }
                e eVar = aVar2.f6955f;
                if (!eVar.f7035a) {
                    eVar.a(aVar.f6955f);
                }
                C0086c c0086c = aVar2.f6953d;
                if (!c0086c.f7015a) {
                    c0086c.a(aVar.f6953d);
                }
                for (String str : aVar.f6956g.keySet()) {
                    if (!aVar2.f6956g.containsKey(str)) {
                        aVar2.f6956g.put(str, aVar.f6956g.get(str));
                    }
                }
            }
        }
    }

    public void W(int i6, String str) {
        A(i6).f6954e.A = str;
    }

    public void X(boolean z5) {
        this.f6948f = z5;
    }

    public void Y(int i6, int i7) {
        A(i6).f6954e.f6981f = i7;
        A(i6).f6954e.f6983g = -1;
        A(i6).f6954e.f6985h = -1.0f;
    }

    public void Z(int i6, int i7) {
        A(i6).f6954e.f6983g = i7;
        A(i6).f6954e.f6981f = -1;
        A(i6).f6954e.f6985h = -1.0f;
    }

    public void a0(int i6, float f6) {
        A(i6).f6954e.f6985h = f6;
        A(i6).f6954e.f6983g = -1;
        A(i6).f6954e.f6981f = -1;
    }

    public void b0(boolean z5) {
        this.f6943a = z5;
    }

    public void c0(int i6, float f6) {
        A(i6).f6954e.f7013z = f6;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6949g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6948f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f6949g.containsKey(Integer.valueOf(id)) && (aVar = this.f6949g.get(Integer.valueOf(id))) != null) {
                    androidx.constraintlayout.widget.a.j(childAt, aVar.f6956g);
                }
            }
        }
    }

    public void h(c cVar) {
        for (a aVar : cVar.f6949g.values()) {
            if (aVar.f6957h != null) {
                if (aVar.f6951b != null) {
                    Iterator<Integer> it = this.f6949g.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarB = B(it.next().intValue());
                        String str = aVarB.f6954e.f6996m0;
                        if (str != null && aVar.f6951b.matches(str)) {
                            aVar.f6957h.e(aVarB);
                            aVarB.f6956g.putAll((HashMap) aVar.f6956g.clone());
                        }
                    }
                } else {
                    aVar.f6957h.e(B(aVar.f6950a));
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
        if (this.f6949g.containsKey(Integer.valueOf(id)) && (aVar = this.f6949g.get(Integer.valueOf(id))) != null && (eVar instanceof j)) {
            constraintHelper.q(aVar, (j) eVar, bVar, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z5) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f6949g.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6949g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6948f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f6949g.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = this.f6949g.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f6954e.f6990j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f6954e.f6986h0);
                            barrier.setMargin(aVar.f6954e.f6988i0);
                            barrier.setAllowsGoneWidget(aVar.f6954e.f7002p0);
                            b bVar = aVar.f6954e;
                            int[] iArr = bVar.f6992k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f6994l0;
                                if (str != null) {
                                    bVar.f6992k0 = x(barrier, str);
                                    barrier.setReferencedIds(aVar.f6954e.f6992k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.b();
                        aVar.e(bVar2);
                        if (z5) {
                            androidx.constraintlayout.widget.a.j(childAt, aVar.f6956g);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f6952c;
                        if (dVar.f7031c == 0) {
                            childAt.setVisibility(dVar.f7030b);
                        }
                        childAt.setAlpha(aVar.f6952c.f7032d);
                        childAt.setRotation(aVar.f6955f.f7036b);
                        childAt.setRotationX(aVar.f6955f.f7037c);
                        childAt.setRotationY(aVar.f6955f.f7038d);
                        childAt.setScaleX(aVar.f6955f.f7039e);
                        childAt.setScaleY(aVar.f6955f.f7040f);
                        e eVar = aVar.f6955f;
                        if (eVar.f7043i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f6955f.f7043i);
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
                            if (!Float.isNaN(eVar.f7041g)) {
                                childAt.setPivotX(aVar.f6955f.f7041g);
                            }
                            if (!Float.isNaN(aVar.f6955f.f7042h)) {
                                childAt.setPivotY(aVar.f6955f.f7042h);
                            }
                        }
                        childAt.setTranslationX(aVar.f6955f.f7044j);
                        childAt.setTranslationY(aVar.f6955f.f7045k);
                        childAt.setTranslationZ(aVar.f6955f.f7046l);
                        e eVar2 = aVar.f6955f;
                        if (eVar2.f7047m) {
                            childAt.setElevation(eVar2.f7048n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f6949g.get(num);
            if (aVar2 != null) {
                if (aVar2.f6954e.f6990j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f6954e;
                    int[] iArr2 = bVar3.f6992k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f6994l0;
                        if (str2 != null) {
                            bVar3.f6992k0 = x(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f6954e.f6992k0);
                        }
                    }
                    barrier2.setType(aVar2.f6954e.f6986h0);
                    barrier2.setMargin(aVar2.f6954e.f6988i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.x();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f6954e.f6971a) {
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
        if (!this.f6949g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6949g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(int i6, int i7) {
        a aVar;
        if (!this.f6949g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6949g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        switch (i7) {
            case 1:
                b bVar = aVar.f6954e;
                bVar.f6991k = -1;
                bVar.f6989j = -1;
                bVar.H = -1;
                bVar.O = androidx.customview.widget.a.INVALID_ID;
                return;
            case 2:
                b bVar2 = aVar.f6954e;
                bVar2.f6995m = -1;
                bVar2.f6993l = -1;
                bVar2.I = -1;
                bVar2.Q = androidx.customview.widget.a.INVALID_ID;
                return;
            case 3:
                b bVar3 = aVar.f6954e;
                bVar3.f6999o = -1;
                bVar3.f6997n = -1;
                bVar3.J = 0;
                bVar3.P = androidx.customview.widget.a.INVALID_ID;
                return;
            case 4:
                b bVar4 = aVar.f6954e;
                bVar4.f7001p = -1;
                bVar4.f7003q = -1;
                bVar4.K = 0;
                bVar4.R = androidx.customview.widget.a.INVALID_ID;
                return;
            case 5:
                b bVar5 = aVar.f6954e;
                bVar5.f7005r = -1;
                bVar5.f7006s = -1;
                bVar5.f7007t = -1;
                bVar5.N = 0;
                bVar5.U = androidx.customview.widget.a.INVALID_ID;
                return;
            case 6:
                b bVar6 = aVar.f6954e;
                bVar6.f7008u = -1;
                bVar6.f7009v = -1;
                bVar6.M = 0;
                bVar6.T = androidx.customview.widget.a.INVALID_ID;
                return;
            case 7:
                b bVar7 = aVar.f6954e;
                bVar7.f7010w = -1;
                bVar7.f7011x = -1;
                bVar7.L = 0;
                bVar7.S = androidx.customview.widget.a.INVALID_ID;
                return;
            case 8:
                b bVar8 = aVar.f6954e;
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
        this.f6949g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6948f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6949g.containsKey(Integer.valueOf(id))) {
                this.f6949g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6949g.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f6956g = androidx.constraintlayout.widget.a.b(this.f6947e, childAt);
                aVar.g(id, bVar);
                aVar.f6952c.f7030b = childAt.getVisibility();
                aVar.f6952c.f7032d = childAt.getAlpha();
                aVar.f6955f.f7036b = childAt.getRotation();
                aVar.f6955f.f7037c = childAt.getRotationX();
                aVar.f6955f.f7038d = childAt.getRotationY();
                aVar.f6955f.f7039e = childAt.getScaleX();
                aVar.f6955f.f7040f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f6955f;
                    eVar.f7041g = pivotX;
                    eVar.f7042h = pivotY;
                }
                aVar.f6955f.f7044j = childAt.getTranslationX();
                aVar.f6955f.f7045k = childAt.getTranslationY();
                aVar.f6955f.f7046l = childAt.getTranslationZ();
                e eVar2 = aVar.f6955f;
                if (eVar2.f7047m) {
                    eVar2.f7048n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f6954e.f7002p0 = barrier.getAllowsGoneWidget();
                    aVar.f6954e.f6992k0 = barrier.getReferencedIds();
                    aVar.f6954e.f6986h0 = barrier.getType();
                    aVar.f6954e.f6988i0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(c cVar) {
        this.f6949g.clear();
        for (Integer num : cVar.f6949g.keySet()) {
            a aVar = cVar.f6949g.get(num);
            if (aVar != null) {
                this.f6949g.put(num, aVar.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f6949g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraints.getChildAt(i6);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6948f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6949g.containsKey(Integer.valueOf(id))) {
                this.f6949g.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f6949g.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.i((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.h(id, aVar);
            }
        }
    }

    public void s(int i6, int i7, int i8, int i9) {
        if (!this.f6949g.containsKey(Integer.valueOf(i6))) {
            this.f6949g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6949g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6954e;
                    bVar.f6989j = i8;
                    bVar.f6991k = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar2 = aVar.f6954e;
                    bVar2.f6991k = i8;
                    bVar2.f6989j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + d0(i9) + " undefined");
                }
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6954e;
                    bVar3.f6993l = i8;
                    bVar3.f6995m = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar4 = aVar.f6954e;
                    bVar4.f6995m = i8;
                    bVar4.f6993l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6954e;
                    bVar5.f6997n = i8;
                    bVar5.f6999o = -1;
                    bVar5.f7005r = -1;
                    bVar5.f7006s = -1;
                    bVar5.f7007t = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar6 = aVar.f6954e;
                bVar6.f6999o = i8;
                bVar6.f6997n = -1;
                bVar6.f7005r = -1;
                bVar6.f7006s = -1;
                bVar6.f7007t = -1;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6954e;
                    bVar7.f7003q = i8;
                    bVar7.f7001p = -1;
                    bVar7.f7005r = -1;
                    bVar7.f7006s = -1;
                    bVar7.f7007t = -1;
                    return;
                }
                if (i9 != 3) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar8 = aVar.f6954e;
                bVar8.f7001p = i8;
                bVar8.f7003q = -1;
                bVar8.f7005r = -1;
                bVar8.f7006s = -1;
                bVar8.f7007t = -1;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6954e;
                    bVar9.f7005r = i8;
                    bVar9.f7003q = -1;
                    bVar9.f7001p = -1;
                    bVar9.f6997n = -1;
                    bVar9.f6999o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6954e;
                    bVar10.f7006s = i8;
                    bVar10.f7003q = -1;
                    bVar10.f7001p = -1;
                    bVar10.f6997n = -1;
                    bVar10.f6999o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar11 = aVar.f6954e;
                bVar11.f7007t = i8;
                bVar11.f7003q = -1;
                bVar11.f7001p = -1;
                bVar11.f6997n = -1;
                bVar11.f6999o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6954e;
                    bVar12.f7009v = i8;
                    bVar12.f7008u = -1;
                    return;
                } else if (i9 == 7) {
                    b bVar13 = aVar.f6954e;
                    bVar13.f7008u = i8;
                    bVar13.f7009v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6954e;
                    bVar14.f7011x = i8;
                    bVar14.f7010w = -1;
                    return;
                } else if (i9 == 6) {
                    b bVar15 = aVar.f6954e;
                    bVar15.f7010w = i8;
                    bVar15.f7011x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
            default:
                throw new IllegalArgumentException(d0(i7) + " to " + d0(i9) + " unknown");
        }
    }

    public void t(int i6, int i7, int i8, int i9, int i10) {
        if (!this.f6949g.containsKey(Integer.valueOf(i6))) {
            this.f6949g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6949g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6954e;
                    bVar.f6989j = i8;
                    bVar.f6991k = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("Left to " + d0(i9) + " undefined");
                    }
                    b bVar2 = aVar.f6954e;
                    bVar2.f6991k = i8;
                    bVar2.f6989j = -1;
                }
                aVar.f6954e.H = i10;
                return;
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6954e;
                    bVar3.f6993l = i8;
                    bVar3.f6995m = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar4 = aVar.f6954e;
                    bVar4.f6995m = i8;
                    bVar4.f6993l = -1;
                }
                aVar.f6954e.I = i10;
                return;
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6954e;
                    bVar5.f6997n = i8;
                    bVar5.f6999o = -1;
                    bVar5.f7005r = -1;
                    bVar5.f7006s = -1;
                    bVar5.f7007t = -1;
                } else {
                    if (i9 != 4) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar6 = aVar.f6954e;
                    bVar6.f6999o = i8;
                    bVar6.f6997n = -1;
                    bVar6.f7005r = -1;
                    bVar6.f7006s = -1;
                    bVar6.f7007t = -1;
                }
                aVar.f6954e.J = i10;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6954e;
                    bVar7.f7003q = i8;
                    bVar7.f7001p = -1;
                    bVar7.f7005r = -1;
                    bVar7.f7006s = -1;
                    bVar7.f7007t = -1;
                } else {
                    if (i9 != 3) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar8 = aVar.f6954e;
                    bVar8.f7001p = i8;
                    bVar8.f7003q = -1;
                    bVar8.f7005r = -1;
                    bVar8.f7006s = -1;
                    bVar8.f7007t = -1;
                }
                aVar.f6954e.K = i10;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6954e;
                    bVar9.f7005r = i8;
                    bVar9.f7003q = -1;
                    bVar9.f7001p = -1;
                    bVar9.f6997n = -1;
                    bVar9.f6999o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6954e;
                    bVar10.f7006s = i8;
                    bVar10.f7003q = -1;
                    bVar10.f7001p = -1;
                    bVar10.f6997n = -1;
                    bVar10.f6999o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                }
                b bVar11 = aVar.f6954e;
                bVar11.f7007t = i8;
                bVar11.f7003q = -1;
                bVar11.f7001p = -1;
                bVar11.f6997n = -1;
                bVar11.f6999o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6954e;
                    bVar12.f7009v = i8;
                    bVar12.f7008u = -1;
                } else {
                    if (i9 != 7) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar13 = aVar.f6954e;
                    bVar13.f7008u = i8;
                    bVar13.f7009v = -1;
                }
                aVar.f6954e.M = i10;
                return;
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6954e;
                    bVar14.f7011x = i8;
                    bVar14.f7010w = -1;
                } else {
                    if (i9 != 6) {
                        throw new IllegalArgumentException("right to " + d0(i9) + " undefined");
                    }
                    b bVar15 = aVar.f6954e;
                    bVar15.f7010w = i8;
                    bVar15.f7011x = -1;
                }
                aVar.f6954e.L = i10;
                return;
            default:
                throw new IllegalArgumentException(d0(i7) + " to " + d0(i9) + " unknown");
        }
    }

    public void u(int i6, int i7, int i8, float f6) {
        b bVar = A(i6).f6954e;
        bVar.B = i7;
        bVar.C = i8;
        bVar.D = f6;
    }

    public void v(int i6, int i7) {
        A(i6).f6954e.f6979e = i7;
    }

    public void w(int i6, int i7) {
        A(i6).f6954e.f6977d = i7;
    }

    public void y(int i6, int i7, int i8, int i9, int[] iArr, float[] fArr, int i10) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            A(iArr[0]).f6954e.V = fArr[0];
        }
        A(iArr[0]).f6954e.Y = i10;
        t(iArr[0], 3, i6, i7, 0);
        for (int i11 = 1; i11 < iArr.length; i11++) {
            int i12 = i11 - 1;
            t(iArr[i11], 3, iArr[i12], 4, 0);
            t(iArr[i12], 4, iArr[i11], 3, 0);
            if (fArr != null) {
                A(iArr[i11]).f6954e.V = fArr[i11];
            }
        }
        t(iArr[iArr.length - 1], 4, i8, i9, 0);
    }
}
