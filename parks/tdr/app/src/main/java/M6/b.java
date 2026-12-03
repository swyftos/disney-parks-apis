package M6;

import M4.ma;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b implements L6.a {
    private final ma a;

    public b(ma maVar) {
        this.a = maVar;
    }

    @Override // L6.a
    public final int e() {
        return this.a.h();
    }

    @Override // L6.a
    public final Rect f() {
        Point[] pointArrZ = this.a.Z();
        if (pointArrZ == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrZ) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // L6.a
    public final String g() {
        return this.a.Y();
    }

    @Override // L6.a
    public final int h() {
        return this.a.X();
    }

    @Override // L6.a
    public final Point[] i() {
        return this.a.Z();
    }
}
