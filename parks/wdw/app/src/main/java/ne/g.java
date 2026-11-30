package ne;

import android.graphics.Color;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public class g implements n0<Integer> {
    public static final g a = new g();

    private g() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(oe.c cVar, float f) throws IOException {
        boolean z = cVar.X() == oe.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        double dK = cVar.K();
        double dK2 = cVar.K();
        double dK3 = cVar.K();
        double dK4 = cVar.X() == oe.c.b.NUMBER ? cVar.K() : 1.0d;
        if (z) {
            cVar.q();
        }
        if (dK <= 1.0d && dK2 <= 1.0d && dK3 <= 1.0d) {
            dK *= 255.0d;
            dK2 *= 255.0d;
            dK3 *= 255.0d;
            if (dK4 <= 1.0d) {
                dK4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dK4, (int) dK, (int) dK2, (int) dK3));
    }
}
