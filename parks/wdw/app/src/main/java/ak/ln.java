package ak;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ln {
    @NotNull
    public static Bitmap a(@NotNull Bitmap bitmap, @NotNull yi.c cVar, @NotNull d9 d9Var) {
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(d9Var, "recyclableBitmapScale");
        if (Intrinsics.areEqual(cVar.getIsMasked(), Boolean.TRUE)) {
            return ((yi.a) d9Var.b.get(Math.min(cVar.getText() == null ? 4 : 2, d9Var.c - 1))).getBitmap();
        }
        return bitmap;
    }
}
