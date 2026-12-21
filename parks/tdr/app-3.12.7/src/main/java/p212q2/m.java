package p212q2;

import A2.a;
import A2.c;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f50314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f50315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f50316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Float, Float> f50317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected c<Float> f50318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected c<Float> f50319n;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f50314i = new PointF();
        this.f50315j = new PointF();
        this.f50316k = aVar;
        this.f50317l = aVar2;
        m(f());
    }

    @Override // p212q2.a
    public void m(float f10) {
        this.f50316k.m(f10);
        this.f50317l.m(f10);
        this.f50314i.set(this.f50316k.h().floatValue(), this.f50317l.h().floatValue());
        for (int i10 = 0; i10 < this.f50286a.size(); i10++) {
            this.f50286a.get(i10).a();
        }
    }

    @Override // p212q2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p212q2.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(a<PointF> aVar, float f10) {
        float f11;
        Float fB;
        a<Float> aVarB;
        a<Float> aVarB2;
        Float fB2 = null;
        if (this.f50318m == null || (aVarB2 = this.f50316k.b()) == null) {
            f11 = f10;
            fB = null;
        } else {
            float fD = this.f50316k.d();
            Float f12 = aVarB2.f110h;
            c<Float> cVar = this.f50318m;
            float f13 = aVarB2.f109g;
            f11 = f10;
            fB = cVar.b(f13, f12 == null ? f13 : f12.floatValue(), aVarB2.f104b, aVarB2.f105c, f10, f10, fD);
        }
        if (this.f50319n != null && (aVarB = this.f50317l.b()) != null) {
            float fD2 = this.f50317l.d();
            Float f14 = aVarB.f110h;
            c<Float> cVar2 = this.f50319n;
            float f15 = aVarB.f109g;
            fB2 = cVar2.b(f15, f14 == null ? f15 : f14.floatValue(), aVarB.f104b, aVarB.f105c, f11, f11, fD2);
        }
        if (fB == null) {
            this.f50315j.set(this.f50314i.x, 0.0f);
        } else {
            this.f50315j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f50315j;
            pointF.set(pointF.x, this.f50314i.y);
        } else {
            PointF pointF2 = this.f50315j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f50315j;
    }

    public void r(c<Float> cVar) {
        c<Float> cVar2 = this.f50318m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f50318m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void s(c<Float> cVar) {
        c<Float> cVar2 = this.f50319n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f50319n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
