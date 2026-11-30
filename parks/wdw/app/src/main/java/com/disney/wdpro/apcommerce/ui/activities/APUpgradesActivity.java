package com.disney.wdpro.apcommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutProvider;
import com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.KeySectionFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.LandingAnalyticsManager;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradesAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPassWithAffiliationFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment;
import com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor;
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
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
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
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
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
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class APUpgradesActivity extends APCommerceBaseActivity implements APUpgradesLandingFragment.APUpgradesLandingFragmentNavigationListener, ApUpgradeGuestSelectionFragment.GuestSelectionNavigationListener, AffiliationFragment.OnAffiliationSelectedListener, SelectPaymentOptionFragment.SelectPaymentOptionNavigationListener, ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions, ViewAndSignAgreementFragment.ContractActionListener, SalesLegalCopyBaseFragment.LegalCopyNavigationListener, APDemographicInfoFragment.DemographicDataFragmentActions, ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener, APCommerceBaseDownFragment.SalesDownActions, ReservationTransferScreenFragment.ReservationTransferScreenNavigationListener {
    private static final String ANNUAL_PASSES_UPGRADE_TRACK_STATE_STEM = "tools/ticketsandpasses/apupgrade/";
    private static final boolean ANNUAL_PASS_FLEX = false;
    private static final int ANNUAL_PASS_QUANTITY = 1;
    public static final String EMPTY_STRING = "";
    private static final int ENTITLEMENT_ID_MISSING = 1235;
    private static final int ENTITLEMENT_NO_LONGER_UPGRADABLE = 1234;
    private static final String PASSES_UNIT = "Pass";
    private static final String UPGRADES_RESPONSE_BUNDLE = "UPGRADES_RESPONSE_BUNDLE";
    private String analyticsProductString;

    @Inject
    protected APCommerceConfiguration apCommerceConfiguration;

    @Inject
    protected APUpgradesDataManager apUpgradesDataManager;
    private ContractResponse contractResponse;
    private LandingAnalyticsManager landingAnalyticsManager;

    @Inject
    protected PaymentsEnvironment paymentsEnvironment;
    private Calendar sellableOnDate;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.activities.APUpgradesActivity$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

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
        return new ExitCtaAction.Builder().setText(this.checkoutResourceManager.getConfirmation("myTicketsButtonLabel")).setNavigationEntry(this.apCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(z ? R.drawable.ap_tickets_and_passes_dlr : R.drawable.ap_tickets_and_passes_wdw).setTextResource(com.disney.wdpro.apcommerce.R.string.ap_confirmation_order_tickets_and_passes_text).build();
    }

    private PrecheckoutSelectedAPItem buildPrecheckoutSelectedItem(TicketItem ticketItem) {
        PrecheckoutSelectedAPItem.APItemBuilder aPItemBuilderWithXid = new PrecheckoutSelectedAPItem.APItemBuilder().setIsConnectedGuest(ticketItem.isConnectedGuest()).withEntitlementId(ticketItem.getEntitlementId()).withGuestInfo(ticketItem.getGuestIdType(), ticketItem.getGuestId()).withProductInstanceId(ticketItem.getProductInstanceId()).withSku(ticketItem.getSku()).withAgeGroup(AgeGroup.valueOf(ticketItem.getAgeGroup().name())).withAvatarImageUrl(ticketItem.getAvatarImageUrl()).withBirthdate(ticketItem.getBirthdate()).withEntitlementId(ticketItem.getEntitlementId()).withXid(ticketItem.getXid());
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
        ArrayList arrayListI = q1.i();
        HashMap mapT = t1.t();
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        aPCommerceBaseDataManager.setSessionId(this.sessionId);
        boolean paymentPlan = aPCommerceBaseDataManager.getPaymentPlan();
        ArrayList<TicketItem> ticketItems = aPCommerceBaseDataManager.getTicketItems();
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_UPGRADE);
        ArrayList arrayList = new ArrayList();
        boolean z = paymentPlan;
        for (final TicketItem ticketItem : ticketItems) {
            arrayList.add(buildPrecheckoutSelectedItem(ticketItem));
            if (this.selectedAnnualPassItem != null) {
                String id = (ticketItem.getAffiliationType() == null || !ticketItem.getAffiliationType().d()) ? "" : ((com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType) ticketItem.getAffiliationType().c()).getId();
                final ProductInstance productInstance = this.apCommerceDataManager.getProductInstance(ticketItem.getProductInstanceId());
                TicketOrderItem.Builder builder = new TicketOrderItem.Builder(ticketItem.getProductInstanceId(), this.selectedAnnualPassItem.getProductTypeId(), this.selectedAnnualPassItem.getName(), 1, false, PASSES_UNIT, id);
                builder.withAgeGroup(ticketItem.getAgeGroup().getCategory());
                builder.withCategoryId(ProductCategoryType.ANNUAL_PASS_UPGRADE.getId());
                builder.withProductSKU(ticketItem.getSku());
                builder.withEntitlementId(ticketItem.getEntitlementId());
                builder.withAvatarImage(ticketItem.getAvatarImageUrl());
                if (productInstance != null && productInstance.getPricing().d()) {
                    builder.withPerItemSubtotal(new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()));
                }
                if (selectedTicketProducts.getCombinedSubtotal().d()) {
                    builder.withSubtotal(((Price) selectedTicketProducts.getCombinedSubtotal().c()).getValue());
                }
                if (selectedTicketProducts.getCombinedTotal().d()) {
                    builder.withTotal(((Price) selectedTicketProducts.getCombinedTotal().c()).getValue());
                }
                if (arrayListI.isEmpty()) {
                    addPolicy(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS).toString(), builder);
                    addTermsAndConditions(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS).toString(), builder);
                }
                if (z && id.equals(APCommerceConstants.DEFAULT_AFFILIATION_ID)) {
                    z = false;
                }
                if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPeachAndroid", String.class), false)) {
                    SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct = (SelectedTicketProducts.SelectedTicketProduct) selectedTicketProducts.getGenericTickets().H(productInstance.getId()).stream().filter(new Predicate() { // from class: com.disney.wdpro.apcommerce.ui.activities.b
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return APUpgradesActivity.j1(productInstance, ticketItem, (SelectedTicketProducts.SelectedTicketProduct) obj);
                        }
                    }).findFirst().orElse(null);
                    com.disney.wdpro.ticket_sales_base_lib.business.Pricing ticketPricing = selectedTicketProduct.getTicketPricing();
                    builder.withUpgradePricing(new TicketOrderItem.Pricing(((Price) ticketPricing.getSubtotal().c()).getValue(), ((Price) ticketPricing.getTax().c()).getValue(), ticketPricing.getTotal().getValue(), ((Price) selectedTicketProduct.getMonthlyPrice().c()).getValue(), ((Price) selectedTicketProduct.getDownPaymentForMonthlyOption().c()).getValue()));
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
                arrayListI.add(builder.build());
            }
        }
        String strBuildAnalyticsProductString = aPCommerceBaseDataManager.buildAnalyticsProductString();
        this.analyticsProductString = strBuildAnalyticsProductString;
        mapT.put("upgradesProductString", strBuildAnalyticsProductString);
        boolean zIsDLR = WebStoreId.isDLR(selectedTicketProducts.getWebStoreId());
        return new CheckoutLauncher(this, buildCheckoutConfig(new AnnualPassesCheckoutBody(selectedTicketProducts.getDestinationId().getId(), selectedTicketProducts.getWebStoreId().getId(), selectedTicketProducts.getDtiStoreId(), ((d) this).authenticationManager.getUserSwid(), z, arrayListI, mapT, "yyyy-MM-dd", arrayList), z, zIsDLR, selectedTicketProducts), buildExitCtaAction(zIsDLR)).buildCheckoutIntent();
    }

    private AnalyticsConfiguration getAnalyticsConfiguration() {
        return new AnalyticsConfiguration(ProductCategoryType.ANNUAL_PASS_UPGRADE.getAnalyticsLinkCategory(), ANNUAL_PASSES_UPGRADE_TRACK_STATE_STEM, this.apCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Bundle getBundle() {
        Bundle bundleExtra = getIntent().getBundleExtra(UPGRADES_RESPONSE_BUNDLE);
        if (bundleExtra == null) {
            bundleExtra = new Bundle();
        }
        bundleExtra.putSerializable(APRenewalActivity.KEY_ARG_SELLABLE_ON_DATE, this.sellableOnDate);
        return bundleExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CommerceCheckoutResourceProvider getCommerceCheckoutResourceProvider(boolean z, boolean z2, SelectedTicketProducts selectedTicketProducts) {
        CommerceCheckoutResourceProvider.Builder showDeliveryMethodDescription;
        if (z) {
            showDeliveryMethodDescription = DlrCommerceCheckoutResourceProvider.getCommerceResourceProvider(this, this.checkoutResourceManager).setTicketInstructionsHeader(this.checkoutResourceManager.getConfirmation("ticketInstructionsApUpgradesHeader")).setApConfirmationGuestAvatarEnabled(false).setTicketInstructionsDescription(this.checkoutResourceManager.getConfirmation("ticketInstructionsApUpgradesDescription"));
        } else {
            showDeliveryMethodDescription = WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(this, this.checkoutResourceManager).setShowDeliveryMethodDescription(true);
            if (!z2) {
                showDeliveryMethodDescription.setApSummaryTotalText(this.checkoutResourceManager.getAnnualPasses("paymentSummaryPassTotalBeforeTax"));
            }
        }
        if (z2) {
            showDeliveryMethodDescription.setPriceAndPaymentInfoCreditCard(this.checkoutResourceManager.getConfirmation("cardInformationAPMP"));
        }
        showDeliveryMethodDescription.setHelpDeskPhoneNumber(this.checkoutResourceManager.getAnnualPasses("helpDeskNumber")).setBookedHeader(this.checkoutResourceManager.getConfirmation("title")).setConfirmationFinePrintDeltaDefault(!z).setConfirmationFinePrintDLR(z).setCongratulationsText(getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_email_confirmation_title)).setCongratulationsSubheader(this.checkoutResourceManager.getConfirmation(CBDineDetailConstants.CONFIRMATION_NUMBER)).setShowValidTicketDate(false).setConfirmationExitCTADescription(this.checkoutResourceManager.getConfirmation("myTicketsDescription")).setApConfirmationWelcomeMessageEnabled(true).setApConformationExpireDateEnabled(true).setPurchaseButtonText(this.checkoutResourceManager.getAnnualPasses("purchaseButton")).setAssignGuestErrorText(this.checkoutResourceManager.getAnnualPasses("passHolderDetailsWarningLabel")).setImportantDetailsHeader(this.checkoutResourceManager.getAnnualPasses("importantDetailsHeader")).setReviewAndPurchaseTitle(this.checkoutResourceManager.getAnnualPasses("title"));
        return showDeliveryMethodDescription.build();
    }

    public static /* synthetic */ boolean j1(ProductInstance productInstance, TicketItem ticketItem, SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct) {
        return selectedTicketProduct.getProductInstanceId().equals(productInstance.getId()) && ticketItem.getEntitlementId().equals(selectedTicketProduct.getEntitlementId());
    }

    private void navigateToOldSummaryFragment() {
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        aPCommerceBaseDataManager.setSessionId(this.sessionId);
        ArrayList<TicketItem> ticketItems = aPCommerceBaseDataManager.getTicketItems();
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_UPGRADE);
        boolean paymentPlan = aPCommerceBaseDataManager.getPaymentPlan();
        this.analyticsProductString = aPCommerceBaseDataManager.buildAnalyticsProductString();
        HashMap mapT = t1.t();
        mapT.put(SupportedPaymentType.CREDIT_CARD, null);
        ((d) this).navigator.v(ApUpgradesOrderSummaryFragment.newInstance(ticketItems, selectedTicketProducts, mapT, paymentPlan, this.analyticsProductString)).withAnimations(new g()).navigate();
    }

    private void navigateToReservationTransferSummaryFragment() {
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class), false);
        boolean zIsBundle = this.apUpgradesDataManager.isBundle();
        if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR && zB && zIsBundle) {
            ((d) this).navigator.v(ReservationTransferScreenFragment.INSTANCE.newInstance()).withAnimations(new g()).navigate();
        } else {
            navigateToSummaryFragment();
        }
    }

    private void navigateToSummaryFragment() {
        ((d) this).navigator.w(createCheckoutIntent()).w(com.disney.wdpro.aligator.d.STACK).v(APCommerceBaseActivity.AP_FLOW_REQUEST_CODE).navigate();
    }

    private void updateSelectedAnnualPass(AnnualPassItem annualPassItem) {
        this.selectedAnnualPassItem = annualPassItem;
    }

    public static Bundle wrapResponseBundle(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(UPGRADES_RESPONSE_BUNDLE, bundle);
        return bundle2;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener
    public void continueFromAddOnsScreen() {
        try {
            if (this.apCommerceDataManager.isEligibleForMonthlyPayment()) {
                ((d) this).navigator.v(SelectPaymentOptionFragment.newInstance(AnalyticsCommerceFlow.AP_UPGRADE, TrackStates.PAYMENT_OPTION_APUPGRADE_STEM)).withAnimations(new g()).navigate();
            } else {
                navigateToReservationTransferSummaryFragment();
            }
        } catch (ClassCastException e) {
            e.getMessage();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment.GuestSelectionNavigationListener
    public void continueFromGuestSelection() {
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        if ((aPCommerceBaseDataManager instanceof RenewalsAndUpgradesAddonAccessor) && ((RenewalsAndUpgradesAddonAccessor) aPCommerceBaseDataManager).hasAddonOption() && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAnnualPassportUpgradesAddOnsAndroid", String.class), false)) {
            ((d) this).navigator.v(ApUpgradesAddOnSelectionFragment.newInstance(TrackStates.UPGRADES_ADDONS_STEM, this.apCommerceDataManager.getSelectedItems().size())).withAnimations(new g()).navigate();
        } else {
            continueFromAddOnsScreen();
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
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentActions
    public APDemographicInfoFragment.DemographicDataFragmentConfigurator getFragmentConfigurator() {
        return ((APCommerceCheckoutProvider) getApplication()).getAPCommerceCheckoutComponent().getDemographicDataFragmentConfigurator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public String getMobileWebTicketsUrlAP() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW ? getString(com.disney.wdpro.apcommerce.R.string.wdw_ap_down_disney_land_url_string) : getString(com.disney.wdpro.apcommerce.R.string.dlr_ap_down_disney_land_url_string);
    }

    protected FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams) {
        findViewById(com.disney.wdpro.apcommerce.R.id.loader).setVisibility(8);
        this.sessionId = str;
        return ((d) this).navigator.v(APUpgradesLandingFragment.newInstance(getBundle().getString(APUpgradesLandingFragment.KEY_VISUAL_ID))).withLoginCheck().m();
    }

    protected BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        throw new UnsupportedOperationException("This method should not be called for AP Commerce. Use showOrderConfirmationScreen(...)");
    }

    protected BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.DemographicDataFragmentActions
    public APDemographicInfoFragment.DemographicDataResultHandler getResultHandler() {
        return ((APCommerceCheckoutProvider) getApplication()).getAPCommerceCheckoutComponent().getDemographicDataFragmentResultHandler();
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration(boolean z) {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResidencyValidation(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForResidencyValidationAndroid", String.class), false)).withResetFlowEnabled().addSection(ReviewAndPurchasePresenterSection.AP_SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_ANNUAL_PASS_GUEST_AP_UPGRADES).addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        if (z) {
            builderAddSection.addSection(ReviewAndPurchasePresenterSection.APS_CONTRACT);
        }
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.AP_UPGRADES_TOTAL);
        return builderAddSection.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected String getTrackState() {
        return TrackStates.BLOCKOUT_CALENDAR_APUPGRADE_STEM;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener, com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public void goToBrowserAP(Uri uri) {
        super.goToBrowser(uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment.APUpgradesLandingFragmentNavigationListener
    public void navigateToAvailCalendar(String str) {
        String str2;
        if (this.paymentsEnvironment.getPaymentServiceEnvironment() == PaymentsEnvironment.PaymentServiceEnv.PROD) {
            str2 = "";
        } else {
            str2 = this.paymentsEnvironment.getPaymentServiceEnvironment().getName() + APCommerceConstants.POINT;
        }
        String strReplace = str.replace("[environment]", str2);
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForHybridAdmissionCalendarAndroid", String.class), false)) {
            ((d) this).navigator.w(CommerceCalendarHybridActivity.createIntent(this, "reservationAvailCalendar", strReplace)).navigate();
        } else {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strReplace)));
        }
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

    @Override // com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment.OnAffiliationSelectedListener
    public void onAffiliationSelected() {
        onBackPressed();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment.APUpgradesLandingFragmentNavigationListener
    public void onChangeAffiliation(String str) {
        ((d) this).navigator.v(AffiliationFragment.newInstance(TrackStates.AFFILIATIONS_UPGRADE_STEM)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment.GuestSelectionNavigationListener
    public void onChangePass(String str) {
        ((d) this).navigator.v(SelectPassWithAffiliationFragment.newInstance(str)).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onComparePasses(String str) {
        Toast.makeText((Context) this, (CharSequence) "Compare passes button clicked", 0).show();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment.SelectPaymentOptionNavigationListener
    public void onContinueClicked() {
        navigateToReservationTransferSummaryFragment();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.ContractActionListener
    public void onContractPersisted(ContractResponse contractResponse) {
        this.contractResponse = contractResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected void onCreate(Bundle bundle) {
        ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().inject(this);
        this.apCommerceDataManager = ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().getAPUpgradesDataManager();
        super.onCreate(bundle);
        this.apCommerceDataManager.initialize(getBundle());
        this.landingAnalyticsManager = new LandingAnalyticsManager(((d) this).analyticsHelper, TrackStates.UPGRADES_LANDING_STEM, getClass().getSimpleName());
        if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW && !this.ticketSalesAvailability.isTicketSalesAvailable()) {
            goToBrowserAP(Uri.parse(APCommerceConstants.WDW_DISNEY_HOLIDAYS_URL));
            finish();
        } else {
            if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAnnualPassportUpgrades", Boolean.class))) {
                return;
            }
            ((d) this).navigator.v(APUpgradesDownFragment.newInstance()).withAnimations(new g()).m().navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment.APUpgradesLandingFragmentNavigationListener
    public void onEntitlementNoLongerUpgradable() {
        Banner.b bVarFrom = Banner.from(String.format(getString(com.disney.wdpro.apcommerce.R.string.ap_guest_selection_server_error), this.apCommerceConfiguration.getAPCommerceHelpDeskPhoneNumber()), APUpgradesLandingFragment.TAG, this);
        bVarFrom.c(new p.d() { // from class: com.disney.wdpro.apcommerce.ui.activities.APUpgradesActivity.1
            public void onErrorBannerDismiss(String str) {
                APUpgradesActivity.this.finish();
            }

            public void onErrorBannerRetry(String str) {
            }
        });
        bVarFrom.y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment.APUpgradesLandingFragmentNavigationListener
    public void onEntitlementToUpgradeMissing() {
        setResult(ENTITLEMENT_ID_MISSING);
        finish();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.ContractActionListener
    public void onKeySectionClicked(String str, Contract contract) {
        ((d) this).navigator.v(KeySectionFragment.newInstance(str, contract)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onPassSelect(String str, AnnualPassItem annualPassItem) {
        if (!str.equals(APUpgradesLandingFragment.TAG)) {
            onBackPressed();
        } else {
            updateSelectedAnnualPass(annualPassItem);
            ((d) this).navigator.v(ApUpgradeGuestSelectionFragment.newInstance()).withAnimations(new g()).navigate();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment.ReservationTransferScreenNavigationListener
    public void onTapContinue() {
        navigateToSummaryFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment.GuestSelectionNavigationListener
    public void openEntitlementsLinkingFlow() {
        ((d) this).navigator.o(this.apCommerceConfiguration.getLinkPassesNavigationEntry());
    }

    @Override // com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider
    public APCommerceBaseDataManager provideAPCommerceDataManager() {
        return this.apCommerceDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions
    public void showDemographicInfoScreen(String str, long j, WebStoreId webStoreId, UserDataContainer userDataContainer) {
        String string;
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()];
        if (i == 1) {
            string = getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_wdw_register_calendar_default_date);
        } else {
            if (i != 2) {
                throw new UnsupportedOperationException("Ap functionality supported in WDW and DLR Parks only.");
            }
            string = getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_dlr_register_calendar_default_date);
        }
        ((d) this).navigator.v(APDemographicInfoFragment.newInstance(str, ((APCommerceCheckoutProvider) getApplication()).getAPCommerceCheckoutComponent().getAPCommerceCheckoutManager().getNameTitles(j), string, userDataContainer)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions
    public void showLegalCopyScreen(StringLegalCopyConfig stringLegalCopyConfig) {
        ((d) this).navigator.v(StringLegalCopyFragment.newInstance(stringLegalCopyConfig)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions
    public void showMonthlyPaymentAgreement(Fragment fragment, TicketOrderForm ticketOrderForm) {
        ViewAndSignAgreementFragment viewAndSignAgreementFragmentNewInstance = ViewAndSignAgreementFragment.newInstance(ticketOrderForm, this.contractResponse, this.analyticsProductString);
        viewAndSignAgreementFragmentNewInstance.setTargetFragment(fragment, 1);
        ((d) this).navigator.v(viewAndSignAgreementFragmentNewInstance).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions
    public void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, ArrayList<SerializablePair<UserDataContainer, com.google.common.base.p<String>>> arrayList) {
        ((d) this).navigator.v(APOrderConfirmationFragment.newInstance(selectedTicketProducts, l, arrayList, this.analyticsProductString)).withAnimations(new g()).navigate();
        this.isOnConfirmationScreen = true;
    }

    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
    }
}
