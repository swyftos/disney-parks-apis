package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import android.text.SpannableString;
import com.disney.wdpro.bookingservices.WebStoreId;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PhotopassCheckoutBody;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.CheckoutTotalDueManager;
import com.disney.wdpro.commercecheckout.ui.PaymentMethodChangeDetector;
import com.disney.wdpro.commercecheckout.ui.TotalDueModuleHelper;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.TotalDueModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.model.TotalDueItem;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.TotalDueItemDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.google.common.base.y;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import com.google.common.collect.y0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
public class TotalDueModulePresenter extends BaseReviewAndPurchasePresenter implements TotalDueModuleDelegate, PaymentMethodChangeListener {
    private static final int FIRST_ORDER_ITEM_INDEX = 0;
    private static final String TOKEN_START_DATE = "[validityStartDate]";
    private ReviewAndPurchaseAnalyticsManager analyticsManager;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private String bookingTermsAndConditionsId;
    private CheckoutBody checkoutBody;
    private CheckoutResourceManager checkoutResourceManager;
    private CheckoutTotalDueManager checkoutTotalDueManager;
    private j commonsEnvironment;
    private final CheckoutNavigationHandler navigationHandler;
    private final PaymentMethodChangeDetector paymentMethodChangeDetector;
    private Pricing pricing;
    private RemoteConfiguration remoteConfiguration;
    private boolean requiresStrictTermsAndConditions;
    private CommerceCheckoutResourceProvider resourceProvider;
    private List<ImportantDetails> termsAndConditions;
    private final x time;
    private TotalDueItem totalDueItem;
    private TotalDueItemDelegate totalDueItemDelegate;
    private final TotalDueModuleView totalDueModuleView;
    private SimpleDateFormat validityDateParser;
    private String validityStartDateString;

    public TotalDueModulePresenter(Bus bus, x xVar, CheckoutNavigationHandler checkoutNavigationHandler, ReviewAndPurchaseListener reviewAndPurchaseListener, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutTotalDueManager checkoutTotalDueManager, ReviewAndPurchaseAnalyticsManager reviewAndPurchaseAnalyticsManager, CheckoutBody checkoutBody, TotalDueModuleView totalDueModuleView, TotalDueItemDelegate totalDueItemDelegate, PaymentMethodChangeDetector paymentMethodChangeDetector, j jVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CheckoutResourceManager checkoutResourceManager) {
        super(bus);
        this.termsAndConditions = q1.i();
        this.validityStartDateString = "";
        this.time = xVar;
        this.validityDateParser = xVar.y();
        this.navigationHandler = checkoutNavigationHandler;
        this.reviewAndPurchaseListener = reviewAndPurchaseListener;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutTotalDueManager = checkoutTotalDueManager;
        this.analyticsManager = reviewAndPurchaseAnalyticsManager;
        this.checkoutBody = checkoutBody;
        checkoutTotalDueManager.setTermsAndConditionsAccepted(false);
        this.totalDueModuleView = totalDueModuleView;
        this.totalDueItemDelegate = totalDueItemDelegate;
        this.paymentMethodChangeDetector = paymentMethodChangeDetector;
        this.commonsEnvironment = jVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.checkoutResourceManager = checkoutResourceManager;
        totalDueModuleView.init(this, checkoutResourceManager);
    }

    private SpannableString getTermsAndConditionsString(String str, String str2) {
        return TotalDueModuleHelper.getTermsAndConditionsString(this, str, str2, this.reviewAndPurchaseListener, this.navigationHandler, this.commonsEnvironment.getWebBaseUrl());
    }

    private void setTotalDueViews(TotalDueItem totalDueItem) {
        if (y.b(totalDueItem.getTotalOrderPriceAmount()) || totalDueItem.isHideSubtotalAndTax()) {
            this.totalDueModuleView.hideSubtotalViews();
        } else {
            this.totalDueModuleView.showSubtotalViews(totalDueItem);
        }
        if (y.b(totalDueItem.getTaxAmount()) || totalDueItem.isHideSubtotalAndTax()) {
            this.totalDueModuleView.hideTaxViews();
        } else {
            this.totalDueModuleView.showTaxViews(totalDueItem);
        }
        if (totalDueItem.isShowRefundableDisclaimer()) {
            this.totalDueModuleView.showRefundableDisclaimer(totalDueItem);
        } else {
            this.totalDueModuleView.hideRefundableDisclaimer();
        }
        this.totalDueModuleView.showTotalDueViews(totalDueItem);
    }

    private void uncheckTermsAndConditions() {
        this.checkoutTotalDueManager.setTermsAndConditionsAccepted(false);
        this.totalDueModuleView.setChecked(false);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate
    public List<ImportantDetails> buildTermsAndConditions(v0<CreateOrderModel.Policy> v0Var) {
        ArrayList arrayListI = q1.i();
        if (!y.b(this.resourceProvider.getTermsAndConditionsContent())) {
            arrayListI.add(new ImportantDetails("", this.resourceProvider.getTermsAndConditionsContent(), this.resourceProvider.getTermsAndConditionsContent()));
            return arrayListI;
        }
        i3 i3VarJ = v0Var.j();
        while (i3VarJ.hasNext()) {
            CreateOrderModel.Policy policy = (CreateOrderModel.Policy) i3VarJ.next();
            StringBuilder sb = new StringBuilder();
            Iterator it = policy.getDescriptions().iterator();
            while (it.hasNext()) {
                sb.append(((CreateOrderModel.Policy.Description) it.next()).getText().replace("[validityStartDate]", this.validityStartDateString));
            }
            arrayListI.add(new ImportantDetails(policy.getPolicyTitle(), sb.toString(), policy.getId()));
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener
    public void clearPaymentChange() {
    }

    public void disclaimerTermsAndConditionsClick() {
        this.reviewAndPurchaseListener.setBrowserActive(true);
        this.navigationHandler.navigateToLinkClicked("[domain]/experience-updates/?int_cmp=ILC-ExperienceUpdates_CheckoutViewDetailLink".replace("[domain]", this.commonsEnvironment.getWebBaseUrl()));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate
    public String getBookingTermsAndConditionsId() {
        return this.bookingTermsAndConditionsId;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public String getRequirementUnsatisfiedErrorMessage() {
        return this.resourceProvider.getTermsAndConditionsErrorMessageText();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public ReviewAndPurchaseBaseView getView() {
        return this.totalDueModuleView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate
    public void navigateToTermsAndConditions() {
        this.reviewAndPurchaseListener.isInResetState(false);
        if (this.requiresStrictTermsAndConditions) {
            this.navigationHandler.navigateToStrictTermsAndConditions(this.resourceProvider.getTermsAndConditionsHeader(), this.termsAndConditions, this.checkoutTotalDueManager.areTermsAndConditionsAccepted());
        } else {
            this.navigationHandler.navigateToTermsAndConditions(this.resourceProvider.getTermsAndConditionsHeader(), this.termsAndConditions, TrackStates.FAST_PASS_CONFIRM_AND_PURCHASE_TERMS_AND_CONDITIONS);
        }
        this.analyticsManager.trackSeeTermsAndConditionsAction();
    }

    @Subscribe
    public void onBookingServiceLoaded(CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent) {
        CreateOrderModel.OrderItem orderItem;
        CreateOrderModel.FastPassItem fastPassProductItem;
        if (!createOrderResponseEvent.isSuccess() || createOrderResponseEvent.getPayload() == null) {
            return;
        }
        Pricing pricing = createOrderResponseEvent.getPayload().getPricing();
        this.pricing = pricing;
        TotalDueItem totalDueItemCreateTotalDueItem = this.totalDueItemDelegate.createTotalDueItem(this.checkoutBody, createOrderResponseEvent, this.resourceProvider, this.checkoutResourceManager, pricing);
        this.totalDueItem = totalDueItemCreateTotalDueItem;
        setTotalDueViews(totalDueItemCreateTotalDueItem);
        this.bookingTermsAndConditionsId = createOrderResponseEvent.getPayload().getBookingTermsAndConditions();
        if (!createOrderResponseEvent.getPayload().getOrderItems().isEmpty() && (orderItem = (CreateOrderModel.OrderItem) createOrderResponseEvent.getPayload().getOrderItems().get(FIRST_ORDER_ITEM_INDEX)) != null && (fastPassProductItem = orderItem.getFastPassProductItem()) != null) {
            try {
                this.validityStartDateString = this.time.s().format(this.validityDateParser.parse(fastPassProductItem.getValidityStartDate()));
            } catch (ParseException e) {
                e.getMessage();
            }
        }
        this.termsAndConditions = buildTermsAndConditions(y0.s(this.totalDueItemDelegate.getPolicies(createOrderResponseEvent.getPayload())));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener
    public void onPaymentMethodChangeToNotReady() {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener
    public void onPaymentMethodChangeToReady(@NotNull List<BasicCardDetails> list) {
        if (this.paymentMethodChangeDetector.hasPaymentChanged(list)) {
            setRequiresStrictTermsAndConditions(this.checkoutTotalDueManager.isAPPStrictTermsAndConditions(list));
            uncheckTermsAndConditions();
        }
    }

    @Subscribe
    public void onProfileLoaded(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        if (!userIdProfileAndPaymentEvent.isSuccess() || com.disney.wdpro.commons.utils.d.a(userIdProfileAndPaymentEvent.getPaymentAccountList()) || com.disney.wdpro.commons.utils.d.a(userIdProfileAndPaymentEvent.getPaymentAccountList().get(FIRST_ORDER_ITEM_INDEX).getChargeMethods()) || ((CardPaymentMethod) userIdProfileAndPaymentEvent.getPaymentAccountList().get(FIRST_ORDER_ITEM_INDEX).getChargeMethods().get(FIRST_ORDER_ITEM_INDEX)).getCard().getBillingAddress() == null) {
            return;
        }
        String state = ((CardPaymentMethod) userIdProfileAndPaymentEvent.getPaymentAccountList().get(FIRST_ORDER_ITEM_INDEX).getChargeMethods().get(FIRST_ORDER_ITEM_INDEX)).getCard().getBillingAddress().getState();
        if (y.b(state) || !CheckoutTotalDueManager.ONTARIO.equalsIgnoreCase(state)) {
            return;
        }
        setRequiresStrictTermsAndConditions(true);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void onViewInflated() {
        this.totalDueModuleView.setTotalDueSubtexts(this.resourceProvider.getTotalDuePriceCurrencySubtext(), this.resourceProvider.getTotalDuePriceCurrencyAccessibility(), this.resourceProvider.getTotalDuePriceWarningSubtext());
        String checkoutDefault = this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_DESCRIPTION);
        SpannableString termsAndConditionsString = !y.b(checkoutDefault) ? getTermsAndConditionsString(checkoutDefault, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_LINK_RANGE)) : getTermsAndConditionsString(String.format(this.resourceProvider.getTermsAndConditionsCheck(), this.resourceProvider.getTermsAndConditionsLinkText()), this.resourceProvider.getTermsAndConditionsLinkText());
        PhotopassCheckoutBody photopassCheckoutBody = this.checkoutBody;
        if (photopassCheckoutBody instanceof PhotopassCheckoutBody) {
            PhotopassCheckoutBody photopassCheckoutBody2 = photopassCheckoutBody;
            if (com.disney.wdpro.commons.utils.d.a(photopassCheckoutBody2.getTicketOrderItemList()) || !((TicketOrderItem) photopassCheckoutBody2.getTicketOrderItemList().get(FIRST_ORDER_ITEM_INDEX)).getProductTypeId().equals(AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY) || !this.checkoutBody.getStoreId().equals(WebStoreId.WDW_MOBILE.getId())) {
                termsAndConditionsString = getTermsAndConditionsString(String.format(this.resourceProvider.getTermsAndConditionsCheck(), this.resourceProvider.getTermsAndConditionsLinkText()), this.resourceProvider.getTermsAndConditionsLinkText());
            } else if (!y.b(this.checkoutResourceManager.getDisneyMemory(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_DESCRIPTION))) {
                termsAndConditionsString = getTermsAndConditionsString(this.checkoutResourceManager.getDisneyMemory(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_DESCRIPTION) + "<br><br>" + this.checkoutResourceManager.getDisneyMemory(CheckoutCouchbaseConstants.ADDITIONAL_TERMS_AND_CONDITIONS), this.checkoutResourceManager.getDisneyMemory(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_LINK_RANGE));
            }
        }
        this.totalDueModuleView.setTermsAndConditionsLinkText(termsAndConditionsString);
        this.totalDueModuleView.setTermsAndConditionsDisclaimerText(this.resourceProvider.getTermsAndConditionsDisclaimerText());
        this.totalDueModuleView.setExtraChoiceLegend(this.resourceProvider.getExtraChoiceLegend());
        this.totalDueModuleView.showDisclaimer(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForNativeCheckoutDisclaimer", String.class), false));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public boolean purchaseRequirementSatisfied() {
        return this.checkoutTotalDueManager.areTermsAndConditionsAccepted();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void reloadData() {
        TotalDueItem totalDueItem = this.totalDueItem;
        if (totalDueItem != null) {
            setTotalDueViews(totalDueItem);
        }
        this.totalDueModuleView.setChecked(this.checkoutTotalDueManager.areTermsAndConditionsAccepted());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void setEnabled(boolean z) {
        this.totalDueModuleView.enableModule(z);
        this.reviewAndPurchaseListener.updatePurchaseCTAAccessibility(z && !this.checkoutTotalDueManager.areTermsAndConditionsAccepted());
    }

    protected void setRequiresStrictTermsAndConditions(boolean z) {
        this.requiresStrictTermsAndConditions = z;
    }

    public void showError() {
        this.reviewAndPurchaseListener.showDisableModuleError();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate
    public void termsAndConditionsCheckboxClick() {
        if (this.checkoutTotalDueManager.areTermsAndConditionsAccepted()) {
            uncheckTermsAndConditions();
        } else if (this.requiresStrictTermsAndConditions) {
            navigateToTermsAndConditions();
        } else {
            this.checkoutTotalDueManager.setTermsAndConditionsAccepted(true);
            this.totalDueModuleView.setChecked(true);
        }
        this.reviewAndPurchaseListener.updateViewState();
    }

    public void termsAndConditionsClick() {
        navigateToTermsAndConditions();
    }
}
