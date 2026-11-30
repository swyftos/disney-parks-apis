package com.disney.wdpro.ma.das.cms.dynamicdata.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.R;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasDefaultPeptasiaAssetTypes;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "violetInformationIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getVioletInformationIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "orangeWarningIcon", "getOrangeWarningIcon", "placeHolder", "getPlaceHolder", "checkMark", "getCheckMark", "greyWarning", "getGreyWarning", "upArrow", "getUpArrow", "informationIcon", "getInformationIcon", "mapsIcon", "getMapsIcon", "closeIcon", "getCloseIcon", "cancelReturnTimeIcon", "getCancelReturnTimeIcon", "norgiClosed", "getNorgiClosed", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDefaultPeptasiaAssetTypes {

    @NotNull
    public static final DasDefaultPeptasiaAssetTypes INSTANCE = new DasDefaultPeptasiaAssetTypes();

    @NotNull
    private static final MAAssetType.MAImageAsset violetInformationIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue33a", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_violet_900), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset orangeWarningIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_orange_700), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset placeHolder = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_cool_gray_700), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset checkMark = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_green_700), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset greyWarning = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_cool_gray_700), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset upArrow = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue33c", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_blue_700), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset informationIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue201", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.temp_hyperion_slate_900_color)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset mapsIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue200", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_blue_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset closeIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue33e", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_blue_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset cancelReturnTimeIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue300", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_blue_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    private static final MAAssetType.MAImageAsset norgiClosed = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue30e", BitmapDescriptorFactory.HUE_RED, new MAColorType.MAResourceColor(R.color.hyperion_blue_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    private DasDefaultPeptasiaAssetTypes() {
    }

    @NotNull
    public final MAAssetType.MAImageAsset getCancelReturnTimeIcon() {
        return cancelReturnTimeIcon;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getCheckMark() {
        return checkMark;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getCloseIcon() {
        return closeIcon;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getGreyWarning() {
        return greyWarning;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getInformationIcon() {
        return informationIcon;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getMapsIcon() {
        return mapsIcon;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getNorgiClosed() {
        return norgiClosed;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getOrangeWarningIcon() {
        return orangeWarningIcon;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getPlaceHolder() {
        return placeHolder;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getUpArrow() {
        return upArrow;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getVioletInformationIcon() {
        return violetInformationIcon;
    }
}
