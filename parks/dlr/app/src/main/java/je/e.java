package je;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class e implements o<PointF, PointF> {
    private final List<qe.a<PointF>> a;

    public e(List<qe.a<PointF>> list) {
        this.a = list;
    }

    @Override // je.o
    public ee.a<PointF, PointF> a() {
        return this.a.get(0).i() ? new ee.k(this.a) : new ee.j(this.a);
    }

    @Override // je.o
    public boolean isStatic() {
        return this.a.size() == 1 && this.a.get(0).i();
    }

    @Override // je.o
    public List<qe.a<PointF>> q() {
        return this.a;
    }
}
