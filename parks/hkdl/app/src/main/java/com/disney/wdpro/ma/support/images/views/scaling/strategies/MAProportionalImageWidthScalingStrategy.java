package com.disney.wdpro.ma.support.images.views.scaling.strategies;

import android.graphics.drawable.Drawable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.views.scaling.MAProportionalImageSizeScalingStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/images/views/scaling/strategies/MAProportionalImageWidthScalingStrategy;", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy;", "<init>", "()V", "calculateSize", MMEConstants.EMPTY, "drawable", "Landroid/graphics/drawable/Drawable;", "measureWidth", MMEConstants.EMPTY, "measureHeight", "resultingSize", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalImageSizeScalingStrategy$MASize;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAProportionalImageWidthScalingStrategy implements MAProportionalImageSizeScalingStrategy {
    @Override // com.disney.wdpro.ma.support.images.views.scaling.MAProportionalImageSizeScalingStrategy
    public void calculateSize(Drawable drawable, int measureWidth, int measureHeight, MAProportionalImageSizeScalingStrategy.MASize resultingSize) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(resultingSize, "resultingSize");
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        resultingSize.setHeight(measureHeight);
        resultingSize.setWidth((int) (measureHeight * intrinsicWidth));
    }
}
