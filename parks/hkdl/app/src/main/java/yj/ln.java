package yj;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ln {
    public static Bitmap a(Bitmap bitmap, wi.c cVar, d9 d9Var) {
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(d9Var, "recyclableBitmapScale");
        if (Intrinsics.areEqual(cVar.getIsMasked(), Boolean.TRUE)) {
            return ((wi.a) d9Var.b.get(Math.min(cVar.getText() == null ? 4 : 2, d9Var.c - 1))).getBitmap();
        }
        return bitmap;
    }
}
