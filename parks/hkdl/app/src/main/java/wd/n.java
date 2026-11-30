package wd;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class n implements m, xd.a.b, k {
    private final String e;
    private final com.airbnb.lottie.p f;
    private final de.k.a g;
    private final boolean h;
    private final boolean i;
    private final xd.a<?, Float> j;
    private final xd.a<?, PointF> k;
    private final xd.a<?, Float> l;
    private final xd.a<?, Float> m;
    private final xd.a<?, Float> n;
    private final xd.a<?, Float> o;
    private final xd.a<?, Float> p;
    private boolean r;
    private final Path a = new Path();
    private final Path b = new Path();
    private final PathMeasure c = new PathMeasure();
    private final float[] d = new float[2];
    private final b q = new b();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[de.k.a.values().length];
            a = iArr;
            try {
                iArr[de.k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[de.k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.p pVar, ee.b bVar, de.k kVar) {
        this.f = pVar;
        this.e = kVar.d();
        de.k.a aVarJ = kVar.j();
        this.g = aVarJ;
        this.h = kVar.k();
        this.i = kVar.l();
        xd.d dVarJ = kVar.g().j();
        this.j = dVarJ;
        xd.a<PointF, PointF> aVarJ2 = kVar.h().j();
        this.k = aVarJ2;
        xd.d dVarJ2 = kVar.i().j();
        this.l = dVarJ2;
        xd.d dVarJ3 = kVar.e().j();
        this.n = dVarJ3;
        xd.d dVarJ4 = kVar.f().j();
        this.p = dVarJ4;
        de.k.a aVar = de.k.a.STAR;
        if (aVarJ == aVar) {
            this.m = kVar.b().j();
            this.o = kVar.c().j();
        } else {
            this.m = null;
            this.o = null;
        }
        bVar.j(dVarJ);
        bVar.j(aVarJ2);
        bVar.j(dVarJ2);
        bVar.j(dVarJ3);
        bVar.j(dVarJ4);
        if (aVarJ == aVar) {
            bVar.j(this.m);
            bVar.j(this.o);
        }
        dVarJ.a(this);
        aVarJ2.a(this);
        dVarJ2.a(this);
        dVarJ3.a(this);
        dVarJ4.a(this);
        if (aVarJ == aVar) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    private void c() {
        double d;
        float f;
        float f2;
        float f3;
        int iFloor = (int) Math.floor(this.j.h().floatValue());
        xd.a<?, Float> aVar = this.l;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = this.p.h().floatValue() / 100.0f;
        float fFloatValue2 = this.n.h().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.a.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double dCeil = Math.ceil(d2);
        double d5 = radians + d4;
        int i = 0;
        while (true) {
            double d6 = i;
            if (d6 >= dCeil) {
                PointF pointFH = this.k.h();
                this.a.offset(pointFH.x, pointFH.y);
                this.a.close();
                return;
            }
            float fCos2 = (float) (d3 * Math.cos(d5));
            float fSin2 = (float) (Math.sin(d5) * d3);
            if (fFloatValue != 0.0f) {
                d = dCeil;
                f = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f4 = fFloatValue2 * f * 0.25f;
                float f5 = f4 * fCos3;
                float f6 = f4 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan3)) * f4;
                float fSin4 = f4 * ((float) Math.sin(dAtan3));
                if (d6 == d - 1.0d) {
                    this.b.reset();
                    this.b.moveTo(fCos, fSin);
                    float f7 = fCos - f5;
                    float f8 = fSin - f6;
                    float f9 = fCos2 + fCos4;
                    float f10 = fSin2 + fSin4;
                    f2 = fCos2;
                    f3 = fSin2;
                    this.b.cubicTo(f7, f8, f9, f10, f2, f3);
                    this.c.setPath(this.b, false);
                    PathMeasure pathMeasure = this.c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.d, null);
                    Path path = this.a;
                    float[] fArr = this.d;
                    path.cubicTo(f7, f8, f9, f10, fArr[0], fArr[1]);
                } else {
                    f2 = fCos2;
                    f3 = fSin2;
                    this.a.cubicTo(fCos - f5, fSin - f6, f2 + fCos4, f3 + fSin4, f2, f3);
                }
                fCos = f2;
                fSin = f3;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d = dCeil;
                f = fFloatValue;
                if (d6 != d - 1.0d) {
                    this.a.lineTo(fCos, fSin);
                }
                i++;
                dCeil = d;
                fFloatValue = f;
            }
            d5 += d4;
            i++;
            dCeil = d;
            fFloatValue = f;
        }
    }

    private void j() {
        float f;
        float f2;
        float fCos;
        float fSin;
        float f3;
        double d;
        float f4;
        float f5;
        float f6;
        float fFloatValue = this.j.h().floatValue();
        xd.a<?, Float> aVar = this.l;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f7 = (float) (6.283185307179586d / d2);
        if (this.i) {
            f7 *= -1.0f;
        }
        float f8 = f7 / 2.0f;
        float f9 = fFloatValue - ((int) fFloatValue);
        if (f9 != 0.0f) {
            radians += (double) ((1.0f - f9) * f8);
        }
        float fFloatValue2 = this.n.h().floatValue();
        float fFloatValue3 = this.m.h().floatValue();
        xd.a<?, Float> aVar2 = this.o;
        float fFloatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        xd.a<?, Float> aVar3 = this.p;
        float fFloatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (f9 != 0.0f) {
            f4 = ((fFloatValue2 - fFloatValue3) * f9) + fFloatValue3;
            f2 = 0.0f;
            double d3 = f4;
            f = 2.0f;
            float fCos2 = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.a.moveTo(fCos2, fSin);
            d = radians + ((double) ((f7 * f9) / 2.0f));
            fCos = fCos2;
            f3 = f8;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            double d4 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d4);
            fSin = (float) (d4 * Math.sin(radians));
            this.a.moveTo(fCos, fSin);
            f3 = f8;
            d = radians + ((double) f3);
            f4 = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        boolean z = false;
        double d5 = d;
        float f10 = fSin;
        float f11 = fCos;
        double d6 = d5;
        while (true) {
            double d7 = i;
            if (d7 >= dCeil) {
                PointF pointFH = this.k.h();
                this.a.offset(pointFH.x, pointFH.y);
                this.a.close();
                return;
            }
            float f12 = z ? fFloatValue2 : fFloatValue3;
            float f13 = (f4 == f2 || d7 != dCeil - 2.0d) ? f3 : (f7 * f9) / f;
            double d8 = (f4 == f2 || d7 != dCeil - 1.0d) ? f12 : f4;
            float fCos3 = (float) (d8 * Math.cos(d6));
            float f14 = f7;
            float fSin2 = (float) (d8 * Math.sin(d6));
            if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                this.a.lineTo(fCos3, fSin2);
                f6 = fCos3;
                f5 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f10, f11) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f15 = f11;
                float f16 = f10;
                f5 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f17 = z ? fFloatValue4 : fFloatValue5;
                float f18 = z ? fFloatValue5 : fFloatValue4;
                float f19 = (z ? fFloatValue3 : fFloatValue2) * f17 * 0.47829f;
                float f20 = fCos4 * f19;
                float f21 = f19 * fSin3;
                float f22 = (z ? fFloatValue2 : fFloatValue3) * f18 * 0.47829f;
                float f23 = fCos5 * f22;
                float f24 = f22 * fSin4;
                if (f9 != 0.0f) {
                    if (i == 0) {
                        f20 *= f9;
                        f21 *= f9;
                    } else if (d7 == dCeil - 1.0d) {
                        f23 *= f9;
                        f24 *= f9;
                    }
                }
                f6 = fCos3;
                this.a.cubicTo(f15 - f20, f16 - f21, fCos3 + f23, f5 + f24, f6, f5);
            }
            d6 += (double) f13;
            z = !z;
            i++;
            f3 = f3;
            f11 = f6;
            f10 = f5;
            f7 = f14;
        }
    }

    private void k() {
        this.r = false;
        this.f.invalidateSelf();
    }

    @Override // xd.a.b
    public void d() {
        k();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == de.t.a.SIMULTANEOUSLY) {
                    this.q.a(uVar);
                    uVar.c(this);
                }
            }
        }
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
    }

    @Override // wd.c
    public String getName() {
        return this.e;
    }

    @Override // wd.m
    public Path getPath() {
        if (this.r) {
            return this.a;
        }
        this.a.reset();
        if (this.h) {
            this.r = true;
            return this.a;
        }
        int i = a.a[this.g.ordinal()];
        if (i == 1) {
            j();
        } else if (i == 2) {
            c();
        }
        this.a.close();
        this.q.b(this.a);
        this.r = true;
        return this.a;
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        xd.a<?, Float> aVar;
        xd.a<?, Float> aVar2;
        if (t == e0.w) {
            this.j.o(cVar);
            return;
        }
        if (t == e0.x) {
            this.l.o(cVar);
            return;
        }
        if (t == e0.n) {
            this.k.o(cVar);
            return;
        }
        if (t == e0.y && (aVar2 = this.m) != null) {
            aVar2.o(cVar);
            return;
        }
        if (t == e0.z) {
            this.n.o(cVar);
            return;
        }
        if (t == e0.A && (aVar = this.o) != null) {
            aVar.o(cVar);
        } else if (t == e0.B) {
            this.p.o(cVar);
        }
    }
}
