package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.ConfirmationAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.FinishFlowExtraDataHandler;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.config.FastPassCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterFactory;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Cart;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.ConfirmationInformation;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationView;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.n;
import com.google.common.base.l;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationPresenter extends BasePresenter<ConfirmationView> {
    private AnalyticsConfiguration analyticsConfiguration;
    private CheckoutBody checkoutBody;
    private final CommerceCheckoutDataManager commerceCheckoutDataManager;
    private ConfirmationAnalyticsManager confirmationAnalyticsManager;
    private ConfirmationPresenterFactory confirmationPresenterFactory;
    private ExpressCheckoutModel expressCheckoutModel;
    private n parkAppConfiguration;
    private List<BaseConfirmationPresenter> presenters;
    private String residentValidationEntry;
    private CommerceCheckoutResourceProvider resourceProvider;

    @Inject
    public ConfirmationPresenter(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ConfirmationPresenterFactory confirmationPresenterFactory, n nVar) {
        super(bus);
        this.presenters = new ArrayList();
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.confirmationPresenterFactory = confirmationPresenterFactory;
        this.parkAppConfiguration = nVar;
    }

    private List<BaseConfirmationPresenter> createPresenters(ConfirmationPresenterFactory confirmationPresenterFactory, List<ConfirmationPresenterSection> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConfirmationPresenterSection> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(confirmationPresenterFactory.buildPresenter(it.next()));
        }
        return arrayList;
    }

    private List<ConfirmationPresenterSection> getConfirmationSections(ConfirmationConfiguration confirmationConfiguration) {
        ExpressCheckoutModel expressCheckoutModel;
        CommerceCheckoutDataManager commerceCheckoutDataManager = this.commerceCheckoutDataManager;
        return (commerceCheckoutDataManager == null || (expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel()) == null || !BookingStatus.PENDED.equals(expressCheckoutModel.getBookingStatus()) || com.disney.wdpro.commons.utils.d.a(confirmationConfiguration.getPendingOrderSections())) ? confirmationConfiguration.getSections() : confirmationConfiguration.getPendingOrderSections();
    }

    private String getTimedTrackAction() {
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        linkCategory.getClass();
        switch (linkCategory) {
            case "PhotoPassARplus":
            case "PhotoPass":
                return "TimeToPurchase";
            case "APRenewal":
                return AnalyticsContextData.ANNUAL_PASSES_TIME_TO_RENEW;
            case "APSales":
                return AnalyticsContextData.ANNUAL_PASSES_TIME_TO_PURCHASE;
            case "APUpgrade":
                return AnalyticsContextData.ANNUAL_PASSES_TIME_TO_UPGRADE;
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void detachView() {
        super.detachView();
        Iterator<BaseConfirmationPresenter> it = this.presenters.iterator();
        while (it.hasNext()) {
            it.next().unregisterBus();
        }
    }

    public String getConfirmationInformation() {
        Cart cart = new Cart(SalesChatSharedInformationUtil.getProductInformation(this.checkoutBody));
        String confirmationNumber = ((ExpressCheckoutModel.OrderItem) this.expressCheckoutModel.getOrderItems().get(0)).getConfirmationNumber();
        String str = this.analyticsConfiguration.getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_CONFIRMATION_STEM;
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        ConfirmationInformation confirmationInformation = new ConfirmationInformation(cart, confirmationNumber, this.expressCheckoutModel.getPricing().getTotal().getValue());
        return ((ConfirmationView) this.view).getSalesChatErrorInformation() != null ? SalesChatSharedInformationUtil.getConfirmationSharedInfo(str, confirmationInformation, ((ConfirmationView) this.view).getSalesChatErrorInformation()) : SalesChatSharedInformationUtil.getConfirmationSharedInfo(str, confirmationInformation);
    }

    public List<BaseConfirmationPresenter> getPresenters() {
        return this.presenters;
    }

    public void init(CheckoutConfig checkoutConfig, ConfirmationAnalyticsManager confirmationAnalyticsManager, CheckoutNavigationHandler checkoutNavigationHandler, ExitCtaAction exitCtaAction, FastPassCtaAction fastPassCtaAction, String str, FinishFlowExtraDataHandler finishFlowExtraDataHandler, AnalyticsConfiguration analyticsConfiguration) {
        this.confirmationAnalyticsManager = confirmationAnalyticsManager;
        this.resourceProvider = checkoutConfig.getCommerceCheckoutResourceProvider();
        CheckoutBody checkoutBody = checkoutConfig.getCheckoutBody();
        this.checkoutBody = checkoutBody;
        this.confirmationPresenterFactory.init(checkoutNavigationHandler, this.resourceProvider, confirmationAnalyticsManager, checkoutBody, exitCtaAction, fastPassCtaAction, this.parkAppConfiguration, finishFlowExtraDataHandler, checkoutConfig.getAnalyticsConfiguration().getLinkCategory());
        setPresenters(createPresenters(this.confirmationPresenterFactory, getConfirmationSections(checkoutConfig.getConfirmationConfiguration())));
        this.residentValidationEntry = str;
        this.analyticsConfiguration = analyticsConfiguration;
        trackAnalyticsState(this.commerceCheckoutDataManager.getExpressCheckoutModel());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void reloadData() {
    }

    protected void setPresenters(List<BaseConfirmationPresenter> list) {
        this.presenters = list;
    }

    public void trackAnalyticsState(ExpressCheckoutModel expressCheckoutModel) {
        if (expressCheckoutModel != null) {
            ExpressCheckoutModel.PaymentUsed paymentUsed = expressCheckoutModel.getPaymentUsed();
            String strE = paymentUsed != null ? y.e(paymentUsed.getCardSubType()) : "";
            String timedTrackAction = getTimedTrackAction();
            ArrayList arrayListI = n1.i();
            Iterator it = expressCheckoutModel.getOrderItems().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ExpressCheckoutModel.OrderItem) it.next()).getNewEntitlementIds().iterator();
                while (it2.hasNext()) {
                    arrayListI.add((String) it2.next());
                }
            }
            String strS = e0.p(arrayListI).k(u.j()).s(l.k(StringUtils.COMMA_SPACE_DELIMITER));
            if (y.b(timedTrackAction)) {
                this.confirmationAnalyticsManager.setPaymentMethod(strE);
                this.confirmationAnalyticsManager.setPurchaseId(((ExpressCheckoutModel.OrderItem) expressCheckoutModel.getOrderItems().get(0)).getConfirmationNumber());
                this.confirmationAnalyticsManager.setBookingOrderId(expressCheckoutModel.getOrderId());
                this.confirmationAnalyticsManager.setVisualId(strS);
                this.confirmationAnalyticsManager.trackState(this.residentValidationEntry);
                return;
            }
            this.confirmationAnalyticsManager.setPaymentMethod(strE);
            this.confirmationAnalyticsManager.setPurchaseId(((ExpressCheckoutModel.OrderItem) expressCheckoutModel.getOrderItems().get(0)).getConfirmationNumber());
            this.confirmationAnalyticsManager.setBookingOrderId(expressCheckoutModel.getOrderId());
            this.confirmationAnalyticsManager.setVisualId(strS);
            Price monthlyPaymentAmount = expressCheckoutModel.getMonthlyPaymentAmount();
            if (monthlyPaymentAmount != null && monthlyPaymentAmount.getValue() != null) {
                this.confirmationAnalyticsManager.setMonthlyPayment(monthlyPaymentAmount.getValue().toString());
            }
            this.confirmationAnalyticsManager.trackStateForTimedTrackedAction(this.residentValidationEntry);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void attachView(ConfirmationView confirmationView) {
        super.attachView(confirmationView);
        ExpressCheckoutModel expressCheckoutModel = this.commerceCheckoutDataManager.getExpressCheckoutModel();
        this.expressCheckoutModel = expressCheckoutModel;
        if (expressCheckoutModel != null) {
            Iterator<BaseConfirmationPresenter> it = this.presenters.iterator();
            while (it.hasNext()) {
                it.next().registerBus();
            }
            return;
        }
        String helpDeskPhoneNumber = this.resourceProvider.getHelpDeskPhoneNumber();
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        linkCategory.getClass();
        switch (linkCategory) {
            case "APRenewal":
            case "APSales":
            case "APUpgrade":
                helpDeskPhoneNumber = this.resourceProvider.getApHelpDeskPhoneNumber();
                break;
        }
        confirmationView.showPostCheckoutErrorBanner(String.format(this.resourceProvider.getCheckoutCommonErrorMessage(), helpDeskPhoneNumber));
    }
}
