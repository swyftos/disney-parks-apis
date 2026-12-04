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
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f8148f = {0, 4, 8};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SparseIntArray f8149g = new SparseIntArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SparseIntArray f8150h = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8151a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8152b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f8153c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8154d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<Integer, a> f8155e = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f8157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0086d f8158c = new C0086d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f8159d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f8160e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f8161f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f8162g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0085a f8163h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintSet.java */
        static class C0085a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f8164a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f8165b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f8166c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f8167d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f8168e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f8169f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f8170g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f8171h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f8172i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f8173j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f8174k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f8175l = 0;

            C0085a() {
            }

            void a(int i5, float f5) {
                int i6 = this.f8169f;
                int[] iArr = this.f8167d;
                if (i6 >= iArr.length) {
                    this.f8167d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f8168e;
                    this.f8168e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f8167d;
                int i7 = this.f8169f;
                iArr2[i7] = i5;
                float[] fArr2 = this.f8168e;
                this.f8169f = i7 + 1;
                fArr2[i7] = f5;
            }

            void b(int i5, int i6) {
                int i7 = this.f8166c;
                int[] iArr = this.f8164a;
                if (i7 >= iArr.length) {
                    this.f8164a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f8165b;
                    this.f8165b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f8164a;
                int i8 = this.f8166c;
                iArr3[i8] = i5;
                int[] iArr4 = this.f8165b;
                this.f8166c = i8 + 1;
                iArr4[i8] = i6;
            }

            void c(int i5, String str) {
                int i6 = this.f8172i;
                int[] iArr = this.f8170g;
                if (i6 >= iArr.length) {
                    this.f8170g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f8171h;
                    this.f8171h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f8170g;
                int i7 = this.f8172i;
                iArr2[i7] = i5;
                String[] strArr2 = this.f8171h;
                this.f8172i = i7 + 1;
                strArr2[i7] = str;
            }

            void d(int i5, boolean z4) {
                int i6 = this.f8175l;
                int[] iArr = this.f8173j;
                if (i6 >= iArr.length) {
                    this.f8173j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f8174k;
                    this.f8174k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f8173j;
                int i7 = this.f8175l;
                iArr2[i7] = i5;
                boolean[] zArr2 = this.f8174k;
                this.f8175l = i7 + 1;
                zArr2[i7] = z4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i5, ConstraintLayout.b bVar) {
            this.f8156a = i5;
            b bVar2 = this.f8160e;
            bVar2.f8221j = bVar.f8054e;
            bVar2.f8223k = bVar.f8056f;
            bVar2.f8225l = bVar.f8058g;
            bVar2.f8227m = bVar.f8060h;
            bVar2.f8229n = bVar.f8062i;
            bVar2.f8231o = bVar.f8064j;
            bVar2.f8233p = bVar.f8066k;
            bVar2.f8235q = bVar.f8068l;
            bVar2.f8237r = bVar.f8070m;
            bVar2.f8238s = bVar.f8072n;
            bVar2.f8239t = bVar.f8074o;
            bVar2.f8240u = bVar.f8082s;
            bVar2.f8241v = bVar.f8084t;
            bVar2.f8242w = bVar.f8086u;
            bVar2.f8243x = bVar.f8088v;
            bVar2.f8244y = bVar.f8026G;
            bVar2.f8245z = bVar.f8027H;
            bVar2.f8177A = bVar.f8028I;
            bVar2.f8178B = bVar.f8076p;
            bVar2.f8179C = bVar.f8078q;
            bVar2.f8180D = bVar.f8080r;
            bVar2.f8181E = bVar.f8043X;
            bVar2.f8182F = bVar.f8044Y;
            bVar2.f8183G = bVar.f8045Z;
            bVar2.f8217h = bVar.f8050c;
            bVar2.f8213f = bVar.f8046a;
            bVar2.f8215g = bVar.f8048b;
            bVar2.f8209d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f8211e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f8184H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f8185I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f8186J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f8187K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f8190N = bVar.f8023D;
            bVar2.f8198V = bVar.f8032M;
            bVar2.f8199W = bVar.f8031L;
            bVar2.f8201Y = bVar.f8034O;
            bVar2.f8200X = bVar.f8033N;
            bVar2.f8230n0 = bVar.f8047a0;
            bVar2.f8232o0 = bVar.f8049b0;
            bVar2.f8202Z = bVar.f8035P;
            bVar2.f8204a0 = bVar.f8036Q;
            bVar2.f8206b0 = bVar.f8039T;
            bVar2.f8208c0 = bVar.f8040U;
            bVar2.f8210d0 = bVar.f8037R;
            bVar2.f8212e0 = bVar.f8038S;
            bVar2.f8214f0 = bVar.f8041V;
            bVar2.f8216g0 = bVar.f8042W;
            bVar2.f8228m0 = bVar.f8051c0;
            bVar2.f8192P = bVar.f8092x;
            bVar2.f8194R = bVar.f8094z;
            bVar2.f8191O = bVar.f8090w;
            bVar2.f8193Q = bVar.f8093y;
            bVar2.f8196T = bVar.f8020A;
            bVar2.f8195S = bVar.f8021B;
            bVar2.f8197U = bVar.f8022C;
            bVar2.f8236q0 = bVar.f8053d0;
            bVar2.f8188L = bVar.getMarginEnd();
            this.f8160e.f8189M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i5, androidx.constraintlayout.widget.e.a aVar) {
            f(i5, aVar);
            this.f8158c.f8264d = aVar.f8292x0;
            e eVar = this.f8161f;
            eVar.f8268b = aVar.f8282A0;
            eVar.f8269c = aVar.f8283B0;
            eVar.f8270d = aVar.f8284C0;
            eVar.f8271e = aVar.f8285D0;
            eVar.f8272f = aVar.f8286E0;
            eVar.f8273g = aVar.f8287F0;
            eVar.f8274h = aVar.f8288G0;
            eVar.f8276j = aVar.f8289H0;
            eVar.f8277k = aVar.f8290I0;
            eVar.f8278l = aVar.f8291J0;
            eVar.f8280n = aVar.f8294z0;
            eVar.f8279m = aVar.f8293y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.b bVar, int i5, androidx.constraintlayout.widget.e.a aVar) {
            g(i5, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f8160e;
                bVar2.f8222j0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.f8218h0 = barrier.getType();
                this.f8160e.f8224k0 = barrier.getReferencedIds();
                this.f8160e.f8220i0 = barrier.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f8160e;
            bVar.f8054e = bVar2.f8221j;
            bVar.f8056f = bVar2.f8223k;
            bVar.f8058g = bVar2.f8225l;
            bVar.f8060h = bVar2.f8227m;
            bVar.f8062i = bVar2.f8229n;
            bVar.f8064j = bVar2.f8231o;
            bVar.f8066k = bVar2.f8233p;
            bVar.f8068l = bVar2.f8235q;
            bVar.f8070m = bVar2.f8237r;
            bVar.f8072n = bVar2.f8238s;
            bVar.f8074o = bVar2.f8239t;
            bVar.f8082s = bVar2.f8240u;
            bVar.f8084t = bVar2.f8241v;
            bVar.f8086u = bVar2.f8242w;
            bVar.f8088v = bVar2.f8243x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f8184H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f8185I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f8186J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f8187K;
            bVar.f8020A = bVar2.f8196T;
            bVar.f8021B = bVar2.f8195S;
            bVar.f8092x = bVar2.f8192P;
            bVar.f8094z = bVar2.f8194R;
            bVar.f8026G = bVar2.f8244y;
            bVar.f8027H = bVar2.f8245z;
            bVar.f8076p = bVar2.f8178B;
            bVar.f8078q = bVar2.f8179C;
            bVar.f8080r = bVar2.f8180D;
            bVar.f8028I = bVar2.f8177A;
            bVar.f8043X = bVar2.f8181E;
            bVar.f8044Y = bVar2.f8182F;
            bVar.f8032M = bVar2.f8198V;
            bVar.f8031L = bVar2.f8199W;
            bVar.f8034O = bVar2.f8201Y;
            bVar.f8033N = bVar2.f8200X;
            bVar.f8047a0 = bVar2.f8230n0;
            bVar.f8049b0 = bVar2.f8232o0;
            bVar.f8035P = bVar2.f8202Z;
            bVar.f8036Q = bVar2.f8204a0;
            bVar.f8039T = bVar2.f8206b0;
            bVar.f8040U = bVar2.f8208c0;
            bVar.f8037R = bVar2.f8210d0;
            bVar.f8038S = bVar2.f8212e0;
            bVar.f8041V = bVar2.f8214f0;
            bVar.f8042W = bVar2.f8216g0;
            bVar.f8045Z = bVar2.f8183G;
            bVar.f8050c = bVar2.f8217h;
            bVar.f8046a = bVar2.f8213f;
            bVar.f8048b = bVar2.f8215g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f8209d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f8211e;
            String str = bVar2.f8228m0;
            if (str != null) {
                bVar.f8051c0 = str;
            }
            bVar.f8053d0 = bVar2.f8236q0;
            bVar.setMarginStart(bVar2.f8189M);
            bVar.setMarginEnd(this.f8160e.f8188L);
            bVar.a();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f8160e.a(this.f8160e);
            aVar.f8159d.a(this.f8159d);
            aVar.f8158c.a(this.f8158c);
            aVar.f8161f.a(this.f8161f);
            aVar.f8156a = this.f8156a;
            aVar.f8163h = this.f8163h;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f8176r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8211e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f8224k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f8226l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f8228m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8203a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8205b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8207c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8213f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8215g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f8217h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f8219i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f8221j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f8223k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f8225l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f8227m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f8229n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f8231o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f8233p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f8235q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f8237r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f8238s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f8239t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f8240u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f8241v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f8242w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f8243x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f8244y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f8245z = 0.5f;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public String f8177A = null;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f8178B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f8179C = 0;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public float f8180D = 0.0f;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f8181E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f8182F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f8183G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f8184H = 0;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f8185I = 0;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f8186J = 0;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f8187K = 0;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f8188L = 0;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f8189M = 0;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f8190N = 0;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f8191O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f8192P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f8193Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f8194R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f8195S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f8196T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f8197U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public float f8198V = -1.0f;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public float f8199W = -1.0f;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f8200X = 0;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f8201Y = 0;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f8202Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f8204a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f8206b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f8208c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f8210d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f8212e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f8214f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f8216g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f8218h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f8220i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f8222j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f8230n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f8232o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f8234p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f8236q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f8176r0 = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f8176r0.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f8176r0.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f8176r0.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            f8176r0.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            f8176r0.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f8176r0.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f8176r0.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f8176r0.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f8176r0.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            f8176r0.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            f8176r0.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            f8176r0.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            f8176r0.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            f8176r0.append(R$styleable.Layout_guidelineUseRtl, 90);
            f8176r0.append(R$styleable.Layout_android_orientation, 26);
            f8176r0.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            f8176r0.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            f8176r0.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f8176r0.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f8176r0.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            f8176r0.append(R$styleable.Layout_layout_goneMarginTop, 16);
            f8176r0.append(R$styleable.Layout_layout_goneMarginRight, 14);
            f8176r0.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            f8176r0.append(R$styleable.Layout_layout_goneMarginStart, 15);
            f8176r0.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            f8176r0.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            f8176r0.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            f8176r0.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f8176r0.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f8176r0.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            f8176r0.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            f8176r0.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            f8176r0.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
            f8176r0.append(R$styleable.Layout_layout_constraintTop_creator, 91);
            f8176r0.append(R$styleable.Layout_layout_constraintRight_creator, 91);
            f8176r0.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
            f8176r0.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
            f8176r0.append(R$styleable.Layout_android_layout_marginLeft, 23);
            f8176r0.append(R$styleable.Layout_android_layout_marginRight, 27);
            f8176r0.append(R$styleable.Layout_android_layout_marginStart, 30);
            f8176r0.append(R$styleable.Layout_android_layout_marginEnd, 8);
            f8176r0.append(R$styleable.Layout_android_layout_marginTop, 33);
            f8176r0.append(R$styleable.Layout_android_layout_marginBottom, 2);
            f8176r0.append(R$styleable.Layout_android_layout_width, 22);
            f8176r0.append(R$styleable.Layout_android_layout_height, 21);
            f8176r0.append(R$styleable.Layout_layout_constraintWidth, 41);
            f8176r0.append(R$styleable.Layout_layout_constraintHeight, 42);
            f8176r0.append(R$styleable.Layout_layout_constrainedWidth, 41);
            f8176r0.append(R$styleable.Layout_layout_constrainedHeight, 42);
            f8176r0.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
            f8176r0.append(R$styleable.Layout_layout_constraintCircle, 61);
            f8176r0.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            f8176r0.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            f8176r0.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            f8176r0.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            f8176r0.append(R$styleable.Layout_chainUseRtl, 71);
            f8176r0.append(R$styleable.Layout_barrierDirection, 72);
            f8176r0.append(R$styleable.Layout_barrierMargin, 73);
            f8176r0.append(R$styleable.Layout_constraint_referenced_ids, 74);
            f8176r0.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.f8203a = bVar.f8203a;
            this.f8209d = bVar.f8209d;
            this.f8205b = bVar.f8205b;
            this.f8211e = bVar.f8211e;
            this.f8213f = bVar.f8213f;
            this.f8215g = bVar.f8215g;
            this.f8217h = bVar.f8217h;
            this.f8219i = bVar.f8219i;
            this.f8221j = bVar.f8221j;
            this.f8223k = bVar.f8223k;
            this.f8225l = bVar.f8225l;
            this.f8227m = bVar.f8227m;
            this.f8229n = bVar.f8229n;
            this.f8231o = bVar.f8231o;
            this.f8233p = bVar.f8233p;
            this.f8235q = bVar.f8235q;
            this.f8237r = bVar.f8237r;
            this.f8238s = bVar.f8238s;
            this.f8239t = bVar.f8239t;
            this.f8240u = bVar.f8240u;
            this.f8241v = bVar.f8241v;
            this.f8242w = bVar.f8242w;
            this.f8243x = bVar.f8243x;
            this.f8244y = bVar.f8244y;
            this.f8245z = bVar.f8245z;
            this.f8177A = bVar.f8177A;
            this.f8178B = bVar.f8178B;
            this.f8179C = bVar.f8179C;
            this.f8180D = bVar.f8180D;
            this.f8181E = bVar.f8181E;
            this.f8182F = bVar.f8182F;
            this.f8183G = bVar.f8183G;
            this.f8184H = bVar.f8184H;
            this.f8185I = bVar.f8185I;
            this.f8186J = bVar.f8186J;
            this.f8187K = bVar.f8187K;
            this.f8188L = bVar.f8188L;
            this.f8189M = bVar.f8189M;
            this.f8190N = bVar.f8190N;
            this.f8191O = bVar.f8191O;
            this.f8192P = bVar.f8192P;
            this.f8193Q = bVar.f8193Q;
            this.f8194R = bVar.f8194R;
            this.f8195S = bVar.f8195S;
            this.f8196T = bVar.f8196T;
            this.f8197U = bVar.f8197U;
            this.f8198V = bVar.f8198V;
            this.f8199W = bVar.f8199W;
            this.f8200X = bVar.f8200X;
            this.f8201Y = bVar.f8201Y;
            this.f8202Z = bVar.f8202Z;
            this.f8204a0 = bVar.f8204a0;
            this.f8206b0 = bVar.f8206b0;
            this.f8208c0 = bVar.f8208c0;
            this.f8210d0 = bVar.f8210d0;
            this.f8212e0 = bVar.f8212e0;
            this.f8214f0 = bVar.f8214f0;
            this.f8216g0 = bVar.f8216g0;
            this.f8218h0 = bVar.f8218h0;
            this.f8220i0 = bVar.f8220i0;
            this.f8222j0 = bVar.f8222j0;
            this.f8228m0 = bVar.f8228m0;
            int[] iArr = bVar.f8224k0;
            if (iArr == null || bVar.f8226l0 != null) {
                this.f8224k0 = null;
            } else {
                this.f8224k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f8226l0 = bVar.f8226l0;
            this.f8230n0 = bVar.f8230n0;
            this.f8232o0 = bVar.f8232o0;
            this.f8234p0 = bVar.f8234p0;
            this.f8236q0 = bVar.f8236q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.f8205b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                int i6 = f8176r0.get(index);
                switch (i6) {
                    case 1:
                        this.f8237r = d.q(typedArrayObtainStyledAttributes, index, this.f8237r);
                        break;
                    case 2:
                        this.f8187K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8187K);
                        break;
                    case 3:
                        this.f8235q = d.q(typedArrayObtainStyledAttributes, index, this.f8235q);
                        break;
                    case 4:
                        this.f8233p = d.q(typedArrayObtainStyledAttributes, index, this.f8233p);
                        break;
                    case 5:
                        this.f8177A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f8181E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8181E);
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f8182F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8182F);
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f8188L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8188L);
                        break;
                    case 9:
                        this.f8243x = d.q(typedArrayObtainStyledAttributes, index, this.f8243x);
                        break;
                    case 10:
                        this.f8242w = d.q(typedArrayObtainStyledAttributes, index, this.f8242w);
                        break;
                    case 11:
                        this.f8194R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8194R);
                        break;
                    case 12:
                        this.f8195S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8195S);
                        break;
                    case 13:
                        this.f8191O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8191O);
                        break;
                    case 14:
                        this.f8193Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8193Q);
                        break;
                    case 15:
                        this.f8196T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8196T);
                        break;
                    case 16:
                        this.f8192P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8192P);
                        break;
                    case 17:
                        this.f8213f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8213f);
                        break;
                    case 18:
                        this.f8215g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8215g);
                        break;
                    case 19:
                        this.f8217h = typedArrayObtainStyledAttributes.getFloat(index, this.f8217h);
                        break;
                    case 20:
                        this.f8244y = typedArrayObtainStyledAttributes.getFloat(index, this.f8244y);
                        break;
                    case 21:
                        this.f8211e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f8211e);
                        break;
                    case 22:
                        this.f8209d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f8209d);
                        break;
                    case 23:
                        this.f8184H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8184H);
                        break;
                    case 24:
                        this.f8221j = d.q(typedArrayObtainStyledAttributes, index, this.f8221j);
                        break;
                    case 25:
                        this.f8223k = d.q(typedArrayObtainStyledAttributes, index, this.f8223k);
                        break;
                    case 26:
                        this.f8183G = typedArrayObtainStyledAttributes.getInt(index, this.f8183G);
                        break;
                    case 27:
                        this.f8185I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8185I);
                        break;
                    case 28:
                        this.f8225l = d.q(typedArrayObtainStyledAttributes, index, this.f8225l);
                        break;
                    case 29:
                        this.f8227m = d.q(typedArrayObtainStyledAttributes, index, this.f8227m);
                        break;
                    case 30:
                        this.f8189M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8189M);
                        break;
                    case 31:
                        this.f8240u = d.q(typedArrayObtainStyledAttributes, index, this.f8240u);
                        break;
                    case 32:
                        this.f8241v = d.q(typedArrayObtainStyledAttributes, index, this.f8241v);
                        break;
                    case 33:
                        this.f8186J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8186J);
                        break;
                    case 34:
                        this.f8231o = d.q(typedArrayObtainStyledAttributes, index, this.f8231o);
                        break;
                    case 35:
                        this.f8229n = d.q(typedArrayObtainStyledAttributes, index, this.f8229n);
                        break;
                    case 36:
                        this.f8245z = typedArrayObtainStyledAttributes.getFloat(index, this.f8245z);
                        break;
                    case 37:
                        this.f8199W = typedArrayObtainStyledAttributes.getFloat(index, this.f8199W);
                        break;
                    case 38:
                        this.f8198V = typedArrayObtainStyledAttributes.getFloat(index, this.f8198V);
                        break;
                    case 39:
                        this.f8200X = typedArrayObtainStyledAttributes.getInt(index, this.f8200X);
                        break;
                    case 40:
                        this.f8201Y = typedArrayObtainStyledAttributes.getInt(index, this.f8201Y);
                        break;
                    case 41:
                        d.r(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.r(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i6) {
                            case 61:
                                this.f8178B = d.q(typedArrayObtainStyledAttributes, index, this.f8178B);
                                break;
                            case 62:
                                this.f8179C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8179C);
                                break;
                            case 63:
                                this.f8180D = typedArrayObtainStyledAttributes.getFloat(index, this.f8180D);
                                break;
                            default:
                                switch (i6) {
                                    case 69:
                                        this.f8214f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f8216g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f8218h0 = typedArrayObtainStyledAttributes.getInt(index, this.f8218h0);
                                        break;
                                    case 73:
                                        this.f8220i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8220i0);
                                        break;
                                    case 74:
                                        this.f8226l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f8234p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f8234p0);
                                        break;
                                    case 76:
                                        this.f8236q0 = typedArrayObtainStyledAttributes.getInt(index, this.f8236q0);
                                        break;
                                    case 77:
                                        this.f8238s = d.q(typedArrayObtainStyledAttributes, index, this.f8238s);
                                        break;
                                    case 78:
                                        this.f8239t = d.q(typedArrayObtainStyledAttributes, index, this.f8239t);
                                        break;
                                    case 79:
                                        this.f8197U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8197U);
                                        break;
                                    case 80:
                                        this.f8190N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8190N);
                                        break;
                                    case 81:
                                        this.f8202Z = typedArrayObtainStyledAttributes.getInt(index, this.f8202Z);
                                        break;
                                    case 82:
                                        this.f8204a0 = typedArrayObtainStyledAttributes.getInt(index, this.f8204a0);
                                        break;
                                    case 83:
                                        this.f8208c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8208c0);
                                        break;
                                    case 84:
                                        this.f8206b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8206b0);
                                        break;
                                    case 85:
                                        this.f8212e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8212e0);
                                        break;
                                    case 86:
                                        this.f8210d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8210d0);
                                        break;
                                    case 87:
                                        this.f8230n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f8230n0);
                                        break;
                                    case 88:
                                        this.f8232o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f8232o0);
                                        break;
                                    case 89:
                                        this.f8228m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f8219i = typedArrayObtainStyledAttributes.getBoolean(index, this.f8219i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f8176r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f8176r0.get(index));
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
        private static SparseIntArray f8246o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8247a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8248b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8249c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f8250d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8251e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8252f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f8253g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8254h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f8255i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f8256j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f8257k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f8258l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f8259m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f8260n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f8246o = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f8246o.append(R$styleable.Motion_pathMotionArc, 2);
            f8246o.append(R$styleable.Motion_transitionEasing, 3);
            f8246o.append(R$styleable.Motion_drawPath, 4);
            f8246o.append(R$styleable.Motion_animateRelativeTo, 5);
            f8246o.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f8246o.append(R$styleable.Motion_motionStagger, 7);
            f8246o.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f8246o.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f8246o.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(c cVar) {
            this.f8247a = cVar.f8247a;
            this.f8248b = cVar.f8248b;
            this.f8250d = cVar.f8250d;
            this.f8251e = cVar.f8251e;
            this.f8252f = cVar.f8252f;
            this.f8255i = cVar.f8255i;
            this.f8253g = cVar.f8253g;
            this.f8254h = cVar.f8254h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.f8247a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                switch (f8246o.get(index)) {
                    case 1:
                        this.f8255i = typedArrayObtainStyledAttributes.getFloat(index, this.f8255i);
                        break;
                    case 2:
                        this.f8251e = typedArrayObtainStyledAttributes.getInt(index, this.f8251e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f8250d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f8250d = V.b.f4506c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f8252f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f8248b = d.q(typedArrayObtainStyledAttributes, index, this.f8248b);
                        break;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f8249c = typedArrayObtainStyledAttributes.getInteger(index, this.f8249c);
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f8253g = typedArrayObtainStyledAttributes.getFloat(index, this.f8253g);
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f8257k = typedArrayObtainStyledAttributes.getInteger(index, this.f8257k);
                        break;
                    case 9:
                        this.f8256j = typedArrayObtainStyledAttributes.getFloat(index, this.f8256j);
                        break;
                    case 10:
                        int i6 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i6 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f8260n = resourceId;
                            if (resourceId != -1) {
                                this.f8259m = -2;
                            }
                        } else if (i6 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f8258l = string;
                            if (string.indexOf("/") > 0) {
                                this.f8260n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f8259m = -2;
                            } else {
                                this.f8259m = -1;
                            }
                        } else {
                            this.f8259m = typedArrayObtainStyledAttributes.getInteger(index, this.f8260n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0086d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8261a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8262b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8263c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f8264d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f8265e = Float.NaN;

        public void a(C0086d c0086d) {
            this.f8261a = c0086d.f8261a;
            this.f8262b = c0086d.f8262b;
            this.f8264d = c0086d.f8264d;
            this.f8265e = c0086d.f8265e;
            this.f8263c = c0086d.f8263c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.f8261a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.f8264d = typedArrayObtainStyledAttributes.getFloat(index, this.f8264d);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.f8262b = typedArrayObtainStyledAttributes.getInt(index, this.f8262b);
                    this.f8262b = d.f8148f[this.f8262b];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.f8263c = typedArrayObtainStyledAttributes.getInt(index, this.f8263c);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.f8265e = typedArrayObtainStyledAttributes.getFloat(index, this.f8265e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f8266o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8267a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f8268b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f8269c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f8270d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f8271e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f8272f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f8273g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f8274h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f8275i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f8276j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f8277k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f8278l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f8279m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f8280n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f8266o = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f8266o.append(R$styleable.Transform_android_rotationX, 2);
            f8266o.append(R$styleable.Transform_android_rotationY, 3);
            f8266o.append(R$styleable.Transform_android_scaleX, 4);
            f8266o.append(R$styleable.Transform_android_scaleY, 5);
            f8266o.append(R$styleable.Transform_android_transformPivotX, 6);
            f8266o.append(R$styleable.Transform_android_transformPivotY, 7);
            f8266o.append(R$styleable.Transform_android_translationX, 8);
            f8266o.append(R$styleable.Transform_android_translationY, 9);
            f8266o.append(R$styleable.Transform_android_translationZ, 10);
            f8266o.append(R$styleable.Transform_android_elevation, 11);
            f8266o.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.f8267a = eVar.f8267a;
            this.f8268b = eVar.f8268b;
            this.f8269c = eVar.f8269c;
            this.f8270d = eVar.f8270d;
            this.f8271e = eVar.f8271e;
            this.f8272f = eVar.f8272f;
            this.f8273g = eVar.f8273g;
            this.f8274h = eVar.f8274h;
            this.f8275i = eVar.f8275i;
            this.f8276j = eVar.f8276j;
            this.f8277k = eVar.f8277k;
            this.f8278l = eVar.f8278l;
            this.f8279m = eVar.f8279m;
            this.f8280n = eVar.f8280n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.f8267a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                switch (f8266o.get(index)) {
                    case 1:
                        this.f8268b = typedArrayObtainStyledAttributes.getFloat(index, this.f8268b);
                        break;
                    case 2:
                        this.f8269c = typedArrayObtainStyledAttributes.getFloat(index, this.f8269c);
                        break;
                    case 3:
                        this.f8270d = typedArrayObtainStyledAttributes.getFloat(index, this.f8270d);
                        break;
                    case 4:
                        this.f8271e = typedArrayObtainStyledAttributes.getFloat(index, this.f8271e);
                        break;
                    case 5:
                        this.f8272f = typedArrayObtainStyledAttributes.getFloat(index, this.f8272f);
                        break;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f8273g = typedArrayObtainStyledAttributes.getDimension(index, this.f8273g);
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f8274h = typedArrayObtainStyledAttributes.getDimension(index, this.f8274h);
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        this.f8276j = typedArrayObtainStyledAttributes.getDimension(index, this.f8276j);
                        break;
                    case 9:
                        this.f8277k = typedArrayObtainStyledAttributes.getDimension(index, this.f8277k);
                        break;
                    case 10:
                        this.f8278l = typedArrayObtainStyledAttributes.getDimension(index, this.f8278l);
                        break;
                    case 11:
                        this.f8279m = true;
                        this.f8280n = typedArrayObtainStyledAttributes.getDimension(index, this.f8280n);
                        break;
                    case 12:
                        this.f8275i = d.q(typedArrayObtainStyledAttributes, index, this.f8275i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f8149g.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f8149g.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f8149g.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f8149g.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f8149g.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f8149g.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f8149g.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f8149g.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f8149g.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f8149g.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f8149g.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f8149g.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        f8149g.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        f8149g.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        f8149g.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        f8149g.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        f8149g.append(R$styleable.Constraint_guidelineUseRtl, 99);
        f8149g.append(R$styleable.Constraint_android_orientation, 27);
        f8149g.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f8149g.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f8149g.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f8149g.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f8149g.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        f8149g.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        f8149g.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        f8149g.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        f8149g.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        f8149g.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        f8149g.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        f8149g.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f8149g.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f8149g.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f8149g.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f8149g.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        f8149g.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        f8149g.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        f8149g.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        f8149g.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        f8149g.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        f8149g.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        f8149g.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        f8149g.append(R$styleable.Constraint_android_layout_marginRight, 28);
        f8149g.append(R$styleable.Constraint_android_layout_marginStart, 31);
        f8149g.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        f8149g.append(R$styleable.Constraint_android_layout_marginTop, 34);
        f8149g.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        f8149g.append(R$styleable.Constraint_android_layout_width, 23);
        f8149g.append(R$styleable.Constraint_android_layout_height, 21);
        f8149g.append(R$styleable.Constraint_layout_constraintWidth, 95);
        f8149g.append(R$styleable.Constraint_layout_constraintHeight, 96);
        f8149g.append(R$styleable.Constraint_android_visibility, 22);
        f8149g.append(R$styleable.Constraint_android_alpha, 43);
        f8149g.append(R$styleable.Constraint_android_elevation, 44);
        f8149g.append(R$styleable.Constraint_android_rotationX, 45);
        f8149g.append(R$styleable.Constraint_android_rotationY, 46);
        f8149g.append(R$styleable.Constraint_android_rotation, 60);
        f8149g.append(R$styleable.Constraint_android_scaleX, 47);
        f8149g.append(R$styleable.Constraint_android_scaleY, 48);
        f8149g.append(R$styleable.Constraint_android_transformPivotX, 49);
        f8149g.append(R$styleable.Constraint_android_transformPivotY, 50);
        f8149g.append(R$styleable.Constraint_android_translationX, 51);
        f8149g.append(R$styleable.Constraint_android_translationY, 52);
        f8149g.append(R$styleable.Constraint_android_translationZ, 53);
        f8149g.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        f8149g.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        f8149g.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        f8149g.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        f8149g.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        f8149g.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        f8149g.append(R$styleable.Constraint_layout_constraintCircle, 61);
        f8149g.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        f8149g.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        f8149g.append(R$styleable.Constraint_animateRelativeTo, 64);
        f8149g.append(R$styleable.Constraint_transitionEasing, 65);
        f8149g.append(R$styleable.Constraint_drawPath, 66);
        f8149g.append(R$styleable.Constraint_transitionPathRotate, 67);
        f8149g.append(R$styleable.Constraint_motionStagger, 79);
        f8149g.append(R$styleable.Constraint_android_id, 38);
        f8149g.append(R$styleable.Constraint_motionProgress, 68);
        f8149g.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        f8149g.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        f8149g.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f8149g.append(R$styleable.Constraint_chainUseRtl, 71);
        f8149g.append(R$styleable.Constraint_barrierDirection, 72);
        f8149g.append(R$styleable.Constraint_barrierMargin, 73);
        f8149g.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        f8149g.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f8149g.append(R$styleable.Constraint_pathMotionArc, 76);
        f8149g.append(R$styleable.Constraint_layout_constraintTag, 77);
        f8149g.append(R$styleable.Constraint_visibilityMode, 78);
        f8149g.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        f8149g.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        f8149g.append(R$styleable.Constraint_polarRelativeTo, 82);
        f8149g.append(R$styleable.Constraint_transformPivotTarget, 83);
        f8149g.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        f8149g.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        f8149g.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        f8150h.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        f8150h.append(R$styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        f8150h.append(R$styleable.ConstraintOverride_android_orientation, 27);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f8150h.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        f8150h.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        f8150h.append(R$styleable.ConstraintOverride_android_visibility, 22);
        f8150h.append(R$styleable.ConstraintOverride_android_alpha, 43);
        f8150h.append(R$styleable.ConstraintOverride_android_elevation, 44);
        f8150h.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        f8150h.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        f8150h.append(R$styleable.ConstraintOverride_android_rotation, 60);
        f8150h.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        f8150h.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        f8150h.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        f8150h.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        f8150h.append(R$styleable.ConstraintOverride_android_translationX, 51);
        f8150h.append(R$styleable.ConstraintOverride_android_translationY, 52);
        f8150h.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f8150h.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        f8150h.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        f8150h.append(R$styleable.ConstraintOverride_drawPath, 66);
        f8150h.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        f8150h.append(R$styleable.ConstraintOverride_motionStagger, 79);
        f8150h.append(R$styleable.ConstraintOverride_android_id, 38);
        f8150h.append(R$styleable.ConstraintOverride_motionTarget, 98);
        f8150h.append(R$styleable.ConstraintOverride_motionProgress, 68);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f8150h.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        f8150h.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        f8150h.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        f8150h.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f8150h.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f8150h.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        f8150h.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        f8150h.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        f8150h.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f8150h.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f8150h.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        f8150h.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        f8150h.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f8150h.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f8150h.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f8150h.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private int[] l(View view, String str) {
        int iIntValue;
        Object objR;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i5 = 0;
        int i6 = 0;
        while (i5 < strArrSplit.length) {
            String strTrim = strArrSplit[i5].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objR = ((ConstraintLayout) view.getParent()).r(0, strTrim)) != null && (objR instanceof Integer)) {
                iIntValue = ((Integer) objR).intValue();
            }
            iArr[i6] = iIntValue;
            i5++;
            i6++;
        }
        return i6 != strArrSplit.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    private a m(Context context, AttributeSet attributeSet, boolean z4) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z4 ? R$styleable.ConstraintOverride : R$styleable.Constraint);
        u(context, aVar, typedArrayObtainStyledAttributes, z4);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a n(int i5) {
        if (!this.f8155e.containsKey(Integer.valueOf(i5))) {
            this.f8155e.put(Integer.valueOf(i5), new a());
        }
        return this.f8155e.get(Integer.valueOf(i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(TypedArray typedArray, int i5, int i6) {
        int resourceId = typedArray.getResourceId(i5, i6);
        return resourceId == -1 ? typedArray.getInt(i5, -1) : resourceId;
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
    static void r(Object obj, TypedArray typedArray, int i5, int i6) {
        int dimensionPixelSize;
        boolean z4;
        a.C0085a c0085a;
        b bVar;
        ConstraintLayout.b bVar2;
        if (obj == null) {
            return;
        }
        int i7 = typedArray.peekValue(i5).type;
        if (i7 == 3) {
            s(obj, typedArray.getString(i5), i6);
            return;
        }
        int i8 = 0;
        if (i7 != 5) {
            dimensionPixelSize = typedArray.getInt(i5, 0);
            if (dimensionPixelSize == -4) {
                z4 = true;
                i8 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z4 = false;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i6 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i8;
                    bVar2.f8047a0 = z4;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i8;
                    bVar2.f8049b0 = z4;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i6 == 0) {
                    bVar.f8209d = i8;
                    bVar.f8230n0 = z4;
                    return;
                } else {
                    bVar.f8211e = i8;
                    bVar.f8232o0 = z4;
                    return;
                }
            }
            if (obj instanceof a.C0085a) {
                c0085a = (a.C0085a) obj;
                if (i6 == 0) {
                    c0085a.b(23, i8);
                    c0085a.d(80, z4);
                } else {
                    c0085a.b(21, i8);
                    c0085a.d(81, z4);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i5, 0);
        i8 = dimensionPixelSize;
        z4 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) obj;
            if (i6 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i8;
                bVar2.f8047a0 = z4;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i8;
                bVar2.f8049b0 = z4;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i6 == 0) {
                bVar.f8209d = i8;
                bVar.f8230n0 = z4;
                return;
            } else {
                bVar.f8211e = i8;
                bVar.f8232o0 = z4;
                return;
            }
        }
        if (obj instanceof a.C0085a) {
            c0085a = (a.C0085a) obj;
            if (i6 == 0) {
                c0085a.b(23, i8);
                c0085a.d(80, z4);
            } else {
                c0085a.b(21, i8);
                c0085a.d(81, z4);
            }
        }
    }

    static void s(Object obj, String str, int i5) {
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
                    if (i5 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    t(bVar, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f8177A = strTrim2;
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
                    float f5 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i5 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.f8031L = f5;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.f8032M = f5;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i5 == 0) {
                            bVar3.f8209d = 0;
                            bVar3.f8199W = f5;
                            return;
                        } else {
                            bVar3.f8211e = 0;
                            bVar3.f8198V = f5;
                            return;
                        }
                    }
                    if (obj instanceof a.C0085a) {
                        a.C0085a c0085a = (a.C0085a) obj;
                        if (i5 == 0) {
                            c0085a.b(23, 0);
                            c0085a.a(39, f5);
                            return;
                        } else {
                            c0085a.b(21, 0);
                            c0085a.a(40, f5);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i5 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.f8041V = fMax;
                            bVar4.f8035P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.f8042W = fMax;
                            bVar4.f8036Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i5 == 0) {
                            bVar5.f8209d = 0;
                            bVar5.f8214f0 = fMax;
                            bVar5.f8202Z = 2;
                            return;
                        } else {
                            bVar5.f8211e = 0;
                            bVar5.f8216g0 = fMax;
                            bVar5.f8204a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0085a) {
                        a.C0085a c0085a2 = (a.C0085a) obj;
                        if (i5 == 0) {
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

    static void t(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i5 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i6 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i5 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i5 = 1;
                }
                i6 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i6);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i6, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f5 = Float.parseFloat(strSubstring3);
                        float f6 = Float.parseFloat(strSubstring4);
                        if (f5 > 0.0f && f6 > 0.0f) {
                            fAbs = i5 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.f8028I = str;
        bVar.f8029J = fAbs;
        bVar.f8030K = i5;
    }

    private void u(Context context, a aVar, TypedArray typedArray, boolean z4) {
        if (z4) {
            v(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArray.getIndex(i5);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                aVar.f8159d.f8247a = true;
                aVar.f8160e.f8205b = true;
                aVar.f8158c.f8261a = true;
                aVar.f8161f.f8267a = true;
            }
            switch (f8149g.get(index)) {
                case 1:
                    b bVar = aVar.f8160e;
                    bVar.f8237r = q(typedArray, index, bVar.f8237r);
                    break;
                case 2:
                    b bVar2 = aVar.f8160e;
                    bVar2.f8187K = typedArray.getDimensionPixelSize(index, bVar2.f8187K);
                    break;
                case 3:
                    b bVar3 = aVar.f8160e;
                    bVar3.f8235q = q(typedArray, index, bVar3.f8235q);
                    break;
                case 4:
                    b bVar4 = aVar.f8160e;
                    bVar4.f8233p = q(typedArray, index, bVar4.f8233p);
                    break;
                case 5:
                    aVar.f8160e.f8177A = typedArray.getString(index);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    b bVar5 = aVar.f8160e;
                    bVar5.f8181E = typedArray.getDimensionPixelOffset(index, bVar5.f8181E);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    b bVar6 = aVar.f8160e;
                    bVar6.f8182F = typedArray.getDimensionPixelOffset(index, bVar6.f8182F);
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    b bVar7 = aVar.f8160e;
                    bVar7.f8188L = typedArray.getDimensionPixelSize(index, bVar7.f8188L);
                    break;
                case 9:
                    b bVar8 = aVar.f8160e;
                    bVar8.f8243x = q(typedArray, index, bVar8.f8243x);
                    break;
                case 10:
                    b bVar9 = aVar.f8160e;
                    bVar9.f8242w = q(typedArray, index, bVar9.f8242w);
                    break;
                case 11:
                    b bVar10 = aVar.f8160e;
                    bVar10.f8194R = typedArray.getDimensionPixelSize(index, bVar10.f8194R);
                    break;
                case 12:
                    b bVar11 = aVar.f8160e;
                    bVar11.f8195S = typedArray.getDimensionPixelSize(index, bVar11.f8195S);
                    break;
                case 13:
                    b bVar12 = aVar.f8160e;
                    bVar12.f8191O = typedArray.getDimensionPixelSize(index, bVar12.f8191O);
                    break;
                case 14:
                    b bVar13 = aVar.f8160e;
                    bVar13.f8193Q = typedArray.getDimensionPixelSize(index, bVar13.f8193Q);
                    break;
                case 15:
                    b bVar14 = aVar.f8160e;
                    bVar14.f8196T = typedArray.getDimensionPixelSize(index, bVar14.f8196T);
                    break;
                case 16:
                    b bVar15 = aVar.f8160e;
                    bVar15.f8192P = typedArray.getDimensionPixelSize(index, bVar15.f8192P);
                    break;
                case 17:
                    b bVar16 = aVar.f8160e;
                    bVar16.f8213f = typedArray.getDimensionPixelOffset(index, bVar16.f8213f);
                    break;
                case 18:
                    b bVar17 = aVar.f8160e;
                    bVar17.f8215g = typedArray.getDimensionPixelOffset(index, bVar17.f8215g);
                    break;
                case 19:
                    b bVar18 = aVar.f8160e;
                    bVar18.f8217h = typedArray.getFloat(index, bVar18.f8217h);
                    break;
                case 20:
                    b bVar19 = aVar.f8160e;
                    bVar19.f8244y = typedArray.getFloat(index, bVar19.f8244y);
                    break;
                case 21:
                    b bVar20 = aVar.f8160e;
                    bVar20.f8211e = typedArray.getLayoutDimension(index, bVar20.f8211e);
                    break;
                case 22:
                    C0086d c0086d = aVar.f8158c;
                    c0086d.f8262b = typedArray.getInt(index, c0086d.f8262b);
                    C0086d c0086d2 = aVar.f8158c;
                    c0086d2.f8262b = f8148f[c0086d2.f8262b];
                    break;
                case 23:
                    b bVar21 = aVar.f8160e;
                    bVar21.f8209d = typedArray.getLayoutDimension(index, bVar21.f8209d);
                    break;
                case 24:
                    b bVar22 = aVar.f8160e;
                    bVar22.f8184H = typedArray.getDimensionPixelSize(index, bVar22.f8184H);
                    break;
                case 25:
                    b bVar23 = aVar.f8160e;
                    bVar23.f8221j = q(typedArray, index, bVar23.f8221j);
                    break;
                case 26:
                    b bVar24 = aVar.f8160e;
                    bVar24.f8223k = q(typedArray, index, bVar24.f8223k);
                    break;
                case 27:
                    b bVar25 = aVar.f8160e;
                    bVar25.f8183G = typedArray.getInt(index, bVar25.f8183G);
                    break;
                case 28:
                    b bVar26 = aVar.f8160e;
                    bVar26.f8185I = typedArray.getDimensionPixelSize(index, bVar26.f8185I);
                    break;
                case 29:
                    b bVar27 = aVar.f8160e;
                    bVar27.f8225l = q(typedArray, index, bVar27.f8225l);
                    break;
                case 30:
                    b bVar28 = aVar.f8160e;
                    bVar28.f8227m = q(typedArray, index, bVar28.f8227m);
                    break;
                case 31:
                    b bVar29 = aVar.f8160e;
                    bVar29.f8189M = typedArray.getDimensionPixelSize(index, bVar29.f8189M);
                    break;
                case 32:
                    b bVar30 = aVar.f8160e;
                    bVar30.f8240u = q(typedArray, index, bVar30.f8240u);
                    break;
                case 33:
                    b bVar31 = aVar.f8160e;
                    bVar31.f8241v = q(typedArray, index, bVar31.f8241v);
                    break;
                case 34:
                    b bVar32 = aVar.f8160e;
                    bVar32.f8186J = typedArray.getDimensionPixelSize(index, bVar32.f8186J);
                    break;
                case 35:
                    b bVar33 = aVar.f8160e;
                    bVar33.f8231o = q(typedArray, index, bVar33.f8231o);
                    break;
                case 36:
                    b bVar34 = aVar.f8160e;
                    bVar34.f8229n = q(typedArray, index, bVar34.f8229n);
                    break;
                case 37:
                    b bVar35 = aVar.f8160e;
                    bVar35.f8245z = typedArray.getFloat(index, bVar35.f8245z);
                    break;
                case 38:
                    aVar.f8156a = typedArray.getResourceId(index, aVar.f8156a);
                    break;
                case 39:
                    b bVar36 = aVar.f8160e;
                    bVar36.f8199W = typedArray.getFloat(index, bVar36.f8199W);
                    break;
                case 40:
                    b bVar37 = aVar.f8160e;
                    bVar37.f8198V = typedArray.getFloat(index, bVar37.f8198V);
                    break;
                case 41:
                    b bVar38 = aVar.f8160e;
                    bVar38.f8200X = typedArray.getInt(index, bVar38.f8200X);
                    break;
                case 42:
                    b bVar39 = aVar.f8160e;
                    bVar39.f8201Y = typedArray.getInt(index, bVar39.f8201Y);
                    break;
                case 43:
                    C0086d c0086d3 = aVar.f8158c;
                    c0086d3.f8264d = typedArray.getFloat(index, c0086d3.f8264d);
                    break;
                case 44:
                    e eVar = aVar.f8161f;
                    eVar.f8279m = true;
                    eVar.f8280n = typedArray.getDimension(index, eVar.f8280n);
                    break;
                case 45:
                    e eVar2 = aVar.f8161f;
                    eVar2.f8269c = typedArray.getFloat(index, eVar2.f8269c);
                    break;
                case 46:
                    e eVar3 = aVar.f8161f;
                    eVar3.f8270d = typedArray.getFloat(index, eVar3.f8270d);
                    break;
                case 47:
                    e eVar4 = aVar.f8161f;
                    eVar4.f8271e = typedArray.getFloat(index, eVar4.f8271e);
                    break;
                case 48:
                    e eVar5 = aVar.f8161f;
                    eVar5.f8272f = typedArray.getFloat(index, eVar5.f8272f);
                    break;
                case 49:
                    e eVar6 = aVar.f8161f;
                    eVar6.f8273g = typedArray.getDimension(index, eVar6.f8273g);
                    break;
                case 50:
                    e eVar7 = aVar.f8161f;
                    eVar7.f8274h = typedArray.getDimension(index, eVar7.f8274h);
                    break;
                case 51:
                    e eVar8 = aVar.f8161f;
                    eVar8.f8276j = typedArray.getDimension(index, eVar8.f8276j);
                    break;
                case 52:
                    e eVar9 = aVar.f8161f;
                    eVar9.f8277k = typedArray.getDimension(index, eVar9.f8277k);
                    break;
                case 53:
                    e eVar10 = aVar.f8161f;
                    eVar10.f8278l = typedArray.getDimension(index, eVar10.f8278l);
                    break;
                case 54:
                    b bVar40 = aVar.f8160e;
                    bVar40.f8202Z = typedArray.getInt(index, bVar40.f8202Z);
                    break;
                case 55:
                    b bVar41 = aVar.f8160e;
                    bVar41.f8204a0 = typedArray.getInt(index, bVar41.f8204a0);
                    break;
                case 56:
                    b bVar42 = aVar.f8160e;
                    bVar42.f8206b0 = typedArray.getDimensionPixelSize(index, bVar42.f8206b0);
                    break;
                case 57:
                    b bVar43 = aVar.f8160e;
                    bVar43.f8208c0 = typedArray.getDimensionPixelSize(index, bVar43.f8208c0);
                    break;
                case 58:
                    b bVar44 = aVar.f8160e;
                    bVar44.f8210d0 = typedArray.getDimensionPixelSize(index, bVar44.f8210d0);
                    break;
                case 59:
                    b bVar45 = aVar.f8160e;
                    bVar45.f8212e0 = typedArray.getDimensionPixelSize(index, bVar45.f8212e0);
                    break;
                case 60:
                    e eVar11 = aVar.f8161f;
                    eVar11.f8268b = typedArray.getFloat(index, eVar11.f8268b);
                    break;
                case 61:
                    b bVar46 = aVar.f8160e;
                    bVar46.f8178B = q(typedArray, index, bVar46.f8178B);
                    break;
                case 62:
                    b bVar47 = aVar.f8160e;
                    bVar47.f8179C = typedArray.getDimensionPixelSize(index, bVar47.f8179C);
                    break;
                case 63:
                    b bVar48 = aVar.f8160e;
                    bVar48.f8180D = typedArray.getFloat(index, bVar48.f8180D);
                    break;
                case 64:
                    c cVar = aVar.f8159d;
                    cVar.f8248b = q(typedArray, index, cVar.f8248b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f8159d.f8250d = typedArray.getString(index);
                    } else {
                        aVar.f8159d.f8250d = V.b.f4506c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f8159d.f8252f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f8159d;
                    cVar2.f8255i = typedArray.getFloat(index, cVar2.f8255i);
                    break;
                case 68:
                    C0086d c0086d4 = aVar.f8158c;
                    c0086d4.f8265e = typedArray.getFloat(index, c0086d4.f8265e);
                    break;
                case 69:
                    aVar.f8160e.f8214f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f8160e.f8216g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f8160e;
                    bVar49.f8218h0 = typedArray.getInt(index, bVar49.f8218h0);
                    break;
                case 73:
                    b bVar50 = aVar.f8160e;
                    bVar50.f8220i0 = typedArray.getDimensionPixelSize(index, bVar50.f8220i0);
                    break;
                case 74:
                    aVar.f8160e.f8226l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f8160e;
                    bVar51.f8234p0 = typedArray.getBoolean(index, bVar51.f8234p0);
                    break;
                case 76:
                    c cVar3 = aVar.f8159d;
                    cVar3.f8251e = typedArray.getInt(index, cVar3.f8251e);
                    break;
                case 77:
                    aVar.f8160e.f8228m0 = typedArray.getString(index);
                    break;
                case 78:
                    C0086d c0086d5 = aVar.f8158c;
                    c0086d5.f8263c = typedArray.getInt(index, c0086d5.f8263c);
                    break;
                case 79:
                    c cVar4 = aVar.f8159d;
                    cVar4.f8253g = typedArray.getFloat(index, cVar4.f8253g);
                    break;
                case 80:
                    b bVar52 = aVar.f8160e;
                    bVar52.f8230n0 = typedArray.getBoolean(index, bVar52.f8230n0);
                    break;
                case 81:
                    b bVar53 = aVar.f8160e;
                    bVar53.f8232o0 = typedArray.getBoolean(index, bVar53.f8232o0);
                    break;
                case 82:
                    c cVar5 = aVar.f8159d;
                    cVar5.f8249c = typedArray.getInteger(index, cVar5.f8249c);
                    break;
                case 83:
                    e eVar12 = aVar.f8161f;
                    eVar12.f8275i = q(typedArray, index, eVar12.f8275i);
                    break;
                case 84:
                    c cVar6 = aVar.f8159d;
                    cVar6.f8257k = typedArray.getInteger(index, cVar6.f8257k);
                    break;
                case 85:
                    c cVar7 = aVar.f8159d;
                    cVar7.f8256j = typedArray.getFloat(index, cVar7.f8256j);
                    break;
                case 86:
                    int i6 = typedArray.peekValue(index).type;
                    if (i6 == 1) {
                        aVar.f8159d.f8260n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f8159d;
                        if (cVar8.f8260n != -1) {
                            cVar8.f8259m = -2;
                        }
                    } else if (i6 == 3) {
                        aVar.f8159d.f8258l = typedArray.getString(index);
                        if (aVar.f8159d.f8258l.indexOf("/") > 0) {
                            aVar.f8159d.f8260n = typedArray.getResourceId(index, -1);
                            aVar.f8159d.f8259m = -2;
                        } else {
                            aVar.f8159d.f8259m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f8159d;
                        cVar9.f8259m = typedArray.getInteger(index, cVar9.f8260n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f8149g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f8149g.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f8160e;
                    bVar54.f8238s = q(typedArray, index, bVar54.f8238s);
                    break;
                case 92:
                    b bVar55 = aVar.f8160e;
                    bVar55.f8239t = q(typedArray, index, bVar55.f8239t);
                    break;
                case 93:
                    b bVar56 = aVar.f8160e;
                    bVar56.f8190N = typedArray.getDimensionPixelSize(index, bVar56.f8190N);
                    break;
                case 94:
                    b bVar57 = aVar.f8160e;
                    bVar57.f8197U = typedArray.getDimensionPixelSize(index, bVar57.f8197U);
                    break;
                case 95:
                    r(aVar.f8160e, typedArray, index, 0);
                    break;
                case 96:
                    r(aVar.f8160e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f8160e;
                    bVar58.f8236q0 = typedArray.getInt(index, bVar58.f8236q0);
                    break;
            }
        }
        b bVar59 = aVar.f8160e;
        if (bVar59.f8226l0 != null) {
            bVar59.f8224k0 = null;
        }
    }

    private static void v(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0085a c0085a = new a.C0085a();
        aVar.f8163h = c0085a;
        aVar.f8159d.f8247a = false;
        aVar.f8160e.f8205b = false;
        aVar.f8158c.f8261a = false;
        aVar.f8161f.f8267a = false;
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArray.getIndex(i5);
            switch (f8150h.get(index)) {
                case 2:
                    c0085a.b(2, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8187K));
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
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f8149g.get(index));
                    break;
                case 5:
                    c0085a.c(5, typedArray.getString(index));
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    c0085a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f8160e.f8181E));
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    c0085a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f8160e.f8182F));
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    c0085a.b(8, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8188L));
                    break;
                case 11:
                    c0085a.b(11, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8194R));
                    break;
                case 12:
                    c0085a.b(12, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8195S));
                    break;
                case 13:
                    c0085a.b(13, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8191O));
                    break;
                case 14:
                    c0085a.b(14, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8193Q));
                    break;
                case 15:
                    c0085a.b(15, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8196T));
                    break;
                case 16:
                    c0085a.b(16, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8192P));
                    break;
                case 17:
                    c0085a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f8160e.f8213f));
                    break;
                case 18:
                    c0085a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f8160e.f8215g));
                    break;
                case 19:
                    c0085a.a(19, typedArray.getFloat(index, aVar.f8160e.f8217h));
                    break;
                case 20:
                    c0085a.a(20, typedArray.getFloat(index, aVar.f8160e.f8244y));
                    break;
                case 21:
                    c0085a.b(21, typedArray.getLayoutDimension(index, aVar.f8160e.f8211e));
                    break;
                case 22:
                    c0085a.b(22, f8148f[typedArray.getInt(index, aVar.f8158c.f8262b)]);
                    break;
                case 23:
                    c0085a.b(23, typedArray.getLayoutDimension(index, aVar.f8160e.f8209d));
                    break;
                case 24:
                    c0085a.b(24, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8184H));
                    break;
                case 27:
                    c0085a.b(27, typedArray.getInt(index, aVar.f8160e.f8183G));
                    break;
                case 28:
                    c0085a.b(28, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8185I));
                    break;
                case 31:
                    c0085a.b(31, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8189M));
                    break;
                case 34:
                    c0085a.b(34, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8186J));
                    break;
                case 37:
                    c0085a.a(37, typedArray.getFloat(index, aVar.f8160e.f8245z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f8156a);
                    aVar.f8156a = resourceId;
                    c0085a.b(38, resourceId);
                    break;
                case 39:
                    c0085a.a(39, typedArray.getFloat(index, aVar.f8160e.f8199W));
                    break;
                case 40:
                    c0085a.a(40, typedArray.getFloat(index, aVar.f8160e.f8198V));
                    break;
                case 41:
                    c0085a.b(41, typedArray.getInt(index, aVar.f8160e.f8200X));
                    break;
                case 42:
                    c0085a.b(42, typedArray.getInt(index, aVar.f8160e.f8201Y));
                    break;
                case 43:
                    c0085a.a(43, typedArray.getFloat(index, aVar.f8158c.f8264d));
                    break;
                case 44:
                    c0085a.d(44, true);
                    c0085a.a(44, typedArray.getDimension(index, aVar.f8161f.f8280n));
                    break;
                case 45:
                    c0085a.a(45, typedArray.getFloat(index, aVar.f8161f.f8269c));
                    break;
                case 46:
                    c0085a.a(46, typedArray.getFloat(index, aVar.f8161f.f8270d));
                    break;
                case 47:
                    c0085a.a(47, typedArray.getFloat(index, aVar.f8161f.f8271e));
                    break;
                case 48:
                    c0085a.a(48, typedArray.getFloat(index, aVar.f8161f.f8272f));
                    break;
                case 49:
                    c0085a.a(49, typedArray.getDimension(index, aVar.f8161f.f8273g));
                    break;
                case 50:
                    c0085a.a(50, typedArray.getDimension(index, aVar.f8161f.f8274h));
                    break;
                case 51:
                    c0085a.a(51, typedArray.getDimension(index, aVar.f8161f.f8276j));
                    break;
                case 52:
                    c0085a.a(52, typedArray.getDimension(index, aVar.f8161f.f8277k));
                    break;
                case 53:
                    c0085a.a(53, typedArray.getDimension(index, aVar.f8161f.f8278l));
                    break;
                case 54:
                    c0085a.b(54, typedArray.getInt(index, aVar.f8160e.f8202Z));
                    break;
                case 55:
                    c0085a.b(55, typedArray.getInt(index, aVar.f8160e.f8204a0));
                    break;
                case 56:
                    c0085a.b(56, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8206b0));
                    break;
                case 57:
                    c0085a.b(57, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8208c0));
                    break;
                case 58:
                    c0085a.b(58, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8210d0));
                    break;
                case 59:
                    c0085a.b(59, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8212e0));
                    break;
                case 60:
                    c0085a.a(60, typedArray.getFloat(index, aVar.f8161f.f8268b));
                    break;
                case 62:
                    c0085a.b(62, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8179C));
                    break;
                case 63:
                    c0085a.a(63, typedArray.getFloat(index, aVar.f8160e.f8180D));
                    break;
                case 64:
                    c0085a.b(64, q(typedArray, index, aVar.f8159d.f8248b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0085a.c(65, typedArray.getString(index));
                    } else {
                        c0085a.c(65, V.b.f4506c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0085a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0085a.a(67, typedArray.getFloat(index, aVar.f8159d.f8255i));
                    break;
                case 68:
                    c0085a.a(68, typedArray.getFloat(index, aVar.f8158c.f8265e));
                    break;
                case 69:
                    c0085a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0085a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0085a.b(72, typedArray.getInt(index, aVar.f8160e.f8218h0));
                    break;
                case 73:
                    c0085a.b(73, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8220i0));
                    break;
                case 74:
                    c0085a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0085a.d(75, typedArray.getBoolean(index, aVar.f8160e.f8234p0));
                    break;
                case 76:
                    c0085a.b(76, typedArray.getInt(index, aVar.f8159d.f8251e));
                    break;
                case 77:
                    c0085a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0085a.b(78, typedArray.getInt(index, aVar.f8158c.f8263c));
                    break;
                case 79:
                    c0085a.a(79, typedArray.getFloat(index, aVar.f8159d.f8253g));
                    break;
                case 80:
                    c0085a.d(80, typedArray.getBoolean(index, aVar.f8160e.f8230n0));
                    break;
                case 81:
                    c0085a.d(81, typedArray.getBoolean(index, aVar.f8160e.f8232o0));
                    break;
                case 82:
                    c0085a.b(82, typedArray.getInteger(index, aVar.f8159d.f8249c));
                    break;
                case 83:
                    c0085a.b(83, q(typedArray, index, aVar.f8161f.f8275i));
                    break;
                case 84:
                    c0085a.b(84, typedArray.getInteger(index, aVar.f8159d.f8257k));
                    break;
                case 85:
                    c0085a.a(85, typedArray.getFloat(index, aVar.f8159d.f8256j));
                    break;
                case 86:
                    int i6 = typedArray.peekValue(index).type;
                    if (i6 == 1) {
                        aVar.f8159d.f8260n = typedArray.getResourceId(index, -1);
                        c0085a.b(89, aVar.f8159d.f8260n);
                        c cVar = aVar.f8159d;
                        if (cVar.f8260n != -1) {
                            cVar.f8259m = -2;
                            c0085a.b(88, -2);
                        }
                    } else if (i6 == 3) {
                        aVar.f8159d.f8258l = typedArray.getString(index);
                        c0085a.c(90, aVar.f8159d.f8258l);
                        if (aVar.f8159d.f8258l.indexOf("/") > 0) {
                            aVar.f8159d.f8260n = typedArray.getResourceId(index, -1);
                            c0085a.b(89, aVar.f8159d.f8260n);
                            aVar.f8159d.f8259m = -2;
                            c0085a.b(88, -2);
                        } else {
                            aVar.f8159d.f8259m = -1;
                            c0085a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f8159d;
                        cVar2.f8259m = typedArray.getInteger(index, cVar2.f8260n);
                        c0085a.b(88, aVar.f8159d.f8259m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f8149g.get(index));
                    break;
                case 93:
                    c0085a.b(93, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8190N));
                    break;
                case 94:
                    c0085a.b(94, typedArray.getDimensionPixelSize(index, aVar.f8160e.f8197U));
                    break;
                case 95:
                    r(c0085a, typedArray, index, 0);
                    break;
                case 96:
                    r(c0085a, typedArray, index, 1);
                    break;
                case 97:
                    c0085a.b(97, typedArray.getInt(index, aVar.f8160e.f8236q0));
                    break;
                case 98:
                    if (j.f7911N0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f8156a);
                        aVar.f8156a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f8157b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f8157b = typedArray.getString(index);
                    } else {
                        aVar.f8156a = typedArray.getResourceId(index, aVar.f8156a);
                    }
                    break;
                case 99:
                    c0085a.d(99, typedArray.getBoolean(index, aVar.f8160e.f8219i));
                    break;
            }
        }
    }

    private String w(int i5) {
        switch (i5) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "start";
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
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

    void d(ConstraintLayout constraintLayout, boolean z4) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f8155e.keySet());
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
            int id = childAt.getId();
            if (!this.f8155e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.b(childAt));
            } else {
                if (this.f8154d && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f8155e.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f8155e.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f8160e.f8222j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.f8160e.f8218h0);
                                barrier.setMargin(aVar.f8160e.f8220i0);
                                barrier.setAllowsGoneWidget(aVar.f8160e.f8234p0);
                                b bVar = aVar.f8160e;
                                int[] iArr = bVar.f8224k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f8226l0;
                                    if (str != null) {
                                        bVar.f8224k0 = l(barrier, str);
                                        barrier.setReferencedIds(aVar.f8160e.f8224k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.a();
                            aVar.d(bVar2);
                            if (z4) {
                                androidx.constraintlayout.widget.a.e(childAt, aVar.f8162g);
                            }
                            childAt.setLayoutParams(bVar2);
                            C0086d c0086d = aVar.f8158c;
                            if (c0086d.f8263c == 0) {
                                childAt.setVisibility(c0086d.f8262b);
                            }
                            childAt.setAlpha(aVar.f8158c.f8264d);
                            childAt.setRotation(aVar.f8161f.f8268b);
                            childAt.setRotationX(aVar.f8161f.f8269c);
                            childAt.setRotationY(aVar.f8161f.f8270d);
                            childAt.setScaleX(aVar.f8161f.f8271e);
                            childAt.setScaleY(aVar.f8161f.f8272f);
                            e eVar = aVar.f8161f;
                            if (eVar.f8275i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f8161f.f8275i);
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
                                if (!Float.isNaN(eVar.f8273g)) {
                                    childAt.setPivotX(aVar.f8161f.f8273g);
                                }
                                if (!Float.isNaN(aVar.f8161f.f8274h)) {
                                    childAt.setPivotY(aVar.f8161f.f8274h);
                                }
                            }
                            childAt.setTranslationX(aVar.f8161f.f8276j);
                            childAt.setTranslationY(aVar.f8161f.f8277k);
                            childAt.setTranslationZ(aVar.f8161f.f8278l);
                            e eVar2 = aVar.f8161f;
                            if (eVar2.f8279m) {
                                childAt.setElevation(eVar2.f8280n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f8155e.get(num);
            if (aVar2 != null) {
                if (aVar2.f8160e.f8222j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f8160e;
                    int[] iArr2 = bVar3.f8224k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f8226l0;
                        if (str2 != null) {
                            bVar3.f8224k0 = l(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f8160e.f8224k0);
                        }
                    }
                    barrier2.setType(aVar2.f8160e.f8218h0);
                    barrier2.setMargin(aVar2.f8160e.f8220i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.s();
                    aVar2.d(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f8160e.f8203a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.d(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = constraintLayout.getChildAt(i6);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).i(constraintLayout);
            }
        }
    }

    public void e(int i5, int i6) {
        a aVar;
        if (!this.f8155e.containsKey(Integer.valueOf(i5)) || (aVar = this.f8155e.get(Integer.valueOf(i5))) == null) {
            return;
        }
        switch (i6) {
            case 1:
                b bVar = aVar.f8160e;
                bVar.f8223k = -1;
                bVar.f8221j = -1;
                bVar.f8184H = -1;
                bVar.f8191O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.f8160e;
                bVar2.f8227m = -1;
                bVar2.f8225l = -1;
                bVar2.f8185I = -1;
                bVar2.f8193Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.f8160e;
                bVar3.f8231o = -1;
                bVar3.f8229n = -1;
                bVar3.f8186J = 0;
                bVar3.f8192P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.f8160e;
                bVar4.f8233p = -1;
                bVar4.f8235q = -1;
                bVar4.f8187K = 0;
                bVar4.f8194R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.f8160e;
                bVar5.f8237r = -1;
                bVar5.f8238s = -1;
                bVar5.f8239t = -1;
                bVar5.f8190N = 0;
                bVar5.f8197U = Integer.MIN_VALUE;
                return;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                b bVar6 = aVar.f8160e;
                bVar6.f8240u = -1;
                bVar6.f8241v = -1;
                bVar6.f8189M = 0;
                bVar6.f8196T = Integer.MIN_VALUE;
                return;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                b bVar7 = aVar.f8160e;
                bVar7.f8242w = -1;
                bVar7.f8243x = -1;
                bVar7.f8188L = 0;
                bVar7.f8195S = Integer.MIN_VALUE;
                return;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                b bVar8 = aVar.f8160e;
                bVar8.f8180D = -1.0f;
                bVar8.f8179C = -1;
                bVar8.f8178B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void f(Context context, int i5) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i5, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f8155e.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f8154d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f8155e.containsKey(Integer.valueOf(id))) {
                this.f8155e.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f8155e.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f8162g = androidx.constraintlayout.widget.a.a(this.f8153c, childAt);
                aVar.f(id, bVar);
                aVar.f8158c.f8262b = childAt.getVisibility();
                aVar.f8158c.f8264d = childAt.getAlpha();
                aVar.f8161f.f8268b = childAt.getRotation();
                aVar.f8161f.f8269c = childAt.getRotationX();
                aVar.f8161f.f8270d = childAt.getRotationY();
                aVar.f8161f.f8271e = childAt.getScaleX();
                aVar.f8161f.f8272f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f8161f;
                    eVar.f8273g = pivotX;
                    eVar.f8274h = pivotY;
                }
                aVar.f8161f.f8276j = childAt.getTranslationX();
                aVar.f8161f.f8277k = childAt.getTranslationY();
                aVar.f8161f.f8278l = childAt.getTranslationZ();
                e eVar2 = aVar.f8161f;
                if (eVar2.f8279m) {
                    eVar2.f8280n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f8160e.f8234p0 = barrier.getAllowsGoneWidget();
                    aVar.f8160e.f8224k0 = barrier.getReferencedIds();
                    aVar.f8160e.f8218h0 = barrier.getType();
                    aVar.f8160e.f8220i0 = barrier.getMargin();
                }
            }
        }
    }

    public void h(androidx.constraintlayout.widget.e eVar) {
        int childCount = eVar.getChildCount();
        this.f8155e.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = eVar.getChildAt(i5);
            androidx.constraintlayout.widget.e.a aVar = (androidx.constraintlayout.widget.e.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f8154d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f8155e.containsKey(Integer.valueOf(id))) {
                this.f8155e.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f8155e.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.b) {
                    aVar2.h((androidx.constraintlayout.widget.b) childAt, id, aVar);
                }
                aVar2.g(id, aVar);
            }
        }
    }

    public void i(int i5, int i6, int i7, int i8) {
        if (!this.f8155e.containsKey(Integer.valueOf(i5))) {
            this.f8155e.put(Integer.valueOf(i5), new a());
        }
        a aVar = this.f8155e.get(Integer.valueOf(i5));
        if (aVar == null) {
            return;
        }
        switch (i6) {
            case 1:
                if (i8 == 1) {
                    b bVar = aVar.f8160e;
                    bVar.f8221j = i7;
                    bVar.f8223k = -1;
                    return;
                } else if (i8 == 2) {
                    b bVar2 = aVar.f8160e;
                    bVar2.f8223k = i7;
                    bVar2.f8221j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + w(i8) + " undefined");
                }
            case 2:
                if (i8 == 1) {
                    b bVar3 = aVar.f8160e;
                    bVar3.f8225l = i7;
                    bVar3.f8227m = -1;
                    return;
                } else if (i8 == 2) {
                    b bVar4 = aVar.f8160e;
                    bVar4.f8227m = i7;
                    bVar4.f8225l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
            case 3:
                if (i8 == 3) {
                    b bVar5 = aVar.f8160e;
                    bVar5.f8229n = i7;
                    bVar5.f8231o = -1;
                    bVar5.f8237r = -1;
                    bVar5.f8238s = -1;
                    bVar5.f8239t = -1;
                    return;
                }
                if (i8 != 4) {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
                b bVar6 = aVar.f8160e;
                bVar6.f8231o = i7;
                bVar6.f8229n = -1;
                bVar6.f8237r = -1;
                bVar6.f8238s = -1;
                bVar6.f8239t = -1;
                return;
            case 4:
                if (i8 == 4) {
                    b bVar7 = aVar.f8160e;
                    bVar7.f8235q = i7;
                    bVar7.f8233p = -1;
                    bVar7.f8237r = -1;
                    bVar7.f8238s = -1;
                    bVar7.f8239t = -1;
                    return;
                }
                if (i8 != 3) {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
                b bVar8 = aVar.f8160e;
                bVar8.f8233p = i7;
                bVar8.f8235q = -1;
                bVar8.f8237r = -1;
                bVar8.f8238s = -1;
                bVar8.f8239t = -1;
                return;
            case 5:
                if (i8 == 5) {
                    b bVar9 = aVar.f8160e;
                    bVar9.f8237r = i7;
                    bVar9.f8235q = -1;
                    bVar9.f8233p = -1;
                    bVar9.f8229n = -1;
                    bVar9.f8231o = -1;
                    return;
                }
                if (i8 == 3) {
                    b bVar10 = aVar.f8160e;
                    bVar10.f8238s = i7;
                    bVar10.f8235q = -1;
                    bVar10.f8233p = -1;
                    bVar10.f8229n = -1;
                    bVar10.f8231o = -1;
                    return;
                }
                if (i8 != 4) {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
                b bVar11 = aVar.f8160e;
                bVar11.f8239t = i7;
                bVar11.f8235q = -1;
                bVar11.f8233p = -1;
                bVar11.f8229n = -1;
                bVar11.f8231o = -1;
                return;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i8 == 6) {
                    b bVar12 = aVar.f8160e;
                    bVar12.f8241v = i7;
                    bVar12.f8240u = -1;
                    return;
                } else if (i8 == 7) {
                    b bVar13 = aVar.f8160e;
                    bVar13.f8240u = i7;
                    bVar13.f8241v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (i8 == 7) {
                    b bVar14 = aVar.f8160e;
                    bVar14.f8243x = i7;
                    bVar14.f8242w = -1;
                    return;
                } else if (i8 == 6) {
                    b bVar15 = aVar.f8160e;
                    bVar15.f8242w = i7;
                    bVar15.f8243x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
            default:
                throw new IllegalArgumentException(w(i6) + " to " + w(i8) + " unknown");
        }
    }

    public void j(int i5, int i6, int i7, int i8, int i9) {
        if (!this.f8155e.containsKey(Integer.valueOf(i5))) {
            this.f8155e.put(Integer.valueOf(i5), new a());
        }
        a aVar = this.f8155e.get(Integer.valueOf(i5));
        if (aVar == null) {
            return;
        }
        switch (i6) {
            case 1:
                if (i8 == 1) {
                    b bVar = aVar.f8160e;
                    bVar.f8221j = i7;
                    bVar.f8223k = -1;
                } else {
                    if (i8 != 2) {
                        throw new IllegalArgumentException("Left to " + w(i8) + " undefined");
                    }
                    b bVar2 = aVar.f8160e;
                    bVar2.f8223k = i7;
                    bVar2.f8221j = -1;
                }
                aVar.f8160e.f8184H = i9;
                return;
            case 2:
                if (i8 == 1) {
                    b bVar3 = aVar.f8160e;
                    bVar3.f8225l = i7;
                    bVar3.f8227m = -1;
                } else {
                    if (i8 != 2) {
                        throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                    }
                    b bVar4 = aVar.f8160e;
                    bVar4.f8227m = i7;
                    bVar4.f8225l = -1;
                }
                aVar.f8160e.f8185I = i9;
                return;
            case 3:
                if (i8 == 3) {
                    b bVar5 = aVar.f8160e;
                    bVar5.f8229n = i7;
                    bVar5.f8231o = -1;
                    bVar5.f8237r = -1;
                    bVar5.f8238s = -1;
                    bVar5.f8239t = -1;
                } else {
                    if (i8 != 4) {
                        throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                    }
                    b bVar6 = aVar.f8160e;
                    bVar6.f8231o = i7;
                    bVar6.f8229n = -1;
                    bVar6.f8237r = -1;
                    bVar6.f8238s = -1;
                    bVar6.f8239t = -1;
                }
                aVar.f8160e.f8186J = i9;
                return;
            case 4:
                if (i8 == 4) {
                    b bVar7 = aVar.f8160e;
                    bVar7.f8235q = i7;
                    bVar7.f8233p = -1;
                    bVar7.f8237r = -1;
                    bVar7.f8238s = -1;
                    bVar7.f8239t = -1;
                } else {
                    if (i8 != 3) {
                        throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                    }
                    b bVar8 = aVar.f8160e;
                    bVar8.f8233p = i7;
                    bVar8.f8235q = -1;
                    bVar8.f8237r = -1;
                    bVar8.f8238s = -1;
                    bVar8.f8239t = -1;
                }
                aVar.f8160e.f8187K = i9;
                return;
            case 5:
                if (i8 == 5) {
                    b bVar9 = aVar.f8160e;
                    bVar9.f8237r = i7;
                    bVar9.f8235q = -1;
                    bVar9.f8233p = -1;
                    bVar9.f8229n = -1;
                    bVar9.f8231o = -1;
                    return;
                }
                if (i8 == 3) {
                    b bVar10 = aVar.f8160e;
                    bVar10.f8238s = i7;
                    bVar10.f8235q = -1;
                    bVar10.f8233p = -1;
                    bVar10.f8229n = -1;
                    bVar10.f8231o = -1;
                    return;
                }
                if (i8 != 4) {
                    throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                }
                b bVar11 = aVar.f8160e;
                bVar11.f8239t = i7;
                bVar11.f8235q = -1;
                bVar11.f8233p = -1;
                bVar11.f8229n = -1;
                bVar11.f8231o = -1;
                return;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (i8 == 6) {
                    b bVar12 = aVar.f8160e;
                    bVar12.f8241v = i7;
                    bVar12.f8240u = -1;
                } else {
                    if (i8 != 7) {
                        throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                    }
                    b bVar13 = aVar.f8160e;
                    bVar13.f8240u = i7;
                    bVar13.f8241v = -1;
                }
                aVar.f8160e.f8189M = i9;
                return;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (i8 == 7) {
                    b bVar14 = aVar.f8160e;
                    bVar14.f8243x = i7;
                    bVar14.f8242w = -1;
                } else {
                    if (i8 != 6) {
                        throw new IllegalArgumentException("right to " + w(i8) + " undefined");
                    }
                    b bVar15 = aVar.f8160e;
                    bVar15.f8242w = i7;
                    bVar15.f8243x = -1;
                }
                aVar.f8160e.f8188L = i9;
                return;
            default:
                throw new IllegalArgumentException(w(i6) + " to " + w(i8) + " unknown");
        }
    }

    public void k(int i5, int i6, int i7, float f5) {
        b bVar = n(i5).f8160e;
        bVar.f8178B = i6;
        bVar.f8179C = i7;
        bVar.f8180D = f5;
    }

    public void o(Context context, int i5) {
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM = m(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM.f8160e.f8203a = true;
                    }
                    this.f8155e.put(Integer.valueOf(aVarM.f8156a), aVarM);
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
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
                            b bVar = aVarM.f8160e;
                            bVar.f8203a = true;
                            bVar.f8205b = true;
                            break;
                        case "Barrier":
                            aVarM = m(context, Xml.asAttributeSet(xmlPullParser), false);
                            aVarM.f8160e.f8222j0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f8158c.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f8161f.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f8160e.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarM.f8159d.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarM == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.a.d(context, xmlPullParser, aVarM.f8162g);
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
                        this.f8155e.put(Integer.valueOf(aVarM.f8156a), aVarM);
                        aVarM = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }
}
