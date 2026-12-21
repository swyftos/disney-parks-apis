package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.j;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f17500f = {0, 4, 8};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SparseIntArray f17501g = new SparseIntArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SparseIntArray f17502h = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17503a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17504b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f17505c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17506d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<Integer, a> f17507e = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f17509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0202d f17510c = new C0202d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f17511d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f17512e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f17513f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f17514g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0201a f17515h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintSet.java */
        static class C0201a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f17516a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f17517b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f17518c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f17519d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f17520e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f17521f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f17522g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f17523h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f17524i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f17525j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f17526k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f17527l = 0;

            C0201a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f17521f;
                int[] iArr = this.f17519d;
                if (i11 >= iArr.length) {
                    this.f17519d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f17520e;
                    this.f17520e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f17519d;
                int i12 = this.f17521f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f17520e;
                this.f17521f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f17518c;
                int[] iArr = this.f17516a;
                if (i12 >= iArr.length) {
                    this.f17516a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f17517b;
                    this.f17517b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f17516a;
                int i13 = this.f17518c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f17517b;
                this.f17518c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f17524i;
                int[] iArr = this.f17522g;
                if (i11 >= iArr.length) {
                    this.f17522g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f17523h;
                    this.f17523h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f17522g;
                int i12 = this.f17524i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f17523h;
                this.f17524i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f17527l;
                int[] iArr = this.f17525j;
                if (i11 >= iArr.length) {
                    this.f17525j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f17526k;
                    this.f17526k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f17525j;
                int i12 = this.f17527l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f17526k;
                this.f17527l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i10, ConstraintLayout.b bVar) {
            this.f17508a = i10;
            b bVar2 = this.f17512e;
            bVar2.f17573j = bVar.f17406e;
            bVar2.f17575k = bVar.f17408f;
            bVar2.f17577l = bVar.f17410g;
            bVar2.f17579m = bVar.f17412h;
            bVar2.f17581n = bVar.f17414i;
            bVar2.f17583o = bVar.f17416j;
            bVar2.f17585p = bVar.f17418k;
            bVar2.f17587q = bVar.f17420l;
            bVar2.f17589r = bVar.f17422m;
            bVar2.f17590s = bVar.f17424n;
            bVar2.f17591t = bVar.f17426o;
            bVar2.f17592u = bVar.f17434s;
            bVar2.f17593v = bVar.f17436t;
            bVar2.f17594w = bVar.f17438u;
            bVar2.f17595x = bVar.f17440v;
            bVar2.f17596y = bVar.f17378G;
            bVar2.f17597z = bVar.f17379H;
            bVar2.f17529A = bVar.f17380I;
            bVar2.f17530B = bVar.f17428p;
            bVar2.f17531C = bVar.f17430q;
            bVar2.f17532D = bVar.f17432r;
            bVar2.f17533E = bVar.f17395X;
            bVar2.f17534F = bVar.f17396Y;
            bVar2.f17535G = bVar.f17397Z;
            bVar2.f17569h = bVar.f17402c;
            bVar2.f17565f = bVar.f17398a;
            bVar2.f17567g = bVar.f17400b;
            bVar2.f17561d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f17563e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f17536H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f17537I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f17538J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f17539K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f17542N = bVar.f17375D;
            bVar2.f17550V = bVar.f17384M;
            bVar2.f17551W = bVar.f17383L;
            bVar2.f17553Y = bVar.f17386O;
            bVar2.f17552X = bVar.f17385N;
            bVar2.f17582n0 = bVar.f17399a0;
            bVar2.f17584o0 = bVar.f17401b0;
            bVar2.f17554Z = bVar.f17387P;
            bVar2.f17556a0 = bVar.f17388Q;
            bVar2.f17558b0 = bVar.f17391T;
            bVar2.f17560c0 = bVar.f17392U;
            bVar2.f17562d0 = bVar.f17389R;
            bVar2.f17564e0 = bVar.f17390S;
            bVar2.f17566f0 = bVar.f17393V;
            bVar2.f17568g0 = bVar.f17394W;
            bVar2.f17580m0 = bVar.f17403c0;
            bVar2.f17544P = bVar.f17444x;
            bVar2.f17546R = bVar.f17446z;
            bVar2.f17543O = bVar.f17442w;
            bVar2.f17545Q = bVar.f17445y;
            bVar2.f17548T = bVar.f17372A;
            bVar2.f17547S = bVar.f17373B;
            bVar2.f17549U = bVar.f17374C;
            bVar2.f17588q0 = bVar.f17405d0;
            bVar2.f17540L = bVar.getMarginEnd();
            this.f17512e.f17541M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, androidx.constraintlayout.widget.e.a aVar) {
            f(i10, aVar);
            this.f17510c.f17616d = aVar.f17644x0;
            e eVar = this.f17513f;
            eVar.f17620b = aVar.f17634A0;
            eVar.f17621c = aVar.f17635B0;
            eVar.f17622d = aVar.f17636C0;
            eVar.f17623e = aVar.f17637D0;
            eVar.f17624f = aVar.f17638E0;
            eVar.f17625g = aVar.f17639F0;
            eVar.f17626h = aVar.f17640G0;
            eVar.f17628j = aVar.f17641H0;
            eVar.f17629k = aVar.f17642I0;
            eVar.f17630l = aVar.f17643J0;
            eVar.f17632n = aVar.f17646z0;
            eVar.f17631m = aVar.f17645y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.b bVar, int i10, androidx.constraintlayout.widget.e.a aVar) {
            g(i10, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f17512e;
                bVar2.f17574j0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.f17570h0 = barrier.getType();
                this.f17512e.f17576k0 = barrier.getReferencedIds();
                this.f17512e.f17572i0 = barrier.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f17512e;
            bVar.f17406e = bVar2.f17573j;
            bVar.f17408f = bVar2.f17575k;
            bVar.f17410g = bVar2.f17577l;
            bVar.f17412h = bVar2.f17579m;
            bVar.f17414i = bVar2.f17581n;
            bVar.f17416j = bVar2.f17583o;
            bVar.f17418k = bVar2.f17585p;
            bVar.f17420l = bVar2.f17587q;
            bVar.f17422m = bVar2.f17589r;
            bVar.f17424n = bVar2.f17590s;
            bVar.f17426o = bVar2.f17591t;
            bVar.f17434s = bVar2.f17592u;
            bVar.f17436t = bVar2.f17593v;
            bVar.f17438u = bVar2.f17594w;
            bVar.f17440v = bVar2.f17595x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f17536H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f17537I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f17538J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f17539K;
            bVar.f17372A = bVar2.f17548T;
            bVar.f17373B = bVar2.f17547S;
            bVar.f17444x = bVar2.f17544P;
            bVar.f17446z = bVar2.f17546R;
            bVar.f17378G = bVar2.f17596y;
            bVar.f17379H = bVar2.f17597z;
            bVar.f17428p = bVar2.f17530B;
            bVar.f17430q = bVar2.f17531C;
            bVar.f17432r = bVar2.f17532D;
            bVar.f17380I = bVar2.f17529A;
            bVar.f17395X = bVar2.f17533E;
            bVar.f17396Y = bVar2.f17534F;
            bVar.f17384M = bVar2.f17550V;
            bVar.f17383L = bVar2.f17551W;
            bVar.f17386O = bVar2.f17553Y;
            bVar.f17385N = bVar2.f17552X;
            bVar.f17399a0 = bVar2.f17582n0;
            bVar.f17401b0 = bVar2.f17584o0;
            bVar.f17387P = bVar2.f17554Z;
            bVar.f17388Q = bVar2.f17556a0;
            bVar.f17391T = bVar2.f17558b0;
            bVar.f17392U = bVar2.f17560c0;
            bVar.f17389R = bVar2.f17562d0;
            bVar.f17390S = bVar2.f17564e0;
            bVar.f17393V = bVar2.f17566f0;
            bVar.f17394W = bVar2.f17568g0;
            bVar.f17397Z = bVar2.f17535G;
            bVar.f17402c = bVar2.f17569h;
            bVar.f17398a = bVar2.f17565f;
            bVar.f17400b = bVar2.f17567g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f17561d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f17563e;
            String str = bVar2.f17580m0;
            if (str != null) {
                bVar.f17403c0 = str;
            }
            bVar.f17405d0 = bVar2.f17588q0;
            bVar.setMarginStart(bVar2.f17541M);
            bVar.setMarginEnd(this.f17512e.f17540L);
            bVar.a();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f17512e.a(this.f17512e);
            aVar.f17511d.a(this.f17511d);
            aVar.f17510c.a(this.f17510c);
            aVar.f17513f.a(this.f17513f);
            aVar.f17508a = this.f17508a;
            aVar.f17515h = this.f17515h;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f17528r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17563e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f17576k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f17578l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f17580m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17555a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f17557b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f17559c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f17565f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f17567g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f17569h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f17571i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f17573j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f17575k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f17577l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f17579m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f17581n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f17583o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f17585p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f17587q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f17589r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f17590s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f17591t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f17592u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f17593v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f17594w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f17595x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f17596y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f17597z = 0.5f;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public String f17529A = null;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f17530B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f17531C = 0;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public float f17532D = 0.0f;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f17533E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f17534F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f17535G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f17536H = 0;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f17537I = 0;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f17538J = 0;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f17539K = 0;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f17540L = 0;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f17541M = 0;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f17542N = 0;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f17543O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f17544P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f17545Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f17546R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f17547S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f17548T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f17549U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public float f17550V = -1.0f;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public float f17551W = -1.0f;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f17552X = 0;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f17553Y = 0;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f17554Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f17556a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f17558b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f17560c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f17562d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f17564e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f17566f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f17568g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f17570h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f17572i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f17574j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f17582n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f17584o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f17586p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f17588q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f17528r0 = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f17528r0.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f17528r0.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f17528r0.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            f17528r0.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            f17528r0.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f17528r0.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f17528r0.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f17528r0.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f17528r0.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            f17528r0.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            f17528r0.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            f17528r0.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            f17528r0.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            f17528r0.append(R$styleable.Layout_guidelineUseRtl, 90);
            f17528r0.append(R$styleable.Layout_android_orientation, 26);
            f17528r0.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            f17528r0.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            f17528r0.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f17528r0.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f17528r0.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            f17528r0.append(R$styleable.Layout_layout_goneMarginTop, 16);
            f17528r0.append(R$styleable.Layout_layout_goneMarginRight, 14);
            f17528r0.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            f17528r0.append(R$styleable.Layout_layout_goneMarginStart, 15);
            f17528r0.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            f17528r0.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            f17528r0.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            f17528r0.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f17528r0.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f17528r0.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            f17528r0.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            f17528r0.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            f17528r0.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
            f17528r0.append(R$styleable.Layout_layout_constraintTop_creator, 91);
            f17528r0.append(R$styleable.Layout_layout_constraintRight_creator, 91);
            f17528r0.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
            f17528r0.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
            f17528r0.append(R$styleable.Layout_android_layout_marginLeft, 23);
            f17528r0.append(R$styleable.Layout_android_layout_marginRight, 27);
            f17528r0.append(R$styleable.Layout_android_layout_marginStart, 30);
            f17528r0.append(R$styleable.Layout_android_layout_marginEnd, 8);
            f17528r0.append(R$styleable.Layout_android_layout_marginTop, 33);
            f17528r0.append(R$styleable.Layout_android_layout_marginBottom, 2);
            f17528r0.append(R$styleable.Layout_android_layout_width, 22);
            f17528r0.append(R$styleable.Layout_android_layout_height, 21);
            f17528r0.append(R$styleable.Layout_layout_constraintWidth, 41);
            f17528r0.append(R$styleable.Layout_layout_constraintHeight, 42);
            f17528r0.append(R$styleable.Layout_layout_constrainedWidth, 41);
            f17528r0.append(R$styleable.Layout_layout_constrainedHeight, 42);
            f17528r0.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
            f17528r0.append(R$styleable.Layout_layout_constraintCircle, 61);
            f17528r0.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            f17528r0.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            f17528r0.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            f17528r0.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            f17528r0.append(R$styleable.Layout_chainUseRtl, 71);
            f17528r0.append(R$styleable.Layout_barrierDirection, 72);
            f17528r0.append(R$styleable.Layout_barrierMargin, 73);
            f17528r0.append(R$styleable.Layout_constraint_referenced_ids, 74);
            f17528r0.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.f17555a = bVar.f17555a;
            this.f17561d = bVar.f17561d;
            this.f17557b = bVar.f17557b;
            this.f17563e = bVar.f17563e;
            this.f17565f = bVar.f17565f;
            this.f17567g = bVar.f17567g;
            this.f17569h = bVar.f17569h;
            this.f17571i = bVar.f17571i;
            this.f17573j = bVar.f17573j;
            this.f17575k = bVar.f17575k;
            this.f17577l = bVar.f17577l;
            this.f17579m = bVar.f17579m;
            this.f17581n = bVar.f17581n;
            this.f17583o = bVar.f17583o;
            this.f17585p = bVar.f17585p;
            this.f17587q = bVar.f17587q;
            this.f17589r = bVar.f17589r;
            this.f17590s = bVar.f17590s;
            this.f17591t = bVar.f17591t;
            this.f17592u = bVar.f17592u;
            this.f17593v = bVar.f17593v;
            this.f17594w = bVar.f17594w;
            this.f17595x = bVar.f17595x;
            this.f17596y = bVar.f17596y;
            this.f17597z = bVar.f17597z;
            this.f17529A = bVar.f17529A;
            this.f17530B = bVar.f17530B;
            this.f17531C = bVar.f17531C;
            this.f17532D = bVar.f17532D;
            this.f17533E = bVar.f17533E;
            this.f17534F = bVar.f17534F;
            this.f17535G = bVar.f17535G;
            this.f17536H = bVar.f17536H;
            this.f17537I = bVar.f17537I;
            this.f17538J = bVar.f17538J;
            this.f17539K = bVar.f17539K;
            this.f17540L = bVar.f17540L;
            this.f17541M = bVar.f17541M;
            this.f17542N = bVar.f17542N;
            this.f17543O = bVar.f17543O;
            this.f17544P = bVar.f17544P;
            this.f17545Q = bVar.f17545Q;
            this.f17546R = bVar.f17546R;
            this.f17547S = bVar.f17547S;
            this.f17548T = bVar.f17548T;
            this.f17549U = bVar.f17549U;
            this.f17550V = bVar.f17550V;
            this.f17551W = bVar.f17551W;
            this.f17552X = bVar.f17552X;
            this.f17553Y = bVar.f17553Y;
            this.f17554Z = bVar.f17554Z;
            this.f17556a0 = bVar.f17556a0;
            this.f17558b0 = bVar.f17558b0;
            this.f17560c0 = bVar.f17560c0;
            this.f17562d0 = bVar.f17562d0;
            this.f17564e0 = bVar.f17564e0;
            this.f17566f0 = bVar.f17566f0;
            this.f17568g0 = bVar.f17568g0;
            this.f17570h0 = bVar.f17570h0;
            this.f17572i0 = bVar.f17572i0;
            this.f17574j0 = bVar.f17574j0;
            this.f17580m0 = bVar.f17580m0;
            int[] iArr = bVar.f17576k0;
            if (iArr == null || bVar.f17578l0 != null) {
                this.f17576k0 = null;
            } else {
                this.f17576k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f17578l0 = bVar.f17578l0;
            this.f17582n0 = bVar.f17582n0;
            this.f17584o0 = bVar.f17584o0;
            this.f17586p0 = bVar.f17586p0;
            this.f17588q0 = bVar.f17588q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.f17557b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f17528r0.get(index);
                switch (i11) {
                    case 1:
                        this.f17589r = d.q(typedArrayObtainStyledAttributes, index, this.f17589r);
                        break;
                    case 2:
                        this.f17539K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17539K);
                        break;
                    case 3:
                        this.f17587q = d.q(typedArrayObtainStyledAttributes, index, this.f17587q);
                        break;
                    case 4:
                        this.f17585p = d.q(typedArrayObtainStyledAttributes, index, this.f17585p);
                        break;
                    case 5:
                        this.f17529A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f17533E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17533E);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f17534F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17534F);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f17540L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17540L);
                        break;
                    case 9:
                        this.f17595x = d.q(typedArrayObtainStyledAttributes, index, this.f17595x);
                        break;
                    case 10:
                        this.f17594w = d.q(typedArrayObtainStyledAttributes, index, this.f17594w);
                        break;
                    case 11:
                        this.f17546R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17546R);
                        break;
                    case 12:
                        this.f17547S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17547S);
                        break;
                    case 13:
                        this.f17543O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17543O);
                        break;
                    case 14:
                        this.f17545Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17545Q);
                        break;
                    case 15:
                        this.f17548T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17548T);
                        break;
                    case 16:
                        this.f17544P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17544P);
                        break;
                    case 17:
                        this.f17565f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17565f);
                        break;
                    case 18:
                        this.f17567g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17567g);
                        break;
                    case 19:
                        this.f17569h = typedArrayObtainStyledAttributes.getFloat(index, this.f17569h);
                        break;
                    case 20:
                        this.f17596y = typedArrayObtainStyledAttributes.getFloat(index, this.f17596y);
                        break;
                    case 21:
                        this.f17563e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f17563e);
                        break;
                    case 22:
                        this.f17561d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f17561d);
                        break;
                    case 23:
                        this.f17536H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17536H);
                        break;
                    case 24:
                        this.f17573j = d.q(typedArrayObtainStyledAttributes, index, this.f17573j);
                        break;
                    case 25:
                        this.f17575k = d.q(typedArrayObtainStyledAttributes, index, this.f17575k);
                        break;
                    case 26:
                        this.f17535G = typedArrayObtainStyledAttributes.getInt(index, this.f17535G);
                        break;
                    case 27:
                        this.f17537I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17537I);
                        break;
                    case 28:
                        this.f17577l = d.q(typedArrayObtainStyledAttributes, index, this.f17577l);
                        break;
                    case 29:
                        this.f17579m = d.q(typedArrayObtainStyledAttributes, index, this.f17579m);
                        break;
                    case 30:
                        this.f17541M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17541M);
                        break;
                    case 31:
                        this.f17592u = d.q(typedArrayObtainStyledAttributes, index, this.f17592u);
                        break;
                    case 32:
                        this.f17593v = d.q(typedArrayObtainStyledAttributes, index, this.f17593v);
                        break;
                    case 33:
                        this.f17538J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17538J);
                        break;
                    case 34:
                        this.f17583o = d.q(typedArrayObtainStyledAttributes, index, this.f17583o);
                        break;
                    case 35:
                        this.f17581n = d.q(typedArrayObtainStyledAttributes, index, this.f17581n);
                        break;
                    case 36:
                        this.f17597z = typedArrayObtainStyledAttributes.getFloat(index, this.f17597z);
                        break;
                    case 37:
                        this.f17551W = typedArrayObtainStyledAttributes.getFloat(index, this.f17551W);
                        break;
                    case 38:
                        this.f17550V = typedArrayObtainStyledAttributes.getFloat(index, this.f17550V);
                        break;
                    case 39:
                        this.f17552X = typedArrayObtainStyledAttributes.getInt(index, this.f17552X);
                        break;
                    case 40:
                        this.f17553Y = typedArrayObtainStyledAttributes.getInt(index, this.f17553Y);
                        break;
                    case 41:
                        d.r(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.r(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f17530B = d.q(typedArrayObtainStyledAttributes, index, this.f17530B);
                                break;
                            case 62:
                                this.f17531C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17531C);
                                break;
                            case 63:
                                this.f17532D = typedArrayObtainStyledAttributes.getFloat(index, this.f17532D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f17566f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f17568g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f17570h0 = typedArrayObtainStyledAttributes.getInt(index, this.f17570h0);
                                        break;
                                    case 73:
                                        this.f17572i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17572i0);
                                        break;
                                    case 74:
                                        this.f17578l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f17586p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f17586p0);
                                        break;
                                    case 76:
                                        this.f17588q0 = typedArrayObtainStyledAttributes.getInt(index, this.f17588q0);
                                        break;
                                    case 77:
                                        this.f17590s = d.q(typedArrayObtainStyledAttributes, index, this.f17590s);
                                        break;
                                    case ModuleDescriptor.MODULE_VERSION /* 78 */:
                                        this.f17591t = d.q(typedArrayObtainStyledAttributes, index, this.f17591t);
                                        break;
                                    case 79:
                                        this.f17549U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17549U);
                                        break;
                                    case 80:
                                        this.f17542N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17542N);
                                        break;
                                    case 81:
                                        this.f17554Z = typedArrayObtainStyledAttributes.getInt(index, this.f17554Z);
                                        break;
                                    case 82:
                                        this.f17556a0 = typedArrayObtainStyledAttributes.getInt(index, this.f17556a0);
                                        break;
                                    case 83:
                                        this.f17560c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17560c0);
                                        break;
                                    case 84:
                                        this.f17558b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17558b0);
                                        break;
                                    case 85:
                                        this.f17564e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17564e0);
                                        break;
                                    case 86:
                                        this.f17562d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17562d0);
                                        break;
                                    case 87:
                                        this.f17582n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f17582n0);
                                        break;
                                    case 88:
                                        this.f17584o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f17584o0);
                                        break;
                                    case 89:
                                        this.f17580m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f17571i = typedArrayObtainStyledAttributes.getBoolean(index, this.f17571i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f17528r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f17528r0.get(index));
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

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f17598o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17599a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17600b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17601c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f17602d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17603e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f17604f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f17605g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f17606h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f17607i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f17608j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f17609k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f17610l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f17611m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f17612n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f17598o = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f17598o.append(R$styleable.Motion_pathMotionArc, 2);
            f17598o.append(R$styleable.Motion_transitionEasing, 3);
            f17598o.append(R$styleable.Motion_drawPath, 4);
            f17598o.append(R$styleable.Motion_animateRelativeTo, 5);
            f17598o.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f17598o.append(R$styleable.Motion_motionStagger, 7);
            f17598o.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f17598o.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f17598o.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(c cVar) {
            this.f17599a = cVar.f17599a;
            this.f17600b = cVar.f17600b;
            this.f17602d = cVar.f17602d;
            this.f17603e = cVar.f17603e;
            this.f17604f = cVar.f17604f;
            this.f17607i = cVar.f17607i;
            this.f17605g = cVar.f17605g;
            this.f17606h = cVar.f17606h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.f17599a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f17598o.get(index)) {
                    case 1:
                        this.f17607i = typedArrayObtainStyledAttributes.getFloat(index, this.f17607i);
                        break;
                    case 2:
                        this.f17603e = typedArrayObtainStyledAttributes.getInt(index, this.f17603e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f17602d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f17602d = V.b.f11887c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f17604f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f17600b = d.q(typedArrayObtainStyledAttributes, index, this.f17600b);
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f17601c = typedArrayObtainStyledAttributes.getInteger(index, this.f17601c);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f17605g = typedArrayObtainStyledAttributes.getFloat(index, this.f17605g);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f17609k = typedArrayObtainStyledAttributes.getInteger(index, this.f17609k);
                        break;
                    case 9:
                        this.f17608j = typedArrayObtainStyledAttributes.getFloat(index, this.f17608j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f17612n = resourceId;
                            if (resourceId != -1) {
                                this.f17611m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f17610l = string;
                            if (string.indexOf("/") > 0) {
                                this.f17612n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f17611m = -2;
                            } else {
                                this.f17611m = -1;
                            }
                        } else {
                            this.f17611m = typedArrayObtainStyledAttributes.getInteger(index, this.f17612n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0202d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17613a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17614b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17615c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f17616d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f17617e = Float.NaN;

        public void a(C0202d c0202d) {
            this.f17613a = c0202d.f17613a;
            this.f17614b = c0202d.f17614b;
            this.f17616d = c0202d.f17616d;
            this.f17617e = c0202d.f17617e;
            this.f17615c = c0202d.f17615c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.f17613a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.f17616d = typedArrayObtainStyledAttributes.getFloat(index, this.f17616d);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.f17614b = typedArrayObtainStyledAttributes.getInt(index, this.f17614b);
                    this.f17614b = d.f17500f[this.f17614b];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.f17615c = typedArrayObtainStyledAttributes.getInt(index, this.f17615c);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.f17617e = typedArrayObtainStyledAttributes.getFloat(index, this.f17617e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f17618o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17619a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f17620b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f17621c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f17622d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f17623e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f17624f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f17625g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f17626h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17627i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f17628j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f17629k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f17630l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f17631m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f17632n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f17618o = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f17618o.append(R$styleable.Transform_android_rotationX, 2);
            f17618o.append(R$styleable.Transform_android_rotationY, 3);
            f17618o.append(R$styleable.Transform_android_scaleX, 4);
            f17618o.append(R$styleable.Transform_android_scaleY, 5);
            f17618o.append(R$styleable.Transform_android_transformPivotX, 6);
            f17618o.append(R$styleable.Transform_android_transformPivotY, 7);
            f17618o.append(R$styleable.Transform_android_translationX, 8);
            f17618o.append(R$styleable.Transform_android_translationY, 9);
            f17618o.append(R$styleable.Transform_android_translationZ, 10);
            f17618o.append(R$styleable.Transform_android_elevation, 11);
            f17618o.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.f17619a = eVar.f17619a;
            this.f17620b = eVar.f17620b;
            this.f17621c = eVar.f17621c;
            this.f17622d = eVar.f17622d;
            this.f17623e = eVar.f17623e;
            this.f17624f = eVar.f17624f;
            this.f17625g = eVar.f17625g;
            this.f17626h = eVar.f17626h;
            this.f17627i = eVar.f17627i;
            this.f17628j = eVar.f17628j;
            this.f17629k = eVar.f17629k;
            this.f17630l = eVar.f17630l;
            this.f17631m = eVar.f17631m;
            this.f17632n = eVar.f17632n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.f17619a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f17618o.get(index)) {
                    case 1:
                        this.f17620b = typedArrayObtainStyledAttributes.getFloat(index, this.f17620b);
                        break;
                    case 2:
                        this.f17621c = typedArrayObtainStyledAttributes.getFloat(index, this.f17621c);
                        break;
                    case 3:
                        this.f17622d = typedArrayObtainStyledAttributes.getFloat(index, this.f17622d);
                        break;
                    case 4:
                        this.f17623e = typedArrayObtainStyledAttributes.getFloat(index, this.f17623e);
                        break;
                    case 5:
                        this.f17624f = typedArrayObtainStyledAttributes.getFloat(index, this.f17624f);
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f17625g = typedArrayObtainStyledAttributes.getDimension(index, this.f17625g);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f17626h = typedArrayObtainStyledAttributes.getDimension(index, this.f17626h);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f17628j = typedArrayObtainStyledAttributes.getDimension(index, this.f17628j);
                        break;
                    case 9:
                        this.f17629k = typedArrayObtainStyledAttributes.getDimension(index, this.f17629k);
                        break;
                    case 10:
                        this.f17630l = typedArrayObtainStyledAttributes.getDimension(index, this.f17630l);
                        break;
                    case 11:
                        this.f17631m = true;
                        this.f17632n = typedArrayObtainStyledAttributes.getDimension(index, this.f17632n);
                        break;
                    case 12:
                        this.f17627i = d.q(typedArrayObtainStyledAttributes, index, this.f17627i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f17501g.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f17501g.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f17501g.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f17501g.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f17501g.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f17501g.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f17501g.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f17501g.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f17501g.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f17501g.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f17501g.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f17501g.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        f17501g.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        f17501g.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        f17501g.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        f17501g.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        f17501g.append(R$styleable.Constraint_guidelineUseRtl, 99);
        f17501g.append(R$styleable.Constraint_android_orientation, 27);
        f17501g.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f17501g.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f17501g.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f17501g.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f17501g.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        f17501g.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        f17501g.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        f17501g.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        f17501g.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        f17501g.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        f17501g.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        f17501g.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f17501g.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f17501g.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f17501g.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f17501g.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        f17501g.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        f17501g.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        f17501g.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        f17501g.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        f17501g.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        f17501g.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        f17501g.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        f17501g.append(R$styleable.Constraint_android_layout_marginRight, 28);
        f17501g.append(R$styleable.Constraint_android_layout_marginStart, 31);
        f17501g.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        f17501g.append(R$styleable.Constraint_android_layout_marginTop, 34);
        f17501g.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        f17501g.append(R$styleable.Constraint_android_layout_width, 23);
        f17501g.append(R$styleable.Constraint_android_layout_height, 21);
        f17501g.append(R$styleable.Constraint_layout_constraintWidth, 95);
        f17501g.append(R$styleable.Constraint_layout_constraintHeight, 96);
        f17501g.append(R$styleable.Constraint_android_visibility, 22);
        f17501g.append(R$styleable.Constraint_android_alpha, 43);
        f17501g.append(R$styleable.Constraint_android_elevation, 44);
        f17501g.append(R$styleable.Constraint_android_rotationX, 45);
        f17501g.append(R$styleable.Constraint_android_rotationY, 46);
        f17501g.append(R$styleable.Constraint_android_rotation, 60);
        f17501g.append(R$styleable.Constraint_android_scaleX, 47);
        f17501g.append(R$styleable.Constraint_android_scaleY, 48);
        f17501g.append(R$styleable.Constraint_android_transformPivotX, 49);
        f17501g.append(R$styleable.Constraint_android_transformPivotY, 50);
        f17501g.append(R$styleable.Constraint_android_translationX, 51);
        f17501g.append(R$styleable.Constraint_android_translationY, 52);
        f17501g.append(R$styleable.Constraint_android_translationZ, 53);
        f17501g.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        f17501g.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        f17501g.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        f17501g.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        f17501g.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        f17501g.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        f17501g.append(R$styleable.Constraint_layout_constraintCircle, 61);
        f17501g.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        f17501g.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        f17501g.append(R$styleable.Constraint_animateRelativeTo, 64);
        f17501g.append(R$styleable.Constraint_transitionEasing, 65);
        f17501g.append(R$styleable.Constraint_drawPath, 66);
        f17501g.append(R$styleable.Constraint_transitionPathRotate, 67);
        f17501g.append(R$styleable.Constraint_motionStagger, 79);
        f17501g.append(R$styleable.Constraint_android_id, 38);
        f17501g.append(R$styleable.Constraint_motionProgress, 68);
        f17501g.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        f17501g.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        f17501g.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f17501g.append(R$styleable.Constraint_chainUseRtl, 71);
        f17501g.append(R$styleable.Constraint_barrierDirection, 72);
        f17501g.append(R$styleable.Constraint_barrierMargin, 73);
        f17501g.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        f17501g.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f17501g.append(R$styleable.Constraint_pathMotionArc, 76);
        f17501g.append(R$styleable.Constraint_layout_constraintTag, 77);
        f17501g.append(R$styleable.Constraint_visibilityMode, 78);
        f17501g.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        f17501g.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        f17501g.append(R$styleable.Constraint_polarRelativeTo, 82);
        f17501g.append(R$styleable.Constraint_transformPivotTarget, 83);
        f17501g.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        f17501g.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        f17501g.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        f17502h.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        f17502h.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        f17502h.append(R$styleable.ConstraintOverride_android_orientation, 27);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f17502h.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        f17502h.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        f17502h.append(R$styleable.ConstraintOverride_android_visibility, 22);
        f17502h.append(R$styleable.ConstraintOverride_android_alpha, 43);
        f17502h.append(R$styleable.ConstraintOverride_android_elevation, 44);
        f17502h.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        f17502h.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        f17502h.append(R$styleable.ConstraintOverride_android_rotation, 60);
        f17502h.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        f17502h.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        f17502h.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        f17502h.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        f17502h.append(R$styleable.ConstraintOverride_android_translationX, 51);
        f17502h.append(R$styleable.ConstraintOverride_android_translationY, 52);
        f17502h.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f17502h.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        f17502h.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        f17502h.append(R$styleable.ConstraintOverride_drawPath, 66);
        f17502h.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        f17502h.append(R$styleable.ConstraintOverride_motionStagger, 79);
        f17502h.append(R$styleable.ConstraintOverride_android_id, 38);
        f17502h.append(R$styleable.ConstraintOverride_motionTarget, 98);
        f17502h.append(R$styleable.ConstraintOverride_motionProgress, 68);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f17502h.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        f17502h.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        f17502h.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        f17502h.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f17502h.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f17502h.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        f17502h.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        f17502h.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        f17502h.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f17502h.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f17502h.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        f17502h.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        f17502h.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f17502h.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f17502h.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f17502h.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private int[] l(View view, String str) {
        int iIntValue;
        Object objS;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objS = ((ConstraintLayout) view.getParent()).s(0, strTrim)) != null && (objS instanceof Integer)) {
                iIntValue = ((Integer) objS).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a m(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? R$styleable.ConstraintOverride : R$styleable.Constraint);
        u(context, aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a n(int i10) {
        if (!this.f17507e.containsKey(Integer.valueOf(i10))) {
            this.f17507e.put(Integer.valueOf(i10), new a());
        }
        return this.f17507e.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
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
    static void r(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C0201a c0201a;
        b bVar;
        ConstraintLayout.b bVar2;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            s(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                    bVar2.f17399a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                    bVar2.f17401b0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f17561d = i13;
                    bVar.f17582n0 = z10;
                    return;
                } else {
                    bVar.f17563e = i13;
                    bVar.f17584o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C0201a) {
                c0201a = (a.C0201a) obj;
                if (i11 == 0) {
                    c0201a.b(23, i13);
                    c0201a.d(80, z10);
                } else {
                    c0201a.b(21, i13);
                    c0201a.d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                bVar2.f17399a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                bVar2.f17401b0 = z10;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i11 == 0) {
                bVar.f17561d = i13;
                bVar.f17582n0 = z10;
                return;
            } else {
                bVar.f17563e = i13;
                bVar.f17584o0 = z10;
                return;
            }
        }
        if (obj instanceof a.C0201a) {
            c0201a = (a.C0201a) obj;
            if (i11 == 0) {
                c0201a.b(23, i13);
                c0201a.d(80, z10);
            } else {
                c0201a.b(21, i13);
                c0201a.d(81, z10);
            }
        }
    }

    static void s(Object obj, String str, int i10) {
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
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    t(bVar, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f17529A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0201a) {
                        ((a.C0201a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.f17383L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.f17384M = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i10 == 0) {
                            bVar3.f17561d = 0;
                            bVar3.f17551W = f10;
                            return;
                        } else {
                            bVar3.f17563e = 0;
                            bVar3.f17550V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0201a) {
                        a.C0201a c0201a = (a.C0201a) obj;
                        if (i10 == 0) {
                            c0201a.b(23, 0);
                            c0201a.a(39, f10);
                            return;
                        } else {
                            c0201a.b(21, 0);
                            c0201a.a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.f17393V = fMax;
                            bVar4.f17387P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.f17394W = fMax;
                            bVar4.f17388Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i10 == 0) {
                            bVar5.f17561d = 0;
                            bVar5.f17566f0 = fMax;
                            bVar5.f17554Z = 2;
                            return;
                        } else {
                            bVar5.f17563e = 0;
                            bVar5.f17568g0 = fMax;
                            bVar5.f17556a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0201a) {
                        a.C0201a c0201a2 = (a.C0201a) obj;
                        if (i10 == 0) {
                            c0201a2.b(23, 0);
                            c0201a2.b(54, 2);
                        } else {
                            c0201a2.b(21, 0);
                            c0201a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void t(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.f17380I = str;
        bVar.f17381J = fAbs;
        bVar.f17382K = i10;
    }

    private void u(Context context, a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            v(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                aVar.f17511d.f17599a = true;
                aVar.f17512e.f17557b = true;
                aVar.f17510c.f17613a = true;
                aVar.f17513f.f17619a = true;
            }
            switch (f17501g.get(index)) {
                case 1:
                    b bVar = aVar.f17512e;
                    bVar.f17589r = q(typedArray, index, bVar.f17589r);
                    break;
                case 2:
                    b bVar2 = aVar.f17512e;
                    bVar2.f17539K = typedArray.getDimensionPixelSize(index, bVar2.f17539K);
                    break;
                case 3:
                    b bVar3 = aVar.f17512e;
                    bVar3.f17587q = q(typedArray, index, bVar3.f17587q);
                    break;
                case 4:
                    b bVar4 = aVar.f17512e;
                    bVar4.f17585p = q(typedArray, index, bVar4.f17585p);
                    break;
                case 5:
                    aVar.f17512e.f17529A = typedArray.getString(index);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    b bVar5 = aVar.f17512e;
                    bVar5.f17533E = typedArray.getDimensionPixelOffset(index, bVar5.f17533E);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    b bVar6 = aVar.f17512e;
                    bVar6.f17534F = typedArray.getDimensionPixelOffset(index, bVar6.f17534F);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    b bVar7 = aVar.f17512e;
                    bVar7.f17540L = typedArray.getDimensionPixelSize(index, bVar7.f17540L);
                    break;
                case 9:
                    b bVar8 = aVar.f17512e;
                    bVar8.f17595x = q(typedArray, index, bVar8.f17595x);
                    break;
                case 10:
                    b bVar9 = aVar.f17512e;
                    bVar9.f17594w = q(typedArray, index, bVar9.f17594w);
                    break;
                case 11:
                    b bVar10 = aVar.f17512e;
                    bVar10.f17546R = typedArray.getDimensionPixelSize(index, bVar10.f17546R);
                    break;
                case 12:
                    b bVar11 = aVar.f17512e;
                    bVar11.f17547S = typedArray.getDimensionPixelSize(index, bVar11.f17547S);
                    break;
                case 13:
                    b bVar12 = aVar.f17512e;
                    bVar12.f17543O = typedArray.getDimensionPixelSize(index, bVar12.f17543O);
                    break;
                case 14:
                    b bVar13 = aVar.f17512e;
                    bVar13.f17545Q = typedArray.getDimensionPixelSize(index, bVar13.f17545Q);
                    break;
                case 15:
                    b bVar14 = aVar.f17512e;
                    bVar14.f17548T = typedArray.getDimensionPixelSize(index, bVar14.f17548T);
                    break;
                case 16:
                    b bVar15 = aVar.f17512e;
                    bVar15.f17544P = typedArray.getDimensionPixelSize(index, bVar15.f17544P);
                    break;
                case 17:
                    b bVar16 = aVar.f17512e;
                    bVar16.f17565f = typedArray.getDimensionPixelOffset(index, bVar16.f17565f);
                    break;
                case 18:
                    b bVar17 = aVar.f17512e;
                    bVar17.f17567g = typedArray.getDimensionPixelOffset(index, bVar17.f17567g);
                    break;
                case 19:
                    b bVar18 = aVar.f17512e;
                    bVar18.f17569h = typedArray.getFloat(index, bVar18.f17569h);
                    break;
                case 20:
                    b bVar19 = aVar.f17512e;
                    bVar19.f17596y = typedArray.getFloat(index, bVar19.f17596y);
                    break;
                case 21:
                    b bVar20 = aVar.f17512e;
                    bVar20.f17563e = typedArray.getLayoutDimension(index, bVar20.f17563e);
                    break;
                case 22:
                    C0202d c0202d = aVar.f17510c;
                    c0202d.f17614b = typedArray.getInt(index, c0202d.f17614b);
                    C0202d c0202d2 = aVar.f17510c;
                    c0202d2.f17614b = f17500f[c0202d2.f17614b];
                    break;
                case 23:
                    b bVar21 = aVar.f17512e;
                    bVar21.f17561d = typedArray.getLayoutDimension(index, bVar21.f17561d);
                    break;
                case 24:
                    b bVar22 = aVar.f17512e;
                    bVar22.f17536H = typedArray.getDimensionPixelSize(index, bVar22.f17536H);
                    break;
                case 25:
                    b bVar23 = aVar.f17512e;
                    bVar23.f17573j = q(typedArray, index, bVar23.f17573j);
                    break;
                case 26:
                    b bVar24 = aVar.f17512e;
                    bVar24.f17575k = q(typedArray, index, bVar24.f17575k);
                    break;
                case 27:
                    b bVar25 = aVar.f17512e;
                    bVar25.f17535G = typedArray.getInt(index, bVar25.f17535G);
                    break;
                case 28:
                    b bVar26 = aVar.f17512e;
                    bVar26.f17537I = typedArray.getDimensionPixelSize(index, bVar26.f17537I);
                    break;
                case 29:
                    b bVar27 = aVar.f17512e;
                    bVar27.f17577l = q(typedArray, index, bVar27.f17577l);
                    break;
                case 30:
                    b bVar28 = aVar.f17512e;
                    bVar28.f17579m = q(typedArray, index, bVar28.f17579m);
                    break;
                case 31:
                    b bVar29 = aVar.f17512e;
                    bVar29.f17541M = typedArray.getDimensionPixelSize(index, bVar29.f17541M);
                    break;
                case 32:
                    b bVar30 = aVar.f17512e;
                    bVar30.f17592u = q(typedArray, index, bVar30.f17592u);
                    break;
                case 33:
                    b bVar31 = aVar.f17512e;
                    bVar31.f17593v = q(typedArray, index, bVar31.f17593v);
                    break;
                case 34:
                    b bVar32 = aVar.f17512e;
                    bVar32.f17538J = typedArray.getDimensionPixelSize(index, bVar32.f17538J);
                    break;
                case 35:
                    b bVar33 = aVar.f17512e;
                    bVar33.f17583o = q(typedArray, index, bVar33.f17583o);
                    break;
                case 36:
                    b bVar34 = aVar.f17512e;
                    bVar34.f17581n = q(typedArray, index, bVar34.f17581n);
                    break;
                case 37:
                    b bVar35 = aVar.f17512e;
                    bVar35.f17597z = typedArray.getFloat(index, bVar35.f17597z);
                    break;
                case 38:
                    aVar.f17508a = typedArray.getResourceId(index, aVar.f17508a);
                    break;
                case 39:
                    b bVar36 = aVar.f17512e;
                    bVar36.f17551W = typedArray.getFloat(index, bVar36.f17551W);
                    break;
                case 40:
                    b bVar37 = aVar.f17512e;
                    bVar37.f17550V = typedArray.getFloat(index, bVar37.f17550V);
                    break;
                case 41:
                    b bVar38 = aVar.f17512e;
                    bVar38.f17552X = typedArray.getInt(index, bVar38.f17552X);
                    break;
                case 42:
                    b bVar39 = aVar.f17512e;
                    bVar39.f17553Y = typedArray.getInt(index, bVar39.f17553Y);
                    break;
                case 43:
                    C0202d c0202d3 = aVar.f17510c;
                    c0202d3.f17616d = typedArray.getFloat(index, c0202d3.f17616d);
                    break;
                case 44:
                    e eVar = aVar.f17513f;
                    eVar.f17631m = true;
                    eVar.f17632n = typedArray.getDimension(index, eVar.f17632n);
                    break;
                case 45:
                    e eVar2 = aVar.f17513f;
                    eVar2.f17621c = typedArray.getFloat(index, eVar2.f17621c);
                    break;
                case 46:
                    e eVar3 = aVar.f17513f;
                    eVar3.f17622d = typedArray.getFloat(index, eVar3.f17622d);
                    break;
                case 47:
                    e eVar4 = aVar.f17513f;
                    eVar4.f17623e = typedArray.getFloat(index, eVar4.f17623e);
                    break;
                case 48:
                    e eVar5 = aVar.f17513f;
                    eVar5.f17624f = typedArray.getFloat(index, eVar5.f17624f);
                    break;
                case 49:
                    e eVar6 = aVar.f17513f;
                    eVar6.f17625g = typedArray.getDimension(index, eVar6.f17625g);
                    break;
                case 50:
                    e eVar7 = aVar.f17513f;
                    eVar7.f17626h = typedArray.getDimension(index, eVar7.f17626h);
                    break;
                case 51:
                    e eVar8 = aVar.f17513f;
                    eVar8.f17628j = typedArray.getDimension(index, eVar8.f17628j);
                    break;
                case 52:
                    e eVar9 = aVar.f17513f;
                    eVar9.f17629k = typedArray.getDimension(index, eVar9.f17629k);
                    break;
                case 53:
                    e eVar10 = aVar.f17513f;
                    eVar10.f17630l = typedArray.getDimension(index, eVar10.f17630l);
                    break;
                case 54:
                    b bVar40 = aVar.f17512e;
                    bVar40.f17554Z = typedArray.getInt(index, bVar40.f17554Z);
                    break;
                case 55:
                    b bVar41 = aVar.f17512e;
                    bVar41.f17556a0 = typedArray.getInt(index, bVar41.f17556a0);
                    break;
                case 56:
                    b bVar42 = aVar.f17512e;
                    bVar42.f17558b0 = typedArray.getDimensionPixelSize(index, bVar42.f17558b0);
                    break;
                case 57:
                    b bVar43 = aVar.f17512e;
                    bVar43.f17560c0 = typedArray.getDimensionPixelSize(index, bVar43.f17560c0);
                    break;
                case 58:
                    b bVar44 = aVar.f17512e;
                    bVar44.f17562d0 = typedArray.getDimensionPixelSize(index, bVar44.f17562d0);
                    break;
                case 59:
                    b bVar45 = aVar.f17512e;
                    bVar45.f17564e0 = typedArray.getDimensionPixelSize(index, bVar45.f17564e0);
                    break;
                case 60:
                    e eVar11 = aVar.f17513f;
                    eVar11.f17620b = typedArray.getFloat(index, eVar11.f17620b);
                    break;
                case 61:
                    b bVar46 = aVar.f17512e;
                    bVar46.f17530B = q(typedArray, index, bVar46.f17530B);
                    break;
                case 62:
                    b bVar47 = aVar.f17512e;
                    bVar47.f17531C = typedArray.getDimensionPixelSize(index, bVar47.f17531C);
                    break;
                case 63:
                    b bVar48 = aVar.f17512e;
                    bVar48.f17532D = typedArray.getFloat(index, bVar48.f17532D);
                    break;
                case 64:
                    c cVar = aVar.f17511d;
                    cVar.f17600b = q(typedArray, index, cVar.f17600b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f17511d.f17602d = typedArray.getString(index);
                    } else {
                        aVar.f17511d.f17602d = V.b.f11887c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f17511d.f17604f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f17511d;
                    cVar2.f17607i = typedArray.getFloat(index, cVar2.f17607i);
                    break;
                case 68:
                    C0202d c0202d4 = aVar.f17510c;
                    c0202d4.f17617e = typedArray.getFloat(index, c0202d4.f17617e);
                    break;
                case 69:
                    aVar.f17512e.f17566f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f17512e.f17568g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f17512e;
                    bVar49.f17570h0 = typedArray.getInt(index, bVar49.f17570h0);
                    break;
                case 73:
                    b bVar50 = aVar.f17512e;
                    bVar50.f17572i0 = typedArray.getDimensionPixelSize(index, bVar50.f17572i0);
                    break;
                case 74:
                    aVar.f17512e.f17578l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f17512e;
                    bVar51.f17586p0 = typedArray.getBoolean(index, bVar51.f17586p0);
                    break;
                case 76:
                    c cVar3 = aVar.f17511d;
                    cVar3.f17603e = typedArray.getInt(index, cVar3.f17603e);
                    break;
                case 77:
                    aVar.f17512e.f17580m0 = typedArray.getString(index);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 78 */:
                    C0202d c0202d5 = aVar.f17510c;
                    c0202d5.f17615c = typedArray.getInt(index, c0202d5.f17615c);
                    break;
                case 79:
                    c cVar4 = aVar.f17511d;
                    cVar4.f17605g = typedArray.getFloat(index, cVar4.f17605g);
                    break;
                case 80:
                    b bVar52 = aVar.f17512e;
                    bVar52.f17582n0 = typedArray.getBoolean(index, bVar52.f17582n0);
                    break;
                case 81:
                    b bVar53 = aVar.f17512e;
                    bVar53.f17584o0 = typedArray.getBoolean(index, bVar53.f17584o0);
                    break;
                case 82:
                    c cVar5 = aVar.f17511d;
                    cVar5.f17601c = typedArray.getInteger(index, cVar5.f17601c);
                    break;
                case 83:
                    e eVar12 = aVar.f17513f;
                    eVar12.f17627i = q(typedArray, index, eVar12.f17627i);
                    break;
                case 84:
                    c cVar6 = aVar.f17511d;
                    cVar6.f17609k = typedArray.getInteger(index, cVar6.f17609k);
                    break;
                case 85:
                    c cVar7 = aVar.f17511d;
                    cVar7.f17608j = typedArray.getFloat(index, cVar7.f17608j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f17511d.f17612n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f17511d;
                        if (cVar8.f17612n != -1) {
                            cVar8.f17611m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f17511d.f17610l = typedArray.getString(index);
                        if (aVar.f17511d.f17610l.indexOf("/") > 0) {
                            aVar.f17511d.f17612n = typedArray.getResourceId(index, -1);
                            aVar.f17511d.f17611m = -2;
                        } else {
                            aVar.f17511d.f17611m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f17511d;
                        cVar9.f17611m = typedArray.getInteger(index, cVar9.f17612n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f17501g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f17501g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f17512e;
                    bVar54.f17590s = q(typedArray, index, bVar54.f17590s);
                    break;
                case 92:
                    b bVar55 = aVar.f17512e;
                    bVar55.f17591t = q(typedArray, index, bVar55.f17591t);
                    break;
                case 93:
                    b bVar56 = aVar.f17512e;
                    bVar56.f17542N = typedArray.getDimensionPixelSize(index, bVar56.f17542N);
                    break;
                case 94:
                    b bVar57 = aVar.f17512e;
                    bVar57.f17549U = typedArray.getDimensionPixelSize(index, bVar57.f17549U);
                    break;
                case 95:
                    r(aVar.f17512e, typedArray, index, 0);
                    break;
                case 96:
                    r(aVar.f17512e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f17512e;
                    bVar58.f17588q0 = typedArray.getInt(index, bVar58.f17588q0);
                    break;
            }
        }
        b bVar59 = aVar.f17512e;
        if (bVar59.f17578l0 != null) {
            bVar59.f17576k0 = null;
        }
    }

    private static void v(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0201a c0201a = new a.C0201a();
        aVar.f17515h = c0201a;
        aVar.f17511d.f17599a = false;
        aVar.f17512e.f17557b = false;
        aVar.f17510c.f17613a = false;
        aVar.f17513f.f17619a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f17502h.get(index)) {
                case 2:
                    c0201a.b(2, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17539K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f17501g.get(index));
                    break;
                case 5:
                    c0201a.c(5, typedArray.getString(index));
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    c0201a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f17512e.f17533E));
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    c0201a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f17512e.f17534F));
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c0201a.b(8, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17540L));
                    break;
                case 11:
                    c0201a.b(11, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17546R));
                    break;
                case 12:
                    c0201a.b(12, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17547S));
                    break;
                case 13:
                    c0201a.b(13, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17543O));
                    break;
                case 14:
                    c0201a.b(14, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17545Q));
                    break;
                case 15:
                    c0201a.b(15, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17548T));
                    break;
                case 16:
                    c0201a.b(16, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17544P));
                    break;
                case 17:
                    c0201a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f17512e.f17565f));
                    break;
                case 18:
                    c0201a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f17512e.f17567g));
                    break;
                case 19:
                    c0201a.a(19, typedArray.getFloat(index, aVar.f17512e.f17569h));
                    break;
                case 20:
                    c0201a.a(20, typedArray.getFloat(index, aVar.f17512e.f17596y));
                    break;
                case 21:
                    c0201a.b(21, typedArray.getLayoutDimension(index, aVar.f17512e.f17563e));
                    break;
                case 22:
                    c0201a.b(22, f17500f[typedArray.getInt(index, aVar.f17510c.f17614b)]);
                    break;
                case 23:
                    c0201a.b(23, typedArray.getLayoutDimension(index, aVar.f17512e.f17561d));
                    break;
                case 24:
                    c0201a.b(24, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17536H));
                    break;
                case 27:
                    c0201a.b(27, typedArray.getInt(index, aVar.f17512e.f17535G));
                    break;
                case 28:
                    c0201a.b(28, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17537I));
                    break;
                case 31:
                    c0201a.b(31, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17541M));
                    break;
                case 34:
                    c0201a.b(34, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17538J));
                    break;
                case 37:
                    c0201a.a(37, typedArray.getFloat(index, aVar.f17512e.f17597z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f17508a);
                    aVar.f17508a = resourceId;
                    c0201a.b(38, resourceId);
                    break;
                case 39:
                    c0201a.a(39, typedArray.getFloat(index, aVar.f17512e.f17551W));
                    break;
                case 40:
                    c0201a.a(40, typedArray.getFloat(index, aVar.f17512e.f17550V));
                    break;
                case 41:
                    c0201a.b(41, typedArray.getInt(index, aVar.f17512e.f17552X));
                    break;
                case 42:
                    c0201a.b(42, typedArray.getInt(index, aVar.f17512e.f17553Y));
                    break;
                case 43:
                    c0201a.a(43, typedArray.getFloat(index, aVar.f17510c.f17616d));
                    break;
                case 44:
                    c0201a.d(44, true);
                    c0201a.a(44, typedArray.getDimension(index, aVar.f17513f.f17632n));
                    break;
                case 45:
                    c0201a.a(45, typedArray.getFloat(index, aVar.f17513f.f17621c));
                    break;
                case 46:
                    c0201a.a(46, typedArray.getFloat(index, aVar.f17513f.f17622d));
                    break;
                case 47:
                    c0201a.a(47, typedArray.getFloat(index, aVar.f17513f.f17623e));
                    break;
                case 48:
                    c0201a.a(48, typedArray.getFloat(index, aVar.f17513f.f17624f));
                    break;
                case 49:
                    c0201a.a(49, typedArray.getDimension(index, aVar.f17513f.f17625g));
                    break;
                case 50:
                    c0201a.a(50, typedArray.getDimension(index, aVar.f17513f.f17626h));
                    break;
                case 51:
                    c0201a.a(51, typedArray.getDimension(index, aVar.f17513f.f17628j));
                    break;
                case 52:
                    c0201a.a(52, typedArray.getDimension(index, aVar.f17513f.f17629k));
                    break;
                case 53:
                    c0201a.a(53, typedArray.getDimension(index, aVar.f17513f.f17630l));
                    break;
                case 54:
                    c0201a.b(54, typedArray.getInt(index, aVar.f17512e.f17554Z));
                    break;
                case 55:
                    c0201a.b(55, typedArray.getInt(index, aVar.f17512e.f17556a0));
                    break;
                case 56:
                    c0201a.b(56, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17558b0));
                    break;
                case 57:
                    c0201a.b(57, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17560c0));
                    break;
                case 58:
                    c0201a.b(58, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17562d0));
                    break;
                case 59:
                    c0201a.b(59, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17564e0));
                    break;
                case 60:
                    c0201a.a(60, typedArray.getFloat(index, aVar.f17513f.f17620b));
                    break;
                case 62:
                    c0201a.b(62, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17531C));
                    break;
                case 63:
                    c0201a.a(63, typedArray.getFloat(index, aVar.f17512e.f17532D));
                    break;
                case 64:
                    c0201a.b(64, q(typedArray, index, aVar.f17511d.f17600b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0201a.c(65, typedArray.getString(index));
                    } else {
                        c0201a.c(65, V.b.f11887c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0201a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0201a.a(67, typedArray.getFloat(index, aVar.f17511d.f17607i));
                    break;
                case 68:
                    c0201a.a(68, typedArray.getFloat(index, aVar.f17510c.f17617e));
                    break;
                case 69:
                    c0201a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0201a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0201a.b(72, typedArray.getInt(index, aVar.f17512e.f17570h0));
                    break;
                case 73:
                    c0201a.b(73, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17572i0));
                    break;
                case 74:
                    c0201a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0201a.d(75, typedArray.getBoolean(index, aVar.f17512e.f17586p0));
                    break;
                case 76:
                    c0201a.b(76, typedArray.getInt(index, aVar.f17511d.f17603e));
                    break;
                case 77:
                    c0201a.c(77, typedArray.getString(index));
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 78 */:
                    c0201a.b(78, typedArray.getInt(index, aVar.f17510c.f17615c));
                    break;
                case 79:
                    c0201a.a(79, typedArray.getFloat(index, aVar.f17511d.f17605g));
                    break;
                case 80:
                    c0201a.d(80, typedArray.getBoolean(index, aVar.f17512e.f17582n0));
                    break;
                case 81:
                    c0201a.d(81, typedArray.getBoolean(index, aVar.f17512e.f17584o0));
                    break;
                case 82:
                    c0201a.b(82, typedArray.getInteger(index, aVar.f17511d.f17601c));
                    break;
                case 83:
                    c0201a.b(83, q(typedArray, index, aVar.f17513f.f17627i));
                    break;
                case 84:
                    c0201a.b(84, typedArray.getInteger(index, aVar.f17511d.f17609k));
                    break;
                case 85:
                    c0201a.a(85, typedArray.getFloat(index, aVar.f17511d.f17608j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f17511d.f17612n = typedArray.getResourceId(index, -1);
                        c0201a.b(89, aVar.f17511d.f17612n);
                        c cVar = aVar.f17511d;
                        if (cVar.f17612n != -1) {
                            cVar.f17611m = -2;
                            c0201a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f17511d.f17610l = typedArray.getString(index);
                        c0201a.c(90, aVar.f17511d.f17610l);
                        if (aVar.f17511d.f17610l.indexOf("/") > 0) {
                            aVar.f17511d.f17612n = typedArray.getResourceId(index, -1);
                            c0201a.b(89, aVar.f17511d.f17612n);
                            aVar.f17511d.f17611m = -2;
                            c0201a.b(88, -2);
                        } else {
                            aVar.f17511d.f17611m = -1;
                            c0201a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f17511d;
                        cVar2.f17611m = typedArray.getInteger(index, cVar2.f17612n);
                        c0201a.b(88, aVar.f17511d.f17611m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f17501g.get(index));
                    break;
                case 93:
                    c0201a.b(93, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17542N));
                    break;
                case 94:
                    c0201a.b(94, typedArray.getDimensionPixelSize(index, aVar.f17512e.f17549U));
                    break;
                case 95:
                    r(c0201a, typedArray, index, 0);
                    break;
                case 96:
                    r(c0201a, typedArray, index, 1);
                    break;
                case 97:
                    c0201a.b(97, typedArray.getInt(index, aVar.f17512e.f17588q0));
                    break;
                case 98:
                    if (j.f17263N0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f17508a);
                        aVar.f17508a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f17509b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f17509b = typedArray.getString(index);
                    } else {
                        aVar.f17508a = typedArray.getResourceId(index, aVar.f17508a);
                    }
                    break;
                case 99:
                    c0201a.d(99, typedArray.getBoolean(index, aVar.f17512e.f17571i));
                    break;
            }
        }
    }

    private String w(int i10) {
        switch (i10) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "start";
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return "end";
            default:
                return "undefined";
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f17507e.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f17507e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.b(childAt));
            } else {
                if (this.f17506d && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f17507e.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f17507e.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f17512e.f17574j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.f17512e.f17570h0);
                                barrier.setMargin(aVar.f17512e.f17572i0);
                                barrier.setAllowsGoneWidget(aVar.f17512e.f17586p0);
                                b bVar = aVar.f17512e;
                                int[] iArr = bVar.f17576k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f17578l0;
                                    if (str != null) {
                                        bVar.f17576k0 = l(barrier, str);
                                        barrier.setReferencedIds(aVar.f17512e.f17576k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.a();
                            aVar.d(bVar2);
                            if (z10) {
                                androidx.constraintlayout.widget.a.e(childAt, aVar.f17514g);
                            }
                            childAt.setLayoutParams(bVar2);
                            C0202d c0202d = aVar.f17510c;
                            if (c0202d.f17615c == 0) {
                                childAt.setVisibility(c0202d.f17614b);
                            }
                            childAt.setAlpha(aVar.f17510c.f17616d);
                            childAt.setRotation(aVar.f17513f.f17620b);
                            childAt.setRotationX(aVar.f17513f.f17621c);
                            childAt.setRotationY(aVar.f17513f.f17622d);
                            childAt.setScaleX(aVar.f17513f.f17623e);
                            childAt.setScaleY(aVar.f17513f.f17624f);
                            e eVar = aVar.f17513f;
                            if (eVar.f17627i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f17513f.f17627i);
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
                                if (!Float.isNaN(eVar.f17625g)) {
                                    childAt.setPivotX(aVar.f17513f.f17625g);
                                }
                                if (!Float.isNaN(aVar.f17513f.f17626h)) {
                                    childAt.setPivotY(aVar.f17513f.f17626h);
                                }
                            }
                            childAt.setTranslationX(aVar.f17513f.f17628j);
                            childAt.setTranslationY(aVar.f17513f.f17629k);
                            childAt.setTranslationZ(aVar.f17513f.f17630l);
                            e eVar2 = aVar.f17513f;
                            if (eVar2.f17631m) {
                                childAt.setElevation(eVar2.f17632n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f17507e.get(num);
            if (aVar2 != null) {
                if (aVar2.f17512e.f17574j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f17512e;
                    int[] iArr2 = bVar3.f17576k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f17578l0;
                        if (str2 != null) {
                            bVar3.f17576k0 = l(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f17512e.f17576k0);
                        }
                    }
                    barrier2.setType(aVar2.f17512e.f17570h0);
                    barrier2.setMargin(aVar2.f17512e.f17572i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.s();
                    aVar2.d(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f17512e.f17555a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.d(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).i(constraintLayout);
            }
        }
    }

    public void e(int i10, int i11) {
        a aVar;
        if (!this.f17507e.containsKey(Integer.valueOf(i10)) || (aVar = this.f17507e.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                b bVar = aVar.f17512e;
                bVar.f17575k = -1;
                bVar.f17573j = -1;
                bVar.f17536H = -1;
                bVar.f17543O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.f17512e;
                bVar2.f17579m = -1;
                bVar2.f17577l = -1;
                bVar2.f17537I = -1;
                bVar2.f17545Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.f17512e;
                bVar3.f17583o = -1;
                bVar3.f17581n = -1;
                bVar3.f17538J = 0;
                bVar3.f17544P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.f17512e;
                bVar4.f17585p = -1;
                bVar4.f17587q = -1;
                bVar4.f17539K = 0;
                bVar4.f17546R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.f17512e;
                bVar5.f17589r = -1;
                bVar5.f17590s = -1;
                bVar5.f17591t = -1;
                bVar5.f17542N = 0;
                bVar5.f17549U = Integer.MIN_VALUE;
                return;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                b bVar6 = aVar.f17512e;
                bVar6.f17592u = -1;
                bVar6.f17593v = -1;
                bVar6.f17541M = 0;
                bVar6.f17548T = Integer.MIN_VALUE;
                return;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                b bVar7 = aVar.f17512e;
                bVar7.f17594w = -1;
                bVar7.f17595x = -1;
                bVar7.f17540L = 0;
                bVar7.f17547S = Integer.MIN_VALUE;
                return;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                b bVar8 = aVar.f17512e;
                bVar8.f17532D = -1.0f;
                bVar8.f17531C = -1;
                bVar8.f17530B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void f(Context context, int i10) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f17507e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f17506d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f17507e.containsKey(Integer.valueOf(id))) {
                this.f17507e.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f17507e.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f17514g = androidx.constraintlayout.widget.a.a(this.f17505c, childAt);
                aVar.f(id, bVar);
                aVar.f17510c.f17614b = childAt.getVisibility();
                aVar.f17510c.f17616d = childAt.getAlpha();
                aVar.f17513f.f17620b = childAt.getRotation();
                aVar.f17513f.f17621c = childAt.getRotationX();
                aVar.f17513f.f17622d = childAt.getRotationY();
                aVar.f17513f.f17623e = childAt.getScaleX();
                aVar.f17513f.f17624f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f17513f;
                    eVar.f17625g = pivotX;
                    eVar.f17626h = pivotY;
                }
                aVar.f17513f.f17628j = childAt.getTranslationX();
                aVar.f17513f.f17629k = childAt.getTranslationY();
                aVar.f17513f.f17630l = childAt.getTranslationZ();
                e eVar2 = aVar.f17513f;
                if (eVar2.f17631m) {
                    eVar2.f17632n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f17512e.f17586p0 = barrier.getAllowsGoneWidget();
                    aVar.f17512e.f17576k0 = barrier.getReferencedIds();
                    aVar.f17512e.f17570h0 = barrier.getType();
                    aVar.f17512e.f17572i0 = barrier.getMargin();
                }
            }
        }
    }

    public void h(androidx.constraintlayout.widget.e eVar) {
        int childCount = eVar.getChildCount();
        this.f17507e.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = eVar.getChildAt(i10);
            androidx.constraintlayout.widget.e.a aVar = (androidx.constraintlayout.widget.e.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f17506d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f17507e.containsKey(Integer.valueOf(id))) {
                this.f17507e.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f17507e.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.b) {
                    aVar2.h((androidx.constraintlayout.widget.b) childAt, id, aVar);
                }
                aVar2.g(id, aVar);
            }
        }
    }

    public void i(int i10, int i11, int i12, int i13) {
        if (!this.f17507e.containsKey(Integer.valueOf(i10))) {
            this.f17507e.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f17507e.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f17512e;
                    bVar.f17573j = i12;
                    bVar.f17575k = -1;
                    return;
                } else if (i13 == 2) {
                    b bVar2 = aVar.f17512e;
                    bVar2.f17575k = i12;
                    bVar2.f17573j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + w(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f17512e;
                    bVar3.f17577l = i12;
                    bVar3.f17579m = -1;
                    return;
                } else if (i13 == 2) {
                    b bVar4 = aVar.f17512e;
                    bVar4.f17579m = i12;
                    bVar4.f17577l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f17512e;
                    bVar5.f17581n = i12;
                    bVar5.f17583o = -1;
                    bVar5.f17589r = -1;
                    bVar5.f17590s = -1;
                    bVar5.f17591t = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
                b bVar6 = aVar.f17512e;
                bVar6.f17583o = i12;
                bVar6.f17581n = -1;
                bVar6.f17589r = -1;
                bVar6.f17590s = -1;
                bVar6.f17591t = -1;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f17512e;
                    bVar7.f17587q = i12;
                    bVar7.f17585p = -1;
                    bVar7.f17589r = -1;
                    bVar7.f17590s = -1;
                    bVar7.f17591t = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
                b bVar8 = aVar.f17512e;
                bVar8.f17585p = i12;
                bVar8.f17587q = -1;
                bVar8.f17589r = -1;
                bVar8.f17590s = -1;
                bVar8.f17591t = -1;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f17512e;
                    bVar9.f17589r = i12;
                    bVar9.f17587q = -1;
                    bVar9.f17585p = -1;
                    bVar9.f17581n = -1;
                    bVar9.f17583o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f17512e;
                    bVar10.f17590s = i12;
                    bVar10.f17587q = -1;
                    bVar10.f17585p = -1;
                    bVar10.f17581n = -1;
                    bVar10.f17583o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
                b bVar11 = aVar.f17512e;
                bVar11.f17591t = i12;
                bVar11.f17587q = -1;
                bVar11.f17585p = -1;
                bVar11.f17581n = -1;
                bVar11.f17583o = -1;
                return;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i13 == 6) {
                    b bVar12 = aVar.f17512e;
                    bVar12.f17593v = i12;
                    bVar12.f17592u = -1;
                    return;
                } else if (i13 == 7) {
                    b bVar13 = aVar.f17512e;
                    bVar13.f17592u = i12;
                    bVar13.f17593v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (i13 == 7) {
                    b bVar14 = aVar.f17512e;
                    bVar14.f17595x = i12;
                    bVar14.f17594w = -1;
                    return;
                } else if (i13 == 6) {
                    b bVar15 = aVar.f17512e;
                    bVar15.f17594w = i12;
                    bVar15.f17595x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
            default:
                throw new IllegalArgumentException(w(i11) + " to " + w(i13) + " unknown");
        }
    }

    public void j(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f17507e.containsKey(Integer.valueOf(i10))) {
            this.f17507e.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f17507e.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f17512e;
                    bVar.f17573j = i12;
                    bVar.f17575k = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Left to " + w(i13) + " undefined");
                    }
                    b bVar2 = aVar.f17512e;
                    bVar2.f17575k = i12;
                    bVar2.f17573j = -1;
                }
                aVar.f17512e.f17536H = i14;
                return;
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f17512e;
                    bVar3.f17577l = i12;
                    bVar3.f17579m = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                    }
                    b bVar4 = aVar.f17512e;
                    bVar4.f17579m = i12;
                    bVar4.f17577l = -1;
                }
                aVar.f17512e.f17537I = i14;
                return;
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f17512e;
                    bVar5.f17581n = i12;
                    bVar5.f17583o = -1;
                    bVar5.f17589r = -1;
                    bVar5.f17590s = -1;
                    bVar5.f17591t = -1;
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                    }
                    b bVar6 = aVar.f17512e;
                    bVar6.f17583o = i12;
                    bVar6.f17581n = -1;
                    bVar6.f17589r = -1;
                    bVar6.f17590s = -1;
                    bVar6.f17591t = -1;
                }
                aVar.f17512e.f17538J = i14;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f17512e;
                    bVar7.f17587q = i12;
                    bVar7.f17585p = -1;
                    bVar7.f17589r = -1;
                    bVar7.f17590s = -1;
                    bVar7.f17591t = -1;
                } else {
                    if (i13 != 3) {
                        throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                    }
                    b bVar8 = aVar.f17512e;
                    bVar8.f17585p = i12;
                    bVar8.f17587q = -1;
                    bVar8.f17589r = -1;
                    bVar8.f17590s = -1;
                    bVar8.f17591t = -1;
                }
                aVar.f17512e.f17539K = i14;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f17512e;
                    bVar9.f17589r = i12;
                    bVar9.f17587q = -1;
                    bVar9.f17585p = -1;
                    bVar9.f17581n = -1;
                    bVar9.f17583o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f17512e;
                    bVar10.f17590s = i12;
                    bVar10.f17587q = -1;
                    bVar10.f17585p = -1;
                    bVar10.f17581n = -1;
                    bVar10.f17583o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                }
                b bVar11 = aVar.f17512e;
                bVar11.f17591t = i12;
                bVar11.f17587q = -1;
                bVar11.f17585p = -1;
                bVar11.f17581n = -1;
                bVar11.f17583o = -1;
                return;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i13 == 6) {
                    b bVar12 = aVar.f17512e;
                    bVar12.f17593v = i12;
                    bVar12.f17592u = -1;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                    }
                    b bVar13 = aVar.f17512e;
                    bVar13.f17592u = i12;
                    bVar13.f17593v = -1;
                }
                aVar.f17512e.f17541M = i14;
                return;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (i13 == 7) {
                    b bVar14 = aVar.f17512e;
                    bVar14.f17595x = i12;
                    bVar14.f17594w = -1;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException("right to " + w(i13) + " undefined");
                    }
                    b bVar15 = aVar.f17512e;
                    bVar15.f17594w = i12;
                    bVar15.f17595x = -1;
                }
                aVar.f17512e.f17540L = i14;
                return;
            default:
                throw new IllegalArgumentException(w(i11) + " to " + w(i13) + " unknown");
        }
    }

    public void k(int i10, int i11, int i12, float f10) {
        b bVar = n(i10).f17512e;
        bVar.f17530B = i11;
        bVar.f17531C = i12;
        bVar.f17532D = f10;
    }

    public void o(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM = m(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM.f17512e.f17555a = true;
                    }
                    this.f17507e.put(Integer.valueOf(aVarM.f17508a), aVarM);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void p(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarM = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    switch (xmlPullParser.getName()) {
                        case "Constraint":
                            aVarM = m(context, Xml.asAttributeSet(xmlPullParser), false);
                            break;
                        case "ConstraintOverride":
                            aVarM = m(context, Xml.asAttributeSet(xmlPullParser), true);
                            break;
                        case "Guideline":
                            aVarM = m(context, Xml.asAttributeSet(xmlPullParser), false);
                            b bVar = aVarM.f17512e;
                            bVar.f17555a = true;
                            bVar.f17557b = true;
                            break;
                        case "Barrier":
                            aVarM = m(context, Xml.asAttributeSet(xmlPullParser), false);
                            aVarM.f17512e.f17574j0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f17510c.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f17513f.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f17512e.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f17511d.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.a.d(context, xmlPullParser, aVarM.f17514g);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.f17507e.put(Integer.valueOf(aVarM.f17508a), aVarM);
                        aVarM = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
