package com.disney.wdpro.apcommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.KeySectionFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APRenewalsDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApRenewalAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment;
import com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManager;
import com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.DlrCommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParams;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.utils.SerializablePair;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ContractResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.contract.Contract;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.google.common.base.p;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APRenewalActivity extends APCommerceBaseActivity implements APRenewalLandingFragment.APRenewalGuestSelectionNavigationListener, ChangePassFragment.ChangePassFragmentNavigationListener, SelectPaymentOptionFragment.SelectPaymentOptionNavigationListener, APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions, ViewAndSignAgreementFragment.ContractActionListener, SalesLegalCopyBaseFragment.LegalCopyNavigationListener, ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener, APCommerceBaseDownFragment.SalesDownActions {
    private static final String ANNUAL_PASSES_RENEWALS_TRACK_STATE_STEM = "tools/ticketsandpasses/aprenew/";
    private static final boolean ANNUAL_PASS_FLEX = false;
    private static final int ANNUAL_PASS_QUANTITY = 1;
    private static final String AP_RENEW_LAUNCH_BUNDLE = "apRenewLaunchBundle";
    public static final String KEY_ARG_SELLABLE_ON_DATE = "key_sellable_on_date";
    private static final String PASSES_UNIT = "Pass";

    @Inject
    protected APCommerceConfiguration apCommerceConfiguration;
    private boolean resetFlow = true;

    private void addPolicy(String str, TicketOrderItem.Builder builder) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.addPolicy(str, new PolicyItem("", str, (List) null));
    }

    private void addTermsAndConditions(String str, TicketOrderItem.Builder builder) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.addTermsAndConditions(str, new PolicyItem("", str, (List) null));
    }

    private CheckoutConfig buildCheckoutConfig(CheckoutBody checkoutBody, boolean z, boolean z2, SelectedTicketProducts selectedTicketProducts) {
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration(z)).setConfirmationConfiguration(getConfirmationConfiguration(z)).setAnalyticsConfiguration(getAnalyticsConfiguration()).setCheckoutBody(checkoutBody).setSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h()).setCommerceCheckoutResourceProvider(getCommerceCheckoutResourceProvider(z2, z, selectedTicketProducts)).build();
    }

    private ExitCtaAction buildExitCtaAction(boolean z) {
        return new ExitCtaAction.Builder().setText(this.checkoutResourceManager.getConfirmation("myTicketsButtonLabel")).setNavigationEntry(this.apCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(z ? R.drawable.ap_tickets_and_passes_dlr : R.drawable.ap_tickets_and_passes_wdw).setTextResource(com.disney.wdpro.apcommerce.R.string.ap_renewals_confirmation_order_tickets_and_passes_text).build();
    }

    private PrecheckoutSelectedAPItem buildPrecheckoutSelectedItem(TicketItem ticketItem) {
        PrecheckoutSelectedAPItem.APItemBuilder aPItemBuilderWithXid = new PrecheckoutSelectedAPItem.APItemBuilder().setIsConnectedGuest(ticketItem.isConnectedGuest()).withEntitlementId(ticketItem.getEntitlementId()).withGuestInfo(ticketItem.getGuestIdType(), ticketItem.getGuestId()).withProductInstanceId(ticketItem.getProductInstanceId()).withSku(ticketItem.getSku()).withAgeGroup(AgeGroup.valueOf(ticketItem.getAgeGroup().name())).withAvatarImageUrl(ticketItem.getAvatarImageUrl()).withBirthdate(ticketItem.getBirthdate()).withXid(ticketItem.getXid());
        if (ticketItem.getGuestName() != null && ticketItem.getGuestName().d()) {
            aPItemBuilderWithXid.withGuestName((PersonName) ticketItem.getGuestName().c());
        }
        if (ticketItem.getAffiliationType() != null && ticketItem.getAffiliationType().d()) {
            aPItemBuilderWithXid.withAffiliationType(AffiliationType.valueOf(((com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType) ticketItem.getAffiliationType().c()).getId()));
        }
        if (ticketItem.getDemographicData() != null && ticketItem.getDemographicData().d()) {
            aPItemBuilderWithXid.withDemographicData(new DemographicData.DemographicDataBuilder().withAddress(((com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData) ticketItem.getDemographicData().c()).getAddress()).withBirthdate(((com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData) ticketItem.getDemographicData().c()).getBirthDate()).withEmail(((com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData) ticketItem.getDemographicData().c()).getEmail()).withName(((com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData) ticketItem.getDemographicData().c()).getName()).withPhone(((com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData) ticketItem.getDemographicData().c()).getPhone()).build());
        }
        return aPItemBuilderWithXid.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent() {
        ArrayList arrayListI = n1.i();
        HashMap mapT = q1.t();
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        aPCommerceBaseDataManager.setSessionId(((APCommerceBaseActivity) this).sessionId);
        ArrayList<TicketItem> ticketItems = aPCommerceBaseDataManager.getTicketItems();
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_RENEWALS);
        APRenewalDataManager aPRenewalDataManager = (APRenewalDataManager) this.apCommerceDataManager;
        ArrayList arrayList = new ArrayList();
        for (TicketItem ticketItem : ticketItems) {
            arrayList.add(buildPrecheckoutSelectedItem(ticketItem));
            String id = (ticketItem.getAffiliationType() == null || !ticketItem.getAffiliationType().d()) ? "" : ((com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType) ticketItem.getAffiliationType().c()).getId();
            ProductInstance productInstance = aPRenewalDataManager.getProductInstance(ticketItem.getProductInstanceId());
            TicketOrderItem.Builder builder = new TicketOrderItem.Builder(ticketItem.getProductInstanceId(), productInstance.getProductTypeId(), "", 1, false, PASSES_UNIT, id);
            builder.withAgeGroup(ticketItem.getAgeGroup().getCategory());
            builder.withCategoryId(ProductCategoryType.ANNUAL_PASS_RENEWALS.getId());
            builder.withProductSKU(ticketItem.getSku());
            builder.withEntitlementId(ticketItem.getEntitlementId());
            builder.withAvatarImage(ticketItem.getAvatarImageUrl());
            if (selectedTicketProducts.getCombinedSubtotal().d()) {
                builder.withSubtotal(((Price) selectedTicketProducts.getCombinedSubtotal().c()).getValue());
            }
            if (selectedTicketProducts.getCombinedTotal().d()) {
                builder.withTotal(((Price) selectedTicketProducts.getCombinedTotal().c()).getValue());
            }
            if (productInstance.getPricing().d()) {
                builder.withPerItemSubtotal(new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()));
                if (((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForPeachAndroid", String.class), false)) {
                    builder.withTotal(new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal()));
                    builder.withTax(new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax()));
                    builder.withDeposit(new BigDecimal((String) productInstance.getDeposit().h()));
                    builder.withCurrency(((Pricing) productInstance.getPricing().c()).getCurrency());
                    if (productInstance.getPricePerMonth().h() == null) {
                        builder.withPricePerMonth(new BigDecimal(0));
                    } else {
                        builder.withPricePerMonth(new BigDecimal((String) productInstance.getPricePerMonth().h()));
                    }
                }
            }
            if (arrayListI.isEmpty()) {
                addPolicy(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS).toString(), builder);
                addTermsAndConditions(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS).toString(), builder);
            }
            arrayListI.add(builder.build());
        }
        String strBuildAnalyticsProductString = aPCommerceBaseDataManager.buildAnalyticsProductString();
        this.analyticsProductString = strBuildAnalyticsProductString;
        mapT.put("upgradesProductString", strBuildAnalyticsProductString);
        boolean zIsDLR = WebStoreId.isDLR(selectedTicketProducts.getWebStoreId());
        return new CheckoutLauncher(this, buildCheckoutConfig(new AnnualPassesCheckoutBody(selectedTicketProducts.getDestinationId().getId(), selectedTicketProducts.getWebStoreId().getId(), selectedTicketProducts.getDtiStoreId(), ((d) this).authenticationManager.getUserSwid(), aPCommerceBaseDataManager.getPaymentPlan(), arrayListI, mapT, "yyyy-MM-dd", arrayList), aPCommerceBaseDataManager.getPaymentPlan(), zIsDLR, selectedTicketProducts), buildExitCtaAction(zIsDLR)).buildCheckoutIntent();
    }

    private AnalyticsConfiguration getAnalyticsConfiguration() {
        return new AnalyticsConfiguration(ProductCategoryType.ANNUAL_PASS_RENEWALS.getAnalyticsLinkCategory(), ANNUAL_PASSES_RENEWALS_TRACK_STATE_STEM, this.apCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CommerceCheckoutResourceProvider getCommerceCheckoutResourceProvider(boolean z, boolean z2, SelectedTicketProducts selectedTicketProducts) {
        CommerceCheckoutResourceProvider.Builder commerceResourceProvider;
        if (z) {
            commerceResourceProvider = DlrCommerceCheckoutResourceProvider.getCommerceResourceProvider(this, this.checkoutResourceManager);
        } else {
            commerceResourceProvider = WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(this, this.checkoutResourceManager);
            if (!z2) {
                commerceResourceProvider.setApSummaryTotalText(this.checkoutResourceManager.getAnnualPasses("paymentSummaryPassTotalBeforeTax"));
            }
        }
        if (z2) {
            commerceResourceProvider.setPriceAndPaymentInfoCreditCard(this.checkoutResourceManager.getConfirmation("cardInformationAPMP"));
        }
        commerceResourceProvider.setHelpDeskPhoneNumber(this.checkoutResourceManager.getAnnualPasses("helpDeskNumber")).setApSummaryHeaderText(this.checkoutResourceManager.getAnnualPasses("passSummaryRenewalsTitle")).setBookedHeader(this.checkoutResourceManager.getConfirmation("title")).setConfirmationFinePrintDeltaDefault(!z).setConfirmationFinePrintDLR(z).setShowValidTicketDate(false).setShowDeliveryMethodDescription(true).setApSummaryMonthlyPriceInfoText(this.checkoutResourceManager.getAnnualPasses("monthlyPriceInfoText")).setApSummaryDownPaymentText(this.checkoutResourceManager.getAnnualPasses("downPaymentText")).setConfirmationExitCTADescription(this.checkoutResourceManager.getConfirmation("myTicketsDescription")).setApConfirmationWelcomeMessageEnabled(true).setPurchaseButtonText(this.checkoutResourceManager.getAnnualPasses("purchaseButton")).setAssignGuestErrorText(this.checkoutResourceManager.getAnnualPasses("passHolderDetailsWarningLabel")).setImportantDetailsHeader(this.checkoutResourceManager.getAnnualPasses("importantDetailsHeader")).setReviewAndPurchaseTitle(this.checkoutResourceManager.getAnnualPasses("title"));
        return commerceResourceProvider.build();
    }

    private AnnualPassItem getSelectedAnnualPassItem(String str) {
        for (AnnualPassItem annualPassItem : ((SelectPassDataAccessor) this.apCommerceDataManager).getAnnualPassItems()) {
            if (annualPassItem.getProductInstanceId().equals(str)) {
                return annualPassItem;
            }
        }
        return null;
    }

    private void navigateToCheckout() {
        this.resetFlow = false;
        ((d) this).navigator.w(createCheckoutIntent()).w(com.disney.wdpro.aligator.d.STACK).v(APCommerceBaseActivity.AP_FLOW_REQUEST_CODE).navigate();
    }

    private void navigateToPassDetailsFragment() {
        try {
            if (this.apCommerceDataManager.isEligibleForMonthlyPayment()) {
                ((d) this).navigator.v(SelectPaymentOptionFragment.newInstance(AnalyticsCommerceFlow.AP_RENEW, TrackStates.PAYMENT_OPTION_APRENEW_STEM)).withAnimations(new e()).navigate();
            } else {
                navigateToCheckout();
            }
        } catch (ClassCastException e) {
            e.getMessage();
        }
    }

    private void navigateToSummaryFragment() {
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        aPCommerceBaseDataManager.setSessionId(((APCommerceBaseActivity) this).sessionId);
        ArrayList<TicketItem> ticketItems = aPCommerceBaseDataManager.getTicketItems();
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_RENEWALS);
        boolean paymentPlan = aPCommerceBaseDataManager.getPaymentPlan();
        this.analyticsProductString = aPCommerceBaseDataManager.buildAnalyticsProductString();
        HashMap mapT = q1.t();
        mapT.put(SupportedPaymentType.CREDIT_CARD, null);
        ((d) this).navigator.v(APRenewalOrderSummaryFragment.newInstance(ticketItems, selectedTicketProducts, mapT, paymentPlan, this.analyticsProductString)).withAnimations(new e()).navigate();
    }

    private void updateSelectedAnnualPass(AnnualPassItem annualPassItem) {
        this.selectedAnnualPassItem = annualPassItem;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener
    public void continueFromAddOnsScreen() {
        navigateToPassDetailsFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment.APRenewalGuestSelectionNavigationListener
    public void continueFromLandingScreen() {
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        if ((aPCommerceBaseDataManager instanceof RenewalsAndUpgradesAddonAccessor) && ((RenewalsAndUpgradesAddonAccessor) aPCommerceBaseDataManager).hasAddonOption() && ((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAnnualPassportRenewalsAddOnsAndroid", String.class), false)) {
            ((d) this).navigator.v(ApRenewalAddOnSelectionFragment.newInstance(TrackStates.RENEWALS_ADDONS_STEM, this.apCommerceDataManager.getSelectedItems().size())).withAnimations(new e()).navigate();
        } else {
            navigateToPassDetailsFragment();
        }
    }

    public ConfirmationConfiguration getConfirmationConfiguration(boolean z) {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.PASSHOLDER_CONFIRMATION);
        ConfirmationPresenterSection confirmationPresenterSection = ConfirmationPresenterSection.ORDER_PENDING;
        ConfirmationConfiguration.Builder builderAddSection2 = builderAddSection.addSection(confirmationPresenterSection).addSection(ConfirmationPresenterSection.AP_CONGRATULATIONS).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.BLOCKOUT_CALENDAR).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA).addSection(z ? ConfirmationPresenterSection.AP_MONTHLY_PAYMENT_INFO : ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO);
        ConfirmationPresenterSection confirmationPresenterSection2 = ConfirmationPresenterSection.CONFIRMATION_PLAIN_IMPORTANT_DETAILS;
        return builderAddSection2.addSection(confirmationPresenterSection2).addSection(ConfirmationPresenterSection.AP_CONFIRMATION_FINE_PRINT).addPendingOrderSection(confirmationPresenterSection).addPendingOrderSection(ConfirmationPresenterSection.ANNUAL_PASS_PENDING_SUMMARY_BRICK).addPendingOrderSection(z ? ConfirmationPresenterSection.AP_MONTHLY_PAYMENT_INFO : ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addPendingOrderSection(ConfirmationPresenterSection.CONFIRMATION_IMPORTANT_DETAILS).addPendingOrderSection(confirmationPresenterSection2).withResetEntryPoint().build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public String getMobileWebTicketsUrlAP() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW ? getString(com.disney.wdpro.apcommerce.R.string.wdw_ap_down_disney_land_url_string) : getString(com.disney.wdpro.apcommerce.R.string.dlr_ap_down_disney_land_url_string);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams) {
        findViewById(com.disney.wdpro.apcommerce.R.id.loader).setVisibility(8);
        ((APCommerceBaseActivity) this).sessionId = str;
        return ((d) this).navigator.v(APRenewalLandingFragment.newInstance()).withLoginCheck().m();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        throw new UnsupportedOperationException("This method should not be called for AP Commerce. Use showOrderConfirmationScreen(...)");
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar) {
        return null;
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration(boolean z) {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResetFlowEnabled().addSection(ReviewAndPurchasePresenterSection.AP_SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_ANNUAL_PASS_GUEST_AP_RENEWALS).addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        if (z) {
            builderAddSection.addSection(ReviewAndPurchasePresenterSection.APS_CONTRACT);
        }
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.AP_RENEWALS_TOTAL);
        return builderAddSection.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected String getTrackState() {
        return TrackStates.BLOCKOUT_CALENDAR_APRENEW_STEM;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener, com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public void goToBrowserAP(Uri uri) {
        this.resetFlow = false;
        super.goToBrowser(uri);
    }

    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected void navigateToAPHybridAdmissionCalendar(String str) {
        this.resetFlow = false;
        super.navigateToAPHybridAdmissionCalendar(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected void navigateToExternalWebAdmissionCalendar(String str) {
        this.resetFlow = false;
        super.navigateToExternalWebAdmissionCalendar(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener
    public void navigateToFacilityDetails(String str) {
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(StringUtils.getFinderPathUri(this.apCommerceConfiguration.getThemePark(), str));
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
        bVar.o(bundle);
        try {
            navigate((String) null, bVar.k());
        } catch (ActivityNotFoundException unused) {
            goToMarket();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment.APRenewalGuestSelectionNavigationListener
    public void onChangePass(String str) {
        ((d) this).navigator.v(ChangePassFragment.newInstance(str)).withAnimations(new e()).navigate();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onComparePasses(String str) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment.SelectPaymentOptionNavigationListener
    public void onContinueClicked() {
        navigateToCheckout();
    }

    public void onContractPersisted(ContractResponse contractResponse) {
        this.contractResponse = contractResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onCreate(Bundle bundle) {
        ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().inject(this);
        this.apCommerceDataManager = ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().getAPRenewalDataManager();
        super.onCreate(bundle);
        Bundle bundleExtra = getIntent().getBundleExtra(AP_RENEW_LAUNCH_BUNDLE);
        if (bundleExtra == null) {
            bundleExtra = new Bundle();
        }
        bundleExtra.putSerializable("key_sellable_on_date", this.sellableOnDate);
        this.apCommerceDataManager.initialize(bundleExtra);
        this.addOnAnalyticsCategory = AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL_ADDON;
        if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW && !this.ticketSalesAvailability.isTicketSalesAvailable()) {
            goToBrowserAP(Uri.parse(APCommerceConstants.WDW_DISNEY_HOLIDAYS_URL));
            finish();
        } else {
            if (Boolean.TRUE.equals(((APCommerceBaseActivity) this).remoteConfiguration.getAsType("enableAnnualPassportRenewals", Boolean.class))) {
                return;
            }
            ((d) this).navigator.v(APRenewalsDownFragment.newInstance()).withAnimations(new e()).m().navigate();
        }
    }

    public void onKeySectionClicked(String str, Contract contract) {
        ((d) this).navigator.v(KeySectionFragment.newInstance(str, contract)).withAnimations(new e()).navigate();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onPassSelect(String str, AnnualPassItem annualPassItem) {
        updateSelectedAnnualPass(annualPassItem);
        onBackPressed();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onResume() {
        super.onResume();
        if (this.resetFlow) {
            resetFlow();
        }
        this.resetFlow = true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment.APRenewalGuestSelectionNavigationListener
    public void openEntitlementsLinkingFlow() {
        this.resetFlow = false;
        ((d) this).navigator.o(this.apCommerceConfiguration.getLinkPassesNavigationEntry());
    }

    @Override // com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider
    public APCommerceBaseDataManager provideAPCommerceDataManager() {
        return this.apCommerceDataManager;
    }

    public void showLegalCopyScreen(StringLegalCopyConfig stringLegalCopyConfig) {
        ((d) this).navigator.v(StringLegalCopyFragment.newInstance(stringLegalCopyConfig)).withAnimations(new e()).navigate();
    }

    public void showMonthlyPaymentAgreement(Fragment fragment, TicketOrderForm ticketOrderForm) {
        ViewAndSignAgreementFragment viewAndSignAgreementFragmentNewInstance = ViewAndSignAgreementFragment.newInstance(ticketOrderForm, this.contractResponse, this.analyticsProductString);
        viewAndSignAgreementFragmentNewInstance.setTargetFragment(fragment, 1);
        ((d) this).navigator.v(viewAndSignAgreementFragmentNewInstance).withAnimations(new e()).navigate();
    }

    public void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList) {
        ((d) this).navigator.v(APOrderConfirmationFragment.newInstance(selectedTicketProducts, l, arrayList, this.analyticsProductString)).withAnimations(new e()).navigate();
        this.isOnConfirmationScreen = true;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
    }
}
