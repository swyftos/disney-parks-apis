package p264u2;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p238s2.a;
import p329z2.d;
import p329z2.g;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f54921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f54922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54923c;

    public l(PointF pointF, boolean z10, List<a> list) {
        this.f54922b = pointF;
        this.f54923c = z10;
        this.f54921a = new ArrayList(list);
    }

    private void e(float f10, float f11) {
        if (this.f54922b == null) {
            this.f54922b = new PointF();
        }
        this.f54922b.set(f10, f11);
    }

    public List<a> a() {
        return this.f54921a;
    }

    public PointF b() {
        return this.f54922b;
    }

    public void c(l lVar, l lVar2, float f10) {
        if (this.f54922b == null) {
            this.f54922b = new PointF();
        }
        this.f54923c = lVar.d() || lVar2.d();
        if (lVar.a().size() != lVar2.a().size()) {
            d.c("Curves must have the same number of control points. Shape 1: " + lVar.a().size() + "\tShape 2: " + lVar2.a().size());
        }
        int iMin = Math.min(lVar.a().size(), lVar2.a().size());
        if (this.f54921a.size() < iMin) {
            for (int size = this.f54921a.size(); size < iMin; size++) {
                this.f54921a.add(new a());
            }
        } else if (this.f54921a.size() > iMin) {
            for (int size2 = this.f54921a.size() - 1; size2 >= iMin; size2--) {
                List<a> list = this.f54921a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = lVar.b();
        PointF pointFB2 = lVar2.b();
        e(g.k(pointFB.x, pointFB2.x, f10), g.k(pointFB.y, pointFB2.y, f10));
        for (int size3 = this.f54921a.size() - 1; size3 >= 0; size3--) {
            a aVar = lVar.a().get(size3);
            a aVar2 = lVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f54921a.get(size3).d(g.k(pointFA.x, pointFA2.x, f10), g.k(pointFA.y, pointFA2.y, f10));
            this.f54921a.get(size3).e(g.k(pointFB3.x, pointFB4.x, f10), g.k(pointFB3.y, pointFB4.y, f10));
            this.f54921a.get(size3).f(g.k(pointFC.x, pointFC2.x, f10), g.k(pointFC.y, pointFC2.y, f10));
        }
    }

    public boolean d() {
        return this.f54923c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f54921a.size() + "closed=" + this.f54923c + '}';
    }

    public l() {
        this.f54921a = new ArrayList();
    }
}
