package com.disney.wdpro.ticket_sales_managers.fragments;

import android.os.Bundle;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorType;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.DirtyWordFoundException;
import com.disney.wdpro.ticket_sales_managers.CreateTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager;
import com.disney.wdpro.ticket_sales_managers.PurchaseTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersProvider;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BaseOrderSummaryManagersFragment extends BaseOrderSummaryFragment {
    protected GeneralTicketSalesCheckoutManager ticketSalesCheckoutManager;

    protected final TicketOrderForm buildNewOrderForm() {
        return buildOrder(this.ticketSalesCheckoutManager, ((BaseOrderSummaryFragment) this).selectedTicketProducts);
    }

    protected final void cancelOldOrders() {
        SelectedTicketProducts selectedTicketProducts = ((BaseOrderSummaryFragment) this).selectedTicketProducts;
        if (selectedTicketProducts != null) {
            this.ticketSalesCheckoutManager.cancelOldOrders(selectedTicketProducts.getSessionId(), (Calendar) ((BaseOrderSummaryFragment) this).selectedTicketProducts.getSellableOnDate().h());
        }
    }

    protected void createOrderOnServer() {
        if (this.ticketSalesCheckoutManager.getSafeOrderId(Long.valueOf(getTicketOrderForm().getFormId())) == null) {
            this.ticketSalesCheckoutManager.createTicketOrder(getTicketOrderForm(), ((SalesBaseFragment) this).productCategoryDetails);
            startProgressCreateOrder();
        }
    }

    protected abstract BookingApiErrorMessageInterface getErrorMessageProvider();

    protected boolean isBookingStatusValidToNavigateToConfirmationScreen(BookingStatus bookingStatus) {
        return bookingStatus == BookingStatus.BOOKED || bookingStatus == BookingStatus.PENDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.ticketSalesCheckoutManager = ((TicketSalesManagersProvider) getActivity().getApplication()).getTicketSalesManagersComponent().getTicketSalesCheckoutManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onCreateTicketOrderEvent(CreateTicketOrderEvent createTicketOrderEvent) {
        Integer numValueOf;
        List errors;
        long jLongValue = createTicketOrderEvent.getOrderFormId().longValue();
        if (getTicketOrderForm() == null || getTicketOrderForm().getFormId() != jLongValue) {
            return;
        }
        stopProgressCreateOrder();
        if (isFragmentClosing()) {
            return;
        }
        if (createTicketOrderEvent.isSuccess()) {
            createTicketOrderEvent.getOrderFormId();
            renderTicketOrderForm();
            return;
        }
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
        String str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource()));
        if (createTicketOrderEvent.getThrowable() == null || !(createTicketOrderEvent.getThrowable() instanceof i0)) {
            numValueOf = null;
        } else {
            h0 error = createTicketOrderEvent.getThrowable().getError();
            if (error != null && (errors = error.getErrors()) != null && !errors.isEmpty()) {
                h0.a aVar = (h0.a) errors.get(0);
                if (aVar.getSystemErrorCode() != null && aVar.getSystemErrorCode().equals("072102")) {
                    str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getNotAdultErrorMessageResource()));
                }
            }
            numValueOf = Integer.valueOf(createTicketOrderEvent.getThrowable().getStatusCode());
        }
        String str2 = str;
        Integer num = numValueOf;
        displayErrors(stringResolvingGlueText, str2, BaseOrderSummaryFragment.FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), (String) null);
        trackCreateOrderError(stringResolvingGlueText, str2, num);
        createTicketOrderEvent.getOrderFormId();
        createTicketOrderEvent.getThrowable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onPurchaseTicketOrderEvent(PurchaseTicketOrderEvent purchaseTicketOrderEvent) {
        BaseOrderSummaryManagersFragment baseOrderSummaryManagersFragment;
        long ticketOrderFormId = purchaseTicketOrderEvent.getTicketOrderFormId();
        if (isVisible()) {
            getActivity().getWindow().clearFlags(128);
        }
        if (getTicketOrderForm() == null || getTicketOrderForm().getFormId() != ticketOrderFormId || isFragmentClosing() || !getActionListener().isInPurchaseFlow()) {
            return;
        }
        boolean z = true;
        if (purchaseTicketOrderEvent.isSuccess()) {
            purchaseTicketOrderEvent.getTicketOrderFormId();
            if (isBookingStatusValidToNavigateToConfirmationScreen(this.ticketSalesCheckoutManager.getCurrentBookingStatus(getTicketOrderForm()))) {
                baseOrderSummaryManagersFragment = this;
                z = false;
            } else {
                String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
                String stringResolvingGlueText2 = ((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP ? getStringResolvingGlueText(R.string.ticket_sales_max_pass_pending_error) : ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource()));
                trackPurchaseOrderError(stringResolvingGlueText, stringResolvingGlueText2, (purchaseTicketOrderEvent.getThrowable() == null || !(purchaseTicketOrderEvent.getThrowable() instanceof i0)) ? null : Integer.valueOf(purchaseTicketOrderEvent.getThrowable().getStatusCode()));
                BaseOrderSummaryManagersFragment baseOrderSummaryManagersFragment2 = this;
                baseOrderSummaryManagersFragment2.displayErrors(stringResolvingGlueText, stringResolvingGlueText2, BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN, false, true, getString(R.string.common_ok), (String) null);
                purchaseTicketOrderEvent.getTicketOrderFormId();
                baseOrderSummaryManagersFragment = baseOrderSummaryManagersFragment2;
            }
        } else {
            BaseOrderSummaryManagersFragment baseOrderSummaryManagersFragment3 = this;
            baseOrderSummaryManagersFragment3.parseAndDisplayErrors(purchaseTicketOrderEvent.getThrowable(), BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN);
            purchaseTicketOrderEvent.getTicketOrderFormId();
            purchaseTicketOrderEvent.getThrowable();
            baseOrderSummaryManagersFragment = baseOrderSummaryManagersFragment3;
        }
        baseOrderSummaryManagersFragment.clearCVV2FromSelectedPaymentMethod();
        if (z) {
            baseOrderSummaryManagersFragment.stopProgressPurchaseTicketOrder();
            baseOrderSummaryManagersFragment.updateCCButtonVisibilities();
            baseOrderSummaryManagersFragment.setPurchaseTicketButtonVisibility(0, false);
        } else {
            baseOrderSummaryManagersFragment.moveToConfirmationScreen();
            baseOrderSummaryManagersFragment.getActionListener().cleanupData();
        }
        baseOrderSummaryManagersFragment.getActionListener().setIsInPurchaseFlow(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void parseAndDisplayErrors(Throwable th2, BaseOrderSummaryFragment.FragmentStateOnError fragmentStateOnError) {
        BookingApiErrorMessageInterface.ErrorMessage message = getErrorMessageProvider().getMessage(BookingApiErrorType.UNKNOWN);
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
        String str = message.body;
        if (th2 != null) {
            if (th2 instanceof i0) {
                i0 i0Var = (i0) th2;
                h0 error = i0Var.getError();
                List<h0.a> errors = error != null ? error.getErrors() : null;
                if (errors == null || errors.isEmpty()) {
                    String.format("Error Unknown: PurchaseTicketOrder() - HTTP Status: %s - Status Message: %s - Exception: %s - Exception Message: %s", Integer.valueOf(i0Var.getStatusCode()), i0Var.getStatusMessage(), i0Var.toString(), i0Var.getMessage());
                } else {
                    h0.a aVar = (h0.a) errors.get(0);
                    String strE = y.e(aVar.getMessage());
                    BookingApiErrorMessageInterface.ErrorMessage message2 = getErrorMessageProvider().getMessage(aVar);
                    String str2 = message2.title;
                    str = message2.body;
                    trackPurchaseOrderError(str2, str, Integer.valueOf(i0Var.getStatusCode()));
                    for (h0.a aVar2 : errors) {
                        BookingApiErrorMessageInterface.ErrorMessage message3 = getErrorMessageProvider().getMessage(aVar2);
                        String.format("Error: PurchaseTicketOrder() - Type: %s - Title: %s - Message: %s - Debug Description: %s Http Status code %s", aVar2.getTypeId(), message3.title, message3.body, strE, Integer.valueOf(i0Var.getStatusCode()));
                    }
                    stringResolvingGlueText = str2;
                }
            } else if (th2 instanceof IOException) {
                stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_purchase_lost_connection_title);
                str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getConnectionLostMessageResource()));
                fragmentStateOnError = BaseOrderSummaryFragment.FragmentStateOnError.NAVIGATE_TO_HOME_SCREEN;
                String.format("Error IO: PurchaseTicketOrder() - Exception: %s - Exception Message: %s", th2.toString(), th2.getMessage());
            } else if (th2 instanceof DirtyWordFoundException) {
                str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(th2.getMessage());
            } else {
                String.format("Error Unknown: PurchaseTicketOrder() - Exception: %s - Exception Message: %s", th2.toString(), th2.getMessage());
            }
        }
        displayErrors(stringResolvingGlueText, str, fragmentStateOnError, false, true, getString(R.string.common_ok), (String) null);
    }

    protected void purchaseTicketOrder(HashMap<SupportedPaymentType, Class<?>> map) {
        getTicketOrderForm().getProductCategoryType();
        this.ticketSalesCheckoutManager.purchaseTicketOrder(getTicketOrderForm(), map, ((SalesBaseFragment) this).productCategoryDetails);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void showGenericError() {
        displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(R.string.ticket_sales_common_error_message)), BaseOrderSummaryFragment.FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), (String) null);
    }
}
