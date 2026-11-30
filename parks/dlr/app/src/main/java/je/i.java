package je;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class i implements o<PointF, PointF> {
    private final b a;
    private final b b;

    public i(b bVar, b bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    @Override // je.o
    public ee.a<PointF, PointF> a() {
        return new ee.n(this.a.a(), this.b.a());
    }

    @Override // je.o
    public boolean isStatic() {
        return this.a.isStatic() && this.b.isStatic();
    }

    @Override // je.o
    public List<qe.a<PointF>> q() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
