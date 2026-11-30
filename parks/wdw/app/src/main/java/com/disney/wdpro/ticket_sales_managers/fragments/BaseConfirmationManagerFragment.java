package com.disney.wdpro.ticket_sales_managers.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager;
import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersComponent;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersProvider;
import java.text.DateFormat;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BaseConfirmationManagerFragment extends BaseConfirmationFragment {
    private static final String SAVE_ORDER_CONFIRMATION = "SAVE_ORDER_CONFIRMATION";

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    protected PurchaseConfirmation confirmation;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    private GeneralTicketSalesCheckoutManager ticketSalesCheckoutManager;
    private TicketSalesManagersComponent ticketSalesManagersComponent;

    public static final class ConfirmationTitles {
        private final int bookedTitleResourceId;
        private final int pendingTitleResourceId;

        public ConfirmationTitles(int i, int i2) {
            this.bookedTitleResourceId = i;
            this.pendingTitleResourceId = i2;
        }
    }

    public interface NextCallToActionUiHelper {
        void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation);
    }

    public interface OrderPlacedUiHelper {
        void updateOrderPlacedUi(PurchaseConfirmation purchaseConfirmation);
    }

    public static final class TextViewPair {
        private final CharSequence text;
        private final TextView textView;

        public TextViewPair(TextView textView, CharSequence charSequence) {
            this.textView = textView;
            this.text = charSequence;
        }

        public static TextViewPair create(TextView textView, CharSequence charSequence) {
            return new TextViewPair(textView, charSequence);
        }
    }

    private String formatDescription(String str) {
        return str.replaceAll("\\\\\\\\n", " <br /> ");
    }

    private void renderOrderConfirmation(PurchaseConfirmation purchaseConfirmation) {
        BookingStatus orderStatus = purchaseConfirmation.getOrderStatus();
        if (orderStatus != BookingStatus.BOOKED && orderStatus != BookingStatus.PENDED) {
            throw new IllegalStateException("Wrong Booking status: " + orderStatus);
        }
        setTitle(purchaseConfirmation);
        getOrderPlacedHelper().updateOrderPlacedUi(purchaseConfirmation);
        updateConfirmationNumberUi(purchaseConfirmation);
        updateDeliveryInstructionsUi(purchaseConfirmation);
        updateConfirmationDate();
        updatePricePaymentSummaryUi(purchaseConfirmation);
        updateNextCallToActionUi(purchaseConfirmation);
        renderRemainingUi(purchaseConfirmation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setTitle(PurchaseConfirmation purchaseConfirmation) {
        ConfirmationTitles confirmationTitles = getConfirmationTitles(purchaseConfirmation);
        setTitle(getText(purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED ? confirmationTitles.bookedTitleResourceId : confirmationTitles.pendingTitleResourceId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateConfirmationDate() {
        setConfirmationDate(getString(R.string.ticket_sales_order_confirmation_payment_date_value, DateFormat.getDateInstance(1).format(this.confirmation.getBookingDate().getTime())));
    }

    private void updateConfirmationNumberUi(PurchaseConfirmation purchaseConfirmation) {
        updateConfirmationNumberUi(purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED ? formatConfirmationNumbers(purchaseConfirmation) : null);
    }

    private void updateDeliveryInstructionsUi(PurchaseConfirmation purchaseConfirmation) {
        CharSequence deliveryInstructionsBodySpanned;
        String confirmationNumbers = formatConfirmationNumbers(purchaseConfirmation);
        CharSequence charSequence = null;
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED && purchaseConfirmation.getWillCallDeliveryMethodDescription().d()) {
            DeliveryOption.DisplayDeliveryMethodDescription displayDeliveryMethodDescription = (DeliveryOption.DisplayDeliveryMethodDescription) purchaseConfirmation.getWillCallDeliveryMethodDescription().c();
            String strTrim = displayDeliveryMethodDescription.getHeader().d() ? Html.fromHtml((String) displayDeliveryMethodDescription.getHeader().c()).toString().trim() : null;
            deliveryInstructionsBodySpanned = displayDeliveryMethodDescription.getBody().d() ? getDeliveryInstructionsBodySpanned(formatDescription((String) displayDeliveryMethodDescription.getBody().c()), confirmationNumbers) : null;
            charSequence = strTrim;
        } else {
            deliveryInstructionsBodySpanned = null;
        }
        updateDeliveryInstructionsUi(charSequence, deliveryInstructionsBodySpanned, confirmationNumbers);
    }

    protected final String formatConfirmationNumbers(PurchaseConfirmation purchaseConfirmation) {
        if (purchaseConfirmation.getConfirmationNumbers().d()) {
            return TextUtils.join(", ", (Set) purchaseConfirmation.getConfirmationNumbers().c());
        }
        return null;
    }

    protected abstract BaseCreditCardInformation getCCInfo();

    protected abstract ConfirmationTitles getConfirmationTitles(PurchaseConfirmation purchaseConfirmation);

    protected abstract CharSequence getDeliveryInstructionsBodySpanned(String str, String str2);

    protected abstract OrderPlacedUiHelper getOrderPlacedHelper();

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.confirmation = bundle.getSerializable(SAVE_ORDER_CONFIRMATION);
        } else {
            this.confirmation = this.ticketSalesCheckoutManager.getPurchaseConfirmation(getTicketOrderFormId());
            getTicketOrderFormId();
            this.ticketSalesCheckoutManager.removeSessionFromStorage(getTicketOrderFormId().longValue());
        }
        renderOrderConfirmation(this.confirmation);
        sendAnalyticsOrderConfirmationState(this.confirmation, getSelectedTicketProducts());
    }

    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ((TicketSalesManagersProvider) activity.getApplication()).getTicketSalesManagersComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TicketSalesManagersComponent ticketSalesManagersComponent = ((TicketSalesManagersProvider) getActivity().getApplication()).getTicketSalesManagersComponent();
        this.ticketSalesManagersComponent = ticketSalesManagersComponent;
        this.ticketSalesCheckoutManager = ticketSalesManagersComponent.getTicketSalesCheckoutManager();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(SAVE_ORDER_CONFIRMATION, this.confirmation);
    }

    protected abstract void renderRemainingUi(PurchaseConfirmation purchaseConfirmation);

    protected abstract void sendAnalyticsOrderConfirmationState(PurchaseConfirmation purchaseConfirmation, SelectedTicketProducts selectedTicketProducts);

    protected abstract void setConfirmationDate(CharSequence charSequence);

    protected abstract void updateConfirmationNumberUi(String str);

    protected abstract void updateDeliveryInstructionsUi(CharSequence charSequence, CharSequence charSequence2, String str);

    /* JADX WARN: Multi-variable type inference failed */
    protected final void updateHeaderBodyUi(TextViewPair textViewPair, TextViewPair textViewPair2, View view) {
        boolean z;
        if (textViewPair2.text != null) {
            if (textViewPair.text != null) {
                textViewPair.textView.setText(textViewPair.text);
                textViewPair.textView.setVisibility(0);
            } else {
                textViewPair.textView.setVisibility(8);
            }
            Spanned spannedFromHtml = Html.fromHtml(textViewPair2.text.toString(), 0);
            String strReplace = spannedFromHtml.toString().replace(getString(R.string.ticket_sales_accessibility_fastpass_name), getString(R.string.ticket_sales_accessibility_fastpass_name_divided));
            textViewPair2.textView.setText(spannedFromHtml);
            textViewPair2.textView.setContentDescription(strReplace);
            textViewPair2.textView.setMovementMethod(LinkMovementMethod.getInstance());
            textViewPair2.textView.setVisibility(0);
            z = true;
        } else {
            textViewPair2.textView.setVisibility(8);
            textViewPair.textView.setVisibility(8);
            z = false;
        }
        if (view != null) {
            if (z) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    protected abstract void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation);

    protected void updatePricePaymentSummaryUi(PurchaseConfirmation purchaseConfirmation) {
        getCCInfo().updateCCInfo((PaymentUsed) purchaseConfirmation.getPaymentUsed().h(), purchaseConfirmation.getAmountPaid(), purchaseConfirmation.getOrderStatus(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDisneyVisaComplianceArtUpdate", String.class), false));
    }
}
