package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.commercecheckout.analytics.managers.ConfirmationAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.ConfirmationMyPlansCTAModuleView;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationMyPlansCTAModulePresenter extends BaseConfirmationPresenter {
    private final ConfirmationAnalyticsManager analyticsManager;
    private final ExitCtaAction exitCtaAction;
    private final CheckoutNavigationHandler navigationHandler;
    private final ConfirmationMyPlansCTAModuleView view;

    public ConfirmationMyPlansCTAModulePresenter(Bus bus, CheckoutResourceManager checkoutResourceManager, ExitCtaAction exitCtaAction, CheckoutNavigationHandler checkoutNavigationHandler, ConfirmationAnalyticsManager confirmationAnalyticsManager, ConfirmationMyPlansCTAModuleView confirmationMyPlansCTAModuleView) {
        super(bus);
        this.view = confirmationMyPlansCTAModuleView;
        this.exitCtaAction = exitCtaAction;
        this.analyticsManager = confirmationAnalyticsManager;
        this.navigationHandler = checkoutNavigationHandler;
        confirmationMyPlansCTAModuleView.init(this, checkoutResourceManager);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.view;
    }

    public void onExitCTAClicked() {
        this.navigationHandler.navigateToConfirmationExit(this.exitCtaAction.getNavigationEntry());
        this.navigationHandler.finishCheckoutFlowSuccess();
        this.analyticsManager.trackViewMyPlansAction();
    }
}
