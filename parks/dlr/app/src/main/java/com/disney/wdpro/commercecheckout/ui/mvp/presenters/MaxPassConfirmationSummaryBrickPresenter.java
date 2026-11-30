package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import android.text.format.DateFormat;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassCardInfo;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassCheckoutBody;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassOrderItem;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.MaxPassConfirmationSummaryBrickModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commons.x;
import com.squareup.otto.Bus;
import java.math.BigDecimal;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class MaxPassConfirmationSummaryBrickPresenter extends BaseConfirmationPresenter {
    public static final String EMPTY_SPACE = " ";
    public static final String TITLE_DATE_FORMAT = "MMMM dd";
    private ImportantDetailsHandler importantDetailsHandler;
    private MaxPassCheckoutBody maxPassCheckoutBody;
    private CheckoutNavigationHandler navigationHandler;
    private CommerceCheckoutResourceProvider resourceProvider;
    private x time;
    private final MaxPassConfirmationSummaryBrickModuleView view;

    public MaxPassConfirmationSummaryBrickPresenter(Bus bus, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CheckoutBody checkoutBody, ImportantDetailsHandler importantDetailsHandler, MaxPassConfirmationSummaryBrickModuleView maxPassConfirmationSummaryBrickModuleView, x xVar, CheckoutNavigationHandler checkoutNavigationHandler) {
        super(bus);
        this.view = maxPassConfirmationSummaryBrickModuleView;
        this.importantDetailsHandler = importantDetailsHandler;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.maxPassCheckoutBody = (MaxPassCheckoutBody) checkoutBody;
        this.time = xVar;
        this.navigationHandler = checkoutNavigationHandler;
        maxPassConfirmationSummaryBrickModuleView.init(this, checkoutResourceManager);
    }

    private void loadImportantDetails() {
        this.importantDetailsHandler.clear();
        this.importantDetailsHandler.loadImportantDetailsFromPolicyMap(this.maxPassCheckoutBody.getMaxPassCardInfo().getPolicyMap());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.view;
    }

    public void importantDetailsClick() {
        this.navigationHandler.navigateToImportantDetails(this.resourceProvider.getImportantDetailsHeader(), this.importantDetailsHandler.getImportantDetailsList(), "");
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        MaxPassCardInfo maxPassCardInfo = this.maxPassCheckoutBody.getMaxPassCardInfo();
        this.view.setCardTitle(maxPassCardInfo.getTitleHTML() + " " + DateFormat.format("MMMM dd", this.time.i()));
        this.view.setSubtitle(maxPassCardInfo.getSubTitleCaptionHTML());
        Iterator it = this.maxPassCheckoutBody.getMaxPassOrderItemList().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((MaxPassOrderItem) it.next()).isAnnualPass()) {
                i2++;
            } else {
                i++;
            }
        }
        if (i > 0) {
            this.view.setFrontBottomDescriptionTickets(maxPassCardInfo.getPerItemSubtotal(), i, maxPassCardInfo.getCurrency());
        }
        if (i2 > 0) {
            this.view.setFrontBottomDescriptionAnnualPass(maxPassCardInfo.getPerItemSubtotal(), i2, maxPassCardInfo.getCurrency());
        }
        this.view.setTotalPrice(maxPassCardInfo.getPerItemSubtotal().multiply(new BigDecimal(this.maxPassCheckoutBody.getPartySize())), maxPassCardInfo.getCurrency());
        loadImportantDetails();
    }
}
