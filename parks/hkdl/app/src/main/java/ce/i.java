package ce;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i implements o<PointF, PointF> {
    private final b a;
    private final b b;

    public i(b bVar, b bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    @Override // ce.o
    public List<je.a<PointF>> i() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // ce.o
    public boolean isStatic() {
        return this.a.isStatic() && this.b.isStatic();
    }

    @Override // ce.o
    public xd.a<PointF, PointF> j() {
        return new xd.n(this.a.j(), this.b.j());
    }
}
