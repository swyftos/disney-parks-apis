package I6;

import L4.ma;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements H6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ma f2970a;

    public b(ma maVar) {
        this.f2970a = maVar;
    }

    @Override // H6.a
    public final int e() {
        return this.f2970a.h();
    }

    @Override // H6.a
    public final Rect f() {
        Point[] pointArrZ = this.f2970a.Z();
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

    @Override // H6.a
    public final String g() {
        return this.f2970a.Y();
    }

    @Override // H6.a
    public final int h() {
        return this.f2970a.X();
    }

    @Override // H6.a
    public final Point[] i() {
        return this.f2970a.Z();
    }
}
