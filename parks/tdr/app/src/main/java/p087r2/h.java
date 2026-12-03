package p087r2;

import B2.a;
import android.graphics.Path;
import android.graphics.PointF;
import p072o2.d;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends a<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f19707q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a<PointF> f19708r;

    public h(d dVar, a<PointF> aVar) {
        super(dVar, aVar.f210b, aVar.f211c, aVar.f212d, aVar.f213e, aVar.f214f, aVar.f215g, aVar.f216h);
        this.f19708r = aVar;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        T t5;
        T t6;
        T t7 = this.f211c;
        boolean z4 = (t7 == 0 || (t6 = this.f210b) == 0 || !((PointF) t6).equals(((PointF) t7).x, ((PointF) t7).y)) ? false : true;
        T t8 = this.f210b;
        if (t8 == 0 || (t5 = this.f211c) == 0 || z4) {
            return;
        }
        a<PointF> aVar = this.f19708r;
        this.f19707q = A2.h.d((PointF) t8, (PointF) t5, aVar.f223o, aVar.f224p);
    }

    Path j() {
        return this.f19707q;
    }
}
