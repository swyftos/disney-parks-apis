package com.disney.wdpro.ma.support.images.peptasia;

import android.content.Context;
import android.widget.ImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.MAFontDrawable;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/images/peptasia/MAImagePeptasiaLoader;", MMEConstants.EMPTY, "Lqm/n;", "crashHelper", MMEConstants.EMPTY, "defaultColor", "Lcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;", "fontCropStrategyFactory", "<init>", "(Lqm/n;ILcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;)V", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "colorType", "Landroid/content/Context;", "context", "getIntColorFromColorType", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "imageAssetType", "Landroid/widget/ImageView;", "imageView", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", MMEConstants.EMPTY, "load", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Landroid/widget/ImageView;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "Lqm/n;", "I", "Lcom/disney/wdpro/ma/support/images/peptasia/MAFontDrawableCropStrategyFactory;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAImagePeptasiaLoader {
    private final n crashHelper;
    private final int defaultColor;
    private final MAFontDrawableCropStrategyFactory fontCropStrategyFactory;

    @Inject
    public MAImagePeptasiaLoader(n nVar, @DefaultPeptasiaIconColor int i, MAFontDrawableCropStrategyFactory mAFontDrawableCropStrategyFactory) {
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAFontDrawableCropStrategyFactory, "fontCropStrategyFactory");
        this.crashHelper = nVar;
        this.defaultColor = i;
        this.fontCropStrategyFactory = mAFontDrawableCropStrategyFactory;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void load(MAImageAssetType.MAPeptasiaIcon imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        MAColorType colorType = imageAssetType.getColorType();
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int intColorFromColorType = getIntColorFromColorType(colorType, context);
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageDrawable(new MAFontDrawable(context2, imageAssetType.getPeptasiaText(), imageAssetType.getSize(), intColorFromColorType, 0, this.fontCropStrategyFactory.createFontDrawableCropStrategy(cropStrategy), 16, null));
    }
}
