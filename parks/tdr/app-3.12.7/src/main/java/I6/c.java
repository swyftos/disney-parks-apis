package I6;

import L4.C1345t8;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements H6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1345t8 f2971a;

    public c(C1345t8 c1345t8) {
        this.f2971a = c1345t8;
    }

    @Override // H6.a
    public final int e() {
        return this.f2971a.f6506a;
    }

    @Override // H6.a
    public final Rect f() {
        C1345t8 c1345t8 = this.f2971a;
        if (c1345t8.f6510e == null) {
            return null;
        }
        int i10 = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c1345t8.f6510e;
            if (i10 >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i10];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i10++;
        }
    }

    @Override // H6.a
    public final String g() {
        return this.f2971a.f6507b;
    }

    @Override // H6.a
    public final int h() {
        return this.f2971a.f6509d;
    }

    @Override // H6.a
    public final Point[] i() {
        return this.f2971a.f6510e;
    }
}
