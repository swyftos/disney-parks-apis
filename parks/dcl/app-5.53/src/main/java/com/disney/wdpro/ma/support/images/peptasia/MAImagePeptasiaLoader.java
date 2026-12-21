package com.disney.wdpro.ma.support.images.peptasia;

import android.content.Context;
import android.widget.ImageView;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAImagePeptasiaLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/images/peptasia/MAImagePeptasiaLoader;", "", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "defaultColor", "", "fontCropStrategyFactory", "Lcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;", "(Lcom/disney/wdpro/analytics/CrashHelper;ILcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;)V", "getIntColorFromColorType", "colorType", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "context", "Landroid/content/Context;", "load", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAImagePeptasiaLoader {
    private final CrashHelper crashHelper;
    private final int defaultColor;
    private final MAFontDrawableCropStrategyFactory fontCropStrategyFactory;

    @Inject
    public MAImagePeptasiaLoader(CrashHelper crashHelper, int i, MAFontDrawableCropStrategyFactory fontCropStrategyFactory) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(fontCropStrategyFactory, "fontCropStrategyFactory");
        this.crashHelper = crashHelper;
        this.defaultColor = i;
        this.fontCropStrategyFactory = fontCropStrategyFactory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void load(MAImageAssetType.MAPeptasiaIcon imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        MAColorType colorType = imageAssetType.getColorType();
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "imageView.context");
        int intColorFromColorType = getIntColorFromColorType(colorType, context);
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "imageView.context");
        imageView.setImageDrawable(new MAFontDrawable(context2, imageAssetType.getPeptasiaText(), imageAssetType.getSize(), intColorFromColorType, 0, this.fontCropStrategyFactory.createFontDrawableCropStrategy(cropStrategy), 16, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int getIntColorFromColorType(MAColorType colorType, Context context) throws NoWhenBranchMatchedException {
        Result<Integer> colorInt = colorType != null ? colorType.toColorInt(context) : null;
        if (colorInt instanceof Result.Failure) {
            this.crashHelper.recordHandledException(((Result.Failure) colorInt).getException());
            return this.defaultColor;
        }
        if (colorInt instanceof Result.Success) {
            return ((Number) ((Result.Success) colorInt).getData()).intValue();
        }
        if (colorInt == null) {
            return this.defaultColor;
        }
        throw new NoWhenBranchMatchedException();
    }
}
