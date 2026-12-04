package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MotionController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f7882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f7883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f7884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f7885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f7886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private V.a[] f7887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private V.a f7888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f7889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f7890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f7891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double[] f7892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double[] f7893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String[] f7894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f7895n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<k> f7896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HashMap<String, Z.d> f7897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HashMap<String, Z.c> f7898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashMap<String, Z.b> f7899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e[] f7900s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f7902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f7903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f7904w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Interpolator f7905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f7906y;

    private float a(float f5, float[] fArr) {
        float f6 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f7 = this.f7890i;
            if (f7 != 1.0d) {
                float f8 = this.f7889h;
                if (f5 < f8) {
                    f5 = 0.0f;
                }
                if (f5 > f8 && f5 < 1.0d) {
                    f5 = Math.min((f5 - f8) * f7, 1.0f);
                }
            }
        }
        V.b bVar = this.f7883b.f7974a;
        float f9 = Float.NaN;
        for (k kVar : this.f7896o) {
            V.b bVar2 = kVar.f7974a;
            if (bVar2 != null) {
                float f10 = kVar.f7976c;
                if (f10 < f5) {
                    bVar = bVar2;
                    f6 = f10;
                } else if (Float.isNaN(f9)) {
                    f9 = kVar.f7976c;
                }
            }
        }
        if (bVar == null) {
            return f5;
        }
        float f11 = (Float.isNaN(f9) ? 1.0f : f9) - f6;
        double d5 = (f5 - f6) / f11;
        float fA = (((float) bVar.a(d5)) * f11) + f6;
        if (fArr != null) {
            fArr[0] = (float) bVar.b(d5);
        }
        return fA;
    }

    public void b(double d5, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f7887f[0].b(d5, dArr);
        this.f7887f[0].d(d5, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f7883b.b(d5, this.f7891j, dArr, fArr, dArr2, fArr2);
    }

    boolean c(View view, float f5, long j5, V.c cVar) {
        Z.d.a aVar;
        boolean zC;
        View view2;
        View view3;
        float f6;
        double d5;
        View view4 = view;
        float fA = a(f5, null);
        int i5 = this.f7903v;
        if (i5 != d.f7879a) {
            float f7 = 1.0f / i5;
            float fFloor = ((float) Math.floor(fA / f7)) * f7;
            float f8 = (fA % f7) / f7;
            if (!Float.isNaN(this.f7904w)) {
                f8 = (f8 + this.f7904w) % 1.0f;
            }
            Interpolator interpolator = this.f7905x;
            fA = ((interpolator != null ? interpolator.getInterpolation(f8) : ((double) f8) > 0.5d ? 1.0f : 0.0f) * f7) + fFloor;
        }
        HashMap<String, Z.c> map = this.f7898q;
        if (map != null) {
            Iterator<Z.c> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().b(view4, fA);
            }
        }
        HashMap<String, Z.d> map2 = this.f7897p;
        if (map2 != null) {
            Z.d.a aVar2 = null;
            boolean zB = false;
            for (Z.d dVar : map2.values()) {
                if (dVar instanceof Z.d.a) {
                    aVar2 = (Z.d.a) dVar;
                } else {
                    zB |= dVar.b(view4, fA, j5, cVar);
                    view4 = view;
                }
            }
            zC = zB;
            aVar = aVar2;
        } else {
            aVar = null;
            zC = false;
        }
        V.a[] aVarArr = this.f7887f;
        if (aVarArr != null) {
            double d6 = fA;
            aVarArr[0].b(d6, this.f7892k);
            this.f7887f[0].d(d6, this.f7893l);
            if (this.f7906y) {
                view3 = view;
                f6 = 0.0f;
                d5 = d6;
            } else {
                float f9 = fA;
                d5 = d6;
                f6 = 0.0f;
                this.f7883b.g(f9, view, this.f7891j, this.f7892k, this.f7893l, null, this.f7882a);
                fA = f9;
                view3 = view;
                this.f7882a = false;
            }
            if (this.f7901t != d.f7879a) {
                if (this.f7902u == null) {
                    this.f7902u = ((View) view3.getParent()).findViewById(this.f7901t);
                }
                View view5 = this.f7902u;
                if (view5 != null) {
                    float top = (view5.getTop() + this.f7902u.getBottom()) / 2.0f;
                    float left = (this.f7902u.getLeft() + this.f7902u.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap<String, Z.c> map3 = this.f7898q;
            if (map3 != null) {
                for (Z.c cVar2 : map3.values()) {
                    if (cVar2 instanceof Z.c.a) {
                        double[] dArr = this.f7893l;
                        if (dArr.length > 1) {
                            ((Z.c.a) cVar2).c(view3, fA, dArr[0], dArr[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (aVar != null) {
                double[] dArr2 = this.f7893l;
                view2 = view;
                float f10 = fA;
                fA = f10;
                zC |= aVar.c(view2, cVar, f10, j5, dArr2[0], dArr2[1]);
            } else {
                view2 = view;
            }
            int i6 = 1;
            while (true) {
                V.a[] aVarArr2 = this.f7887f;
                if (i6 >= aVarArr2.length) {
                    break;
                }
                aVarArr2[i6].c(d5, this.f7895n);
                Z.a.b(this.f7883b.f7988o.get(this.f7894m[i6 - 1]), view2, this.f7895n);
                i6++;
            }
            f fVar = this.f7885d;
            if (fVar.f7880a == 0) {
                if (fA <= f6) {
                    view2.setVisibility(fVar.f7881b);
                } else if (fA >= 1065353216) {
                    view2.setVisibility(this.f7886e.f7881b);
                } else if (this.f7886e.f7881b != fVar.f7881b) {
                    view2.setVisibility(0);
                }
            }
            if (this.f7900s != null) {
                int i7 = 0;
                while (true) {
                    e[] eVarArr = this.f7900s;
                    if (i7 >= eVarArr.length) {
                        break;
                    }
                    eVarArr[i7].a(fA, view2);
                    i7++;
                }
            }
        } else {
            view2 = view;
            k kVar = this.f7883b;
            float f11 = kVar.f7978e;
            k kVar2 = this.f7884c;
            float f12 = f11 + ((kVar2.f7978e - f11) * fA);
            float f13 = kVar.f7979f;
            float f14 = f13 + ((kVar2.f7979f - f13) * fA);
            float f15 = kVar.f7980g;
            float f16 = kVar2.f7980g;
            float f17 = kVar.f7981h;
            float f18 = kVar2.f7981h;
            float f19 = f12 + 0.5f;
            int i8 = (int) f19;
            float f20 = f14 + 0.5f;
            int i9 = (int) f20;
            int i10 = (int) (f19 + ((f16 - f15) * fA) + f15);
            int i11 = (int) (f20 + ((f18 - f17) * fA) + f17);
            int i12 = i10 - i8;
            int i13 = i11 - i9;
            if (f16 != f15 || f18 != f17 || this.f7882a) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                this.f7882a = false;
            }
            view2.layout(i8, i9, i10, i11);
        }
        HashMap<String, Z.b> map4 = this.f7899r;
        if (map4 != null) {
            for (Z.b bVar : map4.values()) {
                if (bVar instanceof Z.b.a) {
                    double[] dArr3 = this.f7893l;
                    ((Z.b.a) bVar).c(view2, fA, dArr3[0], dArr3[1]);
                } else {
                    bVar.b(view2, fA);
                }
            }
        }
        return zC;
    }

    public String toString() {
        return " start: x: " + this.f7883b.f7978e + " y: " + this.f7883b.f7979f + " end: x: " + this.f7884c.f7978e + " y: " + this.f7884c.f7979f;
    }
}
