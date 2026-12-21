package com.disney.wdpro.ma.support.images.drawable;

import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAFontDrawableCropStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableNoneStrategy;", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "()V", "crop", "", "canvas", "Landroid/graphics/Canvas;", "imageWidth", "", "imageHeight", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAFontDrawableNoneStrategy implements MAFontDrawableCropStrategy {
    @Override // com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCropStrategy
    public void crop(Canvas canvas, float imageWidth, float imageHeight) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }
}
