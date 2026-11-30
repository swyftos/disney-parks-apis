package gu;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lgu/e;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "H", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "G", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    private default MALoaderLayout.Config H(TextWithAccessibility loaderText, MAAssetTypeRendererFactory rendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) {
        return new MALoaderLayout.Config(dimensionTransformer, new MALoaderLayout.LoaderType.Lottie(new MAAssetType.MALottieAsset.MALocalLottieAsset(o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), rendererFactory, new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null));
    }

    @NotNull
    default MAFullScreenLoaderConfig G(@NotNull Fragment fragment, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        return new MAFullScreenLoaderConfig(H(textWithAccessibility, mAAssetTypeRendererFactory, mADimensionSpecTransformer), new MAColorType.MAIntColor(-1), new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, oVar, 8, (DefaultConstructorMarker) null);
    }
}
