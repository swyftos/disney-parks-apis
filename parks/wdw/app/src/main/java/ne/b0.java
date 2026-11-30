package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public class b0 implements n0<PointF> {
    public static final b0 a = new b0();

    private b0() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(oe.c cVar, float f) throws IOException {
        oe.c.b bVarX = cVar.X();
        if (bVarX != oe.c.b.BEGIN_ARRAY && bVarX != oe.c.b.BEGIN_OBJECT) {
            if (bVarX == oe.c.b.NUMBER) {
                PointF pointF = new PointF(((float) cVar.K()) * f, ((float) cVar.K()) * f);
                while (cVar.F()) {
                    cVar.j0();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarX);
        }
        return s.e(cVar, f);
    }
}
