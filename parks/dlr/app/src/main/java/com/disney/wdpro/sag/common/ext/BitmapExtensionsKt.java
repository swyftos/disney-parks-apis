package com.disney.wdpro.sag.common.ext;

import android.graphics.Bitmap;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"crop", "Landroid/graphics/Bitmap;", "horizontalOffset", "", "verticalOffset", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class BitmapExtensionsKt {
    @NotNull
    public static final Bitmap crop(@NotNull Bitmap bitmap, double d, double d2) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        int iRoundToInt = MathKt.roundToInt(((double) bitmap.getWidth()) * d);
        int iRoundToInt2 = MathKt.roundToInt(((double) bitmap.getHeight()) * d2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iRoundToInt, iRoundToInt2, bitmap.getWidth() - (iRoundToInt * 2), bitmap.getHeight() - (iRoundToInt2 * 2));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
