package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class b0 implements n0<PointF> {
    public static final b0 a = new b0();

    private b0() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(oe.c cVar, float f) throws IOException {
        oe.c.b bVarV = cVar.V();
        if (bVarV != oe.c.b.BEGIN_ARRAY && bVarV != oe.c.b.BEGIN_OBJECT) {
            if (bVarV == oe.c.b.NUMBER) {
                PointF pointF = new PointF(((float) cVar.H()) * f, ((float) cVar.H()) * f);
                while (cVar.w()) {
                    cVar.c0();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarV);
        }
        return s.e(cVar, f);
    }
}
