package ge;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b0 implements n0<PointF> {
    public static final b0 a = new b0();

    private b0() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(he.c cVar, float f) throws IOException {
        he.c.b bVarM = cVar.M();
        if (bVarM != he.c.b.BEGIN_ARRAY && bVarM != he.c.b.BEGIN_OBJECT) {
            if (bVarM == he.c.b.NUMBER) {
                PointF pointF = new PointF(((float) cVar.s()) * f, ((float) cVar.s()) * f);
                while (cVar.l()) {
                    cVar.V();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarM);
        }
        return s.e(cVar, f);
    }
}
