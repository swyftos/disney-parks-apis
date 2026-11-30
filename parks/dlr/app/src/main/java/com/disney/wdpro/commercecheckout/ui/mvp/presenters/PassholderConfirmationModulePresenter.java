package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.PassholderConfirmationModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commons.n;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class PassholderConfirmationModulePresenter extends BaseConfirmationPresenter {
    private CheckoutResourceManager checkoutResourceManager;
    private ExpressCheckoutModel expressCheckoutModel;
    private n parkAppConfiguration;
    private final PassholderConfirmationModuleView passholderConfirmationModuleView;
    private CommerceCheckoutResourceProvider resourceProvider;

    public PassholderConfirmationModulePresenter(Bus bus, n nVar, PassholderConfirmationModuleView passholderConfirmationModuleView, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, ExpressCheckoutModel expressCheckoutModel, CheckoutResourceManager checkoutResourceManager) {
        super(bus);
        this.parkAppConfiguration = nVar;
        this.passholderConfirmationModuleView = passholderConfirmationModuleView;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.expressCheckoutModel = expressCheckoutModel;
        this.checkoutResourceManager = checkoutResourceManager;
        passholderConfirmationModuleView.init(this, checkoutResourceManager);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.passholderConfirmationModuleView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        super.onViewInflated();
        ExpressCheckoutModel expressCheckoutModel = this.expressCheckoutModel;
        if (expressCheckoutModel != null && BookingStatus.PENDED.equals(expressCheckoutModel.getBookingStatus())) {
            this.passholderConfirmationModuleView.hide();
            return;
        }
        this.passholderConfirmationModuleView.loadImage(this.checkoutResourceManager.getConfirmationPageImageUrl());
        this.passholderConfirmationModuleView.setThankYouTextView(this.checkoutResourceManager.getConfirmation(CheckoutCouchbaseConstants.THANK_YOU));
        this.passholderConfirmationModuleView.showWelcomeText(this.resourceProvider.isApConfirmationWelcomeMessageEnabled());
        this.passholderConfirmationModuleView.setWelcomeTextView(this.checkoutResourceManager.getConfirmation(CheckoutCouchbaseConstants.WELCOME));
    }
}
