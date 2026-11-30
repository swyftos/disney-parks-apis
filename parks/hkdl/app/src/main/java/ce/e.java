package ce;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e implements o<PointF, PointF> {
    private final List<je.a<PointF>> a;

    public e(List<je.a<PointF>> list) {
        this.a = list;
    }

    @Override // ce.o
    public List<je.a<PointF>> i() {
        return this.a;
    }

    @Override // ce.o
    public boolean isStatic() {
        return this.a.size() == 1 && this.a.get(0).i();
    }

    @Override // ce.o
    public xd.a<PointF, PointF> j() {
        return this.a.get(0).i() ? new xd.k(this.a) : new xd.j(this.a);
    }
}
