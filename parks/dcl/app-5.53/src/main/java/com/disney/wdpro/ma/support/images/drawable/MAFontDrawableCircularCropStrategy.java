package com.disney.wdpro.ma.support.images.drawable;

import android.graphics.Canvas;
import android.graphics.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAFontDrawableCropStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCircularCropStrategy;", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "()V", "circularPath", "Landroid/graphics/Path;", "crop", "", "canvas", "Landroid/graphics/Canvas;", "imageWidth", "", "imageHeight", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAFontDrawableCircularCropStrategy implements MAFontDrawableCropStrategy {
    private final Path circularPath = new Path();

    @Override // com.disney.wdpro.ma.support.images.drawable.MAFontDrawableCropStrategy
    public void crop(Canvas canvas, float imageWidth, float imageHeight) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = 2;
        float f2 = imageWidth / f;
        float f3 = imageHeight / f;
        this.circularPath.addCircle(f2, f3, imageWidth <= imageHeight ? f2 : f3, Path.Direction.CW);
        this.circularPath.setFillType(Path.FillType.EVEN_ODD);
        canvas.clipPath(this.circularPath);
    }
}
