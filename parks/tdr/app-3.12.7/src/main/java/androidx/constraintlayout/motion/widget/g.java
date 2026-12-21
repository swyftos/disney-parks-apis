package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MotionController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f17234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f17235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f17236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f17237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f17238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private V.a[] f17239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private V.a f17240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f17243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double[] f17244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double[] f17245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String[] f17246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f17247n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<k> f17248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HashMap<String, Z.d> f17249p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HashMap<String, Z.c> f17250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashMap<String, Z.b> f17251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e[] f17252s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17253t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f17254u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17255v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f17256w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Interpolator f17257x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17258y;

    private float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f17242i;
            if (f12 != 1.0d) {
                float f13 = this.f17241h;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        V.b bVar = this.f17235b.f17326a;
        float f14 = Float.NaN;
        for (k kVar : this.f17248o) {
            V.b bVar2 = kVar.f17326a;
            if (bVar2 != null) {
                float f15 = kVar.f17328c;
                if (f15 < f10) {
                    bVar = bVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = kVar.f17328c;
                }
            }
        }
        if (bVar == null) {
            return f10;
        }
        float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
        double d10 = (f10 - f11) / f16;
        float fA = (((float) bVar.a(d10)) * f16) + f11;
        if (fArr != null) {
            fArr[0] = (float) bVar.b(d10);
        }
        return fA;
    }

    public void b(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f17239f[0].b(d10, dArr);
        this.f17239f[0].d(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f17235b.b(d10, this.f17243j, dArr, fArr, dArr2, fArr2);
    }

    boolean c(View view, float f10, long j10, V.c cVar) {
        Z.d.a aVar;
        boolean zC;
        View view2;
        View view3;
        float f11;
        double d10;
        View view4 = view;
        float fA = a(f10, null);
        int i10 = this.f17255v;
        if (i10 != d.f17231a) {
            float f12 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fA / f12)) * f12;
            float f13 = (fA % f12) / f12;
            if (!Float.isNaN(this.f17256w)) {
                f13 = (f13 + this.f17256w) % 1.0f;
            }
            Interpolator interpolator = this.f17257x;
            fA = ((interpolator != null ? interpolator.getInterpolation(f13) : ((double) f13) > 0.5d ? 1.0f : 0.0f) * f12) + fFloor;
        }
        HashMap<String, Z.c> map = this.f17250q;
        if (map != null) {
            Iterator<Z.c> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().b(view4, fA);
            }
        }
        HashMap<String, Z.d> map2 = this.f17249p;
        if (map2 != null) {
            Z.d.a aVar2 = null;
            boolean zB = false;
            for (Z.d dVar : map2.values()) {
                if (dVar instanceof Z.d.a) {
                    aVar2 = (Z.d.a) dVar;
                } else {
                    zB |= dVar.b(view4, fA, j10, cVar);
                    view4 = view;
                }
            }
            zC = zB;
            aVar = aVar2;
        } else {
            aVar = null;
            zC = false;
        }
        V.a[] aVarArr = this.f17239f;
        if (aVarArr != null) {
            double d11 = fA;
            aVarArr[0].b(d11, this.f17244k);
            this.f17239f[0].d(d11, this.f17245l);
            if (this.f17258y) {
                view3 = view;
                f11 = 0.0f;
                d10 = d11;
            } else {
                float f14 = fA;
                d10 = d11;
                f11 = 0.0f;
                this.f17235b.g(f14, view, this.f17243j, this.f17244k, this.f17245l, null, this.f17234a);
                fA = f14;
                view3 = view;
                this.f17234a = false;
            }
            if (this.f17253t != d.f17231a) {
                if (this.f17254u == null) {
                    this.f17254u = ((View) view3.getParent()).findViewById(this.f17253t);
                }
                View view5 = this.f17254u;
                if (view5 != null) {
                    float top = (view5.getTop() + this.f17254u.getBottom()) / 2.0f;
                    float left = (this.f17254u.getLeft() + this.f17254u.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap<String, Z.c> map3 = this.f17250q;
            if (map3 != null) {
                for (Z.c cVar2 : map3.values()) {
                    if (cVar2 instanceof Z.c.a) {
                        double[] dArr = this.f17245l;
                        if (dArr.length > 1) {
                            ((Z.c.a) cVar2).c(view3, fA, dArr[0], dArr[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (aVar != null) {
                double[] dArr2 = this.f17245l;
                view2 = view;
                float f15 = fA;
                fA = f15;
                zC |= aVar.c(view2, cVar, f15, j10, dArr2[0], dArr2[1]);
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                V.a[] aVarArr2 = this.f17239f;
                if (i11 >= aVarArr2.length) {
                    break;
                }
                aVarArr2[i11].c(d10, this.f17247n);
                Z.a.b(this.f17235b.f17340o.get(this.f17246m[i11 - 1]), view2, this.f17247n);
                i11++;
            }
            f fVar = this.f17237d;
            if (fVar.f17232a == 0) {
                if (fA <= f11) {
                    view2.setVisibility(fVar.f17233b);
                } else if (fA >= 1065353216) {
                    view2.setVisibility(this.f17238e.f17233b);
                } else if (this.f17238e.f17233b != fVar.f17233b) {
                    view2.setVisibility(0);
                }
            }
            if (this.f17252s != null) {
                int i12 = 0;
                while (true) {
                    e[] eVarArr = this.f17252s;
                    if (i12 >= eVarArr.length) {
                        break;
                    }
                    eVarArr[i12].a(fA, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            k kVar = this.f17235b;
            float f16 = kVar.f17330e;
            k kVar2 = this.f17236c;
            float f17 = f16 + ((kVar2.f17330e - f16) * fA);
            float f18 = kVar.f17331f;
            float f19 = f18 + ((kVar2.f17331f - f18) * fA);
            float f20 = kVar.f17332g;
            float f21 = kVar2.f17332g;
            float f22 = kVar.f17333h;
            float f23 = kVar2.f17333h;
            float f24 = f17 + 0.5f;
            int i13 = (int) f24;
            float f25 = f19 + 0.5f;
            int i14 = (int) f25;
            int i15 = (int) (f24 + ((f21 - f20) * fA) + f20);
            int i16 = (int) (f25 + ((f23 - f22) * fA) + f22);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f21 != f20 || f23 != f22 || this.f17234a) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                this.f17234a = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap<String, Z.b> map4 = this.f17251r;
        if (map4 != null) {
            for (Z.b bVar : map4.values()) {
                if (bVar instanceof Z.b.a) {
                    double[] dArr3 = this.f17245l;
                    ((Z.b.a) bVar).c(view2, fA, dArr3[0], dArr3[1]);
                } else {
                    bVar.b(view2, fA);
                }
            }
        }
        return zC;
    }

    public String toString() {
        return " start: x: " + this.f17235b.f17330e + " y: " + this.f17235b.f17331f + " end: x: " + this.f17236c.f17330e + " y: " + this.f17236c.f17331f;
    }
}
