package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.TicketInstructionsModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TicketInstructionsPresenter extends BaseConfirmationPresenter {
    private static final String DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER = "{CONFIRMATION_NUMBER}";
    private ExpressCheckoutModel expressCheckoutModel;
    private CommerceCheckoutResourceProvider resourceProvider;
    private TicketInstructionsModuleView ticketInstructionsModuleView;

    public TicketInstructionsPresenter(Bus bus, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CommerceCheckoutDataManager commerceCheckoutDataManager, TicketInstructionsModuleView ticketInstructionsModuleView) {
        super(bus);
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.ticketInstructionsModuleView = ticketInstructionsModuleView;
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
        ticketInstructionsModuleView.init(this, checkoutResourceManager);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.ticketInstructionsModuleView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        this.ticketInstructionsModuleView.setTicketInstructionsHeader(this.resourceProvider.getTicketInstructionsHeader());
        if (!BookingStatus.BOOKED.equals(this.expressCheckoutModel.getBookingStatus())) {
            this.ticketInstructionsModuleView.showTicketInstructionsView(false);
            return;
        }
        this.ticketInstructionsModuleView.showTicketInstructionsView(true);
        ExpressCheckoutModel.OrderItem orderItem = (ExpressCheckoutModel.OrderItem) this.expressCheckoutModel.getOrderItems().get(0);
        if (orderItem.getConfirmationNumber() != null) {
            this.ticketInstructionsModuleView.setTicketInstructionsDescription(String.format(this.resourceProvider.getTicketInstructionsDescription(), orderItem.getConfirmationNumber()).replace("[confirmationNumber]", orderItem.getConfirmationNumber()));
        }
        if (!this.resourceProvider.showMethodDescriptionFromDeliveryOption()) {
            if (orderItem.getConfirmationNumber() != null) {
                this.ticketInstructionsModuleView.setTicketDeliveryMethodDescription(String.format(this.resourceProvider.getTicketInstructionsDescription(), orderItem.getConfirmationNumber()).replace("[confirmationNumber]", orderItem.getConfirmationNumber()));
                return;
            }
            return;
        }
        ExpressCheckoutModel.DeliveryOption.DisplayDeliveryMethodDescription displayDeliveryMethodDescription = this.expressCheckoutModel.getSelectedDeliveryOption().getDisplayDeliveryMethodDescription();
        if (displayDeliveryMethodDescription.getBody() != null) {
            String body = displayDeliveryMethodDescription.getBody();
            if (body != null && body.contains(DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER) && orderItem.getConfirmationNumber() != null) {
                body = body.replace(DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER, orderItem.getConfirmationNumber());
            }
            this.ticketInstructionsModuleView.setTicketDeliveryMethodDescription(body);
        }
        if (displayDeliveryMethodDescription.getHeader() != null) {
            this.ticketInstructionsModuleView.setTicketInstructionsHeader(displayDeliveryMethodDescription.getHeader());
        }
    }
}
