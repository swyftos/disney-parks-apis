package p199p2;

import A2.c;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p212q2.a;
import p238s2.e;
import p264u2.j;
import p264u2.q;
import p329z2.g;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o implements a.b, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f49941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f49942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.a f49943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, PointF> f49944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, PointF> f49945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<?, Float> f49946h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f49948j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49939a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f49940b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f49947i = new b();

    public o(com.airbnb.lottie.a aVar, p277v2.a aVar2, j jVar) {
        this.f49941c = jVar.c();
        this.f49942d = jVar.f();
        this.f49943e = aVar;
        a<PointF, PointF> aVarA = jVar.d().a();
        this.f49944f = aVarA;
        a<PointF, PointF> aVarA2 = jVar.e().a();
        this.f49945g = aVarA2;
        a<Float, Float> aVarA3 = jVar.b().a();
        this.f49946h = aVarA3;
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVar2.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    private void f() {
        this.f49948j = false;
        this.f49943e.invalidateSelf();
    }

    @Override // q2.a.b
    public void a() {
        f();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f49947i.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == p173n2.j.f48796j) {
            this.f49945g.n(cVar);
        } else if (t10 == p173n2.j.f48798l) {
            this.f49944f.n(cVar);
        } else if (t10 == p173n2.j.f48797k) {
            this.f49946h.n(cVar);
        }
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49941c;
    }

    @Override // p199p2.m
    public Path getPath() {
        if (this.f49948j) {
            return this.f49939a;
        }
        this.f49939a.reset();
        if (this.f49942d) {
            this.f49948j = true;
            return this.f49939a;
        }
        PointF pointFH = this.f49945g.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        a<?, Float> aVar = this.f49946h;
        float fP = aVar == null ? 0.0f : ((p212q2.c) aVar).p();
        float fMin = Math.min(f10, f11);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointFH2 = this.f49944f.h();
        this.f49939a.moveTo(pointFH2.x + f10, (pointFH2.y - f11) + fP);
        this.f49939a.lineTo(pointFH2.x + f10, (pointFH2.y + f11) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.f49940b;
            float f12 = pointFH2.x;
            float f13 = fP * 2.0f;
            float f14 = pointFH2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f49939a.arcTo(this.f49940b, 0.0f, 90.0f, false);
        }
        this.f49939a.lineTo((pointFH2.x - f10) + fP, pointFH2.y + f11);
        if (fP > 0.0f) {
            RectF rectF2 = this.f49940b;
            float f15 = pointFH2.x;
            float f16 = pointFH2.y;
            float f17 = fP * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f49939a.arcTo(this.f49940b, 90.0f, 90.0f, false);
        }
        this.f49939a.lineTo(pointFH2.x - f10, (pointFH2.y - f11) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.f49940b;
            float f18 = pointFH2.x;
            float f19 = pointFH2.y;
            float f20 = fP * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f49939a.arcTo(this.f49940b, 180.0f, 90.0f, false);
        }
        this.f49939a.lineTo((pointFH2.x + f10) - fP, pointFH2.y - f11);
        if (fP > 0.0f) {
            RectF rectF4 = this.f49940b;
            float f21 = pointFH2.x;
            float f22 = fP * 2.0f;
            float f23 = pointFH2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f49939a.arcTo(this.f49940b, 270.0f, 90.0f, false);
        }
        this.f49939a.close();
        this.f49947i.b(this.f49939a);
        this.f49948j = true;
        return this.f49939a;
    }
}
