package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.DisplayErrorView;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowView;
import com.disney.wdpro.opp.dine.common.view.OppErrorViewBuilder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface ReviewAndPurchaseView extends BuyFlowView, DisplayErrorView {
    void disableScreenForPromos(boolean z);

    void disableScreenNavigationActions();

    void displayInventoryCheckDialog(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel);

    void displayLoader();

    void displayPromotion(PromotionItemRecyclerModel promotionItemRecyclerModel);

    void displayPromotionsLoader();

    void displayRestaurantClosedError();

    void displayReviewAndPurchaseDetails(ReviewAndPurchaseViewModel reviewAndPurchaseViewModel);

    void displayVisaReminder();

    void displayVisaRemovalWarning();

    void displayWhiteBackgroundLoader();

    void enableBackButtonAndGoToMyOrder();

    void enableScreenNavigationActions();

    void hideLoader();

    void hidePromotionsLoader();

    void hideVisaRemovalWarning();

    void hideWhiteBackgroundLoader();

    void launchOnAddSipAndSavorCardFlow();

    void navigateBackToCart();

    void navigateToDiscountFaq(String str, String str2);

    void navigateToOfferDetails(PromoDetails promoDetails);

    void navigateToOrdersLimitReachedScreen();

    void onPlaceOrder();

    void processPayment();

    void reloadPaymentFragment(PaymentFragmentDataWrapper paymentFragmentDataWrapper);

    void requestLogin(String str);

    void setShouldReinitializePaymentSheet(boolean z);

    void showAppSessionIdChangedError(OppErrorViewBuilder.Builder builder);

    void showArrivalWindowTimesUpScreen(String str, String str2);

    void showCurrentPromotions();

    void showDuplicateOrderDetails(String str);

    void showEntitlementRedemptionError();

    void showErrorBannerFailToProcessCard(String str);

    void showMyOrdersWithErrorMessage(String str);

    void showOrderDetails(OppOrder oppOrder, boolean z);

    void showOrderTotalError();

    void showPaymentSheetError(int i, boolean z);

    void showPlaceOrderInProgressLoader();

    void showSipAndSavorLearnMore();

    void updateCurrentPromotionsLinkLabel(com.disney.wdpro.fnb.commons.adapter.b bVar);

    void updateDiscountFaqLabel(com.disney.wdpro.fnb.commons.adapter.b bVar);

    void updateFooterView(ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel);

    void updatePackagingOptions(PackagingOptionsRecyclerModel packagingOptionsRecyclerModel);

    void updatePromoCodeSection(PromoCodesRecyclerModel promoCodesRecyclerModel);

    void updatePromoItems();

    void updateReviewAndPurchaseDetails(ReviewAndPurchaseViewModel reviewAndPurchaseViewModel);
}
