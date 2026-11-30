package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.CheckoutTotalDueManager;
import com.disney.wdpro.commercecheckout.ui.PaymentMethodChangeDetector;
import com.disney.wdpro.commercecheckout.ui.TotalDueModuleHelper;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.APUpgradesTotalDueModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.APTotalDueItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.APTotalDueModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.views.APTotalDueModuleView;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.support.font.URLSpanNoUnderline;
import com.disney.wdpro.support.util.f0;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import com.google.common.collect.w2;
import com.google.common.collect.y0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
public class APTotalDueModulePresenter extends BaseReviewAndPurchasePresenter implements TotalDueModuleDelegate, PaymentMethodChangeListener {
    private static final Set<String> CANADA_COUNTRIES_UPPERCASE_NAMES = h1.B("CA", "CANADA", "CAN");
    private static final int FIRST_ORDER_ITEM_INDEX = 0;
    private static final String TOKEN_START_DATE = "[validityStartDate]";
    private ReviewAndPurchaseAnalyticsManager analyticsManager;
    private AnnualPass annualPass;
    private final AnnualPassesCheckoutBody annualPassesCheckoutBody;
    private APTotalDueItem apTotalDueItem;
    private final APTotalDueModuleDelegate apTotalDueModuleDelegate;
    private final APTotalDueModuleView apTotalDueModuleView;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private String bookingTermsAndConditionsId;
    private CheckoutResourceManager checkoutResourceManager;
    private CheckoutTotalDueManager checkoutTotalDueManager;
    private j commonsEnvironment;
    private List<ImportantDetails> flexTermsAndConditions;
    private final CheckoutNavigationHandler navigationHandler;
    private n parkAppConfiguration;
    private final PaymentMethodChangeDetector paymentMethodChangeDetector;
    private Pricing pricing;
    private RemoteConfiguration remoteConfiguration;
    private boolean requiresStrictTermsAndConditions;
    private CommerceCheckoutResourceProvider resourceProvider;
    private List<ImportantDetails> termsAndConditions;
    private final x time;
    private SimpleDateFormat validityDateParser;
    private String validityStartDateString;

    public APTotalDueModulePresenter(Bus bus, x xVar, CheckoutNavigationHandler checkoutNavigationHandler, ReviewAndPurchaseListener reviewAndPurchaseListener, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutTotalDueManager checkoutTotalDueManager, ReviewAndPurchaseAnalyticsManager reviewAndPurchaseAnalyticsManager, CheckoutBody checkoutBody, APTotalDueModuleView aPTotalDueModuleView, APTotalDueModuleDelegate aPTotalDueModuleDelegate, PaymentMethodChangeDetector paymentMethodChangeDetector, j jVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CheckoutResourceManager checkoutResourceManager, n nVar) {
        super(bus);
        this.termsAndConditions = q1.i();
        this.flexTermsAndConditions = q1.i();
        this.validityStartDateString = "";
        this.time = xVar;
        this.apTotalDueModuleView = aPTotalDueModuleView;
        this.apTotalDueModuleDelegate = aPTotalDueModuleDelegate;
        this.validityDateParser = xVar.y();
        this.navigationHandler = checkoutNavigationHandler;
        this.reviewAndPurchaseListener = reviewAndPurchaseListener;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutTotalDueManager = checkoutTotalDueManager;
        this.analyticsManager = reviewAndPurchaseAnalyticsManager;
        this.paymentMethodChangeDetector = paymentMethodChangeDetector;
        this.commonsEnvironment = jVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.checkoutResourceManager = checkoutResourceManager;
        this.parkAppConfiguration = nVar;
        checkoutTotalDueManager.setTermsAndConditionsAccepted(false);
        if (checkoutBody instanceof AnnualPassesCheckoutBody) {
            this.annualPassesCheckoutBody = (AnnualPassesCheckoutBody) checkoutBody;
            aPTotalDueModuleView.init(this, checkoutResourceManager);
        } else {
            throw new ClassCastException(AnnualPassesCheckoutBody.class.getSimpleName() + " should implement " + CheckoutBody.class.getSimpleName());
        }
    }

    private void addTermsAndConditionsFromPolicies(TicketOrderItem ticketOrderItem) {
        Iterator it = ticketOrderItem.getTermsAndConditionsMap().values().iterator();
        while (it.hasNext()) {
            this.termsAndConditions.add(buildImportantDetailsItem((PolicyItem) it.next()));
        }
    }

    private ImportantDetails buildImportantDetailsItem(PolicyItem policyItem) {
        ImportantDetails importantDetails = new ImportantDetails(policyItem.getPolicyTitle(), policyItem.getPolicyBody(), "42");
        if (policyItem.getLinks() != null) {
            ArrayList arrayListI = q1.i();
            for (PolicyItem.Link link : policyItem.getLinks()) {
                arrayListI.add(new GeneralDynamicDescription.DescriptionLinkContent(link.getStartPosition(), link.getEndPosition(), link.getLink(), link.getType()));
            }
            importantDetails.setDescriptionLinkContentList(arrayListI);
        }
        return importantDetails;
    }

    private SpannableString getFlexTermsAndConditionsString(String str, String str2, String str3) {
        String str4 = String.format(str, str2, str3);
        final SpannableString spannableString = new SpannableString(f0.n(str4));
        StringUtils.removeUnderlines(spannableString, this.reviewAndPurchaseListener, this.navigationHandler);
        spannableString.setSpan(new URLSpanNoUnderline(str2) { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.APTotalDueModulePresenter.1
            public void onClick(View view) {
                SpannableString spannableString2 = spannableString;
                if (((URLSpan[]) spannableString2.getSpans(APTotalDueModulePresenter.FIRST_ORDER_ITEM_INDEX, spannableString2.length(), URLSpan.class)).length > 1) {
                    APTotalDueModulePresenter.this.navigateToTermsAndConditions();
                }
            }
        }, str4.indexOf(str2), str4.indexOf(str2) + str2.length(), 33);
        spannableString.setSpan(new URLSpanNoUnderline(str3) { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.APTotalDueModulePresenter.2
            public void onClick(View view) {
                SpannableString spannableString2 = spannableString;
                if (((URLSpan[]) spannableString2.getSpans(APTotalDueModulePresenter.FIRST_ORDER_ITEM_INDEX, spannableString2.length(), URLSpan.class)).length > 1) {
                    APTotalDueModulePresenter.this.navigateToFlexTermsAndConditions();
                }
            }
        }, str4.indexOf(str3), str4.indexOf(str3) + str3.length(), 33);
        return spannableString;
    }

    private SpannableString getTermsAndConditionsString(String str, String str2) {
        return TotalDueModuleHelper.getTermsAndConditionsString(this, str, str2, this.reviewAndPurchaseListener, this.navigationHandler, this.commonsEnvironment.getWebBaseUrl());
    }

    private void loadTermsAndConditions() {
        List<TicketOrderItem> ticketOrderItemList = this.annualPassesCheckoutBody.getTicketOrderItemList();
        this.termsAndConditions.clear();
        HashSet hashSetG = w2.g();
        for (TicketOrderItem ticketOrderItem : ticketOrderItemList) {
            if (hashSetG.add(ticketOrderItem.getProductTypeId()) && ticketOrderItem.getPolicyMap() != null) {
                addTermsAndConditionsFromPolicies(ticketOrderItem);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToFlexTermsAndConditions() {
        this.reviewAndPurchaseListener.isInResetState(false);
        this.navigationHandler.navigateToTermsAndConditions(this.resourceProvider.getTermsAndConditionsHeader(), this.flexTermsAndConditions, TrackStates.FAST_PASS_CONFIRM_AND_PURCHASE_TERMS_AND_CONDITIONS);
        this.analyticsManager.trackSeeTermsAndConditionsAction();
    }

    private void showTotalDueViews(APTotalDueItem aPTotalDueItem) {
        if (aPTotalDueItem.isHideSubtotalAndTax()) {
            this.apTotalDueModuleView.hideSubTotalAndTax();
        } else {
            this.apTotalDueModuleView.showSubTotalAndTax(aPTotalDueItem);
        }
        if (aPTotalDueItem.isShowMonthlyPayment()) {
            this.apTotalDueModuleView.showMonthlyPaymentViews(aPTotalDueItem);
        } else {
            this.apTotalDueModuleView.hideMonthlyPaymentViews();
            this.apTotalDueModuleView.showTotalPaymentViews(aPTotalDueItem);
        }
        if ((this.apTotalDueModuleView instanceof APUpgradesTotalDueModuleView) && BigDecimal.ZERO.compareTo(this.pricing.getTotalTicketValue().getValue()) == 0) {
            ((APUpgradesTotalDueModuleView) this.apTotalDueModuleView).hideTicketValueAppliedViews();
        }
    }

    private void uncheckTermsAndConditions() {
        this.checkoutTotalDueManager.setTermsAndConditionsAccepted(false);
        this.apTotalDueModuleView.setChecked(false);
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
        return this.apTotalDueModuleView;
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
        SpannableString termsAndConditionsString;
        CreateOrderModel.OrderItem orderItem;
        CreateOrderModel.FastPassItem fastPassProductItem;
        if (!createOrderResponseEvent.isSuccess() || createOrderResponseEvent.getPayload() == null) {
            return;
        }
        this.annualPass = ((CreateOrderModel.OrderItem) createOrderResponseEvent.getPayload().getOrderItems().get(FIRST_ORDER_ITEM_INDEX)).getAnnualPass();
        Pricing pricing = createOrderResponseEvent.getPayload().getPricing();
        this.pricing = pricing;
        APTotalDueItem aPTotalDueItemCreateAPTotalDueItem = this.apTotalDueModuleDelegate.createAPTotalDueItem(this.apTotalDueModuleView, createOrderResponseEvent, this.resourceProvider, pricing, this.annualPass);
        this.apTotalDueItem = aPTotalDueItemCreateAPTotalDueItem;
        showTotalDueViews(aPTotalDueItemCreateAPTotalDueItem);
        this.bookingTermsAndConditionsId = createOrderResponseEvent.getPayload().getBookingTermsAndConditions();
        loadTermsAndConditions();
        List flexPolicies = createOrderResponseEvent.getPayload().getFlexPolicies();
        if (!createOrderResponseEvent.getPayload().getOrderItems().isEmpty() && (orderItem = (CreateOrderModel.OrderItem) createOrderResponseEvent.getPayload().getOrderItems().get(FIRST_ORDER_ITEM_INDEX)) != null && (fastPassProductItem = orderItem.getFastPassProductItem()) != null) {
            try {
                this.validityStartDateString = this.time.s().format(this.validityDateParser.parse(fastPassProductItem.getValidityStartDate()));
            } catch (ParseException e) {
                e.getMessage();
            }
        }
        if (flexPolicies.isEmpty()) {
            termsAndConditionsString = getTermsAndConditionsString(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_DESCRIPTION), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.TERMS_AND_CONDITIONS_LINK_RANGE));
        } else {
            this.flexTermsAndConditions = buildTermsAndConditions(y0.s(flexPolicies));
            termsAndConditionsString = getFlexTermsAndConditionsString(this.resourceProvider.getFlexTermsAndConditionsCheck(), this.resourceProvider.getAPTermsAndConditionsLinkText(), this.resourceProvider.getDisneyFlexPassportTermsAndConditionsLinkText());
        }
        this.apTotalDueModuleView.setTermsAndConditionsLinkText(termsAndConditionsString);
        this.apTotalDueModuleView.setTermsAndConditionsDisclaimerText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.DISCLAIMER), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.DISCLAIMER_LINK_RANGE));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener
    public void onPaymentMethodChangeToNotReady() {
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.PaymentMethodChangeListener
    public void onPaymentMethodChangeToReady(@NotNull List<BasicCardDetails> list) {
        if (this.paymentMethodChangeDetector.hasPaymentChanged(list)) {
            setRequiresStrictTermsAndConditions(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAnnualPassStrictTC", String.class), false) || this.checkoutTotalDueManager.isAPPStrictTermsAndConditions(list));
            uncheckTermsAndConditions();
        }
    }

    @Subscribe
    public void onProfileLoaded(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        if (!userIdProfileAndPaymentEvent.isSuccess() || userIdProfileAndPaymentEvent.getPaymentAccountList().isEmpty() || userIdProfileAndPaymentEvent.getPaymentAccountList().get(FIRST_ORDER_ITEM_INDEX).getChargeMethods().isEmpty()) {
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
        this.apTotalDueModuleView.setTotalDueSubtexts(this.resourceProvider.getTotalDuePriceCurrencySubtext(), this.resourceProvider.getTotalDuePriceCurrencyAccessibility());
        this.apTotalDueModuleView.showDisclaimer(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForNativeCheckoutDisclaimer", String.class), false));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public boolean purchaseRequirementSatisfied() {
        return this.checkoutTotalDueManager.areTermsAndConditionsAccepted();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void reloadData() {
        if (this.pricing != null && this.annualPass != null) {
            showTotalDueViews(this.apTotalDueItem);
        }
        this.apTotalDueModuleView.setChecked(this.checkoutTotalDueManager.areTermsAndConditionsAccepted());
        this.reviewAndPurchaseListener.updateViewState();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void setEnabled(boolean z) {
        this.apTotalDueModuleView.enableModule(z);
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
            this.apTotalDueModuleView.setChecked(true);
        }
        this.reviewAndPurchaseListener.updateViewState();
    }
}
