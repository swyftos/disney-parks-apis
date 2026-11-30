package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b&\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00104\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00107\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020:H&J\b\u0010<\u001a\u00020:H&J\u0010\u0010=\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010>\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010?\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010@\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010C\u001a\u00020\u0003H&J\u0010\u0010D\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010E\u001a\u00020:H&J\b\u0010F\u001a\u00020:H&J\u0010\u0010G\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010H\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010I\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010J\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010L\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010M\u001a\u00020:H&J\b\u0010N\u001a\u00020:H&J\b\u0010O\u001a\u00020:H&J\b\u0010P\u001a\u00020:H&J\b\u0010Q\u001a\u00020:H&J\b\u0010R\u001a\u00020:H&J\b\u0010S\u001a\u00020:H&J\b\u0010T\u001a\u00020:H&J\b\u0010U\u001a\u00020:H&J\u0010\u0010V\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010Y\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010Z\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010[\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\\\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010]\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010^\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010_\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006`À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/managers/CouchbaseResourceManager;", "", "getCalendarPath", "", "key", "getConfig", "getActionCtaTrayString", "getApRenewCTAString", "getApUpgradeCTAString", "getBottomDisclaimerString", "getEmptyStateString", "getEntitlementCarouselString", "getErrorMessageString", "getGeneralLabelsString", "getTopNavigationString", "getTopNavigationTrayString", "getAccessibilityLabelsString", "getReservationsString", "getReservationsNoBlockoutDatesString", "getPassportdetailString", "getBlockoutCalendarString", "getReassignEntitlementString", "getBlockedPassColor", "getExpiredTicketColor", "getWithinValidityWindowColor", "getFutureValidStartDateColor", "getExchangeCertificateColor", "getMainEntrancePassColor", "getSkuColor", "getProductInstanceColor", "getProductTypeColor", "getCategoryColor", "getBlockedPassTextColor", "getExpiredTicketTextColor", "getWithinValidityWindowTextColor", "getFutureValidStartDateTextColor", "getExchangeCertificateTextColor", "getMainEntrancePassTextColor", "getSkuTextColor", "getProductInstanceTextColor", "getProductTypeTextColor", "getCategoryTextColor", "getExchangeCertificateTopImage", "getMainEntrancePassTopImage", "getSkuTopImage", "getProductInstanceTopImage", "getProductTypeTopImage", "getCategoryTopImage", "getExchangeCertificateBottomImage", "getMainEntrancePassBottomImage", "getSkuBottomImage", "getProductInstanceBottomImage", "getProductTypeBottomImage", "getCategoryBottomImage", "getMobileBannerString", "getCombinedApAndTicketUpgradeBanner", "getCombinedApAndTicketUpgradeRestrictedBanner", "getHideBarcodeListCategories", "", "getHideBarcodeListMainEntrancePass", "getHideBarcodeListExchangeCertificate", "getHideBarcodeListProductInstances", "getHideBarcodeListProductTypes", "getHideBarcodeListSkus", "getHideBarcodeListToggle", "getOgaUsageSkuLabel", "getOgaUsageProductInstanceLabel", "getOgaUsageOgaLabel", "getHideTicketUsageCategories", "getHideTicketUsageMainEntrancePass", "getHideTicketUsageExchangeCertificate", "getHideTicketUsageProductInstances", "getHideTicketUsageProductTypes", "getHideTicketUsageSkus", "getBlockedPassString", "getEventCodeString", "getMinAppVersion", "isUseCountEnabled", "isApRenewalsConnectedGuestsEnabled", "isUpgradePassDuringRenewalWindowEnabled", "isStandardizedPolicyFormatEnabled", "isCertWalletCtaOrModuleEnabled", "isBarcodeBelowPoliciesEnabled", "isHideParkReservationsForSharedEntitlementsEnabled", "isHideMrmForSharedEntitlementsEnabled", "isMediaReadinessModuleEnabled", "getModifiableExpiredTicketBannerString", "getParkReservationsString", "category", "getParkReservationsParkName", "getParkReservationsImageUrl", "getParkReservationsCtaString", "getAdmissionString", "getAdmissionParkName", "getAdmissionImageUrl", "getAdmissionCtaContent", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface CouchbaseResourceManager {
    @NotNull
    String getAccessibilityLabelsString(@NotNull String key);

    @NotNull
    String getActionCtaTrayString(@NotNull String key);

    @NotNull
    String getAdmissionCtaContent(@NotNull String category, @NotNull String key);

    @NotNull
    String getAdmissionImageUrl(@NotNull String key);

    @NotNull
    String getAdmissionParkName(@NotNull String key);

    @NotNull
    String getAdmissionString(@NotNull String category, @NotNull String key);

    @NotNull
    String getApRenewCTAString(@NotNull String key);

    @NotNull
    String getApUpgradeCTAString(@NotNull String key);

    @NotNull
    String getBlockedPassColor();

    @NotNull
    String getBlockedPassString(@NotNull String key);

    @NotNull
    String getBlockedPassTextColor();

    @NotNull
    String getBlockoutCalendarString(@NotNull String key);

    @NotNull
    String getBottomDisclaimerString(@NotNull String key);

    @NotNull
    String getCalendarPath(@NotNull String key);

    @NotNull
    String getCategoryBottomImage(@NotNull String key);

    @NotNull
    String getCategoryColor(@NotNull String key);

    @NotNull
    String getCategoryTextColor(@NotNull String key);

    @NotNull
    String getCategoryTopImage(@NotNull String key);

    @NotNull
    String getCombinedApAndTicketUpgradeBanner(@NotNull String key);

    @NotNull
    String getCombinedApAndTicketUpgradeRestrictedBanner(@NotNull String key);

    @NotNull
    String getConfig(@NotNull String key);

    @NotNull
    String getEmptyStateString(@NotNull String key);

    @NotNull
    String getEntitlementCarouselString(@NotNull String key);

    @NotNull
    String getErrorMessageString(@NotNull String key);

    @NotNull
    String getEventCodeString(@NotNull String key);

    @NotNull
    String getExchangeCertificateBottomImage();

    @NotNull
    String getExchangeCertificateColor();

    @NotNull
    String getExchangeCertificateTextColor();

    @NotNull
    String getExchangeCertificateTopImage();

    @NotNull
    String getExpiredTicketColor();

    @NotNull
    String getExpiredTicketTextColor();

    @NotNull
    String getFutureValidStartDateColor();

    @NotNull
    String getFutureValidStartDateTextColor();

    @NotNull
    String getGeneralLabelsString(@NotNull String key);

    boolean getHideBarcodeListCategories(@NotNull String key);

    boolean getHideBarcodeListExchangeCertificate();

    boolean getHideBarcodeListMainEntrancePass();

    boolean getHideBarcodeListProductInstances(@NotNull String key);

    boolean getHideBarcodeListProductTypes(@NotNull String key);

    boolean getHideBarcodeListSkus(@NotNull String key);

    boolean getHideBarcodeListToggle(@NotNull String key);

    boolean getHideTicketUsageCategories(@NotNull String key);

    boolean getHideTicketUsageExchangeCertificate();

    boolean getHideTicketUsageMainEntrancePass();

    boolean getHideTicketUsageProductInstances(@NotNull String key);

    boolean getHideTicketUsageProductTypes(@NotNull String key);

    boolean getHideTicketUsageSkus(@NotNull String key);

    @NotNull
    String getMainEntrancePassBottomImage();

    @NotNull
    String getMainEntrancePassColor();

    @NotNull
    String getMainEntrancePassTextColor();

    @NotNull
    String getMainEntrancePassTopImage();

    @NotNull
    String getMinAppVersion(@NotNull String key);

    @NotNull
    String getMobileBannerString(@NotNull String key);

    @NotNull
    String getModifiableExpiredTicketBannerString(@NotNull String key);

    @NotNull
    String getOgaUsageOgaLabel();

    @NotNull
    String getOgaUsageProductInstanceLabel(@NotNull String key);

    @NotNull
    String getOgaUsageSkuLabel(@NotNull String key);

    @NotNull
    String getParkReservationsCtaString(@NotNull String category, @NotNull String key);

    @NotNull
    String getParkReservationsImageUrl(@NotNull String key);

    @NotNull
    String getParkReservationsParkName(@NotNull String key);

    @NotNull
    String getParkReservationsString(@NotNull String category, @NotNull String key);

    @NotNull
    String getPassportdetailString(@NotNull String key);

    @NotNull
    String getProductInstanceBottomImage(@NotNull String key);

    @NotNull
    String getProductInstanceColor(@NotNull String key);

    @NotNull
    String getProductInstanceTextColor(@NotNull String key);

    @NotNull
    String getProductInstanceTopImage(@NotNull String key);

    @NotNull
    String getProductTypeBottomImage(@NotNull String key);

    @NotNull
    String getProductTypeColor(@NotNull String key);

    @NotNull
    String getProductTypeTextColor(@NotNull String key);

    @NotNull
    String getProductTypeTopImage(@NotNull String key);

    @NotNull
    String getReassignEntitlementString(@NotNull String key);

    @NotNull
    String getReservationsNoBlockoutDatesString(@NotNull String key);

    @NotNull
    String getReservationsString(@NotNull String key);

    @NotNull
    String getSkuBottomImage(@NotNull String key);

    @NotNull
    String getSkuColor(@NotNull String key);

    @NotNull
    String getSkuTextColor(@NotNull String key);

    @NotNull
    String getSkuTopImage(@NotNull String key);

    @NotNull
    String getTopNavigationString(@NotNull String key);

    @NotNull
    String getTopNavigationTrayString(@NotNull String key);

    @NotNull
    String getWithinValidityWindowColor();

    @NotNull
    String getWithinValidityWindowTextColor();

    boolean isApRenewalsConnectedGuestsEnabled();

    boolean isBarcodeBelowPoliciesEnabled();

    boolean isCertWalletCtaOrModuleEnabled();

    boolean isHideMrmForSharedEntitlementsEnabled();

    boolean isHideParkReservationsForSharedEntitlementsEnabled();

    boolean isMediaReadinessModuleEnabled();

    boolean isStandardizedPolicyFormatEnabled();

    boolean isUpgradePassDuringRenewalWindowEnabled();

    boolean isUseCountEnabled();
}
