package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class m {
    private HashMap<String, c4.f> B;
    private HashMap<String, c4.d> C;
    private HashMap<String, c4.c> D;
    private k[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f6563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6564c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f6566e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y3.b[] f6572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y3.b f6573l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f6577p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f6578q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f6579r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double[] f6580s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double[] f6581t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String[] f6582u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f6583v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Rect f6562a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6565d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6567f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o f6568g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o f6569h = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f6570i = new l();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f6571j = new l();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6574m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6575n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6576o = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6584w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f6585x = new float[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<o> f6586y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f6587z = new float[1];
    private ArrayList<d> A = new ArrayList<>();

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y3.c f6588a;

        a(y3.c cVar) {
            this.f6588a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f6588a.a(f6);
        }
    }

    m(View view) {
        int i6 = d.f6435f;
        this.F = i6;
        this.G = i6;
        this.H = null;
        this.I = i6;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        E(view);
    }

    private float g(float f6, float[] fArr) {
        float f7 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f8 = this.f6576o;
            if (f8 != 1.0d) {
                float f9 = this.f6575n;
                if (f6 < f9) {
                    f6 = 0.0f;
                }
                if (f6 > f9 && f6 < 1.0d) {
                    f6 = Math.min((f6 - f9) * f8, 1.0f);
                }
            }
        }
        y3.c cVar = this.f6568g.f6590a;
        float f10 = Float.NaN;
        for (o oVar : this.f6586y) {
            y3.c cVar2 = oVar.f6590a;
            if (cVar2 != null) {
                float f11 = oVar.f6592c;
                if (f11 < f6) {
                    cVar = cVar2;
                    f7 = f11;
                } else if (Float.isNaN(f10)) {
                    f10 = oVar.f6592c;
                }
            }
        }
        if (cVar == null) {
            return f6;
        }
        float f12 = (Float.isNaN(f10) ? 1.0f : f10) - f7;
        double d7 = (f6 - f7) / f12;
        float fA = (((float) cVar.a(d7)) * f12) + f7;
        if (fArr != null) {
            fArr[0] = (float) cVar.b(d7);
        }
        return fA;
    }

    private static Interpolator p(Context context, int i6, String str, int i7) {
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, i7);
        }
        if (i6 == -1) {
            return new a(y3.c.c(str));
        }
        if (i6 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i6 == 1) {
            return new AccelerateInterpolator();
        }
        if (i6 == 2) {
            return new DecelerateInterpolator();
        }
        if (i6 == 4) {
            return new BounceInterpolator();
        }
        if (i6 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    private float r() {
        float[] fArr = new float[2];
        float f6 = 1.0f / 99;
        double d7 = 0.0d;
        double d8 = 0.0d;
        int i6 = 0;
        float fHypot = 0.0f;
        while (i6 < 100) {
            float f7 = i6 * f6;
            double dA = f7;
            y3.c cVar = this.f6568g.f6590a;
            float f8 = Float.NaN;
            float f9 = 0.0f;
            for (o oVar : this.f6586y) {
                y3.c cVar2 = oVar.f6590a;
                float f10 = f6;
                if (cVar2 != null) {
                    float f11 = oVar.f6592c;
                    if (f11 < f7) {
                        f9 = f11;
                        cVar = cVar2;
                    } else if (Float.isNaN(f8)) {
                        f8 = oVar.f6592c;
                    }
                }
                f6 = f10;
            }
            float f12 = f6;
            if (cVar != null) {
                if (Float.isNaN(f8)) {
                    f8 = 1.0f;
                }
                float f13 = f8 - f9;
                dA = (((float) cVar.a((f7 - f9) / f13)) * f13) + f9;
            }
            this.f6572k[0].d(dA, this.f6580s);
            int i7 = i6;
            float f14 = fHypot;
            this.f6568g.g(dA, this.f6579r, this.f6580s, fArr, 0);
            fHypot = i7 > 0 ? (float) (((double) f14) + Math.hypot(d8 - ((double) fArr[1]), d7 - ((double) fArr[0]))) : f14;
            d7 = fArr[0];
            d8 = fArr[1];
            i6 = i7 + 1;
            f6 = f12;
        }
        return fHypot;
    }

    private void t(o oVar) {
        int iBinarySearch = Collections.binarySearch(this.f6586y, oVar);
        if (iBinarySearch == 0) {
            float f6 = oVar.f6593d;
        }
        this.f6586y.add((-iBinarySearch) - 1, oVar);
    }

    private void v(o oVar) {
        oVar.s((int) this.f6563b.getX(), (int) this.f6563b.getY(), this.f6563b.getWidth(), this.f6563b.getHeight());
    }

    public void A(int i6) {
        this.F = i6;
    }

    void B(View view) {
        o oVar = this.f6568g;
        oVar.f6592c = 0.0f;
        oVar.f6593d = 0.0f;
        oVar.s(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f6570i.m(view);
    }

    void C(Rect rect, androidx.constraintlayout.widget.c cVar, int i6, int i7) {
        m mVar;
        Rect rect2;
        int i8 = cVar.f6841d;
        if (i8 != 0) {
            mVar = this;
            rect2 = rect;
            mVar.x(rect2, this.f6562a, i8, i6, i7);
        } else {
            mVar = this;
            rect2 = rect;
        }
        o oVar = mVar.f6568g;
        oVar.f6592c = 0.0f;
        oVar.f6593d = 0.0f;
        mVar.v(oVar);
        mVar.f6568g.s(rect2.left, rect2.top, rect2.width(), rect2.height());
        androidx.constraintlayout.widget.c.a aVarE = cVar.E(mVar.f6564c);
        mVar.f6568g.b(aVarE);
        mVar.f6574m = aVarE.f6848d.f6916g;
        mVar.f6570i.l(rect2, cVar, i8, mVar.f6564c);
        mVar.G = aVarE.f6850f.f6938i;
        androidx.constraintlayout.widget.c.C0090c c0090c = aVarE.f6848d;
        mVar.I = c0090c.f6920k;
        mVar.J = c0090c.f6919j;
        Context context = mVar.f6563b.getContext();
        androidx.constraintlayout.widget.c.C0090c c0090c2 = aVarE.f6848d;
        mVar.K = p(context, c0090c2.f6922m, c0090c2.f6921l, c0090c2.f6923n);
    }

    public void D(c4.e eVar, View view, int i6, int i7, int i8) {
        o oVar = this.f6568g;
        oVar.f6592c = 0.0f;
        oVar.f6593d = 0.0f;
        Rect rect = new Rect();
        if (i6 == 1) {
            int i9 = eVar.f10575b + eVar.f10577d;
            rect.left = ((eVar.f10576c + eVar.f10578e) - eVar.b()) / 2;
            rect.top = i7 - ((i9 + eVar.a()) / 2);
            rect.right = rect.left + eVar.b();
            rect.bottom = rect.top + eVar.a();
        } else if (i6 == 2) {
            int i10 = eVar.f10575b + eVar.f10577d;
            rect.left = i8 - (((eVar.f10576c + eVar.f10578e) + eVar.b()) / 2);
            rect.top = (i10 - eVar.a()) / 2;
            rect.right = rect.left + eVar.b();
            rect.bottom = rect.top + eVar.a();
        }
        this.f6568g.s(rect.left, rect.top, rect.width(), rect.height());
        this.f6570i.j(rect, view, i6, eVar.f10574a);
    }

    public void E(View view) {
        this.f6563b = view;
        this.f6564c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f6566e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public void F(int i6, int i7, float f6, long j6) {
        ArrayList arrayList;
        String[] strArr;
        androidx.constraintlayout.widget.a aVar;
        c4.f fVarH;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        c4.d dVarF;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i8 = this.F;
        if (i8 != d.f6435f) {
            this.f6568g.f6600k = i8;
        }
        this.f6570i.g(this.f6571j, hashSet2);
        ArrayList<d> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList = null;
            for (d dVar : arrayList2) {
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    t(new o(i6, i7, hVar, this.f6568g, this.f6569h));
                    int i9 = hVar.f6495g;
                    if (i9 != d.f6435f) {
                        this.f6567f = i9;
                    }
                } else if (dVar instanceof f) {
                    dVar.d(hashSet3);
                } else if (dVar instanceof j) {
                    dVar.d(hashSet);
                } else if (dVar instanceof k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((k) dVar);
                } else {
                    dVar.g(map);
                    dVar.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        int i10 = 0;
        if (arrayList != null) {
            this.E = (k[]) arrayList.toArray(new k[0]);
        }
        char c7 = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (d dVar2 : this.A) {
                        HashMap<String, androidx.constraintlayout.widget.a> map2 = dVar2.f6440e;
                        if (map2 != null && (aVar3 = map2.get(str2)) != null) {
                            sparseArray.append(dVar2.f6436a, aVar3);
                        }
                    }
                    dVarF = c4.d.e(str, sparseArray);
                } else {
                    dVarF = c4.d.f(str);
                }
                if (dVarF != null) {
                    dVarF.c(str);
                    this.C.put(str, dVarF);
                }
            }
            ArrayList<d> arrayList3 = this.A;
            if (arrayList3 != null) {
                for (d dVar3 : arrayList3) {
                    if (dVar3 instanceof e) {
                        dVar3.a(this.C);
                    }
                }
            }
            this.f6570i.b(this.C, 0);
            this.f6571j.b(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                c4.d dVar4 = this.C.get(str3);
                if (dVar4 != null) {
                    dVar4.d(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (d dVar5 : this.A) {
                            HashMap<String, androidx.constraintlayout.widget.a> map3 = dVar5.f6440e;
                            if (map3 != null && (aVar2 = map3.get(str5)) != null) {
                                sparseArray2.append(dVar5.f6436a, aVar2);
                            }
                        }
                        fVarH = c4.f.g(str4, sparseArray2);
                    } else {
                        fVarH = c4.f.h(str4, j6);
                    }
                    if (fVarH != null) {
                        fVarH.d(str4);
                        this.B.put(str4, fVarH);
                    }
                }
            }
            ArrayList<d> arrayList4 = this.A;
            if (arrayList4 != null) {
                for (d dVar6 : arrayList4) {
                    if (dVar6 instanceof j) {
                        ((j) dVar6).Q(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                this.B.get(str6).e(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.f6586y.size();
        int i11 = size + 2;
        o[] oVarArr = new o[i11];
        oVarArr[0] = this.f6568g;
        oVarArr[size + 1] = this.f6569h;
        if (this.f6586y.size() > 0 && this.f6567f == -1) {
            this.f6567f = 0;
        }
        Iterator<o> it = this.f6586y.iterator();
        int i12 = 1;
        while (it.hasNext()) {
            oVarArr[i12] = it.next();
            i12++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f6569h.f6604o.keySet()) {
            if (this.f6568g.f6604o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f6582u = strArr2;
        this.f6583v = new int[strArr2.length];
        int i13 = 0;
        while (true) {
            strArr = this.f6582u;
            if (i13 >= strArr.length) {
                break;
            }
            String str8 = strArr[i13];
            this.f6583v[i13] = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                if (oVarArr[i14].f6604o.containsKey(str8) && (aVar = oVarArr[i14].f6604o.get(str8)) != null) {
                    int[] iArr = this.f6583v;
                    iArr[i13] = iArr[i13] + aVar.h();
                    break;
                }
            }
            i13++;
        }
        boolean z6 = oVarArr[0].f6600k != d.f6435f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i15 = 1; i15 < i11; i15++) {
            oVarArr[i15].e(oVarArr[i15 - 1], zArr, this.f6582u, z6);
        }
        int i16 = 0;
        for (int i17 = 1; i17 < length; i17++) {
            if (zArr[i17]) {
                i16++;
            }
        }
        this.f6579r = new int[i16];
        int i18 = 2;
        int iMax = Math.max(2, i16);
        this.f6580s = new double[iMax];
        this.f6581t = new double[iMax];
        int i19 = 0;
        for (int i20 = 1; i20 < length; i20++) {
            if (zArr[i20]) {
                this.f6579r[i19] = i20;
                i19++;
            }
        }
        int[] iArr2 = {i11, this.f6579r.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i11];
        for (int i21 = 0; i21 < i11; i21++) {
            oVarArr[i21].f(dArr[i21], this.f6579r);
            dArr2[i21] = oVarArr[i21].f6592c;
        }
        int i22 = 0;
        while (true) {
            int[] iArr3 = this.f6579r;
            if (i22 >= iArr3.length) {
                break;
            }
            if (iArr3[i22] < o.f6589t.length) {
                String str9 = o.f6589t[this.f6579r[i22]] + " [";
                for (int i23 = 0; i23 < i11; i23++) {
                    str9 = str9 + dArr[i23][i22];
                }
            }
            i22++;
        }
        this.f6572k = new y3.b[this.f6582u.length + 1];
        int i24 = 0;
        while (true) {
            String[] strArr3 = this.f6582u;
            if (i24 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i24];
            int i25 = i10;
            int i26 = i25;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i25 < i11) {
                char c8 = c7;
                if (oVarArr[i25].n(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i11];
                        int[] iArr4 = new int[i18];
                        iArr4[c8] = oVarArr[i25].l(str10);
                        iArr4[i10] = i11;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    o oVar = oVarArr[i25];
                    dArr3[i26] = oVar.f6592c;
                    oVar.j(str10, dArr4[i26], 0);
                    i26++;
                }
                i25++;
                c7 = c8;
                oVarArr = oVarArr;
                i18 = 2;
                i10 = 0;
            }
            i24++;
            this.f6572k[i24] = y3.b.a(this.f6567f, Arrays.copyOf(dArr3, i26), (double[][]) Arrays.copyOf(dArr4, i26));
            c7 = c7;
            oVarArr = oVarArr;
            i18 = 2;
            i10 = 0;
        }
        o[] oVarArr2 = oVarArr;
        char c9 = c7;
        this.f6572k[0] = y3.b.a(this.f6567f, dArr2, dArr);
        if (oVarArr2[0].f6600k != d.f6435f) {
            int[] iArr5 = new int[i11];
            double[] dArr5 = new double[i11];
            int[] iArr6 = new int[2];
            iArr6[c9] = 2;
            iArr6[0] = i11;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i27 = 0; i27 < i11; i27++) {
                o oVar2 = oVarArr2[i27];
                iArr5[i27] = oVar2.f6600k;
                dArr5[i27] = oVar2.f6592c;
                double[] dArr7 = dArr6[i27];
                dArr7[0] = oVar2.f6594e;
                dArr7[c9] = oVar2.f6595f;
            }
            this.f6573l = y3.b.b(iArr5, dArr5, dArr6);
        }
        this.D = new HashMap<>();
        if (this.A != null) {
            float fR = Float.NaN;
            for (String str11 : hashSet3) {
                c4.c cVarH = c4.c.h(str11);
                if (cVarH != null) {
                    if (cVarH.g() && Float.isNaN(fR)) {
                        fR = r();
                    }
                    cVarH.e(str11);
                    this.D.put(str11, cVarH);
                }
            }
            for (d dVar7 : this.A) {
                if (dVar7 instanceof f) {
                    ((f) dVar7).U(this.D);
                }
            }
            Iterator<c4.c> it2 = this.D.values().iterator();
            while (it2.hasNext()) {
                it2.next().f(fR);
            }
        }
    }

    public void G(m mVar) {
        this.f6568g.v(mVar, mVar.f6568g);
        this.f6569h.v(mVar, mVar.f6569h);
    }

    public void a(d dVar) {
        this.A.add(dVar);
    }

    void b(ArrayList<d> arrayList) {
        this.A.addAll(arrayList);
    }

    int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrG = this.f6572k[0].g();
        if (iArr != null) {
            Iterator<o> it = this.f6586y.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                iArr[i6] = it.next().f6605p;
                i6++;
            }
        }
        int i7 = 0;
        for (int i8 = 0; i8 < dArrG.length; i8++) {
            this.f6572k[0].d(dArrG[i8], this.f6580s);
            this.f6568g.g(dArrG[i8], this.f6579r, this.f6580s, fArr, i7);
            i7 += 2;
        }
        return i7 / 2;
    }

    void d(float[] fArr, int i6) {
        int i7 = i6;
        float f6 = 1.0f;
        float f7 = 1.0f / (i7 - 1);
        HashMap<String, c4.d> map = this.C;
        c4.d dVar = map == null ? null : map.get("translationX");
        HashMap<String, c4.d> map2 = this.C;
        c4.d dVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, c4.c> map3 = this.D;
        c4.c cVar = map3 == null ? null : map3.get("translationX");
        HashMap<String, c4.c> map4 = this.D;
        c4.c cVar2 = map4 != null ? map4.get("translationY") : null;
        int i8 = 0;
        while (i8 < i7) {
            float fMin = i8 * f7;
            float f8 = this.f6576o;
            float f9 = 0.0f;
            if (f8 != f6) {
                float f10 = this.f6575n;
                if (fMin < f10) {
                    fMin = 0.0f;
                }
                if (fMin > f10 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f10) * f8, f6);
                }
            }
            double dA = fMin;
            y3.c cVar3 = this.f6568g.f6590a;
            float f11 = Float.NaN;
            for (o oVar : this.f6586y) {
                y3.c cVar4 = oVar.f6590a;
                if (cVar4 != null) {
                    float f12 = oVar.f6592c;
                    if (f12 < fMin) {
                        f9 = f12;
                        cVar3 = cVar4;
                    } else if (Float.isNaN(f11)) {
                        f11 = oVar.f6592c;
                    }
                }
            }
            if (cVar3 != null) {
                if (Float.isNaN(f11)) {
                    f11 = 1.0f;
                }
                float f13 = f11 - f9;
                dA = (((float) cVar3.a((fMin - f9) / f13)) * f13) + f9;
            }
            this.f6572k[0].d(dA, this.f6580s);
            y3.b bVar = this.f6573l;
            if (bVar != null) {
                double[] dArr = this.f6580s;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            int i9 = i8 * 2;
            this.f6568g.g(dA, this.f6579r, this.f6580s, fArr, i9);
            if (cVar != null) {
                fArr[i9] = fArr[i9] + cVar.a(fMin);
            } else if (dVar != null) {
                fArr[i9] = fArr[i9] + dVar.a(fMin);
            }
            if (cVar2 != null) {
                int i10 = i9 + 1;
                fArr[i10] = fArr[i10] + cVar2.a(fMin);
            } else if (dVar2 != null) {
                int i11 = i9 + 1;
                fArr[i11] = fArr[i11] + dVar2.a(fMin);
            }
            i8++;
            i7 = i6;
            f6 = 1.0f;
        }
    }

    void e(float f6, float[] fArr, int i6) {
        this.f6572k[0].d(g(f6, null), this.f6580s);
        this.f6568g.m(this.f6579r, this.f6580s, fArr, i6);
    }

    void f(boolean z6) {
        if (!"button".equals(androidx.constraintlayout.motion.widget.a.d(this.f6563b)) || this.E == null) {
            return;
        }
        int i6 = 0;
        while (true) {
            k[] kVarArr = this.E;
            if (i6 >= kVarArr.length) {
                return;
            }
            kVarArr[i6].u(z6 ? -100.0f : 100.0f, this.f6563b);
            i6++;
        }
    }

    public int h() {
        return this.f6568g.f6601l;
    }

    public void i(double d7, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f6572k[0].d(d7, dArr);
        this.f6572k[0].f(d7, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f6568g.h(d7, this.f6579r, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.f6577p;
    }

    public float k() {
        return this.f6578q;
    }

    void l(float f6, float f7, float f8, float[] fArr) {
        double[] dArr;
        float fG = g(f6, this.f6587z);
        y3.b[] bVarArr = this.f6572k;
        int i6 = 0;
        if (bVarArr == null) {
            o oVar = this.f6569h;
            float f9 = oVar.f6594e;
            o oVar2 = this.f6568g;
            float f10 = f9 - oVar2.f6594e;
            float f11 = oVar.f6595f - oVar2.f6595f;
            float f12 = (oVar.f6596g - oVar2.f6596g) + f10;
            float f13 = (oVar.f6597h - oVar2.f6597h) + f11;
            fArr[0] = (f10 * (1.0f - f7)) + (f12 * f7);
            fArr[1] = (f11 * (1.0f - f8)) + (f13 * f8);
            return;
        }
        double d7 = fG;
        bVarArr[0].f(d7, this.f6581t);
        this.f6572k[0].d(d7, this.f6580s);
        float f14 = this.f6587z[0];
        while (true) {
            dArr = this.f6581t;
            if (i6 >= dArr.length) {
                break;
            }
            dArr[i6] = dArr[i6] * ((double) f14);
            i6++;
        }
        y3.b bVar = this.f6573l;
        if (bVar == null) {
            this.f6568g.t(f7, f8, fArr, this.f6579r, dArr, this.f6580s);
            return;
        }
        double[] dArr2 = this.f6580s;
        if (dArr2.length > 0) {
            bVar.d(d7, dArr2);
            this.f6573l.f(d7, this.f6581t);
            this.f6568g.t(f7, f8, fArr, this.f6579r, this.f6581t, this.f6580s);
        }
    }

    public int m() {
        int iMax = this.f6568g.f6591b;
        Iterator<o> it = this.f6586y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f6591b);
        }
        return Math.max(iMax, this.f6569h.f6591b);
    }

    public float n() {
        return this.f6569h.f6594e;
    }

    public float o() {
        return this.f6569h.f6595f;
    }

    o q(int i6) {
        return this.f6586y.get(i6);
    }

    public View s() {
        return this.f6563b;
    }

    public String toString() {
        return " start: x: " + this.f6568g.f6594e + " y: " + this.f6568g.f6595f + " end: x: " + this.f6569h.f6594e + " y: " + this.f6569h.f6595f;
    }

    boolean u(View view, float f6, long j6, y3.d dVar) {
        c4.f.d dVar2;
        boolean zJ;
        View view2;
        View view3;
        float f7;
        double d7;
        View view4 = view;
        float fG = g(f6, null);
        int i6 = this.I;
        if (i6 != d.f6435f) {
            float f8 = 1.0f / i6;
            float fFloor = ((float) Math.floor(fG / f8)) * f8;
            float f9 = (fG % f8) / f8;
            if (!Float.isNaN(this.J)) {
                f9 = (f9 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fG = ((interpolator != null ? interpolator.getInterpolation(f9) : ((double) f9) > 0.5d ? 1.0f : 0.0f) * f8) + fFloor;
        }
        HashMap<String, c4.d> map = this.C;
        if (map != null) {
            Iterator<c4.d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().g(view4, fG);
            }
        }
        HashMap<String, c4.f> map2 = this.B;
        if (map2 != null) {
            c4.f.d dVar3 = null;
            boolean zI = false;
            for (c4.f fVar : map2.values()) {
                if (fVar instanceof c4.f.d) {
                    dVar3 = (c4.f.d) fVar;
                } else {
                    zI |= fVar.i(view4, fG, j6, dVar);
                    view4 = view;
                }
            }
            zJ = zI;
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            zJ = false;
        }
        y3.b[] bVarArr = this.f6572k;
        if (bVarArr != null) {
            double d8 = fG;
            bVarArr[0].d(d8, this.f6580s);
            this.f6572k[0].f(d8, this.f6581t);
            y3.b bVar = this.f6573l;
            if (bVar != null) {
                double[] dArr = this.f6580s;
                if (dArr.length > 0) {
                    bVar.d(d8, dArr);
                    this.f6573l.f(d8, this.f6581t);
                }
            }
            if (this.L) {
                view3 = view;
                f7 = 0.0f;
                d7 = d8;
            } else {
                float f10 = fG;
                d7 = d8;
                f7 = 0.0f;
                this.f6568g.u(f10, view, this.f6579r, this.f6580s, this.f6581t, null, this.f6565d);
                fG = f10;
                view3 = view;
                this.f6565d = false;
            }
            if (this.G != d.f6435f) {
                if (this.H == null) {
                    this.H = ((View) view3.getParent()).findViewById(this.G);
                }
                View view5 = this.H;
                if (view5 != null) {
                    float top = (view5.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap<String, c4.d> map3 = this.C;
            if (map3 != null) {
                for (c4.d dVar4 : map3.values()) {
                    if (dVar4 instanceof c4.d.C0154d) {
                        double[] dArr2 = this.f6581t;
                        if (dArr2.length > 1) {
                            ((c4.d.C0154d) dVar4).h(view3, fG, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar2 != null) {
                double[] dArr3 = this.f6581t;
                view2 = view;
                float f11 = fG;
                fG = f11;
                zJ |= dVar2.j(view2, dVar, f11, j6, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i7 = 1;
            while (true) {
                y3.b[] bVarArr2 = this.f6572k;
                if (i7 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i7].e(d7, this.f6585x);
                c4.a.b(this.f6568g.f6604o.get(this.f6582u[i7 - 1]), view2, this.f6585x);
                i7++;
            }
            l lVar = this.f6570i;
            if (lVar.f6537b == 0) {
                if (fG <= f7) {
                    view2.setVisibility(lVar.f6538c);
                } else if (fG >= 1065353216) {
                    view2.setVisibility(this.f6571j.f6538c);
                } else if (this.f6571j.f6538c != lVar.f6538c) {
                    view2.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i8 = 0;
                while (true) {
                    k[] kVarArr = this.E;
                    if (i8 >= kVarArr.length) {
                        break;
                    }
                    kVarArr[i8].u(fG, view2);
                    i8++;
                }
            }
        } else {
            view2 = view;
            o oVar = this.f6568g;
            float f12 = oVar.f6594e;
            o oVar2 = this.f6569h;
            float f13 = f12 + ((oVar2.f6594e - f12) * fG);
            float f14 = oVar.f6595f;
            float f15 = f14 + ((oVar2.f6595f - f14) * fG);
            float f16 = oVar.f6596g;
            float f17 = oVar2.f6596g;
            float f18 = oVar.f6597h;
            float f19 = oVar2.f6597h;
            float f20 = f13 + 0.5f;
            int i9 = (int) f20;
            float f21 = f15 + 0.5f;
            int i10 = (int) f21;
            int i11 = (int) (f20 + ((f17 - f16) * fG) + f16);
            int i12 = (int) (f21 + ((f19 - f18) * fG) + f18);
            int i13 = i11 - i9;
            int i14 = i12 - i10;
            if (f17 != f16 || f19 != f18 || this.f6565d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(i14, 1073741824));
                this.f6565d = false;
            }
            view2.layout(i9, i10, i11, i12);
        }
        HashMap<String, c4.c> map4 = this.D;
        if (map4 != null) {
            for (c4.c cVar : map4.values()) {
                if (cVar instanceof c4.c.d) {
                    double[] dArr4 = this.f6581t;
                    ((c4.c.d) cVar).j(view2, fG, dArr4[0], dArr4[1]);
                } else {
                    cVar.i(view2, fG);
                }
            }
        }
        return zJ;
    }

    public void w() {
        this.f6565d = true;
    }

    void x(Rect rect, Rect rect2, int i6, int i7, int i8) {
        if (i6 == 1) {
            int i9 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i8 - ((i9 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i6 == 2) {
            int i10 = rect.left + rect.right;
            rect2.left = i7 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i10 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i6 == 3) {
            int i11 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i11 / 2);
            rect2.top = i8 - ((i11 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i6 != 4) {
            return;
        }
        int i12 = rect.left + rect.right;
        rect2.left = i7 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i12 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    void y(View view) {
        o oVar = this.f6568g;
        oVar.f6592c = 0.0f;
        oVar.f6593d = 0.0f;
        this.L = true;
        oVar.s(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f6569h.s(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f6570i.m(view);
        this.f6571j.m(view);
    }

    void z(Rect rect, androidx.constraintlayout.widget.c cVar, int i6, int i7) {
        m mVar;
        int i8 = cVar.f6841d;
        if (i8 != 0) {
            mVar = this;
            mVar.x(rect, this.f6562a, i8, i6, i7);
            rect = mVar.f6562a;
        } else {
            mVar = this;
        }
        o oVar = mVar.f6569h;
        oVar.f6592c = 1.0f;
        oVar.f6593d = 1.0f;
        mVar.v(oVar);
        mVar.f6569h.s(rect.left, rect.top, rect.width(), rect.height());
        mVar.f6569h.b(cVar.E(mVar.f6564c));
        mVar.f6571j.l(rect, cVar, i8, mVar.f6564c);
    }
}
