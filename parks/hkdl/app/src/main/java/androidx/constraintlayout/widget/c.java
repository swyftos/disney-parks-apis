package androidx.constraintlayout.widget;

import a4.j;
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
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f6835h = {0, 4, 8};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SparseIntArray f6836i = new SparseIntArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f6837j = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6840c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6841d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f6842e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6843f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<Integer, a> f6844g = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f6846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6847c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0090c f6848d = new C0090c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f6849e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f6850f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f6851g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0089a f6852h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        static class C0089a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f6853a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f6854b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6855c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f6856d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f6857e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6858f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f6859g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f6860h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f6861i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f6862j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f6863k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f6864l = 0;

            C0089a() {
            }

            void a(int i6, float f6) {
                int i7 = this.f6858f;
                int[] iArr = this.f6856d;
                if (i7 >= iArr.length) {
                    this.f6856d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f6857e;
                    this.f6857e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f6856d;
                int i8 = this.f6858f;
                iArr2[i8] = i6;
                float[] fArr2 = this.f6857e;
                this.f6858f = i8 + 1;
                fArr2[i8] = f6;
            }

            void b(int i6, int i7) {
                int i8 = this.f6855c;
                int[] iArr = this.f6853a;
                if (i8 >= iArr.length) {
                    this.f6853a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f6854b;
                    this.f6854b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f6853a;
                int i9 = this.f6855c;
                iArr3[i9] = i6;
                int[] iArr4 = this.f6854b;
                this.f6855c = i9 + 1;
                iArr4[i9] = i7;
            }

            void c(int i6, String str) {
                int i7 = this.f6861i;
                int[] iArr = this.f6859g;
                if (i7 >= iArr.length) {
                    this.f6859g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f6860h;
                    this.f6860h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f6859g;
                int i8 = this.f6861i;
                iArr2[i8] = i6;
                String[] strArr2 = this.f6860h;
                this.f6861i = i8 + 1;
                strArr2[i8] = str;
            }

            void d(int i6, boolean z6) {
                int i7 = this.f6864l;
                int[] iArr = this.f6862j;
                if (i7 >= iArr.length) {
                    this.f6862j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f6863k;
                    this.f6863k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f6862j;
                int i8 = this.f6864l;
                iArr2[i8] = i6;
                boolean[] zArr2 = this.f6863k;
                this.f6864l = i8 + 1;
                zArr2[i8] = z6;
            }

            void e(a aVar) {
                for (int i6 = 0; i6 < this.f6855c; i6++) {
                    c.T(aVar, this.f6853a[i6], this.f6854b[i6]);
                }
                for (int i7 = 0; i7 < this.f6858f; i7++) {
                    c.S(aVar, this.f6856d[i7], this.f6857e[i7]);
                }
                for (int i8 = 0; i8 < this.f6861i; i8++) {
                    c.U(aVar, this.f6859g[i8], this.f6860h[i8]);
                }
                for (int i9 = 0; i9 < this.f6864l; i9++) {
                    c.V(aVar, this.f6862j[i9], this.f6863k[i9]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i6, ConstraintLayout.b bVar) {
            this.f6845a = i6;
            b bVar2 = this.f6849e;
            bVar2.f6884j = bVar.f6750e;
            bVar2.f6886k = bVar.f6752f;
            bVar2.f6888l = bVar.f6754g;
            bVar2.f6890m = bVar.f6756h;
            bVar2.f6892n = bVar.f6758i;
            bVar2.f6894o = bVar.f6760j;
            bVar2.f6896p = bVar.f6762k;
            bVar2.f6898q = bVar.f6764l;
            bVar2.f6900r = bVar.f6766m;
            bVar2.f6901s = bVar.f6768n;
            bVar2.f6902t = bVar.f6770o;
            bVar2.f6903u = bVar.f6778s;
            bVar2.f6904v = bVar.f6780t;
            bVar2.f6905w = bVar.f6782u;
            bVar2.f6906x = bVar.f6784v;
            bVar2.f6907y = bVar.G;
            bVar2.f6908z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f6772p;
            bVar2.C = bVar.f6774q;
            bVar2.D = bVar.f6776r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f6880h = bVar.f6746c;
            bVar2.f6876f = bVar.f6742a;
            bVar2.f6878g = bVar.f6744b;
            bVar2.f6872d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f6874e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f6893n0 = bVar.f6743a0;
            bVar2.f6895o0 = bVar.f6745b0;
            bVar2.Z = bVar.P;
            bVar2.f6867a0 = bVar.Q;
            bVar2.f6869b0 = bVar.T;
            bVar2.f6871c0 = bVar.U;
            bVar2.f6873d0 = bVar.R;
            bVar2.f6875e0 = bVar.S;
            bVar2.f6877f0 = bVar.V;
            bVar2.f6879g0 = bVar.W;
            bVar2.f6891m0 = bVar.f6747c0;
            bVar2.P = bVar.f6788x;
            bVar2.R = bVar.f6790z;
            bVar2.O = bVar.f6786w;
            bVar2.Q = bVar.f6789y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f6899q0 = bVar.f6749d0;
            bVar2.L = bVar.getMarginEnd();
            this.f6849e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i6, Constraints.a aVar) {
            g(i6, aVar);
            this.f6847c.f6927d = aVar.f6801x0;
            e eVar = this.f6850f;
            eVar.f6931b = aVar.A0;
            eVar.f6932c = aVar.B0;
            eVar.f6933d = aVar.C0;
            eVar.f6934e = aVar.D0;
            eVar.f6935f = aVar.E0;
            eVar.f6936g = aVar.F0;
            eVar.f6937h = aVar.G0;
            eVar.f6939j = aVar.H0;
            eVar.f6940k = aVar.I0;
            eVar.f6941l = aVar.J0;
            eVar.f6943n = aVar.f6803z0;
            eVar.f6942m = aVar.f6802y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i6, Constraints.a aVar) {
            h(i6, aVar);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f6849e;
                bVar.f6885j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f6881h0 = barrier.getType();
                this.f6849e.f6887k0 = barrier.getReferencedIds();
                this.f6849e.f6883i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0089a c0089a = this.f6852h;
            if (c0089a != null) {
                c0089a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.f6849e;
            bVar.f6750e = bVar2.f6884j;
            bVar.f6752f = bVar2.f6886k;
            bVar.f6754g = bVar2.f6888l;
            bVar.f6756h = bVar2.f6890m;
            bVar.f6758i = bVar2.f6892n;
            bVar.f6760j = bVar2.f6894o;
            bVar.f6762k = bVar2.f6896p;
            bVar.f6764l = bVar2.f6898q;
            bVar.f6766m = bVar2.f6900r;
            bVar.f6768n = bVar2.f6901s;
            bVar.f6770o = bVar2.f6902t;
            bVar.f6778s = bVar2.f6903u;
            bVar.f6780t = bVar2.f6904v;
            bVar.f6782u = bVar2.f6905w;
            bVar.f6784v = bVar2.f6906x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f6788x = bVar2.P;
            bVar.f6790z = bVar2.R;
            bVar.G = bVar2.f6907y;
            bVar.H = bVar2.f6908z;
            bVar.f6772p = bVar2.B;
            bVar.f6774q = bVar2.C;
            bVar.f6776r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f6743a0 = bVar2.f6893n0;
            bVar.f6745b0 = bVar2.f6895o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f6867a0;
            bVar.T = bVar2.f6869b0;
            bVar.U = bVar2.f6871c0;
            bVar.R = bVar2.f6873d0;
            bVar.S = bVar2.f6875e0;
            bVar.V = bVar2.f6877f0;
            bVar.W = bVar2.f6879g0;
            bVar.Z = bVar2.G;
            bVar.f6746c = bVar2.f6880h;
            bVar.f6742a = bVar2.f6876f;
            bVar.f6744b = bVar2.f6878g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f6872d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f6874e;
            String str = bVar2.f6891m0;
            if (str != null) {
                bVar.f6747c0 = str;
            }
            bVar.f6749d0 = bVar2.f6899q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f6849e.L);
            bVar.b();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f6849e.a(this.f6849e);
            aVar.f6848d.a(this.f6848d);
            aVar.f6847c.a(this.f6847c);
            aVar.f6850f.a(this.f6850f);
            aVar.f6845a = this.f6845a;
            aVar.f6852h = this.f6852h;
            return aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f6865r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6874e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f6887k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f6889l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f6891m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6866a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6868b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6870c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6876f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6878g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6880h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6882i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6884j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6886k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6888l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6890m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f6892n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6894o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6896p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f6898q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f6900r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f6901s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f6902t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f6903u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f6904v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f6905w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f6906x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f6907y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f6908z = 0.5f;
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
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f6867a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f6869b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f6871c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f6873d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f6875e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f6877f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f6879g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f6881h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f6883i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f6885j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f6893n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f6895o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f6897p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f6899q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6865r0 = sparseIntArray;
            sparseIntArray.append(f.O7, 24);
            f6865r0.append(f.P7, 25);
            f6865r0.append(f.R7, 28);
            f6865r0.append(f.S7, 29);
            f6865r0.append(f.X7, 35);
            f6865r0.append(f.W7, 34);
            f6865r0.append(f.y7, 4);
            f6865r0.append(f.x7, 3);
            f6865r0.append(f.v7, 1);
            f6865r0.append(f.d8, 6);
            f6865r0.append(f.e8, 7);
            f6865r0.append(f.F7, 17);
            f6865r0.append(f.G7, 18);
            f6865r0.append(f.H7, 19);
            f6865r0.append(f.r7, 90);
            f6865r0.append(f.d7, 26);
            f6865r0.append(f.T7, 31);
            f6865r0.append(f.U7, 32);
            f6865r0.append(f.E7, 10);
            f6865r0.append(f.D7, 9);
            f6865r0.append(f.h8, 13);
            f6865r0.append(f.k8, 16);
            f6865r0.append(f.i8, 14);
            f6865r0.append(f.f8, 11);
            f6865r0.append(f.j8, 15);
            f6865r0.append(f.g8, 12);
            f6865r0.append(f.a8, 38);
            f6865r0.append(f.M7, 37);
            f6865r0.append(f.L7, 39);
            f6865r0.append(f.Z7, 40);
            f6865r0.append(f.K7, 20);
            f6865r0.append(f.Y7, 36);
            f6865r0.append(f.C7, 5);
            f6865r0.append(f.N7, 91);
            f6865r0.append(f.V7, 91);
            f6865r0.append(f.Q7, 91);
            f6865r0.append(f.w7, 91);
            f6865r0.append(f.u7, 91);
            f6865r0.append(f.g7, 23);
            f6865r0.append(f.i7, 27);
            f6865r0.append(f.k7, 30);
            f6865r0.append(f.l7, 8);
            f6865r0.append(f.h7, 33);
            f6865r0.append(f.j7, 2);
            f6865r0.append(f.e7, 22);
            f6865r0.append(f.f7, 21);
            f6865r0.append(f.b8, 41);
            f6865r0.append(f.I7, 42);
            f6865r0.append(f.t7, 41);
            f6865r0.append(f.s7, 42);
            f6865r0.append(f.l8, 76);
            f6865r0.append(f.z7, 61);
            f6865r0.append(f.B7, 62);
            f6865r0.append(f.A7, 63);
            f6865r0.append(f.c8, 69);
            f6865r0.append(f.J7, 70);
            f6865r0.append(f.p7, 71);
            f6865r0.append(f.n7, 72);
            f6865r0.append(f.o7, 73);
            f6865r0.append(f.q7, 74);
            f6865r0.append(f.m7, 75);
        }

        public void a(b bVar) {
            this.f6866a = bVar.f6866a;
            this.f6872d = bVar.f6872d;
            this.f6868b = bVar.f6868b;
            this.f6874e = bVar.f6874e;
            this.f6876f = bVar.f6876f;
            this.f6878g = bVar.f6878g;
            this.f6880h = bVar.f6880h;
            this.f6882i = bVar.f6882i;
            this.f6884j = bVar.f6884j;
            this.f6886k = bVar.f6886k;
            this.f6888l = bVar.f6888l;
            this.f6890m = bVar.f6890m;
            this.f6892n = bVar.f6892n;
            this.f6894o = bVar.f6894o;
            this.f6896p = bVar.f6896p;
            this.f6898q = bVar.f6898q;
            this.f6900r = bVar.f6900r;
            this.f6901s = bVar.f6901s;
            this.f6902t = bVar.f6902t;
            this.f6903u = bVar.f6903u;
            this.f6904v = bVar.f6904v;
            this.f6905w = bVar.f6905w;
            this.f6906x = bVar.f6906x;
            this.f6907y = bVar.f6907y;
            this.f6908z = bVar.f6908z;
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
            this.f6867a0 = bVar.f6867a0;
            this.f6869b0 = bVar.f6869b0;
            this.f6871c0 = bVar.f6871c0;
            this.f6873d0 = bVar.f6873d0;
            this.f6875e0 = bVar.f6875e0;
            this.f6877f0 = bVar.f6877f0;
            this.f6879g0 = bVar.f6879g0;
            this.f6881h0 = bVar.f6881h0;
            this.f6883i0 = bVar.f6883i0;
            this.f6885j0 = bVar.f6885j0;
            this.f6891m0 = bVar.f6891m0;
            int[] iArr = bVar.f6887k0;
            if (iArr == null || bVar.f6889l0 != null) {
                this.f6887k0 = null;
            } else {
                this.f6887k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f6889l0 = bVar.f6889l0;
            this.f6893n0 = bVar.f6893n0;
            this.f6895o0 = bVar.f6895o0;
            this.f6897p0 = bVar.f6897p0;
            this.f6899q0 = bVar.f6899q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.c7);
            this.f6868b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                int i7 = f6865r0.get(index);
                switch (i7) {
                    case 1:
                        this.f6900r = c.K(typedArrayObtainStyledAttributes, index, this.f6900r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f6898q = c.K(typedArrayObtainStyledAttributes, index, this.f6898q);
                        break;
                    case 4:
                        this.f6896p = c.K(typedArrayObtainStyledAttributes, index, this.f6896p);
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
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        this.f6906x = c.K(typedArrayObtainStyledAttributes, index, this.f6906x);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        this.f6905w = c.K(typedArrayObtainStyledAttributes, index, this.f6905w);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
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
                        this.f6876f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6876f);
                        break;
                    case 18:
                        this.f6878g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6878g);
                        break;
                    case 19:
                        this.f6880h = typedArrayObtainStyledAttributes.getFloat(index, this.f6880h);
                        break;
                    case 20:
                        this.f6907y = typedArrayObtainStyledAttributes.getFloat(index, this.f6907y);
                        break;
                    case 21:
                        this.f6874e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6874e);
                        break;
                    case 22:
                        this.f6872d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f6872d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f6884j = c.K(typedArrayObtainStyledAttributes, index, this.f6884j);
                        break;
                    case 25:
                        this.f6886k = c.K(typedArrayObtainStyledAttributes, index, this.f6886k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f6888l = c.K(typedArrayObtainStyledAttributes, index, this.f6888l);
                        break;
                    case 29:
                        this.f6890m = c.K(typedArrayObtainStyledAttributes, index, this.f6890m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f6903u = c.K(typedArrayObtainStyledAttributes, index, this.f6903u);
                        break;
                    case 32:
                        this.f6904v = c.K(typedArrayObtainStyledAttributes, index, this.f6904v);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                        this.f6894o = c.K(typedArrayObtainStyledAttributes, index, this.f6894o);
                        break;
                    case 35:
                        this.f6892n = c.K(typedArrayObtainStyledAttributes, index, this.f6892n);
                        break;
                    case 36:
                        this.f6908z = typedArrayObtainStyledAttributes.getFloat(index, this.f6908z);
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
                            case BDLocation.TypeCriteriaException /* 62 */:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case BDLocation.TypeNetWorkException /* 63 */:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i7) {
                                    case BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL /* 69 */:
                                        this.f6877f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case BDLocation.TYPE_NO_PERMISSION_LOCATION_FAIL /* 70 */:
                                        this.f6879g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                                        break;
                                    case 72:
                                        this.f6881h0 = typedArrayObtainStyledAttributes.getInt(index, this.f6881h0);
                                        break;
                                    case 73:
                                        this.f6883i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6883i0);
                                        break;
                                    case 74:
                                        this.f6889l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f6897p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6897p0);
                                        break;
                                    case 76:
                                        this.f6899q0 = typedArrayObtainStyledAttributes.getInt(index, this.f6899q0);
                                        break;
                                    case 77:
                                        this.f6901s = c.K(typedArrayObtainStyledAttributes, index, this.f6901s);
                                        break;
                                    case 78:
                                        this.f6902t = c.K(typedArrayObtainStyledAttributes, index, this.f6902t);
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
                                        this.f6867a0 = typedArrayObtainStyledAttributes.getInt(index, this.f6867a0);
                                        break;
                                    case 83:
                                        this.f6871c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6871c0);
                                        break;
                                    case 84:
                                        this.f6869b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6869b0);
                                        break;
                                    case 85:
                                        this.f6875e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6875e0);
                                        break;
                                    case 86:
                                        this.f6873d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6873d0);
                                        break;
                                    case 87:
                                        this.f6893n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6893n0);
                                        break;
                                    case 88:
                                        this.f6895o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6895o0);
                                        break;
                                    case 89:
                                        this.f6891m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f6882i = typedArrayObtainStyledAttributes.getBoolean(index, this.f6882i);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        f6865r0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f6865r0.get(index);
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
    public static class C0090c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f6909o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6910a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6911b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6912c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f6913d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6914e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6915f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f6916g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6917h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f6918i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f6919j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6920k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f6921l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6922m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f6923n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6909o = sparseIntArray;
            sparseIntArray.append(f.x8, 1);
            f6909o.append(f.z8, 2);
            f6909o.append(f.D8, 3);
            f6909o.append(f.w8, 4);
            f6909o.append(f.v8, 5);
            f6909o.append(f.u8, 6);
            f6909o.append(f.y8, 7);
            f6909o.append(f.C8, 8);
            f6909o.append(f.B8, 9);
            f6909o.append(f.A8, 10);
        }

        public void a(C0090c c0090c) {
            this.f6910a = c0090c.f6910a;
            this.f6911b = c0090c.f6911b;
            this.f6913d = c0090c.f6913d;
            this.f6914e = c0090c.f6914e;
            this.f6915f = c0090c.f6915f;
            this.f6918i = c0090c.f6918i;
            this.f6916g = c0090c.f6916g;
            this.f6917h = c0090c.f6917h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.t8);
            this.f6910a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f6909o.get(index)) {
                    case 1:
                        this.f6918i = typedArrayObtainStyledAttributes.getFloat(index, this.f6918i);
                        break;
                    case 2:
                        this.f6914e = typedArrayObtainStyledAttributes.getInt(index, this.f6914e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f6913d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f6913d = y3.c.f23859c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f6915f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f6911b = c.K(typedArrayObtainStyledAttributes, index, this.f6911b);
                        break;
                    case 6:
                        this.f6912c = typedArrayObtainStyledAttributes.getInteger(index, this.f6912c);
                        break;
                    case 7:
                        this.f6916g = typedArrayObtainStyledAttributes.getFloat(index, this.f6916g);
                        break;
                    case 8:
                        this.f6920k = typedArrayObtainStyledAttributes.getInteger(index, this.f6920k);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        this.f6919j = typedArrayObtainStyledAttributes.getFloat(index, this.f6919j);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i7 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f6923n = resourceId;
                            if (resourceId != -1) {
                                this.f6922m = -2;
                            }
                        } else if (i7 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f6921l = string;
                            if (string.indexOf("/") > 0) {
                                this.f6923n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f6922m = -2;
                            } else {
                                this.f6922m = -1;
                            }
                        } else {
                            this.f6922m = typedArrayObtainStyledAttributes.getInteger(index, this.f6923n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6924a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6925b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6926c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f6927d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f6928e = Float.NaN;

        public void a(d dVar) {
            this.f6924a = dVar.f6924a;
            this.f6925b = dVar.f6925b;
            this.f6927d = dVar.f6927d;
            this.f6928e = dVar.f6928e;
            this.f6926c = dVar.f6926c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.t9);
            this.f6924a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.v9) {
                    this.f6927d = typedArrayObtainStyledAttributes.getFloat(index, this.f6927d);
                } else if (index == f.u9) {
                    this.f6925b = typedArrayObtainStyledAttributes.getInt(index, this.f6925b);
                    this.f6925b = c.f6835h[this.f6925b];
                } else if (index == f.x9) {
                    this.f6926c = typedArrayObtainStyledAttributes.getInt(index, this.f6926c);
                } else if (index == f.w9) {
                    this.f6928e = typedArrayObtainStyledAttributes.getFloat(index, this.f6928e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f6929o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6930a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f6931b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6932c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f6933d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f6934e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f6935f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f6936g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6937h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6938i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f6939j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f6940k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f6941l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f6942m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f6943n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f6929o = sparseIntArray;
            sparseIntArray.append(f.T9, 1);
            f6929o.append(f.U9, 2);
            f6929o.append(f.V9, 3);
            f6929o.append(f.R9, 4);
            f6929o.append(f.S9, 5);
            f6929o.append(f.N9, 6);
            f6929o.append(f.O9, 7);
            f6929o.append(f.P9, 8);
            f6929o.append(f.Q9, 9);
            f6929o.append(f.W9, 10);
            f6929o.append(f.X9, 11);
            f6929o.append(f.Y9, 12);
        }

        public void a(e eVar) {
            this.f6930a = eVar.f6930a;
            this.f6931b = eVar.f6931b;
            this.f6932c = eVar.f6932c;
            this.f6933d = eVar.f6933d;
            this.f6934e = eVar.f6934e;
            this.f6935f = eVar.f6935f;
            this.f6936g = eVar.f6936g;
            this.f6937h = eVar.f6937h;
            this.f6938i = eVar.f6938i;
            this.f6939j = eVar.f6939j;
            this.f6940k = eVar.f6940k;
            this.f6941l = eVar.f6941l;
            this.f6942m = eVar.f6942m;
            this.f6943n = eVar.f6943n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.M9);
            this.f6930a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                switch (f6929o.get(index)) {
                    case 1:
                        this.f6931b = typedArrayObtainStyledAttributes.getFloat(index, this.f6931b);
                        break;
                    case 2:
                        this.f6932c = typedArrayObtainStyledAttributes.getFloat(index, this.f6932c);
                        break;
                    case 3:
                        this.f6933d = typedArrayObtainStyledAttributes.getFloat(index, this.f6933d);
                        break;
                    case 4:
                        this.f6934e = typedArrayObtainStyledAttributes.getFloat(index, this.f6934e);
                        break;
                    case 5:
                        this.f6935f = typedArrayObtainStyledAttributes.getFloat(index, this.f6935f);
                        break;
                    case 6:
                        this.f6936g = typedArrayObtainStyledAttributes.getDimension(index, this.f6936g);
                        break;
                    case 7:
                        this.f6937h = typedArrayObtainStyledAttributes.getDimension(index, this.f6937h);
                        break;
                    case 8:
                        this.f6939j = typedArrayObtainStyledAttributes.getDimension(index, this.f6939j);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                        this.f6940k = typedArrayObtainStyledAttributes.getDimension(index, this.f6940k);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                        this.f6941l = typedArrayObtainStyledAttributes.getDimension(index, this.f6941l);
                        break;
                    case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                        this.f6942m = true;
                        this.f6943n = typedArrayObtainStyledAttributes.getDimension(index, this.f6943n);
                        break;
                    case 12:
                        this.f6938i = c.K(typedArrayObtainStyledAttributes, index, this.f6938i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f6836i.append(f.A0, 25);
        f6836i.append(f.B0, 26);
        f6836i.append(f.D0, 29);
        f6836i.append(f.E0, 30);
        f6836i.append(f.K0, 36);
        f6836i.append(f.J0, 35);
        f6836i.append(f.f7001h0, 4);
        f6836i.append(f.f6994g0, 3);
        f6836i.append(f.f6963c0, 1);
        f6836i.append(f.f6979e0, 91);
        f6836i.append(f.f6971d0, 92);
        f6836i.append(f.T0, 6);
        f6836i.append(f.U0, 7);
        f6836i.append(f.f7050o0, 17);
        f6836i.append(f.f7057p0, 18);
        f6836i.append(f.f7064q0, 19);
        f6836i.append(f.Y, 99);
        f6836i.append(f.f7091u, 27);
        f6836i.append(f.F0, 32);
        f6836i.append(f.G0, 33);
        f6836i.append(f.f7043n0, 10);
        f6836i.append(f.f7036m0, 9);
        f6836i.append(f.X0, 13);
        f6836i.append(f.f6948a1, 16);
        f6836i.append(f.Y0, 14);
        f6836i.append(f.V0, 11);
        f6836i.append(f.Z0, 15);
        f6836i.append(f.W0, 12);
        f6836i.append(f.N0, 40);
        f6836i.append(f.f7120y0, 39);
        f6836i.append(f.f7113x0, 41);
        f6836i.append(f.M0, 42);
        f6836i.append(f.f7106w0, 20);
        f6836i.append(f.L0, 37);
        f6836i.append(f.f7029l0, 5);
        f6836i.append(f.f7127z0, 87);
        f6836i.append(f.I0, 87);
        f6836i.append(f.C0, 87);
        f6836i.append(f.f6987f0, 87);
        f6836i.append(f.f6955b0, 87);
        f6836i.append(f.f7126z, 24);
        f6836i.append(f.B, 28);
        f6836i.append(f.N, 31);
        f6836i.append(f.O, 8);
        f6836i.append(f.A, 34);
        f6836i.append(f.C, 2);
        f6836i.append(f.f7112x, 23);
        f6836i.append(f.f7119y, 21);
        f6836i.append(f.O0, 95);
        f6836i.append(f.f7071r0, 96);
        f6836i.append(f.f7105w, 22);
        f6836i.append(f.D, 43);
        f6836i.append(f.Q, 44);
        f6836i.append(f.L, 45);
        f6836i.append(f.M, 46);
        f6836i.append(f.K, 60);
        f6836i.append(f.I, 47);
        f6836i.append(f.J, 48);
        f6836i.append(f.E, 49);
        f6836i.append(f.F, 50);
        f6836i.append(f.G, 51);
        f6836i.append(f.H, 52);
        f6836i.append(f.P, 53);
        f6836i.append(f.P0, 54);
        f6836i.append(f.f7078s0, 55);
        f6836i.append(f.Q0, 56);
        f6836i.append(f.f7085t0, 57);
        f6836i.append(f.R0, 58);
        f6836i.append(f.f7092u0, 59);
        f6836i.append(f.f7008i0, 61);
        f6836i.append(f.f7022k0, 62);
        f6836i.append(f.f7015j0, 63);
        f6836i.append(f.R, 64);
        f6836i.append(f.f7023k1, 65);
        f6836i.append(f.X, 66);
        f6836i.append(f.f7030l1, 67);
        f6836i.append(f.f6972d1, 79);
        f6836i.append(f.f7098v, 38);
        f6836i.append(f.f6964c1, 68);
        f6836i.append(f.S0, 69);
        f6836i.append(f.f7099v0, 70);
        f6836i.append(f.f6956b1, 97);
        f6836i.append(f.V, 71);
        f6836i.append(f.T, 72);
        f6836i.append(f.U, 73);
        f6836i.append(f.W, 74);
        f6836i.append(f.S, 75);
        f6836i.append(f.f6980e1, 76);
        f6836i.append(f.H0, 77);
        f6836i.append(f.f7037m1, 78);
        f6836i.append(f.f6947a0, 80);
        f6836i.append(f.Z, 81);
        f6836i.append(f.f6988f1, 82);
        f6836i.append(f.f7016j1, 83);
        f6836i.append(f.f7009i1, 84);
        f6836i.append(f.f7002h1, 85);
        f6836i.append(f.f6995g1, 86);
        f6837j.append(f.f7068q4, 6);
        f6837j.append(f.f7068q4, 7);
        f6837j.append(f.f7032l3, 27);
        f6837j.append(f.f7089t4, 13);
        f6837j.append(f.f7110w4, 16);
        f6837j.append(f.f7096u4, 14);
        f6837j.append(f.f7075r4, 11);
        f6837j.append(f.f7103v4, 15);
        f6837j.append(f.f7082s4, 12);
        f6837j.append(f.f7026k4, 40);
        f6837j.append(f.f6975d4, 39);
        f6837j.append(f.f6967c4, 41);
        f6837j.append(f.f7019j4, 42);
        f6837j.append(f.f6959b4, 20);
        f6837j.append(f.f7012i4, 37);
        f6837j.append(f.V3, 5);
        f6837j.append(f.f6983e4, 87);
        f6837j.append(f.f7005h4, 87);
        f6837j.append(f.f6991f4, 87);
        f6837j.append(f.S3, 87);
        f6837j.append(f.R3, 87);
        f6837j.append(f.f7067q3, 24);
        f6837j.append(f.f7081s3, 28);
        f6837j.append(f.E3, 31);
        f6837j.append(f.F3, 8);
        f6837j.append(f.f7074r3, 34);
        f6837j.append(f.f7088t3, 2);
        f6837j.append(f.f7053o3, 23);
        f6837j.append(f.f7060p3, 21);
        f6837j.append(f.f7033l4, 95);
        f6837j.append(f.W3, 96);
        f6837j.append(f.f7046n3, 22);
        f6837j.append(f.f7095u3, 43);
        f6837j.append(f.H3, 44);
        f6837j.append(f.C3, 45);
        f6837j.append(f.D3, 46);
        f6837j.append(f.B3, 60);
        f6837j.append(f.f7130z3, 47);
        f6837j.append(f.A3, 48);
        f6837j.append(f.f7102v3, 49);
        f6837j.append(f.f7109w3, 50);
        f6837j.append(f.f7116x3, 51);
        f6837j.append(f.f7123y3, 52);
        f6837j.append(f.G3, 53);
        f6837j.append(f.f7040m4, 54);
        f6837j.append(f.X3, 55);
        f6837j.append(f.f7047n4, 56);
        f6837j.append(f.Y3, 57);
        f6837j.append(f.f7054o4, 58);
        f6837j.append(f.Z3, 59);
        f6837j.append(f.U3, 62);
        f6837j.append(f.T3, 63);
        f6837j.append(f.I3, 64);
        f6837j.append(f.H4, 65);
        f6837j.append(f.O3, 66);
        f6837j.append(f.I4, 67);
        f6837j.append(f.f7131z4, 79);
        f6837j.append(f.f7039m3, 38);
        f6837j.append(f.A4, 98);
        f6837j.append(f.f7124y4, 68);
        f6837j.append(f.f7061p4, 69);
        f6837j.append(f.f6951a4, 70);
        f6837j.append(f.M3, 71);
        f6837j.append(f.K3, 72);
        f6837j.append(f.L3, 73);
        f6837j.append(f.N3, 74);
        f6837j.append(f.J3, 75);
        f6837j.append(f.B4, 76);
        f6837j.append(f.f6998g4, 77);
        f6837j.append(f.J4, 78);
        f6837j.append(f.Q3, 80);
        f6837j.append(f.P3, 81);
        f6837j.append(f.C4, 82);
        f6837j.append(f.G4, 83);
        f6837j.append(f.F4, 84);
        f6837j.append(f.E4, 85);
        f6837j.append(f.D4, 86);
        f6837j.append(f.f7117x4, 97);
    }

    private a A(int i6) {
        if (!this.f6844g.containsKey(Integer.valueOf(i6))) {
            this.f6844g.put(Integer.valueOf(i6), new a());
        }
        return this.f6844g.get(Integer.valueOf(i6));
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
        boolean z6;
        a.C0089a c0089a;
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
                z6 = true;
                i9 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z6 = false;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i7 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i9;
                    bVar2.f6743a0 = z6;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                    bVar2.f6745b0 = z6;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i7 == 0) {
                    bVar.f6872d = i9;
                    bVar.f6893n0 = z6;
                    return;
                } else {
                    bVar.f6874e = i9;
                    bVar.f6895o0 = z6;
                    return;
                }
            }
            if (obj instanceof a.C0089a) {
                c0089a = (a.C0089a) obj;
                if (i7 == 0) {
                    c0089a.b(23, i9);
                    c0089a.d(80, z6);
                } else {
                    c0089a.b(21, i9);
                    c0089a.d(81, z6);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i6, 0);
        i9 = dimensionPixelSize;
        z6 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) obj;
            if (i7 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i9;
                bVar2.f6743a0 = z6;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i9;
                bVar2.f6745b0 = z6;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i7 == 0) {
                bVar.f6872d = i9;
                bVar.f6893n0 = z6;
                return;
            } else {
                bVar.f6874e = i9;
                bVar.f6895o0 = z6;
                return;
            }
        }
        if (obj instanceof a.C0089a) {
            c0089a = (a.C0089a) obj;
            if (i7 == 0) {
                c0089a.b(23, i9);
                c0089a.d(80, z6);
            } else {
                c0089a.b(21, i9);
                c0089a.d(81, z6);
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
                    if (obj instanceof a.C0089a) {
                        ((a.C0089a) obj).c(5, strTrim2);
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
                            bVar3.f6872d = 0;
                            bVar3.W = f6;
                            return;
                        } else {
                            bVar3.f6874e = 0;
                            bVar3.V = f6;
                            return;
                        }
                    }
                    if (obj instanceof a.C0089a) {
                        a.C0089a c0089a = (a.C0089a) obj;
                        if (i6 == 0) {
                            c0089a.b(23, 0);
                            c0089a.a(39, f6);
                            return;
                        } else {
                            c0089a.b(21, 0);
                            c0089a.a(40, f6);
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
                            bVar5.f6872d = 0;
                            bVar5.f6877f0 = fMax;
                            bVar5.Z = 2;
                            return;
                        } else {
                            bVar5.f6874e = 0;
                            bVar5.f6879g0 = fMax;
                            bVar5.f6867a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0089a) {
                        a.C0089a c0089a2 = (a.C0089a) obj;
                        if (i6 == 0) {
                            c0089a2.b(23, 0);
                            c0089a2.b(54, 2);
                        } else {
                            c0089a2.b(21, 0);
                            c0089a2.b(55, 2);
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

    private void O(Context context, a aVar, TypedArray typedArray, boolean z6) {
        if (z6) {
            P(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index != f.f7098v && f.N != index && f.O != index) {
                aVar.f6848d.f6910a = true;
                aVar.f6849e.f6868b = true;
                aVar.f6847c.f6924a = true;
                aVar.f6850f.f6930a = true;
            }
            switch (f6836i.get(index)) {
                case 1:
                    b bVar = aVar.f6849e;
                    bVar.f6900r = K(typedArray, index, bVar.f6900r);
                    break;
                case 2:
                    b bVar2 = aVar.f6849e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f6849e;
                    bVar3.f6898q = K(typedArray, index, bVar3.f6898q);
                    break;
                case 4:
                    b bVar4 = aVar.f6849e;
                    bVar4.f6896p = K(typedArray, index, bVar4.f6896p);
                    break;
                case 5:
                    aVar.f6849e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f6849e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f6849e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f6849e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    b bVar8 = aVar.f6849e;
                    bVar8.f6906x = K(typedArray, index, bVar8.f6906x);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    b bVar9 = aVar.f6849e;
                    bVar9.f6905w = K(typedArray, index, bVar9.f6905w);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    b bVar10 = aVar.f6849e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f6849e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f6849e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f6849e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f6849e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f6849e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f6849e;
                    bVar16.f6876f = typedArray.getDimensionPixelOffset(index, bVar16.f6876f);
                    break;
                case 18:
                    b bVar17 = aVar.f6849e;
                    bVar17.f6878g = typedArray.getDimensionPixelOffset(index, bVar17.f6878g);
                    break;
                case 19:
                    b bVar18 = aVar.f6849e;
                    bVar18.f6880h = typedArray.getFloat(index, bVar18.f6880h);
                    break;
                case 20:
                    b bVar19 = aVar.f6849e;
                    bVar19.f6907y = typedArray.getFloat(index, bVar19.f6907y);
                    break;
                case 21:
                    b bVar20 = aVar.f6849e;
                    bVar20.f6874e = typedArray.getLayoutDimension(index, bVar20.f6874e);
                    break;
                case 22:
                    d dVar = aVar.f6847c;
                    dVar.f6925b = typedArray.getInt(index, dVar.f6925b);
                    d dVar2 = aVar.f6847c;
                    dVar2.f6925b = f6835h[dVar2.f6925b];
                    break;
                case 23:
                    b bVar21 = aVar.f6849e;
                    bVar21.f6872d = typedArray.getLayoutDimension(index, bVar21.f6872d);
                    break;
                case 24:
                    b bVar22 = aVar.f6849e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f6849e;
                    bVar23.f6884j = K(typedArray, index, bVar23.f6884j);
                    break;
                case 26:
                    b bVar24 = aVar.f6849e;
                    bVar24.f6886k = K(typedArray, index, bVar24.f6886k);
                    break;
                case 27:
                    b bVar25 = aVar.f6849e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f6849e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f6849e;
                    bVar27.f6888l = K(typedArray, index, bVar27.f6888l);
                    break;
                case 30:
                    b bVar28 = aVar.f6849e;
                    bVar28.f6890m = K(typedArray, index, bVar28.f6890m);
                    break;
                case 31:
                    b bVar29 = aVar.f6849e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f6849e;
                    bVar30.f6903u = K(typedArray, index, bVar30.f6903u);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    b bVar31 = aVar.f6849e;
                    bVar31.f6904v = K(typedArray, index, bVar31.f6904v);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    b bVar32 = aVar.f6849e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f6849e;
                    bVar33.f6894o = K(typedArray, index, bVar33.f6894o);
                    break;
                case 36:
                    b bVar34 = aVar.f6849e;
                    bVar34.f6892n = K(typedArray, index, bVar34.f6892n);
                    break;
                case 37:
                    b bVar35 = aVar.f6849e;
                    bVar35.f6908z = typedArray.getFloat(index, bVar35.f6908z);
                    break;
                case 38:
                    aVar.f6845a = typedArray.getResourceId(index, aVar.f6845a);
                    break;
                case 39:
                    b bVar36 = aVar.f6849e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f6849e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f6849e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f6849e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f6847c;
                    dVar3.f6927d = typedArray.getFloat(index, dVar3.f6927d);
                    break;
                case 44:
                    e eVar = aVar.f6850f;
                    eVar.f6942m = true;
                    eVar.f6943n = typedArray.getDimension(index, eVar.f6943n);
                    break;
                case 45:
                    e eVar2 = aVar.f6850f;
                    eVar2.f6932c = typedArray.getFloat(index, eVar2.f6932c);
                    break;
                case 46:
                    e eVar3 = aVar.f6850f;
                    eVar3.f6933d = typedArray.getFloat(index, eVar3.f6933d);
                    break;
                case 47:
                    e eVar4 = aVar.f6850f;
                    eVar4.f6934e = typedArray.getFloat(index, eVar4.f6934e);
                    break;
                case 48:
                    e eVar5 = aVar.f6850f;
                    eVar5.f6935f = typedArray.getFloat(index, eVar5.f6935f);
                    break;
                case 49:
                    e eVar6 = aVar.f6850f;
                    eVar6.f6936g = typedArray.getDimension(index, eVar6.f6936g);
                    break;
                case 50:
                    e eVar7 = aVar.f6850f;
                    eVar7.f6937h = typedArray.getDimension(index, eVar7.f6937h);
                    break;
                case 51:
                    e eVar8 = aVar.f6850f;
                    eVar8.f6939j = typedArray.getDimension(index, eVar8.f6939j);
                    break;
                case 52:
                    e eVar9 = aVar.f6850f;
                    eVar9.f6940k = typedArray.getDimension(index, eVar9.f6940k);
                    break;
                case 53:
                    e eVar10 = aVar.f6850f;
                    eVar10.f6941l = typedArray.getDimension(index, eVar10.f6941l);
                    break;
                case 54:
                    b bVar40 = aVar.f6849e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f6849e;
                    bVar41.f6867a0 = typedArray.getInt(index, bVar41.f6867a0);
                    break;
                case 56:
                    b bVar42 = aVar.f6849e;
                    bVar42.f6869b0 = typedArray.getDimensionPixelSize(index, bVar42.f6869b0);
                    break;
                case 57:
                    b bVar43 = aVar.f6849e;
                    bVar43.f6871c0 = typedArray.getDimensionPixelSize(index, bVar43.f6871c0);
                    break;
                case 58:
                    b bVar44 = aVar.f6849e;
                    bVar44.f6873d0 = typedArray.getDimensionPixelSize(index, bVar44.f6873d0);
                    break;
                case 59:
                    b bVar45 = aVar.f6849e;
                    bVar45.f6875e0 = typedArray.getDimensionPixelSize(index, bVar45.f6875e0);
                    break;
                case 60:
                    e eVar11 = aVar.f6850f;
                    eVar11.f6931b = typedArray.getFloat(index, eVar11.f6931b);
                    break;
                case 61:
                    b bVar46 = aVar.f6849e;
                    bVar46.B = K(typedArray, index, bVar46.B);
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    b bVar47 = aVar.f6849e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    b bVar48 = aVar.f6849e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    C0090c c0090c = aVar.f6848d;
                    c0090c.f6911b = K(typedArray, index, c0090c.f6911b);
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f6848d.f6913d = typedArray.getString(index);
                    } else {
                        aVar.f6848d.f6913d = y3.c.f23859c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    aVar.f6848d.f6915f = typedArray.getInt(index, 0);
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    C0090c c0090c2 = aVar.f6848d;
                    c0090c2.f6918i = typedArray.getFloat(index, c0090c2.f6918i);
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    d dVar4 = aVar.f6847c;
                    dVar4.f6928e = typedArray.getFloat(index, dVar4.f6928e);
                    break;
                case BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL /* 69 */:
                    aVar.f6849e.f6877f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case BDLocation.TYPE_NO_PERMISSION_LOCATION_FAIL /* 70 */:
                    aVar.f6849e.f6879g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                    break;
                case 72:
                    b bVar49 = aVar.f6849e;
                    bVar49.f6881h0 = typedArray.getInt(index, bVar49.f6881h0);
                    break;
                case 73:
                    b bVar50 = aVar.f6849e;
                    bVar50.f6883i0 = typedArray.getDimensionPixelSize(index, bVar50.f6883i0);
                    break;
                case 74:
                    aVar.f6849e.f6889l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f6849e;
                    bVar51.f6897p0 = typedArray.getBoolean(index, bVar51.f6897p0);
                    break;
                case 76:
                    C0090c c0090c3 = aVar.f6848d;
                    c0090c3.f6914e = typedArray.getInt(index, c0090c3.f6914e);
                    break;
                case 77:
                    aVar.f6849e.f6891m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f6847c;
                    dVar5.f6926c = typedArray.getInt(index, dVar5.f6926c);
                    break;
                case 79:
                    C0090c c0090c4 = aVar.f6848d;
                    c0090c4.f6916g = typedArray.getFloat(index, c0090c4.f6916g);
                    break;
                case 80:
                    b bVar52 = aVar.f6849e;
                    bVar52.f6893n0 = typedArray.getBoolean(index, bVar52.f6893n0);
                    break;
                case 81:
                    b bVar53 = aVar.f6849e;
                    bVar53.f6895o0 = typedArray.getBoolean(index, bVar53.f6895o0);
                    break;
                case 82:
                    C0090c c0090c5 = aVar.f6848d;
                    c0090c5.f6912c = typedArray.getInteger(index, c0090c5.f6912c);
                    break;
                case 83:
                    e eVar12 = aVar.f6850f;
                    eVar12.f6938i = K(typedArray, index, eVar12.f6938i);
                    break;
                case 84:
                    C0090c c0090c6 = aVar.f6848d;
                    c0090c6.f6920k = typedArray.getInteger(index, c0090c6.f6920k);
                    break;
                case 85:
                    C0090c c0090c7 = aVar.f6848d;
                    c0090c7.f6919j = typedArray.getFloat(index, c0090c7.f6919j);
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6848d.f6923n = typedArray.getResourceId(index, -1);
                        C0090c c0090c8 = aVar.f6848d;
                        if (c0090c8.f6923n != -1) {
                            c0090c8.f6922m = -2;
                        }
                    } else if (i7 == 3) {
                        aVar.f6848d.f6921l = typedArray.getString(index);
                        if (aVar.f6848d.f6921l.indexOf("/") > 0) {
                            aVar.f6848d.f6923n = typedArray.getResourceId(index, -1);
                            aVar.f6848d.f6922m = -2;
                        } else {
                            aVar.f6848d.f6922m = -1;
                        }
                    } else {
                        C0090c c0090c9 = aVar.f6848d;
                        c0090c9.f6922m = typedArray.getInteger(index, c0090c9.f6923n);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6836i.get(index);
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Integer.toHexString(index);
                    f6836i.get(index);
                    break;
                case 91:
                    b bVar54 = aVar.f6849e;
                    bVar54.f6901s = K(typedArray, index, bVar54.f6901s);
                    break;
                case 92:
                    b bVar55 = aVar.f6849e;
                    bVar55.f6902t = K(typedArray, index, bVar55.f6902t);
                    break;
                case 93:
                    b bVar56 = aVar.f6849e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f6849e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    L(aVar.f6849e, typedArray, index, 0);
                    break;
                case 96:
                    L(aVar.f6849e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f6849e;
                    bVar58.f6899q0 = typedArray.getInt(index, bVar58.f6899q0);
                    break;
            }
        }
        b bVar59 = aVar.f6849e;
        if (bVar59.f6889l0 != null) {
            bVar59.f6887k0 = null;
        }
    }

    private static void P(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0089a c0089a = new a.C0089a();
        aVar.f6852h = c0089a;
        aVar.f6848d.f6910a = false;
        aVar.f6849e.f6868b = false;
        aVar.f6847c.f6924a = false;
        aVar.f6850f.f6930a = false;
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            switch (f6837j.get(index)) {
                case 2:
                    c0089a.b(2, typedArray.getDimensionPixelSize(index, aVar.f6849e.K));
                    break;
                case 3:
                case 4:
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                case 25:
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
                    f6836i.get(index);
                    break;
                case 5:
                    c0089a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0089a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f6849e.E));
                    break;
                case 7:
                    c0089a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f6849e.F));
                    break;
                case 8:
                    c0089a.b(8, typedArray.getDimensionPixelSize(index, aVar.f6849e.L));
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    c0089a.b(11, typedArray.getDimensionPixelSize(index, aVar.f6849e.R));
                    break;
                case 12:
                    c0089a.b(12, typedArray.getDimensionPixelSize(index, aVar.f6849e.S));
                    break;
                case 13:
                    c0089a.b(13, typedArray.getDimensionPixelSize(index, aVar.f6849e.O));
                    break;
                case 14:
                    c0089a.b(14, typedArray.getDimensionPixelSize(index, aVar.f6849e.Q));
                    break;
                case 15:
                    c0089a.b(15, typedArray.getDimensionPixelSize(index, aVar.f6849e.T));
                    break;
                case 16:
                    c0089a.b(16, typedArray.getDimensionPixelSize(index, aVar.f6849e.P));
                    break;
                case 17:
                    c0089a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f6849e.f6876f));
                    break;
                case 18:
                    c0089a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f6849e.f6878g));
                    break;
                case 19:
                    c0089a.a(19, typedArray.getFloat(index, aVar.f6849e.f6880h));
                    break;
                case 20:
                    c0089a.a(20, typedArray.getFloat(index, aVar.f6849e.f6907y));
                    break;
                case 21:
                    c0089a.b(21, typedArray.getLayoutDimension(index, aVar.f6849e.f6874e));
                    break;
                case 22:
                    c0089a.b(22, f6835h[typedArray.getInt(index, aVar.f6847c.f6925b)]);
                    break;
                case 23:
                    c0089a.b(23, typedArray.getLayoutDimension(index, aVar.f6849e.f6872d));
                    break;
                case 24:
                    c0089a.b(24, typedArray.getDimensionPixelSize(index, aVar.f6849e.H));
                    break;
                case 27:
                    c0089a.b(27, typedArray.getInt(index, aVar.f6849e.G));
                    break;
                case 28:
                    c0089a.b(28, typedArray.getDimensionPixelSize(index, aVar.f6849e.I));
                    break;
                case 31:
                    c0089a.b(31, typedArray.getDimensionPixelSize(index, aVar.f6849e.M));
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    c0089a.b(34, typedArray.getDimensionPixelSize(index, aVar.f6849e.J));
                    break;
                case 37:
                    c0089a.a(37, typedArray.getFloat(index, aVar.f6849e.f6908z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f6845a);
                    aVar.f6845a = resourceId;
                    c0089a.b(38, resourceId);
                    break;
                case 39:
                    c0089a.a(39, typedArray.getFloat(index, aVar.f6849e.W));
                    break;
                case 40:
                    c0089a.a(40, typedArray.getFloat(index, aVar.f6849e.V));
                    break;
                case 41:
                    c0089a.b(41, typedArray.getInt(index, aVar.f6849e.X));
                    break;
                case 42:
                    c0089a.b(42, typedArray.getInt(index, aVar.f6849e.Y));
                    break;
                case 43:
                    c0089a.a(43, typedArray.getFloat(index, aVar.f6847c.f6927d));
                    break;
                case 44:
                    c0089a.d(44, true);
                    c0089a.a(44, typedArray.getDimension(index, aVar.f6850f.f6943n));
                    break;
                case 45:
                    c0089a.a(45, typedArray.getFloat(index, aVar.f6850f.f6932c));
                    break;
                case 46:
                    c0089a.a(46, typedArray.getFloat(index, aVar.f6850f.f6933d));
                    break;
                case 47:
                    c0089a.a(47, typedArray.getFloat(index, aVar.f6850f.f6934e));
                    break;
                case 48:
                    c0089a.a(48, typedArray.getFloat(index, aVar.f6850f.f6935f));
                    break;
                case 49:
                    c0089a.a(49, typedArray.getDimension(index, aVar.f6850f.f6936g));
                    break;
                case 50:
                    c0089a.a(50, typedArray.getDimension(index, aVar.f6850f.f6937h));
                    break;
                case 51:
                    c0089a.a(51, typedArray.getDimension(index, aVar.f6850f.f6939j));
                    break;
                case 52:
                    c0089a.a(52, typedArray.getDimension(index, aVar.f6850f.f6940k));
                    break;
                case 53:
                    c0089a.a(53, typedArray.getDimension(index, aVar.f6850f.f6941l));
                    break;
                case 54:
                    c0089a.b(54, typedArray.getInt(index, aVar.f6849e.Z));
                    break;
                case 55:
                    c0089a.b(55, typedArray.getInt(index, aVar.f6849e.f6867a0));
                    break;
                case 56:
                    c0089a.b(56, typedArray.getDimensionPixelSize(index, aVar.f6849e.f6869b0));
                    break;
                case 57:
                    c0089a.b(57, typedArray.getDimensionPixelSize(index, aVar.f6849e.f6871c0));
                    break;
                case 58:
                    c0089a.b(58, typedArray.getDimensionPixelSize(index, aVar.f6849e.f6873d0));
                    break;
                case 59:
                    c0089a.b(59, typedArray.getDimensionPixelSize(index, aVar.f6849e.f6875e0));
                    break;
                case 60:
                    c0089a.a(60, typedArray.getFloat(index, aVar.f6850f.f6931b));
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    c0089a.b(62, typedArray.getDimensionPixelSize(index, aVar.f6849e.C));
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    c0089a.a(63, typedArray.getFloat(index, aVar.f6849e.D));
                    break;
                case 64:
                    c0089a.b(64, K(typedArray, index, aVar.f6848d.f6911b));
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        c0089a.c(65, typedArray.getString(index));
                    } else {
                        c0089a.c(65, y3.c.f23859c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    c0089a.b(66, typedArray.getInt(index, 0));
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    c0089a.a(67, typedArray.getFloat(index, aVar.f6848d.f6918i));
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    c0089a.a(68, typedArray.getFloat(index, aVar.f6847c.f6928e));
                    break;
                case BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL /* 69 */:
                    c0089a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case BDLocation.TYPE_NO_PERMISSION_LOCATION_FAIL /* 70 */:
                    c0089a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                    break;
                case 72:
                    c0089a.b(72, typedArray.getInt(index, aVar.f6849e.f6881h0));
                    break;
                case 73:
                    c0089a.b(73, typedArray.getDimensionPixelSize(index, aVar.f6849e.f6883i0));
                    break;
                case 74:
                    c0089a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0089a.d(75, typedArray.getBoolean(index, aVar.f6849e.f6897p0));
                    break;
                case 76:
                    c0089a.b(76, typedArray.getInt(index, aVar.f6848d.f6914e));
                    break;
                case 77:
                    c0089a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0089a.b(78, typedArray.getInt(index, aVar.f6847c.f6926c));
                    break;
                case 79:
                    c0089a.a(79, typedArray.getFloat(index, aVar.f6848d.f6916g));
                    break;
                case 80:
                    c0089a.d(80, typedArray.getBoolean(index, aVar.f6849e.f6893n0));
                    break;
                case 81:
                    c0089a.d(81, typedArray.getBoolean(index, aVar.f6849e.f6895o0));
                    break;
                case 82:
                    c0089a.b(82, typedArray.getInteger(index, aVar.f6848d.f6912c));
                    break;
                case 83:
                    c0089a.b(83, K(typedArray, index, aVar.f6850f.f6938i));
                    break;
                case 84:
                    c0089a.b(84, typedArray.getInteger(index, aVar.f6848d.f6920k));
                    break;
                case 85:
                    c0089a.a(85, typedArray.getFloat(index, aVar.f6848d.f6919j));
                    break;
                case 86:
                    int i7 = typedArray.peekValue(index).type;
                    if (i7 == 1) {
                        aVar.f6848d.f6923n = typedArray.getResourceId(index, -1);
                        c0089a.b(89, aVar.f6848d.f6923n);
                        C0090c c0090c = aVar.f6848d;
                        if (c0090c.f6923n != -1) {
                            c0090c.f6922m = -2;
                            c0089a.b(88, -2);
                        }
                    } else if (i7 == 3) {
                        aVar.f6848d.f6921l = typedArray.getString(index);
                        c0089a.c(90, aVar.f6848d.f6921l);
                        if (aVar.f6848d.f6921l.indexOf("/") > 0) {
                            aVar.f6848d.f6923n = typedArray.getResourceId(index, -1);
                            c0089a.b(89, aVar.f6848d.f6923n);
                            aVar.f6848d.f6922m = -2;
                            c0089a.b(88, -2);
                        } else {
                            aVar.f6848d.f6922m = -1;
                            c0089a.b(88, -1);
                        }
                    } else {
                        C0090c c0090c2 = aVar.f6848d;
                        c0090c2.f6922m = typedArray.getInteger(index, c0090c2.f6923n);
                        c0089a.b(88, aVar.f6848d.f6922m);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    f6836i.get(index);
                    break;
                case 93:
                    c0089a.b(93, typedArray.getDimensionPixelSize(index, aVar.f6849e.N));
                    break;
                case 94:
                    c0089a.b(94, typedArray.getDimensionPixelSize(index, aVar.f6849e.U));
                    break;
                case 95:
                    L(c0089a, typedArray, index, 0);
                    break;
                case 96:
                    L(c0089a, typedArray, index, 1);
                    break;
                case 97:
                    c0089a.b(97, typedArray.getInt(index, aVar.f6849e.f6899q0));
                    break;
                case 98:
                    if (MotionLayout.R0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f6845a);
                        aVar.f6845a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f6846b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f6846b = typedArray.getString(index);
                    } else {
                        aVar.f6845a = typedArray.getResourceId(index, aVar.f6845a);
                    }
                    break;
                case 99:
                    c0089a.d(99, typedArray.getBoolean(index, aVar.f6849e.f6882i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(a aVar, int i6, float f6) {
        if (i6 == 19) {
            aVar.f6849e.f6880h = f6;
            return;
        }
        if (i6 == 20) {
            aVar.f6849e.f6907y = f6;
            return;
        }
        if (i6 == 37) {
            aVar.f6849e.f6908z = f6;
            return;
        }
        if (i6 == 60) {
            aVar.f6850f.f6931b = f6;
            return;
        }
        if (i6 == 63) {
            aVar.f6849e.D = f6;
            return;
        }
        if (i6 == 79) {
            aVar.f6848d.f6916g = f6;
            return;
        }
        if (i6 == 85) {
            aVar.f6848d.f6919j = f6;
            return;
        }
        if (i6 == 39) {
            aVar.f6849e.W = f6;
            return;
        }
        if (i6 == 40) {
            aVar.f6849e.V = f6;
            return;
        }
        switch (i6) {
            case 43:
                aVar.f6847c.f6927d = f6;
                break;
            case 44:
                e eVar = aVar.f6850f;
                eVar.f6943n = f6;
                eVar.f6942m = true;
                break;
            case 45:
                aVar.f6850f.f6932c = f6;
                break;
            case 46:
                aVar.f6850f.f6933d = f6;
                break;
            case 47:
                aVar.f6850f.f6934e = f6;
                break;
            case 48:
                aVar.f6850f.f6935f = f6;
                break;
            case 49:
                aVar.f6850f.f6936g = f6;
                break;
            case 50:
                aVar.f6850f.f6937h = f6;
                break;
            case 51:
                aVar.f6850f.f6939j = f6;
                break;
            case 52:
                aVar.f6850f.f6940k = f6;
                break;
            case 53:
                aVar.f6850f.f6941l = f6;
                break;
            default:
                switch (i6) {
                    case BDLocation.TypeOffLineLocationFail /* 67 */:
                        aVar.f6848d.f6918i = f6;
                        break;
                    case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                        aVar.f6847c.f6928e = f6;
                        break;
                    case BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL /* 69 */:
                        aVar.f6849e.f6877f0 = f6;
                        break;
                    case BDLocation.TYPE_NO_PERMISSION_LOCATION_FAIL /* 70 */:
                        aVar.f6849e.f6879g0 = f6;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void T(a aVar, int i6, int i7) {
        if (i6 == 6) {
            aVar.f6849e.E = i7;
            return;
        }
        if (i6 == 7) {
            aVar.f6849e.F = i7;
            return;
        }
        if (i6 == 8) {
            aVar.f6849e.L = i7;
            return;
        }
        if (i6 == 27) {
            aVar.f6849e.G = i7;
            return;
        }
        if (i6 == 28) {
            aVar.f6849e.I = i7;
            return;
        }
        if (i6 == 41) {
            aVar.f6849e.X = i7;
            return;
        }
        if (i6 == 42) {
            aVar.f6849e.Y = i7;
            return;
        }
        if (i6 == 61) {
            aVar.f6849e.B = i7;
            return;
        }
        if (i6 == 62) {
            aVar.f6849e.C = i7;
            return;
        }
        if (i6 == 72) {
            aVar.f6849e.f6881h0 = i7;
            return;
        }
        if (i6 == 73) {
            aVar.f6849e.f6883i0 = i7;
            return;
        }
        if (i6 == 88) {
            aVar.f6848d.f6922m = i7;
            return;
        }
        if (i6 == 89) {
            aVar.f6848d.f6923n = i7;
            return;
        }
        switch (i6) {
            case 2:
                aVar.f6849e.K = i7;
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                aVar.f6849e.R = i7;
                break;
            case 12:
                aVar.f6849e.S = i7;
                break;
            case 13:
                aVar.f6849e.O = i7;
                break;
            case 14:
                aVar.f6849e.Q = i7;
                break;
            case 15:
                aVar.f6849e.T = i7;
                break;
            case 16:
                aVar.f6849e.P = i7;
                break;
            case 17:
                aVar.f6849e.f6876f = i7;
                break;
            case 18:
                aVar.f6849e.f6878g = i7;
                break;
            case 31:
                aVar.f6849e.M = i7;
                break;
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                aVar.f6849e.J = i7;
                break;
            case 38:
                aVar.f6845a = i7;
                break;
            case 64:
                aVar.f6848d.f6911b = i7;
                break;
            case BDLocation.TypeOffLineLocation /* 66 */:
                aVar.f6848d.f6915f = i7;
                break;
            case 76:
                aVar.f6848d.f6914e = i7;
                break;
            case 78:
                aVar.f6847c.f6926c = i7;
                break;
            case 93:
                aVar.f6849e.N = i7;
                break;
            case 94:
                aVar.f6849e.U = i7;
                break;
            case 97:
                aVar.f6849e.f6899q0 = i7;
                break;
            default:
                switch (i6) {
                    case 21:
                        aVar.f6849e.f6874e = i7;
                        break;
                    case 22:
                        aVar.f6847c.f6925b = i7;
                        break;
                    case 23:
                        aVar.f6849e.f6872d = i7;
                        break;
                    case 24:
                        aVar.f6849e.H = i7;
                        break;
                    default:
                        switch (i6) {
                            case 54:
                                aVar.f6849e.Z = i7;
                                break;
                            case 55:
                                aVar.f6849e.f6867a0 = i7;
                                break;
                            case 56:
                                aVar.f6849e.f6869b0 = i7;
                                break;
                            case 57:
                                aVar.f6849e.f6871c0 = i7;
                                break;
                            case 58:
                                aVar.f6849e.f6873d0 = i7;
                                break;
                            case 59:
                                aVar.f6849e.f6875e0 = i7;
                                break;
                            default:
                                switch (i6) {
                                    case 82:
                                        aVar.f6848d.f6912c = i7;
                                        break;
                                    case 83:
                                        aVar.f6850f.f6938i = i7;
                                        break;
                                    case 84:
                                        aVar.f6848d.f6920k = i7;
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
            aVar.f6849e.A = str;
            return;
        }
        if (i6 == 65) {
            aVar.f6848d.f6913d = str;
            return;
        }
        if (i6 == 74) {
            b bVar = aVar.f6849e;
            bVar.f6889l0 = str;
            bVar.f6887k0 = null;
        } else if (i6 == 77) {
            aVar.f6849e.f6891m0 = str;
        } else {
            if (i6 != 90) {
                return;
            }
            aVar.f6848d.f6921l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(a aVar, int i6, boolean z6) {
        if (i6 == 44) {
            aVar.f6850f.f6942m = z6;
            return;
        }
        if (i6 == 75) {
            aVar.f6849e.f6897p0 = z6;
        } else if (i6 == 80) {
            aVar.f6849e.f6893n0 = z6;
        } else {
            if (i6 != 81) {
                return;
            }
            aVar.f6849e.f6895o0 = z6;
        }
    }

    private String Y(int i6) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, f.f7025k3);
        P(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] y(View view, String str) {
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

    private a z(Context context, AttributeSet attributeSet, boolean z6) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6 ? f.f7025k3 : f.f7084t);
        O(context, aVar, typedArrayObtainStyledAttributes, z6);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public a B(int i6) {
        if (this.f6844g.containsKey(Integer.valueOf(i6))) {
            return this.f6844g.get(Integer.valueOf(i6));
        }
        return null;
    }

    public int C(int i6) {
        return A(i6).f6849e.f6874e;
    }

    public int[] D() {
        Integer[] numArr = (Integer[]) this.f6844g.keySet().toArray(new Integer[0]);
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
        return A(i6).f6847c.f6925b;
    }

    public int G(int i6) {
        return A(i6).f6847c.f6926c;
    }

    public int H(int i6) {
        return A(i6).f6849e.f6872d;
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
                        aVarZ.f6849e.f6866a = true;
                    }
                    this.f6844g.put(Integer.valueOf(aVarZ.f6845a), aVarZ);
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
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
                                aVarZ.f6849e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6848d.b(context, Xml.asAttributeSet(xmlPullParser));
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
                                aVarZ.f6847c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarZ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarZ.f6850f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarZ = z(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarZ.f6849e;
                                bVar.f6866a = true;
                                bVar.f6868b = true;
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
                                aVarZ.f6849e.f6885j0 = 1;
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
                    androidx.constraintlayout.widget.a.i(context, xmlPullParser, aVarZ.f6851g);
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
                    this.f6844g.put(Integer.valueOf(aVarZ.f6845a), aVarZ);
                    aVarZ = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public void Q(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6843f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6844g.containsKey(Integer.valueOf(id))) {
                this.f6844g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6844g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f6849e.f6868b) {
                    aVar.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f6849e.f6887k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f6849e.f6897p0 = barrier.getAllowsGoneWidget();
                            aVar.f6849e.f6881h0 = barrier.getType();
                            aVar.f6849e.f6883i0 = barrier.getMargin();
                        }
                    }
                    aVar.f6849e.f6868b = true;
                }
                d dVar = aVar.f6847c;
                if (!dVar.f6924a) {
                    dVar.f6925b = childAt.getVisibility();
                    aVar.f6847c.f6927d = childAt.getAlpha();
                    aVar.f6847c.f6924a = true;
                }
                e eVar = aVar.f6850f;
                if (!eVar.f6930a) {
                    eVar.f6930a = true;
                    eVar.f6931b = childAt.getRotation();
                    aVar.f6850f.f6932c = childAt.getRotationX();
                    aVar.f6850f.f6933d = childAt.getRotationY();
                    aVar.f6850f.f6934e = childAt.getScaleX();
                    aVar.f6850f.f6935f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f6850f;
                        eVar2.f6936g = pivotX;
                        eVar2.f6937h = pivotY;
                    }
                    aVar.f6850f.f6939j = childAt.getTranslationX();
                    aVar.f6850f.f6940k = childAt.getTranslationY();
                    aVar.f6850f.f6941l = childAt.getTranslationZ();
                    e eVar3 = aVar.f6850f;
                    if (eVar3.f6942m) {
                        eVar3.f6943n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void R(c cVar) {
        for (Integer num : cVar.f6844g.keySet()) {
            num.intValue();
            a aVar = cVar.f6844g.get(num);
            if (!this.f6844g.containsKey(num)) {
                this.f6844g.put(num, new a());
            }
            a aVar2 = this.f6844g.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f6849e;
                if (!bVar.f6868b) {
                    bVar.a(aVar.f6849e);
                }
                d dVar = aVar2.f6847c;
                if (!dVar.f6924a) {
                    dVar.a(aVar.f6847c);
                }
                e eVar = aVar2.f6850f;
                if (!eVar.f6930a) {
                    eVar.a(aVar.f6850f);
                }
                C0090c c0090c = aVar2.f6848d;
                if (!c0090c.f6910a) {
                    c0090c.a(aVar.f6848d);
                }
                for (String str : aVar.f6851g.keySet()) {
                    if (!aVar2.f6851g.containsKey(str)) {
                        aVar2.f6851g.put(str, aVar.f6851g.get(str));
                    }
                }
            }
        }
    }

    public void W(boolean z6) {
        this.f6843f = z6;
    }

    public void X(boolean z6) {
        this.f6838a = z6;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6844g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6843f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f6844g.containsKey(Integer.valueOf(id)) && (aVar = this.f6844g.get(Integer.valueOf(id))) != null) {
                    androidx.constraintlayout.widget.a.j(childAt, aVar.f6851g);
                }
            }
        }
    }

    public void h(c cVar) {
        for (a aVar : cVar.f6844g.values()) {
            if (aVar.f6852h != null) {
                if (aVar.f6846b != null) {
                    Iterator<Integer> it = this.f6844g.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarB = B(it.next().intValue());
                        String str = aVarB.f6849e.f6891m0;
                        if (str != null && aVar.f6846b.matches(str)) {
                            aVar.f6852h.e(aVarB);
                            aVarB.f6851g.putAll((HashMap) aVar.f6851g.clone());
                        }
                    }
                } else {
                    aVar.f6852h.e(B(aVar.f6845a));
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(ConstraintHelper constraintHelper, a4.e eVar, ConstraintLayout.b bVar, SparseArray<a4.e> sparseArray) {
        a aVar;
        int id = constraintHelper.getId();
        if (this.f6844g.containsKey(Integer.valueOf(id)) && (aVar = this.f6844g.get(Integer.valueOf(id))) != null && (eVar instanceof j)) {
            constraintHelper.p(aVar, (j) eVar, bVar, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z6) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f6844g.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!this.f6844g.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f6843f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f6844g.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = this.f6844g.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f6849e.f6885j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f6849e.f6881h0);
                            barrier.setMargin(aVar.f6849e.f6883i0);
                            barrier.setAllowsGoneWidget(aVar.f6849e.f6897p0);
                            b bVar = aVar.f6849e;
                            int[] iArr = bVar.f6887k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f6889l0;
                                if (str != null) {
                                    bVar.f6887k0 = y(barrier, str);
                                    barrier.setReferencedIds(aVar.f6849e.f6887k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.b();
                        aVar.e(bVar2);
                        if (z6) {
                            androidx.constraintlayout.widget.a.j(childAt, aVar.f6851g);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f6847c;
                        if (dVar.f6926c == 0) {
                            childAt.setVisibility(dVar.f6925b);
                        }
                        childAt.setAlpha(aVar.f6847c.f6927d);
                        childAt.setRotation(aVar.f6850f.f6931b);
                        childAt.setRotationX(aVar.f6850f.f6932c);
                        childAt.setRotationY(aVar.f6850f.f6933d);
                        childAt.setScaleX(aVar.f6850f.f6934e);
                        childAt.setScaleY(aVar.f6850f.f6935f);
                        e eVar = aVar.f6850f;
                        if (eVar.f6938i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f6850f.f6938i);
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
                            if (!Float.isNaN(eVar.f6936g)) {
                                childAt.setPivotX(aVar.f6850f.f6936g);
                            }
                            if (!Float.isNaN(aVar.f6850f.f6937h)) {
                                childAt.setPivotY(aVar.f6850f.f6937h);
                            }
                        }
                        childAt.setTranslationX(aVar.f6850f.f6939j);
                        childAt.setTranslationY(aVar.f6850f.f6940k);
                        childAt.setTranslationZ(aVar.f6850f.f6941l);
                        e eVar2 = aVar.f6850f;
                        if (eVar2.f6942m) {
                            childAt.setElevation(eVar2.f6943n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f6844g.get(num);
            if (aVar2 != null) {
                if (aVar2.f6849e.f6885j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f6849e;
                    int[] iArr2 = bVar3.f6887k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f6889l0;
                        if (str2 != null) {
                            bVar3.f6887k0 = y(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f6849e.f6887k0);
                        }
                    }
                    barrier2.setType(aVar2.f6849e.f6881h0);
                    barrier2.setMargin(aVar2.f6849e.f6883i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.w();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f6849e.f6866a) {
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
                ((ConstraintHelper) childAt2).j(constraintLayout);
            }
        }
    }

    public void l(int i6, ConstraintLayout.b bVar) {
        a aVar;
        if (!this.f6844g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6844g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(int i6, int i7) {
        a aVar;
        if (!this.f6844g.containsKey(Integer.valueOf(i6)) || (aVar = this.f6844g.get(Integer.valueOf(i6))) == null) {
            return;
        }
        switch (i7) {
            case 1:
                b bVar = aVar.f6849e;
                bVar.f6886k = -1;
                bVar.f6884j = -1;
                bVar.H = -1;
                bVar.O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.f6849e;
                bVar2.f6890m = -1;
                bVar2.f6888l = -1;
                bVar2.I = -1;
                bVar2.Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.f6849e;
                bVar3.f6894o = -1;
                bVar3.f6892n = -1;
                bVar3.J = 0;
                bVar3.P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.f6849e;
                bVar4.f6896p = -1;
                bVar4.f6898q = -1;
                bVar4.K = 0;
                bVar4.R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.f6849e;
                bVar5.f6900r = -1;
                bVar5.f6901s = -1;
                bVar5.f6902t = -1;
                bVar5.N = 0;
                bVar5.U = Integer.MIN_VALUE;
                return;
            case 6:
                b bVar6 = aVar.f6849e;
                bVar6.f6903u = -1;
                bVar6.f6904v = -1;
                bVar6.M = 0;
                bVar6.T = Integer.MIN_VALUE;
                return;
            case 7:
                b bVar7 = aVar.f6849e;
                bVar7.f6905w = -1;
                bVar7.f6906x = -1;
                bVar7.L = 0;
                bVar7.S = Integer.MIN_VALUE;
                return;
            case 8:
                b bVar8 = aVar.f6849e;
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
        this.f6844g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6843f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6844g.containsKey(Integer.valueOf(id))) {
                this.f6844g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f6844g.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f6851g = androidx.constraintlayout.widget.a.b(this.f6842e, childAt);
                aVar.g(id, bVar);
                aVar.f6847c.f6925b = childAt.getVisibility();
                aVar.f6847c.f6927d = childAt.getAlpha();
                aVar.f6850f.f6931b = childAt.getRotation();
                aVar.f6850f.f6932c = childAt.getRotationX();
                aVar.f6850f.f6933d = childAt.getRotationY();
                aVar.f6850f.f6934e = childAt.getScaleX();
                aVar.f6850f.f6935f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f6850f;
                    eVar.f6936g = pivotX;
                    eVar.f6937h = pivotY;
                }
                aVar.f6850f.f6939j = childAt.getTranslationX();
                aVar.f6850f.f6940k = childAt.getTranslationY();
                aVar.f6850f.f6941l = childAt.getTranslationZ();
                e eVar2 = aVar.f6850f;
                if (eVar2.f6942m) {
                    eVar2.f6943n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f6849e.f6897p0 = barrier.getAllowsGoneWidget();
                    aVar.f6849e.f6887k0 = barrier.getReferencedIds();
                    aVar.f6849e.f6881h0 = barrier.getType();
                    aVar.f6849e.f6883i0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(c cVar) {
        this.f6844g.clear();
        for (Integer num : cVar.f6844g.keySet()) {
            a aVar = cVar.f6844g.get(num);
            if (aVar != null) {
                this.f6844g.put(num, aVar.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f6844g.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraints.getChildAt(i6);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f6843f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f6844g.containsKey(Integer.valueOf(id))) {
                this.f6844g.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f6844g.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.i((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.h(id, aVar);
            }
        }
    }

    public void s(int i6, int i7, int i8, int i9) {
        if (!this.f6844g.containsKey(Integer.valueOf(i6))) {
            this.f6844g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6844g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6849e;
                    bVar.f6884j = i8;
                    bVar.f6886k = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar2 = aVar.f6849e;
                    bVar2.f6886k = i8;
                    bVar2.f6884j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + Y(i9) + " undefined");
                }
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6849e;
                    bVar3.f6888l = i8;
                    bVar3.f6890m = -1;
                    return;
                } else if (i9 == 2) {
                    b bVar4 = aVar.f6849e;
                    bVar4.f6890m = i8;
                    bVar4.f6888l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6849e;
                    bVar5.f6892n = i8;
                    bVar5.f6894o = -1;
                    bVar5.f6900r = -1;
                    bVar5.f6901s = -1;
                    bVar5.f6902t = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
                b bVar6 = aVar.f6849e;
                bVar6.f6894o = i8;
                bVar6.f6892n = -1;
                bVar6.f6900r = -1;
                bVar6.f6901s = -1;
                bVar6.f6902t = -1;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6849e;
                    bVar7.f6898q = i8;
                    bVar7.f6896p = -1;
                    bVar7.f6900r = -1;
                    bVar7.f6901s = -1;
                    bVar7.f6902t = -1;
                    return;
                }
                if (i9 != 3) {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
                b bVar8 = aVar.f6849e;
                bVar8.f6896p = i8;
                bVar8.f6898q = -1;
                bVar8.f6900r = -1;
                bVar8.f6901s = -1;
                bVar8.f6902t = -1;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6849e;
                    bVar9.f6900r = i8;
                    bVar9.f6898q = -1;
                    bVar9.f6896p = -1;
                    bVar9.f6892n = -1;
                    bVar9.f6894o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6849e;
                    bVar10.f6901s = i8;
                    bVar10.f6898q = -1;
                    bVar10.f6896p = -1;
                    bVar10.f6892n = -1;
                    bVar10.f6894o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
                b bVar11 = aVar.f6849e;
                bVar11.f6902t = i8;
                bVar11.f6898q = -1;
                bVar11.f6896p = -1;
                bVar11.f6892n = -1;
                bVar11.f6894o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6849e;
                    bVar12.f6904v = i8;
                    bVar12.f6903u = -1;
                    return;
                } else if (i9 == 7) {
                    b bVar13 = aVar.f6849e;
                    bVar13.f6903u = i8;
                    bVar13.f6904v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6849e;
                    bVar14.f6906x = i8;
                    bVar14.f6905w = -1;
                    return;
                } else if (i9 == 6) {
                    b bVar15 = aVar.f6849e;
                    bVar15.f6905w = i8;
                    bVar15.f6906x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
            default:
                throw new IllegalArgumentException(Y(i7) + " to " + Y(i9) + " unknown");
        }
    }

    public void t(int i6, int i7, int i8, int i9, int i10) {
        if (!this.f6844g.containsKey(Integer.valueOf(i6))) {
            this.f6844g.put(Integer.valueOf(i6), new a());
        }
        a aVar = this.f6844g.get(Integer.valueOf(i6));
        if (aVar == null) {
            return;
        }
        switch (i7) {
            case 1:
                if (i9 == 1) {
                    b bVar = aVar.f6849e;
                    bVar.f6884j = i8;
                    bVar.f6886k = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("Left to " + Y(i9) + " undefined");
                    }
                    b bVar2 = aVar.f6849e;
                    bVar2.f6886k = i8;
                    bVar2.f6884j = -1;
                }
                aVar.f6849e.H = i10;
                return;
            case 2:
                if (i9 == 1) {
                    b bVar3 = aVar.f6849e;
                    bVar3.f6888l = i8;
                    bVar3.f6890m = -1;
                } else {
                    if (i9 != 2) {
                        throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                    }
                    b bVar4 = aVar.f6849e;
                    bVar4.f6890m = i8;
                    bVar4.f6888l = -1;
                }
                aVar.f6849e.I = i10;
                return;
            case 3:
                if (i9 == 3) {
                    b bVar5 = aVar.f6849e;
                    bVar5.f6892n = i8;
                    bVar5.f6894o = -1;
                    bVar5.f6900r = -1;
                    bVar5.f6901s = -1;
                    bVar5.f6902t = -1;
                } else {
                    if (i9 != 4) {
                        throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                    }
                    b bVar6 = aVar.f6849e;
                    bVar6.f6894o = i8;
                    bVar6.f6892n = -1;
                    bVar6.f6900r = -1;
                    bVar6.f6901s = -1;
                    bVar6.f6902t = -1;
                }
                aVar.f6849e.J = i10;
                return;
            case 4:
                if (i9 == 4) {
                    b bVar7 = aVar.f6849e;
                    bVar7.f6898q = i8;
                    bVar7.f6896p = -1;
                    bVar7.f6900r = -1;
                    bVar7.f6901s = -1;
                    bVar7.f6902t = -1;
                } else {
                    if (i9 != 3) {
                        throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                    }
                    b bVar8 = aVar.f6849e;
                    bVar8.f6896p = i8;
                    bVar8.f6898q = -1;
                    bVar8.f6900r = -1;
                    bVar8.f6901s = -1;
                    bVar8.f6902t = -1;
                }
                aVar.f6849e.K = i10;
                return;
            case 5:
                if (i9 == 5) {
                    b bVar9 = aVar.f6849e;
                    bVar9.f6900r = i8;
                    bVar9.f6898q = -1;
                    bVar9.f6896p = -1;
                    bVar9.f6892n = -1;
                    bVar9.f6894o = -1;
                    return;
                }
                if (i9 == 3) {
                    b bVar10 = aVar.f6849e;
                    bVar10.f6901s = i8;
                    bVar10.f6898q = -1;
                    bVar10.f6896p = -1;
                    bVar10.f6892n = -1;
                    bVar10.f6894o = -1;
                    return;
                }
                if (i9 != 4) {
                    throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                }
                b bVar11 = aVar.f6849e;
                bVar11.f6902t = i8;
                bVar11.f6898q = -1;
                bVar11.f6896p = -1;
                bVar11.f6892n = -1;
                bVar11.f6894o = -1;
                return;
            case 6:
                if (i9 == 6) {
                    b bVar12 = aVar.f6849e;
                    bVar12.f6904v = i8;
                    bVar12.f6903u = -1;
                } else {
                    if (i9 != 7) {
                        throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                    }
                    b bVar13 = aVar.f6849e;
                    bVar13.f6903u = i8;
                    bVar13.f6904v = -1;
                }
                aVar.f6849e.M = i10;
                return;
            case 7:
                if (i9 == 7) {
                    b bVar14 = aVar.f6849e;
                    bVar14.f6906x = i8;
                    bVar14.f6905w = -1;
                } else {
                    if (i9 != 6) {
                        throw new IllegalArgumentException("right to " + Y(i9) + " undefined");
                    }
                    b bVar15 = aVar.f6849e;
                    bVar15.f6905w = i8;
                    bVar15.f6906x = -1;
                }
                aVar.f6849e.L = i10;
                return;
            default:
                throw new IllegalArgumentException(Y(i7) + " to " + Y(i9) + " unknown");
        }
    }

    public void u(int i6, int i7, int i8, float f6) {
        b bVar = A(i6).f6849e;
        bVar.B = i7;
        bVar.C = i8;
        bVar.D = f6;
    }

    public void v(int i6, int i7) {
        A(i6).f6849e.f6874e = i7;
    }

    public void w(int i6, float f6) {
        A(i6).f6849e.f6877f0 = f6;
    }

    public void x(int i6, int i7) {
        A(i6).f6849e.f6872d = i7;
    }
}
