package com.disney.wdpro.ma.support.images.drawable;

import android.graphics.Canvas;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableNoneStrategy;", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "<init>", "()V", "crop", MMEConstants.EMPTY, "canvas", "Landroid/graphics/Canvas;", "imageWidth", MMEConstants.EMPTY, "imageHeight", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAFontDrawableNoneStrategy implements MAFontDrawableCropStrategy {
    @Override // com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCropStrategy
    public void crop(Canvas canvas, float imageWidth, float imageHeight) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }
}
