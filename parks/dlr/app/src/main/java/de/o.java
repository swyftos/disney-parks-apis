package de;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import be.e0;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class o implements ee.a.b, k, m {
    private final String c;
    private final boolean d;
    private final com.airbnb.lottie.p e;
    private final ee.a<?, PointF> f;
    private final ee.a<?, PointF> g;
    private final ee.a<?, Float> h;
    private boolean k;
    private final Path a = new Path();
    private final RectF b = new RectF();
    private final b i = new b();
    private ee.a<Float, Float> j = null;

    public o(com.airbnb.lottie.p pVar, le.b bVar, ke.l lVar) {
        this.c = lVar.c();
        this.d = lVar.f();
        this.e = pVar;
        ee.a<PointF, PointF> aVarA = lVar.d().a();
        this.f = aVarA;
        ee.a<PointF, PointF> aVarA2 = lVar.e().a();
        this.g = aVarA2;
        ee.d dVarA = lVar.b().a();
        this.h = dVarA;
        bVar.j(aVarA);
        bVar.j(aVarA2);
        bVar.j(dVarA);
        aVarA.a(this);
        aVarA2.a(this);
        dVarA.a(this);
    }

    private void f() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // ie.f
    public void c(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        pe.j.k(eVar, i, list, eVar2, this);
    }

    @Override // ee.a.b
    public void g() {
        f();
    }

    @Override // de.c
    public String getName() {
        return this.c;
    }

    @Override // de.m
    public Path getPath() {
        ee.a<Float, Float> aVar;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF pointFH = this.g.h();
        float f = pointFH.x / 2.0f;
        float f2 = pointFH.y / 2.0f;
        ee.a<?, Float> aVar2 = this.h;
        float fR = aVar2 == null ? 0.0f : ((ee.d) aVar2).r();
        if (fR == 0.0f && (aVar = this.j) != null) {
            fR = Math.min(aVar.h().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fR > fMin) {
            fR = fMin;
        }
        PointF pointFH2 = this.f.h();
        this.a.moveTo(pointFH2.x + f, (pointFH2.y - f2) + fR);
        this.a.lineTo(pointFH2.x + f, (pointFH2.y + f2) - fR);
        if (fR > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointFH2.x;
            float f4 = fR * 2.0f;
            float f5 = pointFH2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x - f) + fR, pointFH2.y + f2);
        if (fR > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointFH2.x;
            float f7 = pointFH2.y;
            float f8 = fR * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFH2.x - f, (pointFH2.y - f2) + fR);
        if (fR > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointFH2.x;
            float f10 = pointFH2.y;
            float f11 = fR * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x + f) - fR, pointFH2.y - f2);
        if (fR > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointFH2.x;
            float f13 = fR * 2.0f;
            float f14 = pointFH2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.k = true;
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // de.c
    public void h(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == ke.t.a.SIMULTANEOUSLY) {
                    this.i.a(uVar);
                    uVar.c(this);
                } else if (cVar instanceof q) {
                    this.j = ((q) cVar).i();
                }
            } else if (cVar instanceof q) {
                this.j = ((q) cVar).i();
            }
        }
    }

    @Override // ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        if (t == e0.l) {
            this.g.o(cVar);
        } else if (t == e0.n) {
            this.f.o(cVar);
        } else if (t == e0.m) {
            this.h.o(cVar);
        }
    }
}
