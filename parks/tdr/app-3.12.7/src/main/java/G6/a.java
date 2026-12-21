package G6;

import K6.b;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H6.a f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f2339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point[] f2340c;

    public a(H6.a aVar, Matrix matrix) {
        this.f2338a = (H6.a) C2608m.l(aVar);
        Rect rectF = aVar.f();
        if (rectF != null && matrix != null) {
            b.c(rectF, matrix);
        }
        this.f2339b = rectF;
        Point[] pointArrI = aVar.i();
        if (pointArrI != null && matrix != null) {
            b.b(pointArrI, matrix);
        }
        this.f2340c = pointArrI;
    }

    public Point[] a() {
        return this.f2340c;
    }

    public int b() {
        int iE = this.f2338a.e();
        if (iE > 4096 || iE == 0) {
            return -1;
        }
        return iE;
    }

    public String c() {
        return this.f2338a.g();
    }

    public int d() {
        return this.f2338a.h();
    }
}
