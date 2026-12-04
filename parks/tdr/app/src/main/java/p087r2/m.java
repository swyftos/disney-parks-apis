package p087r2;

import B2.a;
import B2.c;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f19717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f19718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f19719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Float, Float> f19720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected c<Float> f19721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected c<Float> f19722n;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f19717i = new PointF();
        this.f19718j = new PointF();
        this.f19719k = aVar;
        this.f19720l = aVar2;
        m(f());
    }

    @Override // p087r2.a
    public void m(float f5) {
        this.f19719k.m(f5);
        this.f19720l.m(f5);
        this.f19717i.set(this.f19719k.h().floatValue(), this.f19720l.h().floatValue());
        for (int i5 = 0; i5 < this.f19689a.size(); i5++) {
            this.f19689a.get(i5).a();
        }
    }

    @Override // p087r2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p087r2.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(a<PointF> aVar, float f5) {
        float f6;
        Float fB;
        a<Float> aVarB;
        a<Float> aVarB2;
        Float fB2 = null;
        if (this.f19721m == null || (aVarB2 = this.f19719k.b()) == null) {
            f6 = f5;
            fB = null;
        } else {
            float fD = this.f19719k.d();
            Float f7 = aVarB2.f216h;
            c<Float> cVar = this.f19721m;
            float f8 = aVarB2.f215g;
            f6 = f5;
            fB = cVar.b(f8, f7 == null ? f8 : f7.floatValue(), aVarB2.f210b, aVarB2.f211c, f5, f5, fD);
        }
        if (this.f19722n != null && (aVarB = this.f19720l.b()) != null) {
            float fD2 = this.f19720l.d();
            Float f9 = aVarB.f216h;
            c<Float> cVar2 = this.f19722n;
            float f10 = aVarB.f215g;
            fB2 = cVar2.b(f10, f9 == null ? f10 : f9.floatValue(), aVarB.f210b, aVarB.f211c, f6, f6, fD2);
        }
        if (fB == null) {
            this.f19718j.set(this.f19717i.x, 0.0f);
        } else {
            this.f19718j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f19718j;
            pointF.set(pointF.x, this.f19717i.y);
        } else {
            PointF pointF2 = this.f19718j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f19718j;
    }

    public void r(c<Float> cVar) {
        c<Float> cVar2 = this.f19721m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f19721m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void s(c<Float> cVar) {
        c<Float> cVar2 = this.f19722n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f19722n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
