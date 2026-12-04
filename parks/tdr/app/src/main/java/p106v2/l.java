package p106v2;

import A2.d;
import A2.g;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p097t2.a;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f20343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f20344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20345c;

    public l(PointF pointF, boolean z4, List<a> list) {
        this.f20344b = pointF;
        this.f20345c = z4;
        this.f20343a = new ArrayList(list);
    }

    private void e(float f5, float f6) {
        if (this.f20344b == null) {
            this.f20344b = new PointF();
        }
        this.f20344b.set(f5, f6);
    }

    public List<a> a() {
        return this.f20343a;
    }

    public PointF b() {
        return this.f20344b;
    }

    public void c(l lVar, l lVar2, float f5) {
        if (this.f20344b == null) {
            this.f20344b = new PointF();
        }
        this.f20345c = lVar.d() || lVar2.d();
        if (lVar.a().size() != lVar2.a().size()) {
            d.c("Curves must have the same number of control points. Shape 1: " + lVar.a().size() + "\tShape 2: " + lVar2.a().size());
        }
        int iMin = Math.min(lVar.a().size(), lVar2.a().size());
        if (this.f20343a.size() < iMin) {
            for (int size = this.f20343a.size(); size < iMin; size++) {
                this.f20343a.add(new a());
            }
        } else if (this.f20343a.size() > iMin) {
            for (int size2 = this.f20343a.size() - 1; size2 >= iMin; size2--) {
                List<a> list = this.f20343a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = lVar.b();
        PointF pointFB2 = lVar2.b();
        e(g.k(pointFB.x, pointFB2.x, f5), g.k(pointFB.y, pointFB2.y, f5));
        for (int size3 = this.f20343a.size() - 1; size3 >= 0; size3--) {
            a aVar = lVar.a().get(size3);
            a aVar2 = lVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f20343a.get(size3).d(g.k(pointFA.x, pointFA2.x, f5), g.k(pointFA.y, pointFA2.y, f5));
            this.f20343a.get(size3).e(g.k(pointFB3.x, pointFB4.x, f5), g.k(pointFB3.y, pointFB4.y, f5));
            this.f20343a.get(size3).f(g.k(pointFC.x, pointFC2.x, f5), g.k(pointFC.y, pointFC2.y, f5));
        }
    }

    public boolean d() {
        return this.f20345c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f20343a.size() + "closed=" + this.f20345c + '}';
    }

    public l() {
        this.f20343a = new ArrayList();
    }
}
