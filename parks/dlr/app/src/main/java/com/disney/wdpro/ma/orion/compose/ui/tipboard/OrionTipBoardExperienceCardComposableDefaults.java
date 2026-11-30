package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailErrorStateComposableDefaults;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardComposableDefaults;", "", "<init>", "()V", "Lj3/g3;", "detailsHeaderDefaultTextStyle", "Lj3/g3;", "getDetailsHeaderDefaultTextStyle", "()Lj3/g3;", "detailsSubHeaderDefaultTextStyle", "getDetailsSubHeaderDefaultTextStyle", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "warningAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getWarningAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardExperienceCardComposableDefaults {
    public static final int $stable;

    @NotNull
    public static final OrionTipBoardExperienceCardComposableDefaults INSTANCE = new OrionTipBoardExperienceCardComposableDefaults();

    @NotNull
    private static final g3 detailsHeaderDefaultTextStyle;

    @NotNull
    private static final g3 detailsSubHeaderDefaultTextStyle;

    @NotNull
    private static final MAAssetType.MAImageAsset warningAssetType;

    static {
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        detailsHeaderDefaultTextStyle = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null);
        detailsSubHeaderDefaultTextStyle = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null);
        warningAssetType = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 16.0f, new MAColorType.MAHexColor(ReviewDetailErrorStateComposableDefaults.ERROR_ITEM_REMOVAL_PEPTASIA_ASSET_HEX_COLOR_CODE)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        $stable = 8;
    }

    private OrionTipBoardExperienceCardComposableDefaults() {
    }

    @NotNull
    public final g3 getDetailsHeaderDefaultTextStyle() {
        return detailsHeaderDefaultTextStyle;
    }

    @NotNull
    public final g3 getDetailsSubHeaderDefaultTextStyle() {
        return detailsSubHeaderDefaultTextStyle;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getWarningAssetType() {
        return warningAssetType;
    }
}
