package K6;

import O6.b;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private final L6.a a;
    private final Rect b;
    private final Point[] c;

    public a(L6.a aVar, Matrix matrix) {
        this.a = (L6.a) C0819m.l(aVar);
        Rect rectF = aVar.f();
        if (rectF != null && matrix != null) {
            b.c(rectF, matrix);
        }
        this.b = rectF;
        Point[] pointArrI = aVar.i();
        if (pointArrI != null && matrix != null) {
            b.b(pointArrI, matrix);
        }
        this.c = pointArrI;
    }

    public Point[] a() {
        return this.c;
    }

    public int b() {
        int iE = this.a.e();
        if (iE > 4096 || iE == 0) {
            return -1;
        }
        return iE;
    }

    public String c() {
        return this.a.g();
    }

    public int d() {
        return this.a.h();
    }
}
