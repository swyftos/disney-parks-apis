package md0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public interface a {
    @KeepForSdk
    int a();

    @KeepForSdk
    String b();

    @KeepForSdk
    Rect getBoundingBox();

    @KeepForSdk
    Point[] getCornerPoints();

    @KeepForSdk
    int getFormat();
}
