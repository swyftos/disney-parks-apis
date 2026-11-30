package ne;

import android.graphics.Color;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class g implements n0<Integer> {
    public static final g a = new g();

    private g() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(oe.c cVar, float f) throws IOException {
        boolean z = cVar.V() == oe.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        double dH = cVar.H();
        double dH2 = cVar.H();
        double dH3 = cVar.H();
        double dH4 = cVar.V() == oe.c.b.NUMBER ? cVar.H() : 1.0d;
        if (z) {
            cVar.q();
        }
        if (dH <= 1.0d && dH2 <= 1.0d && dH3 <= 1.0d) {
            dH *= 255.0d;
            dH2 *= 255.0d;
            dH3 *= 255.0d;
            if (dH4 <= 1.0d) {
                dH4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dH4, (int) dH, (int) dH2, (int) dH3));
    }
}
