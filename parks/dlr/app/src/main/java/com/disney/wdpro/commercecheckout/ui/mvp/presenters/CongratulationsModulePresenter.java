package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.CongratulationsModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CongratulationsModulePresenter extends BaseConfirmationPresenter {
    private CongratulationsModuleView congratulationsModuleViewView;
    private ExpressCheckoutModel expressCheckoutModel;
    private CommerceCheckoutResourceProvider resourceProvider;

    public CongratulationsModulePresenter(Bus bus, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CommerceCheckoutDataManager commerceCheckoutDataManager, CongratulationsModuleView congratulationsModuleView) {
        super(bus);
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.congratulationsModuleViewView = congratulationsModuleView;
        congratulationsModuleView.init(this, checkoutResourceManager);
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.congratulationsModuleViewView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        super.onViewInflated();
        ExpressCheckoutModel expressCheckoutModel = this.expressCheckoutModel;
        if (expressCheckoutModel == null) {
            this.congratulationsModuleViewView.showCongratulationsView(false);
            return;
        }
        if (!BookingStatus.BOOKED.equals(expressCheckoutModel.getBookingStatus())) {
            this.congratulationsModuleViewView.showCongratulationsView(false);
            return;
        }
        this.congratulationsModuleViewView.showCongratulationsView(true);
        this.congratulationsModuleViewView.setCongratulationsHeader(this.resourceProvider.getCongratulationsHeader());
        this.congratulationsModuleViewView.setCongratulationsSubheader(this.resourceProvider.getCongratulationsSubheader());
        ExpressCheckoutModel.OrderItem orderItem = (ExpressCheckoutModel.OrderItem) this.expressCheckoutModel.getOrderItems().get(0);
        this.congratulationsModuleViewView.setConfirmationCode(orderItem.getConfirmationNumber());
        this.congratulationsModuleViewView.setConfirmationCodeAccessibility(AccessibilityUtils.buildConfirmationCodeAccessibility(orderItem.getConfirmationNumber(), this.resourceProvider.getZeroAccessibilityText()));
        this.congratulationsModuleViewView.setCongratulationsText(String.format(this.resourceProvider.getCongratulationsText(), this.expressCheckoutModel.getConfirmationEmail()).replace("[email]", this.expressCheckoutModel.getConfirmationEmail()));
    }
}
