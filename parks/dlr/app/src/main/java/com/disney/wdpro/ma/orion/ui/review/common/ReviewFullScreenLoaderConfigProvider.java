package com.disney.wdpro.ma.orion.ui.review.common;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.support.ma_loader.R;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/common/ReviewFullScreenLoaderConfigProvider;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionSpecToPixelTransformer", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "getLoaderConfig", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewFullScreenLoaderConfigProvider implements MALoaderExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetTypeRendererFactory assetRendererFactory;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecToPixelTransformer;

    @Inject
    public ReviewFullScreenLoaderConfigProvider(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionSpecToPixelTransformer");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "assetRendererFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dimensionSpecToPixelTransformer = mADimensionSpecTransformer;
        this.assetRendererFactory = mAAssetTypeRendererFactory;
        this.crashHelper = oVar;
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissFullScreenLoader(fragment);
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissMAFullScreenLoader(fragment);
    }

    @NotNull
    public final MAFullScreenLoaderConfig getLoaderConfig(@NotNull TextWithAccessibility loaderText) {
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        return new MAFullScreenLoaderConfig(new MALoaderLayout.Config(this.dimensionSpecToPixelTransformer, new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), this.assetRendererFactory, new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null)), (MAColorType) null, new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, this.crashHelper, 10, (DefaultConstructorMarker) null);
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(fragment, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(fragment, mAFullScreenLoaderConfig);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull r rVar) {
        super.dismissFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull r rVar) {
        super.dismissMAFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(rVar, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(rVar, mAFullScreenLoaderConfig);
    }
}
