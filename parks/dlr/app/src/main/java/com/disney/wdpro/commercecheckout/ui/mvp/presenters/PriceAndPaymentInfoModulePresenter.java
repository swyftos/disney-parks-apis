package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.PriceAndPaymentInfoModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.helper.CreditCardInfoHelper;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.model.CreditCardInfo;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commercecheckout.util.CardPaymentMethodUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.google.common.base.y;
import com.squareup.otto.Bus;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class PriceAndPaymentInfoModulePresenter extends BaseConfirmationPresenter {
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    protected CheckoutPaymentMethodsManager checkoutPaymentMethodsManager;
    private final CreditCardInfoHelper creditCardInfoHelper;
    protected final SimpleDateFormat dateFormat;
    protected ExpressCheckoutModel expressCheckoutModel;
    protected boolean isPendedOrder;
    protected PriceAndPaymentInfoModuleView priceAndPaymentInfoModuleView;
    private final RemoteConfiguration remoteConfiguration;
    protected CommerceCheckoutResourceProvider resourceProvider;
    protected TicketOrderItemListProvider ticketOrderItemListProvider;
    protected x time;

    public PriceAndPaymentInfoModulePresenter(Bus bus, x xVar, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CheckoutBody checkoutBody, CommerceCheckoutDataManager commerceCheckoutDataManager, PriceAndPaymentInfoModuleView priceAndPaymentInfoModuleView, CheckoutPaymentMethodsManager checkoutPaymentMethodsManager, CreditCardInfoHelper creditCardInfoHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(bus);
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.priceAndPaymentInfoModuleView = priceAndPaymentInfoModuleView;
        this.checkoutPaymentMethodsManager = checkoutPaymentMethodsManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.time = xVar;
        this.dateFormat = new SimpleDateFormat("MMMM dd, yyyy", xVar.r());
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
        priceAndPaymentInfoModuleView.init(this, checkoutResourceManager);
        this.creditCardInfoHelper = creditCardInfoHelper;
        if (checkoutBody instanceof TicketOrderItemListProvider) {
            this.ticketOrderItemListProvider = (TicketOrderItemListProvider) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + TicketOrderItemListProvider.class.getSimpleName());
    }

    private void showBookingDateInformation(Date date, TicketOrderItem ticketOrderItem) {
        this.priceAndPaymentInfoModuleView.showOrderDate(true);
        this.priceAndPaymentInfoModuleView.setOrderDate(this.resourceProvider.getPriceAndPaymentInfoOrderDate(), this.dateFormat.format(date));
        Date validityEndDate = ticketOrderItem.isFlex() ? ticketOrderItem.getValidityEndDate() : ticketOrderItem.getValidityStartDate();
        showFirstValidTicketDate(!y.b(this.resourceProvider.getPriceAndPaymentInfoFirstValidTicketDate()));
        if (validityEndDate == null || !this.resourceProvider.showValidTicketDate()) {
            showFirstValidTicketDate(false);
        } else {
            this.priceAndPaymentInfoModuleView.setFirstValidTicketDate(this.resourceProvider.getPriceAndPaymentInfoFirstValidTicketDate(), this.dateFormat.format(validityEndDate));
        }
    }

    private void showFirstValidTicketDate(boolean z) {
        this.priceAndPaymentInfoModuleView.showFirstValidTicketDate(z && !this.isPendedOrder);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.priceAndPaymentInfoModuleView;
    }

    public void loadData() {
        CreditCardInfo creditCardInfoBuildCreditCardInfo = this.creditCardInfoHelper.buildCreditCardInfo();
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDisneyVisaComplianceArtUpdate", String.class), false);
        if (creditCardInfoBuildCreditCardInfo != null) {
            String cardImageFromCardType = CardPaymentMethodUtils.getCardImageFromCardType(creditCardInfoBuildCreditCardInfo.getCreditCardIssuerName());
            String monthlyPaymentAmount = creditCardInfoBuildCreditCardInfo.getMonthlyPaymentAmount();
            if (monthlyPaymentAmount != null) {
                this.priceAndPaymentInfoModuleView.setMonthlyPaymentInfo(cardImageFromCardType, creditCardInfoBuildCreditCardInfo.getCreditCardInfoString(), creditCardInfoBuildCreditCardInfo.getCreditCardType(), creditCardInfoBuildCreditCardInfo.getCreditCardIssuerName(), monthlyPaymentAmount, creditCardInfoBuildCreditCardInfo.getCreditCardEnding(), zB);
            } else {
                this.priceAndPaymentInfoModuleView.setCreditCardInfo(cardImageFromCardType, creditCardInfoBuildCreditCardInfo.getCreditCardInfoString(), creditCardInfoBuildCreditCardInfo.getCreditCardType(), creditCardInfoBuildCreditCardInfo.getAmountCharged(), creditCardInfoBuildCreditCardInfo.getCreditCardEnding(), zB);
            }
        } else {
            this.priceAndPaymentInfoModuleView.setCreditCardInfoNotAvailable(this.resourceProvider.getPriceAndPaymentCreditCardInfoNotAvailable());
        }
        TicketOrderItem ticketOrderItem = (TicketOrderItem) this.ticketOrderItemListProvider.getTicketOrderItemList().get(0);
        Date bookingDate = this.expressCheckoutModel.getBookingDate();
        if (bookingDate == null && this.isPendedOrder) {
            bookingDate = this.time.i().getTime();
        }
        if (bookingDate != null) {
            showBookingDateInformation(bookingDate, ticketOrderItem);
        } else {
            this.priceAndPaymentInfoModuleView.showOrderDate(false);
            showFirstValidTicketDate(false);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        this.isPendedOrder = BookingStatus.PENDED.equals(this.expressCheckoutModel.getBookingStatus());
        this.priceAndPaymentInfoModuleView.setPriceAndPaymentInfoHeader(this.resourceProvider.getPriceAndPaymentInfoHeader());
        loadData();
    }
}
