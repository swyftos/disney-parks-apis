package p082q2;

import A2.g;
import B2.c;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p087r2.a;
import p097t2.e;
import p106v2.j;
import p106v2.q;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o implements a.b, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.a f19506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, PointF> f19507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, PointF> f19508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<?, Float> f19509h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19511j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19502a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f19503b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f19510i = new b();

    public o(com.airbnb.lottie.a aVar, p110w2.a aVar2, j jVar) {
        this.f19504c = jVar.c();
        this.f19505d = jVar.f();
        this.f19506e = aVar;
        a<PointF, PointF> aVarA = jVar.d().a();
        this.f19507f = aVarA;
        a<PointF, PointF> aVarA2 = jVar.e().a();
        this.f19508g = aVarA2;
        a<Float, Float> aVarA3 = jVar.b().a();
        this.f19509h = aVarA3;
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVar2.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    private void f() {
        this.f19511j = false;
        this.f19506e.invalidateSelf();
    }

    @Override // r2.a.b
    public void a() {
        f();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            c cVar = list.get(i5);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f19510i.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        if (t5 == p072o2.j.f19202j) {
            this.f19508g.n(cVar);
        } else if (t5 == p072o2.j.f19204l) {
            this.f19507f.n(cVar);
        } else if (t5 == p072o2.j.f19203k) {
            this.f19509h.n(cVar);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19504c;
    }

    @Override // p082q2.m
    public Path getPath() {
        if (this.f19511j) {
            return this.f19502a;
        }
        this.f19502a.reset();
        if (this.f19505d) {
            this.f19511j = true;
            return this.f19502a;
        }
        PointF pointFH = this.f19508g.h();
        float f5 = pointFH.x / 2.0f;
        float f6 = pointFH.y / 2.0f;
        a<?, Float> aVar = this.f19509h;
        float fP = aVar == null ? 0.0f : ((p087r2.c) aVar).p();
        float fMin = Math.min(f5, f6);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointFH2 = this.f19507f.h();
        this.f19502a.moveTo(pointFH2.x + f5, (pointFH2.y - f6) + fP);
        this.f19502a.lineTo(pointFH2.x + f5, (pointFH2.y + f6) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.f19503b;
            float f7 = pointFH2.x;
            float f8 = fP * 2.0f;
            float f9 = pointFH2.y;
            rectF.set((f7 + f5) - f8, (f9 + f6) - f8, f7 + f5, f9 + f6);
            this.f19502a.arcTo(this.f19503b, 0.0f, 90.0f, false);
        }
        this.f19502a.lineTo((pointFH2.x - f5) + fP, pointFH2.y + f6);
        if (fP > 0.0f) {
            RectF rectF2 = this.f19503b;
            float f10 = pointFH2.x;
            float f11 = pointFH2.y;
            float f12 = fP * 2.0f;
            rectF2.set(f10 - f5, (f11 + f6) - f12, (f10 - f5) + f12, f11 + f6);
            this.f19502a.arcTo(this.f19503b, 90.0f, 90.0f, false);
        }
        this.f19502a.lineTo(pointFH2.x - f5, (pointFH2.y - f6) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.f19503b;
            float f13 = pointFH2.x;
            float f14 = pointFH2.y;
            float f15 = fP * 2.0f;
            rectF3.set(f13 - f5, f14 - f6, (f13 - f5) + f15, (f14 - f6) + f15);
            this.f19502a.arcTo(this.f19503b, 180.0f, 90.0f, false);
        }
        this.f19502a.lineTo((pointFH2.x + f5) - fP, pointFH2.y - f6);
        if (fP > 0.0f) {
            RectF rectF4 = this.f19503b;
            float f16 = pointFH2.x;
            float f17 = fP * 2.0f;
            float f18 = pointFH2.y;
            rectF4.set((f16 + f5) - f17, f18 - f6, f16 + f5, (f18 - f6) + f17);
            this.f19502a.arcTo(this.f19503b, 270.0f, 90.0f, false);
        }
        this.f19502a.close();
        this.f19510i.b(this.f19502a);
        this.f19511j = true;
        return this.f19502a;
    }
}
