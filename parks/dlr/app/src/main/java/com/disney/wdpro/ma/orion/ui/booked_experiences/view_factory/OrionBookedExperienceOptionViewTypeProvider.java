package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.delegates.OrionBookedExperienceOptionDelegateAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperienceOptionViewTypeProvider;", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "getBookedExperienceOptionViewType", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceOptionDelegateAdapter$OrionBookedExperienceOptionViewType;", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "iconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "isEnabled", "", "ctaHandler", "Lkotlin/Function0;", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperienceOptionViewTypeProvider {
    public static final int $stable = 8;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public OrionBookedExperienceOptionViewTypeProvider(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "pixelDimensionTransformer");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionBookedExperienceOptionDelegateAdapter.OrionBookedExperienceOptionViewType getBookedExperienceOptionViewType$default(OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return orionBookedExperienceOptionViewTypeProvider.getBookedExperienceOptionViewType(textWithAccessibility, mAAssetType, z, function0);
    }

    @NotNull
    public final OrionBookedExperienceOptionDelegateAdapter.OrionBookedExperienceOptionViewType getBookedExperienceOptionViewType(@NotNull TextWithAccessibility optionText, @NotNull MAAssetType iconAsset, boolean isEnabled, @Nullable Function0<Unit> ctaHandler) {
        Intrinsics.checkNotNullParameter(optionText, "optionText");
        Intrinsics.checkNotNullParameter(iconAsset, "iconAsset");
        MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(16.0f);
        return new OrionBookedExperienceOptionDelegateAdapter.OrionBookedExperienceOptionViewType(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(optionText, Integer.valueOf(isEnabled ? R.style.MABookedExperienceOptionActivatedTextStyle : R.style.MABookedExperienceOptionDeactivatedTextStyle), new MATextStyleConfig.PaddingConfig(this.pixelDimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(12.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.pixelDimensionTransformer, new MASize(mADimensionInDp, mADimensionInDp), iconAsset)), null, ctaHandler, 2, null);
    }
}
