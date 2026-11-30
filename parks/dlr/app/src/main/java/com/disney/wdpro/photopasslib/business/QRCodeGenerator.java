package com.disney.wdpro.photopasslib.business;

import android.graphics.Bitmap;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "", "generateBitmap", "Landroid/graphics/Bitmap;", "code", "", "width", "", "height", "backgroundColor", "filledColor", "decodeQRBitmap", "bitmapQRCode", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface QRCodeGenerator {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Bitmap generateBitmap$default(QRCodeGenerator qRCodeGenerator, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateBitmap");
        }
        if ((i5 & 8) != 0) {
            i3 = -1;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR;
        }
        return qRCodeGenerator.generateBitmap(str, i, i2, i6, i4);
    }

    @NotNull
    String decodeQRBitmap(@NotNull Bitmap bitmapQRCode);

    @Nullable
    Bitmap generateBitmap(@NotNull String code, int width, int height, int backgroundColor, int filledColor);
}
