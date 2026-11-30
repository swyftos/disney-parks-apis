package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.common.MvpPresenter;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.model.CardsProcessedResponse;
import com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes15.dex */
public interface ReviewAndPurchasePresenter extends MvpPresenter<ReviewAndPurchaseView> {

    public static class AppliedAmountChangeEvent extends t<DisplayCard> {
    }

    public static class CanUseNavLinkEvent extends t<CanUseNavLinkDataWrapper> {
    }

    public static class DisplayLoaderEvent extends t {
    }

    public static class FailedCardProcessingEvent extends t<CardsProcessedResponse> {
        public boolean isSocketTimeOutException() {
            return getThrowable() instanceof SocketTimeoutException;
        }

        public boolean isUnSuccessStatusException() {
            i0 throwable = getThrowable();
            return (throwable instanceof i0) && throwable.getStatusCode() == 500;
        }
    }

    public static class LockTotalPriceEvent extends t {
        private boolean canModifyAmount;

        public LockTotalPriceEvent(boolean z) {
            this.canModifyAmount = z;
        }

        public boolean canModifyAmount() {
            return this.canModifyAmount;
        }
    }

    public static class LogPaymentAuthEvent extends t {
    }

    public static class PaymentSheetInitializingEvent extends t {
    }

    public static class PaymentSheetSuccessfulInitializationEvent extends t {
    }

    public static class ReadyToProcessPaymentEvent extends t<ReadyToProcessPaymentDataWrapper> {
    }

    public static class SuccessfulCardProcessingEvent extends t<CardsProcessedResponse> {
    }

    void applyPromoCode(String str, MobileOrderOrderSummaryEventRecorder.ReloadOrderTotalReason reloadOrderTotalReason);

    void fetchOrderDetails(OppSession oppSession);

    int getNonDinePlanSubtotal();

    x getTimeReference();

    void inventoryCheck();

    void navigateBackToCartIfNeededAfterInventoryCheck();

    void onAlcoholCheckChanged(boolean z);

    void onApplySipAndSavorCardClick();

    void onCurrentPromotionsLinkClick();

    void onDiscountsFaqLinkClick();

    void onDismissInventoryCheckDialog(int i, boolean z);

    void onExpandableSelectorButtonClicked(String str);

    void onGoToMyOrderClick();

    void onInventoryCheckGoBack();

    void onLearnMoreLinkClick();

    void onLoginCanceled();

    void onLoginFailure();

    void onLoginSuccess();

    void onPlaceOrderButtonClickedFromInventoryCheck();

    void onPlaceOrderButtonClickedWithInventoryGate();

    void onPromotionSelectionChange(String str, boolean z);

    void onSeeOfferDetailsLinkClick(String str);

    void onSelectorClicked();

    void placeOrder(PlaceOrderArguments placeOrderArguments);

    void recordInventoryCheckHalfStackEvent(String str);

    void retryOrderTotal();

    void setIsPaymentReady(boolean z);

    public static class PaymentSheetRetryToInitializeEvent extends t<Integer> {
        private String errorMessage;

        public PaymentSheetRetryToInitializeEvent() {
            this.errorMessage = null;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public PaymentSheetRetryToInitializeEvent(String str) {
            this.errorMessage = str;
        }
    }

    public static class PaymentSheetFailedInitializationEvent extends t {
        private String errorMessage;
        private int errorType;
        private boolean withRetry;

        public PaymentSheetFailedInitializationEvent(int i, boolean z) {
            this.errorType = i;
            this.withRetry = z;
            this.errorMessage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public int getErrorType() {
            return this.errorType;
        }

        public boolean isWithRetry() {
            return this.withRetry;
        }

        public PaymentSheetFailedInitializationEvent(int i, boolean z, String str) {
            this.errorType = i;
            this.withRetry = z;
            this.errorMessage = str;
        }
    }
}
