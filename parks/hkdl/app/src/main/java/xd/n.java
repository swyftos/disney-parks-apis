package xd;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class n extends a<PointF, PointF> {
    private final PointF i;
    private final PointF j;
    private final a<Float, Float> k;
    private final a<Float, Float> l;
    protected je.c<Float> m;
    protected je.c<Float> n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = aVar;
        this.l = aVar2;
        n(f());
    }

    @Override // xd.a
    public void n(float f) {
        this.k.n(f);
        this.l.n(f);
        this.i.set(this.k.h().floatValue(), this.l.h().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).d();
        }
    }

    @Override // xd.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // xd.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF i(je.a<PointF> aVar, float f) {
        Float fB;
        je.a<Float> aVarB;
        je.a<Float> aVarB2;
        Float fB2 = null;
        if (this.m == null || (aVarB2 = this.k.b()) == null) {
            fB = null;
        } else {
            Float f2 = aVarB2.h;
            je.c<Float> cVar = this.m;
            float f3 = aVarB2.g;
            fB = cVar.b(f3, f2 == null ? f3 : f2.floatValue(), aVarB2.b, aVarB2.c, this.k.d(), this.k.e(), this.k.f());
        }
        if (this.n != null && (aVarB = this.l.b()) != null) {
            Float f4 = aVarB.h;
            je.c<Float> cVar2 = this.n;
            float f5 = aVarB.g;
            fB2 = cVar2.b(f5, f4 == null ? f5 : f4.floatValue(), aVarB.b, aVarB.c, this.l.d(), this.l.e(), this.l.f());
        }
        if (fB == null) {
            this.j.set(this.i.x, 0.0f);
        } else {
            this.j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.j;
            pointF.set(pointF.x, this.i.y);
        } else {
            PointF pointF2 = this.j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.j;
    }

    public void t(je.c<Float> cVar) {
        je.c<Float> cVar2 = this.m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void u(je.c<Float> cVar) {
        je.c<Float> cVar2 = this.n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
