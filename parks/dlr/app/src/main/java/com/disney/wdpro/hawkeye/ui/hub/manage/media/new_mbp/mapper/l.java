package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import gu.q;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qw.HawkeyeMbpRowSecondaryCta;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lqw/b;", "mbPlusRow", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "a", "(Lqw/b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l {
    public static final int $stable = 8;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public l(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final HawkeyeManageDetailsSectionView.d a(@NotNull qw.b mbPlusRow) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mbPlusRow, "mbPlusRow");
        if (!(mbPlusRow instanceof qw.b.RowWithButton)) {
            if (!(mbPlusRow instanceof qw.b.RowWithEndTextAndIcon)) {
                throw new NoWhenBranchMatchedException();
            }
            MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(14.0f);
            qw.b.RowWithEndTextAndIcon rowWithEndTextAndIcon = (qw.b.RowWithEndTextAndIcon) mbPlusRow;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(rowWithEndTextAndIcon.getEndText(), rowWithEndTextAndIcon.getEndGroupAccessibility()), Integer.valueOf(q.TWDCFont_Heavy_B3_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null)));
            MAAssetTypeConfig mAAssetTypeConfig = new MAAssetTypeConfig(this.rendererFactory, this.dimensionTransformer, new MASize(mADimensionInDp, mADimensionInDp), rowWithEndTextAndIcon.getIcon());
            HawkeyeMbpRowSecondaryCta secondaryCta = rowWithEndTextAndIcon.getSecondaryCta();
            return new HawkeyeManageDetailsSectionView.d.SectionWithTitleAndStatus(new MAIconWithTextCompoundView.Config(mATextStyleConfig, mAAssetTypeConfig), rowWithEndTextAndIcon.getName(), rowWithEndTextAndIcon.getDescription(), secondaryCta != null ? new HawkeyeManageDetailsSectionView.ManageDetailsSectionSecondaryCta(secondaryCta.getText(), secondaryCta.a()) : null);
        }
        qw.b.RowWithButton rowWithButton = (qw.b.RowWithButton) mbPlusRow;
        TextWithAccessibility description = rowWithButton.getDescription();
        MAAssetType descriptionIcon = rowWithButton.getDescriptionIcon();
        HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration manageDetailsSectionCtaConfiguration = new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(iu.a.c(this.dimensionTransformer, rowWithButton.getButtonText()), rowWithButton.getIsBtnEnabled(), rowWithButton.a());
        HawkeyeMbpRowSecondaryCta secondaryCta2 = rowWithButton.getSecondaryCta();
        HawkeyeManageDetailsSectionView.ManageDetailsSectionSecondaryCta manageDetailsSectionSecondaryCta = secondaryCta2 != null ? new HawkeyeManageDetailsSectionView.ManageDetailsSectionSecondaryCta(secondaryCta2.getText(), secondaryCta2.a()) : null;
        if (description != null) {
            return new HawkeyeManageDetailsSectionView.d.SectionWithTitleDescCta(description, manageDetailsSectionCtaConfiguration, rowWithButton.getName(), descriptionIcon != null ? new HawkeyeManageDetailsSectionView.ManageDetailsSectionIconAssetConfiguration(new MAWarningView.Config(descriptionIcon, gu.h.hawkeye_warning_udpate_icon, gu.h.hawkeye_warning_udpate_icon_background, description, this.rendererFactory, (ViewMargins) null, false, q.TWDCFont_Light_B3_HawkeyeSlate900, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null)) : null, manageDetailsSectionSecondaryCta, rowWithButton.getSupportingText());
        }
        return new HawkeyeManageDetailsSectionView.d.SectionWithTitleAndCta(manageDetailsSectionCtaConfiguration, rowWithButton.getName());
    }
}
