package com.disney.wdpro.ma.support.images.drawable;

import android.graphics.Canvas;
import android.graphics.Path;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCircularCropStrategy;", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "<init>", "()V", "circularPath", "Landroid/graphics/Path;", "crop", MMEConstants.EMPTY, "canvas", "Landroid/graphics/Canvas;", "imageWidth", MMEConstants.EMPTY, "imageHeight", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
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
