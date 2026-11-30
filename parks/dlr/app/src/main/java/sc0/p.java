package sc0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class p implements rc0.a {
    private final zzu a;

    public p(zzu zzuVar) {
        this.a = zzuVar;
    }

    @Override // rc0.a
    public final int a() {
        return this.a.zzd;
    }

    @Override // rc0.a
    public final String b() {
        return this.a.zzb;
    }

    @Override // rc0.a
    public final Rect getBoundingBox() {
        zzu zzuVar = this.a;
        if (zzuVar.zze == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = zzuVar.zze;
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

    @Override // rc0.a
    public final Point[] getCornerPoints() {
        return this.a.zze;
    }

    @Override // rc0.a
    public final int getFormat() {
        return this.a.zza;
    }
}
