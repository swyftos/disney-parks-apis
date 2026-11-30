package ae0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;

/* JADX INFO: loaded from: classes36.dex */
public final class n implements zd0.a {
    private final zzyb a;

    public n(zzyb zzybVar) {
        this.a = zzybVar;
    }

    @Override // zd0.a
    public final int a() {
        return this.a.zzb();
    }

    @Override // zd0.a
    public final String b() {
        return this.a.zzm();
    }

    @Override // zd0.a
    public final Rect getBoundingBox() {
        Point[] pointArrZzo = this.a.zzo();
        if (pointArrZzo == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrZzo) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // zd0.a
    public final Point[] getCornerPoints() {
        return this.a.zzo();
    }

    @Override // zd0.a
    public final int getFormat() {
        return this.a.zza();
    }
}
