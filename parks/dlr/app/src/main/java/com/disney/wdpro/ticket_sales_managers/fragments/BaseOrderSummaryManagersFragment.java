package com.disney.wdpro.ticket_sales_managers.fragments;

import android.os.Bundle;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorType;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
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

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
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

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.ticketSalesCheckoutManager = ((TicketSalesManagersProvider) getActivity().getApplication()).getTicketSalesManagersComponent().getTicketSalesCheckoutManager();
    }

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
        if (createTicketOrderEvent.getThrowable() == null || !(createTicketOrderEvent.getThrowable() instanceof j0)) {
            numValueOf = null;
        } else {
            i0 error = createTicketOrderEvent.getThrowable().getError();
            if (error != null && (errors = error.getErrors()) != null && !errors.isEmpty()) {
                i0.a aVar = (i0.a) errors.get(0);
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
                trackPurchaseOrderError(stringResolvingGlueText, stringResolvingGlueText2, (purchaseTicketOrderEvent.getThrowable() == null || !(purchaseTicketOrderEvent.getThrowable() instanceof j0)) ? null : Integer.valueOf(purchaseTicketOrderEvent.getThrowable().getStatusCode()));
                baseOrderSummaryManagersFragment = this;
                baseOrderSummaryManagersFragment.displayErrors(stringResolvingGlueText, stringResolvingGlueText2, BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN, false, true, getString(R.string.common_ok), (String) null);
                purchaseTicketOrderEvent.getTicketOrderFormId();
            }
        } else {
            baseOrderSummaryManagersFragment = this;
            baseOrderSummaryManagersFragment.parseAndDisplayErrors(purchaseTicketOrderEvent.getThrowable(), BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN);
            purchaseTicketOrderEvent.getTicketOrderFormId();
            purchaseTicketOrderEvent.getThrowable();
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

    protected final void parseAndDisplayErrors(Throwable th, BaseOrderSummaryFragment.FragmentStateOnError fragmentStateOnError) {
        BookingApiErrorMessageInterface.ErrorMessage message = getErrorMessageProvider().getMessage(BookingApiErrorType.UNKNOWN);
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
        String str = message.body;
        if (th != null) {
            if (th instanceof j0) {
                j0 j0Var = (j0) th;
                i0 error = j0Var.getError();
                List<i0.a> errors = error != null ? error.getErrors() : null;
                if (errors == null || errors.isEmpty()) {
                    String.format("Error Unknown: PurchaseTicketOrder() - HTTP Status: %s - Status Message: %s - Exception: %s - Exception Message: %s", Integer.valueOf(j0Var.getStatusCode()), j0Var.getStatusMessage(), j0Var.toString(), j0Var.getMessage());
                } else {
                    i0.a aVar = (i0.a) errors.get(0);
                    String strE = y.e(aVar.getMessage());
                    BookingApiErrorMessageInterface.ErrorMessage message2 = getErrorMessageProvider().getMessage(aVar);
                    String str2 = message2.title;
                    str = message2.body;
                    trackPurchaseOrderError(str2, str, Integer.valueOf(j0Var.getStatusCode()));
                    for (i0.a aVar2 : errors) {
                        BookingApiErrorMessageInterface.ErrorMessage message3 = getErrorMessageProvider().getMessage(aVar2);
                        String.format("Error: PurchaseTicketOrder() - Type: %s - Title: %s - Message: %s - Debug Description: %s Http Status code %s", aVar2.getTypeId(), message3.title, message3.body, strE, Integer.valueOf(j0Var.getStatusCode()));
                    }
                    stringResolvingGlueText = str2;
                }
            } else if (th instanceof IOException) {
                stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_purchase_lost_connection_title);
                str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getConnectionLostMessageResource()));
                fragmentStateOnError = BaseOrderSummaryFragment.FragmentStateOnError.NAVIGATE_TO_HOME_SCREEN;
                String.format("Error IO: PurchaseTicketOrder() - Exception: %s - Exception Message: %s", th.toString(), th.getMessage());
            } else if (th instanceof DirtyWordFoundException) {
                str = ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(th.getMessage());
            } else {
                String.format("Error Unknown: PurchaseTicketOrder() - Exception: %s - Exception Message: %s", th.toString(), th.getMessage());
            }
        }
        displayErrors(stringResolvingGlueText, str, fragmentStateOnError, false, true, getString(R.string.common_ok), (String) null);
    }

    protected void purchaseTicketOrder(HashMap<SupportedPaymentType, Class<?>> map) {
        getTicketOrderForm().getProductCategoryType();
        this.ticketSalesCheckoutManager.purchaseTicketOrder(getTicketOrderForm(), map, ((SalesBaseFragment) this).productCategoryDetails);
    }

    protected void showGenericError() {
        displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(R.string.ticket_sales_common_error_message)), BaseOrderSummaryFragment.FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), (String) null);
    }
}
