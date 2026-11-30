package com.disney.wdpro.apcommerce.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.KeySectionFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.configurators.AddGuestDemographicConfigurator;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesPaymentOptionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesReviewImportantDetailsFragment;
import com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApDemographicInfoFragmentExt;
import com.disney.wdpro.apcommerce.ui.fragments.ApSalesAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment;
import com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider;
import com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APSalesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AddGuestDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.DemographicDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ProfileDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SalesAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.async_messaging.salesforce.s;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.managers.CommonAnalyticsManager;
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
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.queueit.e;
import com.disney.wdpro.queueit.h;
import com.disney.wdpro.queueit.i;
import com.disney.wdpro.queueit.m;
import com.disney.wdpro.queueit.n;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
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
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.w0;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesActivity extends APCommerceBaseActivity implements APCommerceDataManagerProvider, ChangePassFragment.ChangePassFragmentNavigationListener, APSalesLandingFragment.APSalesFragmentNavigationListener, APSalesPaymentOptionFragment.SalesPaymentOptionNavigationListener, APSalesGuestSelectionFragment.SalesGuestSelectionNavigationListener, ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions, AffiliationFragment.OnAffiliationSelectedListener, APDemographicInfoFragment.DemographicDataFragmentActions, APDemographicInfoFragment.DemographicDataResultHandler, ViewAndSignAgreementFragment.ContractActionListener, SalesLegalCopyBaseFragment.LegalCopyNavigationListener, UpdateAgeFragment.OnUpdateAgeChangeListener, ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener, APSalesReviewImportantDetailsFragment.ReviewImportantDetailsNavigationListener, APCommerceBaseDownFragment.SalesDownActions {
    private static final String ANNUAL_PASS = "AnnualPass";
    private static final String ANNUAL_PASSES_SALES_TRACK_STATE_STEM = "tools/ticketsandpasses/apsales/";
    private static final boolean ANNUAL_PASS_FLEX = false;
    private static final String DLR = "dlr";
    private static final String PASSES_UNIT = "Pass";
    private static final String WDW = "wdw";
    private APDemographicInfoFragment.DemographicDataFragmentConfigurator addGuestDemographicConfigurator;

    @Inject
    protected APCommerceConfiguration apCommerceConfiguration;
    private AnimatedFloatingButton chatButton;

    @Inject
    CommerceCheckoutEnvironment commerceCheckoutEnvironment;
    private CommonAnalyticsManager commonAnalyticsManager;
    private boolean isOnQueueCompleteInvoked;

    @Inject
    protected PaymentsEnvironment paymentsEnvironment;
    private h queueItEngine;

    @Inject
    protected x time;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.activities.APSalesActivity$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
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

    private void bounceChatButton() {
        if (this.chatButton == null || !((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false)) {
            return;
        }
        this.chatButton.h();
    }

    private CheckoutConfig buildCheckoutConfig(CheckoutBody checkoutBody, boolean z, boolean z2, SelectedTicketProducts selectedTicketProducts) {
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration(z)).setConfirmationConfiguration(getConfirmationConfiguration(z)).setAnalyticsConfiguration(getAnalyticsConfiguration()).setCheckoutBody(checkoutBody).setSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h()).setCommerceCheckoutResourceProvider(getCommerceCheckoutResourceProvider(z2, z, selectedTicketProducts)).build();
    }

    private ExitCtaAction buildExitCtaAction(boolean z) {
        return new ExitCtaAction.Builder().setText(this.checkoutResourceManager.getConfirmation("myTicketsButtonLabel")).setNavigationEntry(this.apCommerceConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(z ? R.drawable.ap_tickets_and_passes_dlr : R.drawable.ap_tickets_and_passes_wdw).setTextResource(com.disney.wdpro.apcommerce.R.string.ap_confirmation_order_tickets_and_passes_text).build();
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
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_SALES);
        ArrayList arrayList = new ArrayList();
        w0 w0VarR = e0.p(ticketItems).r(new k<TicketItem, String>() { // from class: com.disney.wdpro.apcommerce.ui.activities.APSalesActivity.1
            public String apply(TicketItem ticketItem) {
                return ticketItem.getProductInstanceId();
            }
        });
        Iterator itJ = w0VarR.z().j();
        while (itJ.hasNext()) {
            String str = (String) itJ.next();
            TicketItem ticketItem = (TicketItem) w0VarR.I(str).get(0);
            ProductInstance productInstance = this.apCommerceDataManager.getProductInstance(str);
            String category = ticketItem.getAgeGroup().getCategory();
            int size = w0VarR.I(str).size();
            BigDecimal bigDecimal = new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal());
            BigDecimal bigDecimal2 = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal());
            Iterator it = itJ;
            TicketOrderItem.Builder builder = new TicketOrderItem.Builder(str, productInstance.getProductTypeId(), productInstance.getName(), size, false, PASSES_UNIT, ((APSalesDataManager) this.apCommerceDataManager).getSelectedAffiliationId());
            builder.withAgeGroup(category);
            builder.withPerItemSubtotal(bigDecimal);
            builder.withSubtotal(bigDecimal.multiply(new BigDecimal(size)));
            builder.withTotal(bigDecimal2.multiply(new BigDecimal(size)));
            builder.withCategoryId(ANNUAL_PASS);
            builder.withProductSKU(productInstance.getSku());
            builder.withAvatarImage(ticketItem.getAvatarImageUrl());
            if (((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForPeachAndroid", String.class), false)) {
                builder.withTotal(new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal()).multiply(new BigDecimal(size)));
                builder.withTax(new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax()));
                builder.withDeposit(new BigDecimal((String) productInstance.getDeposit().h()));
                builder.withCurrency(((Pricing) productInstance.getPricing().c()).getCurrency());
                if (productInstance.getPricePerMonth().h() == null) {
                    builder.withPricePerMonth(new BigDecimal(0));
                } else {
                    builder.withPricePerMonth(new BigDecimal((String) productInstance.getPricePerMonth().h()));
                }
            }
            if (arrayListI.isEmpty()) {
                addPolicy(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS).toString(), builder);
                addTermsAndConditions(selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS).toString(), builder);
            }
            arrayListI.add(builder.build());
            d3 d3VarJ = w0VarR.I(str).j();
            while (d3VarJ.hasNext()) {
                arrayList.add(buildPrecheckoutSelectedItem((TicketItem) d3VarJ.next()));
            }
            itJ = it;
        }
        if (((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false)) {
            mapT.put("chat.option", TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
        }
        AnnualPassesCheckoutBody annualPassesCheckoutBody = new AnnualPassesCheckoutBody(selectedTicketProducts.getDestinationId().getId(), selectedTicketProducts.getWebStoreId().getId(), selectedTicketProducts.getDtiStoreId(), ((d) this).authenticationManager.getUserSwid(), aPCommerceBaseDataManager.getPaymentPlan(), arrayListI, mapT, "yyyy-MM-dd", arrayList);
        boolean zIsDLR = WebStoreId.isDLR(selectedTicketProducts.getWebStoreId());
        return new CheckoutLauncher(this, buildCheckoutConfig(annualPassesCheckoutBody, aPCommerceBaseDataManager.getPaymentPlan(), zIsDLR, selectedTicketProducts), buildExitCtaAction(zIsDLR)).buildCheckoutIntent();
    }

    private Bundle generateSalesChatBundle() {
        Bundle bundle = new Bundle();
        APCommerceBaseFragment aPCommerceBaseFragmentN0 = getSupportFragmentManager().n0(com.disney.wdpro.apcommerce.R.id.fragment_container);
        if (aPCommerceBaseFragmentN0 != null) {
            if (aPCommerceBaseFragmentN0 instanceof APCommerceBaseFragment) {
                APCommerceBaseFragment aPCommerceBaseFragment = aPCommerceBaseFragmentN0;
                if (aPCommerceBaseFragment.getSalesChatErrorInformation() != null) {
                    bundle.putString(s.EXTRA_SDE, SalesChatSharedInformationUtil.getPageIdInfo(aPCommerceBaseFragment.getPageStem(), aPCommerceBaseFragment.getSalesChatErrorInformation()));
                } else {
                    bundle.putString(s.EXTRA_SDE, SalesChatSharedInformationUtil.getPageIdInfo(aPCommerceBaseFragment.getPageStem()));
                }
            } else {
                bundle.putString(s.EXTRA_SDE, SalesChatSharedInformationUtil.getPageIdInfo(TrackStates.GUEST_SELECTION_SALES_STEM));
            }
        }
        bundle.putBoolean(s.EXTRA_LIVE_CHAT_EXTENSION, true);
        bundle.putBoolean("permissionsExtension", true);
        bundle.putLong("campaignId", this.commerceCheckoutEnvironment.getSalesChatCampaignId());
        bundle.putLong("engagementId", this.commerceCheckoutEnvironment.getSalesChatAnnualPassEngagementId());
        return bundle;
    }

    private AnalyticsConfiguration getAnalyticsConfiguration() {
        return new AnalyticsConfiguration(ProductCategoryType.ANNUAL_PASS_SALES.getAnalyticsLinkCategory(), ANNUAL_PASSES_SALES_TRACK_STATE_STEM, this.apCommerceConfiguration.isNewRelicAnalyticsTrackerEnabled());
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
        commerceResourceProvider.setShowDeliveryMethodDescription(true);
        if (z2) {
            commerceResourceProvider.setPriceAndPaymentInfoCreditCard(this.checkoutResourceManager.getConfirmation("cardInformationAPMP"));
        }
        commerceResourceProvider.setBookedHeader(this.checkoutResourceManager.getConfirmation("title")).setHelpDeskPhoneNumber(this.checkoutResourceManager.getAnnualPasses("helpDeskNumber")).setConfirmationFinePrintDeltaDefault(!z).setConfirmationFinePrintDLR(z).setShowValidTicketDate(false).setCongratulationsText(this.checkoutResourceManager.getConfirmation("description")).setCongratulationsSubheader(this.checkoutResourceManager.getConfirmation("confirmationNumber")).setConfirmationExitCTADescription(this.checkoutResourceManager.getConfirmation("myTicketsDescription")).setApConfirmationWelcomeMessageEnabled(true).setPurchaseButtonText(this.checkoutResourceManager.getAnnualPasses("purchaseButton")).setAssignGuestErrorText(this.checkoutResourceManager.getAnnualPasses("passHolderDetailsWarningLabel")).setImportantDetailsHeader(this.checkoutResourceManager.getAnnualPasses("importantDetailsHeader")).setReviewAndPurchaseTitle(this.checkoutResourceManager.getAnnualPasses("title"));
        return commerceResourceProvider.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initializeQueueIt() {
        this.isOnQueueCompleteInvoked = false;
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        h hVar = new h(this, (String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("waitingRoomCustomerId", String.class), (String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("annualPassSalesWaitingRoomId", String.class), (String) null, (String) null, new m() { // from class: com.disney.wdpro.apcommerce.ui.activities.APSalesActivity.2
            protected void onError(com.disney.wdpro.queueit.a aVar, String str) {
                APSalesActivity.this.onQueueComplete();
            }

            protected void onQueueActivityClosed() {
                if (APSalesActivity.this.isOnQueueCompleteInvoked) {
                    return;
                }
                APSalesActivity.this.finish();
            }

            protected void onQueueDisabled(e eVar) {
                eVar.a();
                APSalesActivity.this.onQueueComplete();
            }

            public void onQueueItUnavailable() {
                APSalesActivity.this.onQueueComplete();
            }

            public void onQueuePassed(n nVar) {
                nVar.a();
                APSalesActivity.this.onQueueComplete();
            }

            public void onQueueViewWillOpen() {
            }

            protected void onSessionRestart(h hVar2) {
                try {
                    hVar2.e(APSalesActivity.this);
                } catch (i unused) {
                    Toast.makeText((Context) APSalesActivity.this, (CharSequence) "Please try again.", 1).show();
                }
            }

            public void onUserExited() {
            }

            public void onWebViewClosed() {
            }
        }, queueItEngineOptions);
        this.queueItEngine = hVar;
        try {
            hVar.e(this);
        } catch (i e) {
            e.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) "Please try again.", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        trackSalesChatClickAction();
        navigateToSalesChatScreen();
    }

    private FragmentNavigationEntry.b navigateToAPSalesLanding() {
        findViewById(com.disney.wdpro.apcommerce.R.id.loader).setVisibility(8);
        return ((d) this).navigator.v(APSalesLandingFragment.newInstance()).m().withLoginCheck();
    }

    private void navigateToAPSalesPaymentOptionFragment() {
        ((SalesGuestSelectionDataAccessor) this.apCommerceDataManager).resetGuestList();
        ((d) this).navigator.v(APSalesPaymentOptionFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    private void navigateToSummaryFragment() {
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        aPCommerceBaseDataManager.setSessionId(((APCommerceBaseActivity) this).sessionId);
        ArrayList<TicketItem> ticketItems = aPCommerceBaseDataManager.getTicketItems();
        SelectedTicketProducts selectedTicketProducts = aPCommerceBaseDataManager.getSelectedTicketProducts(ProductCategoryType.ANNUAL_PASS_SALES);
        boolean paymentPlan = aPCommerceBaseDataManager.getPaymentPlan();
        this.analyticsProductString = aPCommerceBaseDataManager.buildAnalyticsProductString();
        HashMap mapT = q1.t();
        mapT.put(SupportedPaymentType.CREDIT_CARD, null);
        ((d) this).navigator.v(ApSalesOrderSummaryFragment.newInstance(ticketItems, selectedTicketProducts, mapT, paymentPlan, this.analyticsProductString)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    private boolean needsToQueue() {
        return ((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAnnualPassSalesWaitingRoom", String.class), false) && !y.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("annualPassSalesWaitingRoomId", String.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onQueueComplete() {
        this.isOnQueueCompleteInvoked = true;
        navigateToAPSalesLanding().navigate();
    }

    private void restoreLoginData(Profile profile) {
        ((ProfileDataAccessor) this.apCommerceDataManager).restoreLoginData(profile);
    }

    private void trackSalesChatClickAction() {
        APCommerceBaseFragment aPCommerceBaseFragmentN0 = getSupportFragmentManager().n0(com.disney.wdpro.apcommerce.R.id.fragment_container);
        if (aPCommerceBaseFragmentN0 instanceof APCommerceBaseFragment) {
            com.disney.wdpro.analytics.i iVar = new com.disney.wdpro.analytics.i(false);
            iVar.d(AnalyticsContextData.getPageDetailName(aPCommerceBaseFragmentN0.getAnalyticsPageDetailName()));
            iVar.d(AnalyticsContextDataConstants.LINK_CATEGORY_AP_SALES);
            this.commonAnalyticsManager.trackSalesChatClickAction(iVar);
        }
    }

    private void updateSelectedAnnualPass(AnnualPassItem annualPassItem) {
        this.selectedAnnualPassItem = annualPassItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment.SalesGuestSelectionNavigationListener
    public void addGuest() {
        String string = AnonymousClass3.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()] != 1 ? getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_dlr_register_calendar_default_date) : getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_wdw_register_calendar_default_date);
        String[] strArr = {"Mr.", "Mrs.", "Miss", "Ms.", "Mstr.", "Dr.", "Adm", "Capt.", "Lt.", "Sgt.", "Fr.", "Rab.", "Rev."};
        DemographicDataAccessor demographicDataAccessor = (DemographicDataAccessor) this.apCommerceDataManager;
        UserDataContainer userDataContainerBuild = UserDataContainer.newBuilder().setAffiliationType(com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType.findById(((AffiliationsDataAccessor) this.apCommerceDataManager).getSelectedAffiliationId())).build();
        if (demographicDataAccessor.getMasterData() != null) {
            userDataContainerBuild.setAddress(demographicDataAccessor.getMasterData().getAddress());
        }
        getStackComponent().hideDismissNavigation();
        ((d) this).navigator.v(ApDemographicInfoFragmentExt.newInstance(null, strArr, string, userDataContainerBuild)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment.APCommerceAddOnsSelectionNavigationListener
    public void continueFromAddOnsScreen() {
        navigateToAPSalesPaymentOptionFragment();
    }

    public ConfirmationConfiguration getConfirmationConfiguration(boolean z) {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.PASSHOLDER_CONFIRMATION);
        ConfirmationPresenterSection confirmationPresenterSection = ConfirmationPresenterSection.ORDER_PENDING;
        ConfirmationConfiguration.Builder builderAddSection2 = builderAddSection.addSection(confirmationPresenterSection).addSection(ConfirmationPresenterSection.AP_CONGRATULATIONS).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.BLOCKOUT_CALENDAR).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA).addSection(z ? ConfirmationPresenterSection.AP_MONTHLY_PAYMENT_INFO : ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO);
        ConfirmationPresenterSection confirmationPresenterSection2 = ConfirmationPresenterSection.CONFIRMATION_PLAIN_IMPORTANT_DETAILS;
        return builderAddSection2.addSection(confirmationPresenterSection2).addSection(ConfirmationPresenterSection.AP_CONFIRMATION_FINE_PRINT).addPendingOrderSection(confirmationPresenterSection).addPendingOrderSection(ConfirmationPresenterSection.ANNUAL_PASS_PENDING_SUMMARY_BRICK).addPendingOrderSection(z ? ConfirmationPresenterSection.AP_MONTHLY_PAYMENT_INFO : ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addPendingOrderSection(ConfirmationPresenterSection.CONFIRMATION_IMPORTANT_DETAILS).addPendingOrderSection(confirmationPresenterSection2).withResetEntryPoint().build();
    }

    public APDemographicInfoFragment.DemographicDataFragmentConfigurator getFragmentConfigurator() {
        if (this.addGuestDemographicConfigurator == null) {
            this.addGuestDemographicConfigurator = new AddGuestDemographicConfigurator((DemographicDataAccessor) this.apCommerceDataManager);
        }
        return this.addGuestDemographicConfigurator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public String getMobileWebTicketsUrlAP() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW ? getString(com.disney.wdpro.apcommerce.R.string.wdw_ap_down_disney_land_url_passes_string) : getString(com.disney.wdpro.apcommerce.R.string.dlr_ap_down_disney_land_url_passes_string);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams) {
        ((APCommerceBaseActivity) this).sessionId = str;
        if (!needsToQueue()) {
            return navigateToAPSalesLanding();
        }
        findViewById(com.disney.wdpro.apcommerce.R.id.loader).setVisibility(0);
        hideHeaderNoAnimation();
        initializeQueueIt();
        return null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        return null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity
    protected BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar) {
        return null;
    }

    public APDemographicInfoFragment.DemographicDataResultHandler getResultHandler() {
        return this;
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration(boolean z) {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResidencyValidation(((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForResidencyValidationAndroid", String.class), false)).withResetFlowEnabled().withSalesChatButton(((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false)).addSection(ReviewAndPurchasePresenterSection.AP_SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_ANNUAL_PASS_GUEST_AP_SALES).addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        if (z) {
            builderAddSection.addSection(ReviewAndPurchasePresenterSection.APS_CONTRACT);
        }
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.AP_SALES_TOTAL);
        return builderAddSection.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity
    protected String getTrackState() {
        return TrackStates.BLOCKOUT_CALENDAR_APSALES_STEM;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener, com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment.SalesDownActions
    public void goToBrowserAP(Uri uri) {
        super.goToBrowser(uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment.APSalesFragmentNavigationListener
    public void navigateToAvailCalendar(String str) {
        String str2;
        String str3;
        String str4;
        if (this.paymentsEnvironment.getPaymentServiceEnvironment() == PaymentsEnvironment.PaymentServiceEnv.PROD) {
            str2 = "";
        } else {
            str2 = this.paymentsEnvironment.getPaymentServiceEnvironment().getName() + APCommerceConstants.POINT;
        }
        String strReplace = str.replace("[environment]", str2);
        if (this.parkAppConfiguration.h().equals("DLR") || this.parkAppConfiguration.h().equals("Disneyland Resort")) {
            str3 = "dlr";
            str4 = "&int_cmp=ILC_DLRapp_reopening_aplisting";
        } else {
            str4 = "&int_cmp=ILC_MDXapp_reopening_aplisting";
            str3 = WDW;
        }
        String str5 = strReplace.replace("[brand]", str3) + str4;
        if (((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForHybridAdmissionCalendarAndroid", String.class), false)) {
            ((d) this).navigator.w(CommerceCalendarHybridActivity.createIntent(this, "reservationAvailCalendar", str5)).navigate();
        } else {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str5)));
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

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesPaymentOptionFragment.SalesPaymentOptionNavigationListener
    public void navigateToReviewImportantDetails() {
        ((d) this).navigator.v(APSalesReviewImportantDetailsFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment.APSalesFragmentNavigationListener
    public void navigateToSalesChatScreen() {
        try {
            ((d) this).navigator.o(new DeepLinkNavigationEntry.b().j(com.disney.wdpro.commons.deeplink.e.ASYNC_MESSAGING.getLink()).o(generateSalesChatBundle()).k());
        } catch (ActivityNotFoundException unused) {
            goToMarket();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment.OnAffiliationSelectedListener
    public void onAffiliationSelected() {
        onBackPressed();
        ((SalesGuestSelectionDataAccessor) this.apCommerceDataManager).resetGuestList();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment.APSalesFragmentNavigationListener
    public void onChangeAffiliation(String str) {
        ((d) this).navigator.v(AffiliationFragment.newInstance(TrackStates.AFFILIATIONS_APSALES_STEM)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onComparePasses(String str) {
        Toast.makeText((Context) this, (CharSequence) "Compare passes button clicked", 0).show();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesPaymentOptionFragment.SalesPaymentOptionNavigationListener
    public void onContinue() {
        ((d) this).navigator.v(APSalesGuestSelectionFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    public void onContractPersisted(ContractResponse contractResponse) {
        this.contractResponse = contractResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity, com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onCreate(Bundle bundle) {
        ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().inject(this);
        this.apCommerceDataManager = ((APCommerceUIComponentProvider) getApplication()).getAPCommerceComponent().getAPSalesDataManager();
        super.onCreate(bundle);
        this.commonAnalyticsManager = new CommonAnalyticsManager(((d) this).analyticsHelper, getAnalyticsConfiguration(), ((d) this).crashHelper);
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("key_sellable_on_date", this.sellableOnDate);
        this.apCommerceDataManager.initialize(bundle2);
        this.addOnAnalyticsCategory = AnalyticsContextDataConstants.LINK_CATEGORY_AP_SALES_ADDON;
        if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW && !this.ticketSalesAvailability.isTicketSalesAvailable()) {
            goToBrowserAP(Uri.parse(APCommerceConstants.WDW_DISNEY_HOLIDAYS_URL));
            finish();
            return;
        }
        if (!Boolean.TRUE.equals(((APCommerceBaseActivity) this).remoteConfiguration.getAsType("enableAnnualPassportSales", Boolean.class))) {
            ((d) this).navigator.v(APSalesDownFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).m().navigate();
            return;
        }
        if (((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false)) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = findViewById(com.disney.wdpro.apcommerce.R.id.apsales_chat_button);
            this.chatButton = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById != null) {
                this.chatButton.l(this.passesResourceManager.getSalesLanding(PassesResourceConstants.SalesLandingConstants.CHAT_BUTTON_LABEL), new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.activities.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onCreate$0(view);
                    }
                });
                this.chatButton.n();
                this.chatButton.setAccessibilityTraversalAfter(com.disney.wdpro.commercecheckout.R.id.snowball_header_screen_name);
            }
        }
    }

    public void onDataCaptured(com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData demographicData, String str) {
        ((AddGuestDataAccessor) this.apCommerceDataManager).addGuest(demographicData);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment.SalesGuestSelectionNavigationListener
    public void onGuestSelectionContinue() {
        ((d) this).navigator.w(createCheckoutIntent()).w(com.disney.wdpro.aligator.d.STACK).v(APCommerceBaseActivity.AP_FLOW_REQUEST_CODE).navigate();
    }

    public void onKeySectionClicked(String str, Contract contract) {
        ((d) this).navigator.v(KeySectionFragment.newInstance(str, contract)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    @Subscribe
    public void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        if (!loginDataEvent.isSuccess()) {
            hideProgress();
            showErrorBannerMessage();
        } else {
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_sellable_on_date", this.sellableOnDate);
            this.apCommerceDataManager.initialize(bundle);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment.ChangePassFragmentNavigationListener
    public void onPassSelect(String str, AnnualPassItem annualPassItem) {
        updateSelectedAnnualPass(annualPassItem);
        APCommerceBaseDataManager aPCommerceBaseDataManager = this.apCommerceDataManager;
        if ((aPCommerceBaseDataManager instanceof SalesAddonAccessor) && ((SalesAddonAccessor) aPCommerceBaseDataManager).hasAddonOption() && ((APCommerceBaseActivity) this).appVersionUtils.b((String) ((APCommerceBaseActivity) this).remoteConfiguration.getAsType("minAppVersionForAnnualPassportSalesAddOnsAndroid", String.class), false)) {
            ((d) this).navigator.v(ApSalesAddOnSelectionFragment.newInstance(TrackStates.SALES_ADDONS_STEM, ((SalesAddonAccessor) this.apCommerceDataManager).getSelectedProductItems())).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        } else {
            navigateToAPSalesPaymentOptionFragment();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesReviewImportantDetailsFragment.ReviewImportantDetailsNavigationListener
    public void onReviewImportantDetailsAccepted() {
        getSupportFragmentManager().h1();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment.OnUpdateAgeChangeListener
    public void onUpdateAgeContinueButtonPressed() {
        onBackPressed();
    }

    @Override // com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider
    public APCommerceBaseDataManager provideAPCommerceDataManager() {
        return this.apCommerceDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showDemographicInfoScreen(String str, long j, WebStoreId webStoreId, UserDataContainer userDataContainer) {
        String string;
        int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()];
        if (i == 1) {
            string = getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_wdw_register_calendar_default_date);
        } else {
            if (i != 2) {
                throw new UnsupportedOperationException("Ap functionality supported in WDW and DLR Parks only.");
            }
            string = getString(com.disney.wdpro.apcommerce.R.string.ap_commerce_demographic_guest_dlr_register_calendar_default_date);
        }
        ((d) this).navigator.v(APDemographicInfoFragment.newInstance(str, getApplication().getAPCommerceCheckoutComponent().getAPCommerceCheckoutManager().getNameTitles(j), string, userDataContainer)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    public void showLegalCopyScreen(StringLegalCopyConfig stringLegalCopyConfig) {
        ((d) this).navigator.v(StringLegalCopyFragment.newInstance(stringLegalCopyConfig)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    public void showMonthlyPaymentAgreement(Fragment fragment, TicketOrderForm ticketOrderForm) {
        ViewAndSignAgreementFragment viewAndSignAgreementFragmentNewInstance = ViewAndSignAgreementFragment.newInstance(ticketOrderForm, this.contractResponse, this.analyticsProductString);
        viewAndSignAgreementFragmentNewInstance.setTargetFragment(fragment, 1);
        ((d) this).navigator.v(viewAndSignAgreementFragmentNewInstance).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    public void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList) {
        ((d) this).navigator.v(APOrderConfirmationFragment.newInstance(selectedTicketProducts, l, arrayList, this.analyticsProductString)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        this.isOnConfirmationScreen = true;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment.SalesGuestSelectionNavigationListener
    public void updateAge() {
        ((d) this).navigator.v(UpdateAgeFragment.newInstance()).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
        bounceChatButton();
    }
}
