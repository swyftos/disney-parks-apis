package ge;

import android.graphics.Color;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class g implements n0<Integer> {
    public static final g a = new g();

    private g() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(he.c cVar, float f) throws IOException {
        boolean z = cVar.M() == he.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        double dS = cVar.s();
        double dS2 = cVar.s();
        double dS3 = cVar.s();
        double dS4 = cVar.M() == he.c.b.NUMBER ? cVar.s() : 1.0d;
        if (z) {
            cVar.i();
        }
        if (dS <= 1.0d && dS2 <= 1.0d && dS3 <= 1.0d) {
            dS *= 255.0d;
            dS2 *= 255.0d;
            dS3 *= 255.0d;
            if (dS4 <= 1.0d) {
                dS4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dS4, (int) dS, (int) dS2, (int) dS3));
    }
}
