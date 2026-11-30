package ld0;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import rd0.b;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a {
    private final md0.a a;
    private final Rect b;
    private final Point[] c;

    @KeepForSdk
    public a(md0.a aVar) {
        this(aVar, null);
    }

    public Point[] a() {
        return this.c;
    }

    public int b() {
        int format = this.a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public String c() {
        return this.a.b();
    }

    public int d() {
        return this.a.a();
    }

    @KeepForSdk
    public a(md0.a aVar, Matrix matrix) {
        this.a = (md0.a) Preconditions.checkNotNull(aVar);
        Rect boundingBox = aVar.getBoundingBox();
        if (boundingBox != null && matrix != null) {
            b.c(boundingBox, matrix);
        }
        this.b = boundingBox;
        Point[] cornerPoints = aVar.getCornerPoints();
        if (cornerPoints != null && matrix != null) {
            b.b(cornerPoints, matrix);
        }
        this.c = cornerPoints;
    }
}
