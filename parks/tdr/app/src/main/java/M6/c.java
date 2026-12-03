package M6;

import M4.C0447t8;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c implements L6.a {
    private final C0447t8 a;

    public c(C0447t8 c0447t8) {
        this.a = c0447t8;
    }

    @Override // L6.a
    public final int e() {
        return this.a.a;
    }

    @Override // L6.a
    public final Rect f() {
        C0447t8 c0447t8 = this.a;
        if (c0447t8.e == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c0447t8.e;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    @Override // L6.a
    public final String g() {
        return this.a.b;
    }

    @Override // L6.a
    public final int h() {
        return this.a.d;
    }

    @Override // L6.a
    public final Point[] i() {
        return this.a.e;
    }
}
