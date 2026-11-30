package com.disney.wdpro.opp.dine.restaurant.utils;

import com.disney.wdpro.support.dashboard.Text;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface ResourceWrapper {
    String getATWInvalid();

    String getAccesibilityOrderDetailNumber();

    Text getArrivalWindowExpiredText();

    String getArrivalWindowNotAvailableTimeText();

    String getArrivalWindowRefreshButtonText();

    String getArrivalWindowServiceFailedText();

    String getBreadCrumbErrorPaymentSheetInitialization(int i);

    int getDefaultAllergyFriendlyIcon();

    int getDefaultProductInlineDisclaimerIcon();

    String getErrorCtaName(int i);

    String getFetchAllArrivalWindowsBeginMessage(String str, String str2);

    String getFreezeArrivalWindowBeginMessage(String str);

    String getFreezeArrivalWindowBookingLimitMessage();

    String getGenericErrorMessage();

    String getGenericPaymentErrorMessage();

    String getGiftCardLabelFormat();

    String getGiftCardRemainingBalanceFormat();

    String getInitFailureMessage(int i, int i2);

    String getInitFlowFailureDatabaseErrorMessage();

    String getIsValidOfferId(String str, boolean z);

    String getNegativeNumberFormat();

    String getNegativePriceFormat();

    String getOrderCardPlacedStatusText();

    Text getOrderCardSubtitleText(String str, String str2);

    String getOrderIdMessage(String str);

    String getOrderInformationMessage(String str);

    String getOrderPackagingText();

    String getOriginalPriceLabel();

    String getPlatformInitializationFailed(String str, int i);

    String getProfileDataError();

    String getPullToRefreshFetchOrder(String str);

    String getPullToRefreshFetchOrderSuccess(String str);

    String getPullToRefreshMockedAnimationBegan();

    String getPullToRefreshMockedAnimationFinished();

    String getRestaurantClosedText();

    String getRestaurantsNearMeText();

    String getRewardsCardLabelFormat();

    String getRewardsCardRemainingBalanceFormat();

    String getSomethingWrongText();

    String getString(int i);

    String getSubtotalLabel();

    String getSubtotalPreTaxedLabel();

    String getSwidKeyWithPrefixForAWTBanner(String str);

    String getTaxIncludedLabel();

    String getTaxLabel();

    String getTextNow();

    String getThawWarningRemainingTimeString(int i, int i2);

    String getUnavailableSectionHeaderTitle();
}
