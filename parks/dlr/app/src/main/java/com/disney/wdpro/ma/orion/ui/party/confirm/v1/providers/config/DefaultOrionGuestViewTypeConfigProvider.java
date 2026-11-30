package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0013H\u0002J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0013H\u0002J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "context", "Landroid/content/Context;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "noPadding", "", "padding8Dp", "padding12Dp", "padding16Dp", "getDisplayedTextConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "usesAdmissionTypeIcons", "", "displayedText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessageTextConfig", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getGuestContainerConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "needsGeniePlus", "getGuestTypeContainerConfig", "getAdmissionTypeIconContainerConfig", "getDisplayedTextNotEligibleConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultOrionGuestViewTypeConfigProvider implements OrionGuestViewTypeConfigProvider {
    public static final int $stable = 8;
    private final int noPadding;
    private final int padding12Dp;
    private final int padding16Dp;
    private final int padding8Dp;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @Inject
    public DefaultOrionGuestViewTypeConfigProvider(@NotNull Context context, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "pixelDimensionTransformer");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
        this.noPadding = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_no_padding);
        this.padding8Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.padding_small);
        this.padding12Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_12dp);
        this.padding16Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_16dp);
    }

    private final MAContainerConfig getAdmissionTypeIconContainerConfig(OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean needsGeniePlus) {
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            int i = this.noPadding;
            return new MAContainerConfig(new MAContainerConfig.Padding(i, i, i, this.padding12Dp));
        }
        if (needsGeniePlus) {
            int i2 = this.noPadding;
            return new MAContainerConfig(new MAContainerConfig.Padding(i2, this.padding12Dp, i2, i2));
        }
        int i3 = this.padding16Dp;
        int i4 = this.padding12Dp;
        return new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i3, i4));
    }

    private final MATextStyleConfig getDisplayedTextNotEligibleConfig(boolean usesAdmissionTypeIcons, TextWithAccessibility displayedText) {
        return usesAdmissionTypeIcons ? new MATextStyleConfig(displayedText, Integer.valueOf(R.style.OrionPartySelectionGuestText), new MATextStyleConfig.PaddingConfig(this.pixelDimensionTransformer, new MAPadding(new MADimensionSpec.MADimensionInPx(this.padding12Dp), (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null))) : new MATextStyleConfig(displayedText, Integer.valueOf(R.style.OrionPartySelectionGuestText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
    }

    private final MAContainerConfig getGuestTypeContainerConfig(OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean needsGeniePlus) {
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            int i = this.noPadding;
            return new MAContainerConfig(new MAContainerConfig.Padding(i, this.padding8Dp, i, this.padding16Dp));
        }
        if (needsGeniePlus) {
            int i2 = this.noPadding;
            return new MAContainerConfig(new MAContainerConfig.Padding(i2, this.padding12Dp, i2, this.padding16Dp));
        }
        int i3 = this.padding16Dp;
        int i4 = this.padding12Dp;
        return new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i3, i4));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider
    @NotNull
    public MATextStyleConfig getDisplayedTextConfig(@NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean usesAdmissionTypeIcons, @NotNull TextWithAccessibility displayedText) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.Eligible) {
            return new MATextStyleConfig(displayedText, Integer.valueOf(R.style.OrionPartySelectionGuestText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        }
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            return getDisplayedTextNotEligibleConfig(usesAdmissionTypeIcons, displayedText);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider
    @NotNull
    public MAContainerConfig getGuestContainerConfig(boolean usesAdmissionTypeIcons, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, boolean needsGeniePlus) {
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        return usesAdmissionTypeIcons ? getAdmissionTypeIconContainerConfig(eligibilityState, needsGeniePlus) : getGuestTypeContainerConfig(eligibilityState, needsGeniePlus);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider
    @Nullable
    public MATextStyleConfig getMessageTextConfig(@Nullable OrionAdmissionType admissionType, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState) {
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        if (admissionType == OrionAdmissionType.SPECIAL_EVENT) {
            return new MATextStyleConfig(new TextWithAccessibility("Special Event Ticket", (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R.style.OrionPartySelectionGuestText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        }
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            return new MATextStyleConfig(((OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState).getMessage(), Integer.valueOf(R.style.OrionPartySelectionNotEligibleGuestMessage), new MATextStyleConfig.PaddingConfig(this.pixelDimensionTransformer, new MAPadding(new MADimensionSpec.MADimensionInPx(this.padding8Dp), (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null)));
        }
        return null;
    }
}
