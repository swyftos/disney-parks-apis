package com.disney.wdpro.base_sales_ui_lib.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.ABTestingConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.Formatters;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment;
import com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilder;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilderFactory;
import com.disney.wdpro.base_sales_ui_lib.providers.DLRCommerceCheckoutResourceProvider;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.PricePerTicketViewCreator;
import com.disney.wdpro.base_sales_ui_lib.utils.CardPaymentMethodUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.ComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.RemoteConfigurationUtils;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.error.UniversalCheckoutErrorBannerHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.e;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.m;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.fragments.AddEditPaymentFragment;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.model.payment.PaymentReference;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParams;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParamsImpl;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyDescription;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.k;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.y0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes34.dex */
@Instrumented
public abstract class SalesActivity extends SalesBaseActivity implements CommonFragmentActions, BaseSelectionFragment.SalesActions, BaseSalesActions, BaseOrderSummaryFragment.BaseOrderSummaryActions, BaseConfirmationFragment.BaseOrderConfirmationActions, BaseSalesDownFragment.SalesDownActions, AddEditPaymentFragment.SavePaymentListener, j80.a, com.disney.wdpro.support.accessibility.a {
    public static final int COMMERCE_CHECKOUT_REQUEST_CODE = 109;
    private static final String KEY_BEGIN_WITH_ORDER_SUMMARY = "key_begin_with_order_summary";
    private static final String KEY_CARD_SCANNING_STATE = "key_card_scanning_state";
    private static final String KEY_IN_PURCHASE_FLOW = "key_in_purchase_flow";
    private static final String KEY_PERMISSION_SHOWED = "key_permission_showed";
    private static final String KEY_PURCHASE_FLOW_TYPE = "key_purchase_flow_type";
    private static final String KEY_RESET_FLOW_STATES_KEY = "key_reset_flow_states";
    private static final String KEY_TICKET_SALES_PARAMS = "key_ticket_sales_params";
    public static final int REQUEST_ALIPAY_PAYMENT = 56;
    public static final int REQUEST_ASSIGN_FRIEND = 55;
    private static final String TICKET_UNIT = "Ticket";

    @Inject
    protected com.disney.wdpro.analytics.a abTestingHelper;

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    private Class<?> assignFriendActivityClass;
    protected boolean beginWithOrderSummary;
    private String billingPhoneType;

    @Inject
    protected CommerceHybridConfiguration commerceHybridConfiguration;
    private NavigationEntry<?> confirmationExitNavigation;
    private String cvv2;

    @Inject
    protected GlobalResourceManager globalResourceManager;
    private NavigationEntry<?> homeNavigation;
    private TicketSalesHostContext hostContext;
    private boolean inPurchaseFlow;
    private boolean isFetchingProfile;
    private boolean isInResidencyValidation;
    private MessageControllerBuilderFactory messageControllerBuilderFactory;

    @Inject
    protected n parkAppConfiguration;
    private boolean paymentAccountsNeedRefresh;
    private boolean paymentMethodUpdated;
    private Map<ProductCategoryType, Set<TicketProductType.ProductId>> productCategoryTypeToProductIdsMap;

    @Inject
    protected ProfileConfiguration profileConfiguration;

    @Inject
    protected ProfileManager profileManager;
    protected PurchaseFlowType purchaseFlowType;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    private Phone selectedBillingPhone;
    private Card selectedCard;
    private CardPaymentMethod selectedCardPaymentMethod;
    private HashMap<SupportedPaymentType, Class<?>> supportedPaymentTypeMap;
    private m ticketSalesConfiguration;
    protected TicketSalesParams ticketSalesParams;
    protected TicketUpgradeEntitlementManager ticketUpgradeEntitlementManager;

    @Inject
    protected UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    protected UniversalCheckoutErrorBannerHelper universalCheckoutErrorBannerHelper;
    private CardScanningState cardScanningState = CardScanningState.NO_SCAN;
    private boolean permissionShowed = false;
    private ResetFlowStates resetFlowStates = ResetFlowStates.UNKNOWN_BACK_ENTRY_RESET_FLOW;
    private boolean isInExternalTicketAssignmentFlow = false;
    protected final String sessionId = createSessionId();

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup = iArr;
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.SENIOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.ALL_AGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr2;
            try {
                iArr2[ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MEMORY_MAKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private enum CardScanningState {
        NO_SCAN,
        SCANNING,
        SCAN_CANCELED,
        SCAN_CANCELED_APP_BACKGROUNDED,
        SCAN_COMPLETED
    }

    private enum ResetFlowStates {
        UNKNOWN_BACK_ENTRY_RESET_FLOW,
        BACK_FROM_SIGN_IN_NO_RESET,
        BACK_FROM_JUMIO_NO_RESET,
        BACK_FROM_ASSIGN_FRIEND_NO_RESET,
        BACK_FROM_ALIPAY_NO_RESET,
        START_ORDER_SUMMARY_NO_RESET
    }

    private void addPolicy(PolicyGroup.PolicyDescriptionKey policyDescriptionKey, Map.Entry<String, PolicyDescription> entry, Policy policy, TicketOrderItem.Builder builder) {
        if (TextUtils.isEmpty((String) policy.getPolicyDescriptionMap().get(policyDescriptionKey))) {
            return;
        }
        builder.addPolicy(entry.getValue().getKey(), new PolicyItem(policyDescriptionKey == PolicyGroup.PolicyDescriptionKey.TOGGLE_DESCRIPTION ? getResources().getString(R.string.dlr_ticket_sales_learn_more_header) : "", entry.getValue().getText(), null));
    }

    private boolean backFromUnknownFlow() {
        return this.resetFlowStates == ResetFlowStates.UNKNOWN_BACK_ENTRY_RESET_FLOW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CheckoutConfig buildCheckoutConfig(TicketBody ticketBody, String str) {
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(getConfirmationConfiguration()).setAnalyticsConfiguration(getAnalyticsConfiguration(this.ticketSalesParams.isNewRelicAnalyticsTrackerEnabled())).setCheckoutBody(ticketBody).setSellableOnDate((Calendar) this.ticketSalesParams.getSellableOnDate().h()).setCommerceCheckoutResourceProvider(DLRCommerceCheckoutResourceProvider.getCommerceResourceProvider(this).setTermsAndConditionsContent(str).build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ExitCtaAction buildExitCtaAction() {
        return new ExitCtaAction.Builder().setText(getString(R.string.confirmation_exit_cta_text)).setNavigationEntry(this.ticketSalesConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(R.drawable.barcodescan).setTextResource(R.string.confirmation_exit_cta_text).build();
    }

    private void checkError(Object obj) {
        s.t(obj, "Looks like Fragments called the api before 'onCreate()' finished on the activity instance. Fragments must use 'onActivityCreated()' callback to ensure that the activity's onCreate has returned.");
    }

    private void clearPayments() {
        this.selectedCard = null;
        this.selectedCardPaymentMethod = null;
        this.cvv2 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent(SelectedTicketProducts selectedTicketProducts, x xVar, String str) {
        xVar.i();
        ArrayList arrayListI = q1.i();
        HashMap mapT = t1.t();
        ArrayList arrayListI2 = q1.i();
        i3 it = selectedTicketProducts.getAgeGroupToSelectedTicketsMap().a().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct = (SelectedTicketProducts.SelectedTicketProduct) entry.getValue();
            AgeGroup ageGroup = (AgeGroup) entry.getKey();
            if (!arrayListI2.contains(ageGroup)) {
                TicketOrderItem.Builder ticketOrderItemBuilderByAgeGroup = getTicketOrderItemBuilderByAgeGroup(ageGroup, selectedTicketProduct, selectedTicketProducts);
                ticketOrderItemBuilderByAgeGroup.withAgeGroup(com.disney.wdpro.bookingservices.product.AgeGroup.valueOf(ageGroup.name()).getCategory());
                ticketOrderItemBuilderByAgeGroup.withValidityDates(null, null, selectedTicketProducts.getNumberOfSelectedDays().intValue());
                ticketOrderItemBuilderByAgeGroup.withTax(((Price) selectedTicketProducts.getCombinedTax().c()).getValue());
                ticketOrderItemBuilderByAgeGroup.withTotal(((Price) selectedTicketProducts.getCombinedTotal().c()).getValue());
                ticketOrderItemBuilderByAgeGroup.withCategoryId(getAgeGroupCategoryId(ageGroup, selectedTicketProducts));
                for (Policy policy : selectedTicketProducts.getPolicies()) {
                    for (Map.Entry entry2 : policy.getDescriptions().entrySet()) {
                        addPolicy(PolicyGroup.PolicyDescriptionKey.TERMS_OF_USE_DESCRIPTION, entry2, policy, ticketOrderItemBuilderByAgeGroup);
                        addPolicy(PolicyGroup.PolicyDescriptionKey.TOGGLE_DESCRIPTION, entry2, policy, ticketOrderItemBuilderByAgeGroup);
                        addPolicy(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_HEADER, entry2, policy, ticketOrderItemBuilderByAgeGroup);
                        addPolicy(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_BODY, entry2, policy, ticketOrderItemBuilderByAgeGroup);
                    }
                }
                arrayListI2.add(ageGroup);
                arrayListI.add(ticketOrderItemBuilderByAgeGroup.build());
            }
        }
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            mapT.put("link.category", "TktSales");
            mapT.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CHAT_OPTION, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
        }
        return new CheckoutLauncher(this, buildCheckoutConfig(new TicketBody(selectedTicketProducts.getDestinationId().getId(), selectedTicketProducts.getWebStoreId().getId(), selectedTicketProducts.getDtiStoreId(), ((d) this).authenticationManager.getUserSwid(), false, arrayListI, mapT, "yyyy-MM-dd"), str), buildExitCtaAction()).buildCheckoutIntent();
    }

    private void createProductCategoryTypeToProductIdsMap() {
        HashMap mapT = t1.t();
        this.productCategoryTypeToProductIdsMap = mapT;
        ProductCategoryType productCategoryType = ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS;
        mapT.put(productCategoryType, getProductIds(productCategoryType));
        Map<ProductCategoryType, Set<TicketProductType.ProductId>> map = this.productCategoryTypeToProductIdsMap;
        ProductCategoryType productCategoryType2 = ProductCategoryType.MEMORY_MAKER;
        map.put(productCategoryType2, getProductIds(productCategoryType2));
        Map<ProductCategoryType, Set<TicketProductType.ProductId>> map2 = this.productCategoryTypeToProductIdsMap;
        ProductCategoryType productCategoryType3 = ProductCategoryType.PHOTO_PASS;
        map2.put(productCategoryType3, getProductIds(productCategoryType3));
        Map<ProductCategoryType, Set<TicketProductType.ProductId>> map3 = this.productCategoryTypeToProductIdsMap;
        ProductCategoryType productCategoryType4 = ProductCategoryType.MAX_PASS;
        map3.put(productCategoryType4, getProductIds(productCategoryType4));
        this.productCategoryTypeToProductIdsMap.put(ProductCategoryType.ANNUAL_PASS_RENEWALS, new HashSet());
        this.productCategoryTypeToProductIdsMap.put(ProductCategoryType.ANNUAL_PASS_UPGRADE, new HashSet());
        this.productCategoryTypeToProductIdsMap.put(ProductCategoryType.ANNUAL_PASS_SALES, new HashSet());
        if (ProductCategoryType.values().length != this.productCategoryTypeToProductIdsMap.size()) {
            throw new IllegalStateException("Not all Product Category Types have mapped product ids");
        }
    }

    private String createSessionId() {
        return UUID.randomUUID().toString();
    }

    private TicketSalesParams createTicketSalesParamsFromIntent(Intent intent, HashMap<SupportedPaymentType, Class<?>> map) {
        createProductCategoryTypeToProductIdsMap();
        ProductCategoryType productCategoryType = (ProductCategoryType) Enum.valueOf(ProductCategoryType.class, intent.getStringExtra(SalesLauncher.KEY_ARG_PRODUCT_CATEGORY_TYPE));
        WebStoreId webStoreIdValueOf = Enum.valueOf(WebStoreId.class, intent.getStringExtra(TicketSalesConstants.KEY_ARG_WEB_STORE_ID));
        AffiliationType affiliationTypeValueOf = Enum.valueOf(AffiliationType.class, intent.getStringExtra(TicketSalesConstants.KEY_ARG_AFFILIATION_TYPE));
        String stringExtra = intent.getStringExtra(TicketSalesConstants.KEY_ARG_DISCOUNT_GROUP_TYPE);
        String stringExtra2 = intent.getStringExtra(TicketSalesConstants.KEY_ARG_DESTINATION_ID);
        Calendar calendar = (Calendar) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_SELLABLE_ON_DATE);
        boolean booleanExtra = intent.getBooleanExtra(TicketSalesConstants.KEY_ARG_NEW_RELIC_ANALYTICS_TRACKER, false);
        if (y.b(stringExtra2)) {
            throw new IllegalArgumentException("DestinationId is required");
        }
        return new TicketSalesParamsImpl(new ProductCategoryDetails(productCategoryType, g0.q(getProductIdsForProductCategoryType(productCategoryType)).y(new k() { // from class: com.disney.wdpro.base_sales_ui_lib.activities.a
            @Override // com.google.common.base.k
            public final Object apply(Object obj) {
                return ((TicketProductType.ProductId) obj).getId();
            }
        }).w()), webStoreIdValueOf, affiliationTypeValueOf, stringExtra2, stringExtra, calendar, map, booleanExtra);
    }

    private String getAgeGroupCategoryId(AgeGroup ageGroup, SelectedTicketProducts selectedTicketProducts) {
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            return (String) selectedTicketProducts.getAdultCategoryId().h();
        }
        if (i != 2) {
            return i != 3 ? (String) selectedTicketProducts.getAllAgesCategoryId().h() : (String) selectedTicketProducts.getSeniorCategoryId().h();
        }
        return (String) selectedTicketProducts.getChildCategoryId().h();
    }

    private AnalyticsConfiguration getAnalyticsConfiguration(boolean z) {
        return new AnalyticsConfiguration("TktSales", TicketSalesAnalyticsConstants.TICKET_SALES_STATE, z);
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().o0(R.id.fragment_container);
    }

    private TicketOrderItem.Builder getTicketOrderItemBuilderByAgeGroup(AgeGroup ageGroup, SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct, SelectedTicketProducts selectedTicketProducts) {
        StringBuilder sb = new StringBuilder();
        DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) selectedTicketProduct.getTicketDisplayNames().getTicketTitle().c();
        DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
        sb.append(ticketTitle.getCaption(type));
        sb.append(TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        sb.append(((DisplayNames.TicketTitle) selectedTicketProduct.getTicketDisplayNames().getTicketTitle().c()).getTitle(type));
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            TicketOrderItem.Builder builder = new TicketOrderItem.Builder(selectedTicketProduct.getProductInstanceId(), selectedTicketProducts.getProductId(), sb.toString(), selectedTicketProducts.getNumberOfAdultTickets(), false, TICKET_UNIT, "");
            builder.withProductSKU((String) selectedTicketProducts.getAdultATSCode().c());
            builder.withPerItemSubtotal(((Price) selectedTicketProducts.getPricePerTicket().getAdultPricePerTicket().c()).getValue());
            builder.withSubtotal(((Price) selectedTicketProducts.getAdultCombinedSubtotal().c()).getValue());
            return builder;
        }
        if (i == 2) {
            TicketOrderItem.Builder builder2 = new TicketOrderItem.Builder(selectedTicketProduct.getProductInstanceId(), selectedTicketProducts.getProductId(), sb.toString(), selectedTicketProducts.getNumberOfChildTickets(), false, TICKET_UNIT, "");
            builder2.withProductSKU((String) selectedTicketProducts.getChildATSCode().c());
            builder2.withPerItemSubtotal(((Price) selectedTicketProducts.getPricePerTicket().getChildPricePerTicket().c()).getValue());
            builder2.withSubtotal(((Price) selectedTicketProducts.getChildCombinedSubtotal().c()).getValue());
            return builder2;
        }
        if (i != 3) {
            TicketOrderItem.Builder builder3 = new TicketOrderItem.Builder(selectedTicketProduct.getProductInstanceId(), selectedTicketProducts.getProductId(), sb.toString(), selectedTicketProducts.getNumberOfAllAgesTickets(), false, TICKET_UNIT, "");
            builder3.withProductSKU((String) selectedTicketProducts.getAllAgesATSCode().c());
            builder3.withPerItemSubtotal(((Price) selectedTicketProducts.getPricePerTicket().getAllAgesPricePerTicket().c()).getValue());
            builder3.withSubtotal(((Price) selectedTicketProducts.getCombinedSubtotal().c()).getValue());
            return builder3;
        }
        TicketOrderItem.Builder builder4 = new TicketOrderItem.Builder(selectedTicketProduct.getProductInstanceId(), selectedTicketProducts.getProductId(), sb.toString(), selectedTicketProducts.getNumberOfSeniorTickets(), false, TICKET_UNIT, "");
        builder4.withProductSKU((String) selectedTicketProducts.getSeniorATSCode().c());
        builder4.withPerItemSubtotal(((Price) selectedTicketProducts.getPricePerTicket().getSeniorPricePerTicket().c()).getValue());
        builder4.withSubtotal(((Price) selectedTicketProducts.getSeniorCombinedSubtotal().c()).getValue());
        return builder4;
    }

    private void handleOnActivityResultOnFragment(int i, int i2, Intent intent) {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.onActivityResult(i, i2, intent);
        }
    }

    private boolean isShowingJumioScanner() {
        return this.cardScanningState == CardScanningState.SCANNING;
    }

    private boolean isShowingPermissionDialog() {
        return this.permissionShowed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$1(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str, String str2) {
        if (str2 != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str2, Map.class);
                    if (!map.containsKey(ABTestingConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(ABTestingConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
                        return;
                    } else {
                        goToUnifiedCheckout(selectedTicketProducts);
                        Objects.toString(map.get(ABTestingConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
                return;
            }
        }
        goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSignInSuccess() {
        this.resetFlowStates = ResetFlowStates.BACK_FROM_SIGN_IN_NO_RESET;
        BaseSelectionFragment currentFragment = getCurrentFragment();
        if (currentFragment == null || !(currentFragment instanceof BaseSelectionFragment)) {
            return;
        }
        currentFragment.onSignInSuccess();
    }

    private void populateFromIntent(Intent intent) {
        if (this.confirmationExitNavigation == null) {
            this.confirmationExitNavigation = intent.getParcelableExtra(TicketSalesConstants.KEY_CONFIRMATION_EXIT_NAVIGATION_ENTRY);
        }
        this.homeNavigation = intent.getParcelableExtra(TicketSalesConstants.KEY_HOME_NAVIGATION_ENTRY);
        this.assignFriendActivityClass = (Class) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_ASSIGN_FRIEND_ACTIVITY_CLASS);
        this.supportedPaymentTypeMap = (HashMap) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_TICKET_UPGRADE_ENTITLEMENTS_LIST);
        if (arrayList != null) {
            this.ticketUpgradeEntitlementManager = new TicketUpgradeEntitlementManager((ArrayList<TicketUpgradeEntitlement>) arrayList);
        }
        this.beginWithOrderSummary = intent.getBooleanExtra(TicketSalesConstants.KEY_ARG_BEGIN_WITH_ORDER_SUMMARY, false);
    }

    private void setPurchaseFlowTypeFromIntent(Intent intent) {
        this.purchaseFlowType = (PurchaseFlowType) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_PURCHASE_FLOW_TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setWindowFlags(Bundle bundle) {
        if (SalesLauncher.isScreenshotEnabled()) {
            return;
        }
        getWindow().setFlags(8192, 8192);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startUCContentBundleDownload() {
        this.universalCheckoutDataManager.setJwt((String) null);
        this.universalCheckoutDataManager.fetchJwtToken();
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUCContentBundlingAndroid", String.class), false)) {
            this.universalCheckoutDataManager.startContentBundleDownloadProcessForUCBundle(this);
        }
    }

    public void announceScreenName(String str) {
        getStackComponent().getToolbar().announceTitleContentDescription();
        getStackComponent().getToolbar().setFocusable(true);
        getStackComponent().getToolbar().setImportantForAccessibility(1);
        getStackComponent().getToolbar().setAccessibilityHeading(true);
    }

    public void attachActionListener(j80.b bVar) {
    }

    protected void beforeBackPressHandled() {
    }

    protected final boolean beganWithOrderSummary() {
        return this.beginWithOrderSummary;
    }

    public void changeConfirmPanelTexts(int i, int i2, int i3) {
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public void cleanupData() {
        clearPayments();
        this.selectedBillingPhone = null;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void closeCheckoutFlow() {
        navigateOneStepBack();
    }

    protected TicketOrder createTicketOrder(SelectedTicketProducts selectedTicketProducts) {
        String string;
        int numberOfAdultTickets;
        String str = this.parkAppConfiguration.h().equals(CheckoutConstants.DLR_DESTINATION_CODE) ? "dlr" : "wdw";
        if (selectedTicketProducts.getTicketDisplayNames().d() && ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().d()) {
            StringBuilder sb = new StringBuilder();
            DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c();
            DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
            sb.append(ticketTitle.getCaption(type));
            sb.append(TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
            sb.append(((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(type));
            string = sb.toString();
        } else {
            string = null;
        }
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        i3 it = selectedTicketProducts.getAgeGroupToSelectedTicketsMap().a().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ArrayList arrayListI3 = q1.i();
            SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct = (SelectedTicketProducts.SelectedTicketProduct) entry.getValue();
            AgeGroup ageGroup = (AgeGroup) entry.getKey();
            if (!arrayListI2.contains(ageGroup)) {
                arrayListI2.add(ageGroup);
                int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
                if (i == 1) {
                    numberOfAdultTickets = selectedTicketProducts.getNumberOfAdultTickets();
                } else if (i != 2) {
                    numberOfAdultTickets = i != 3 ? selectedTicketProducts.getNumberOfAllAgesTickets() : selectedTicketProducts.getNumberOfSeniorTickets();
                } else {
                    numberOfAdultTickets = selectedTicketProducts.getNumberOfChildTickets();
                }
                int i2 = numberOfAdultTickets;
                arrayListI3.add(new TicketOrder.Item.PartyMix(ageGroup.getCategory().toUpperCase(), i2));
                arrayListI.add(new TicketOrder.Item("TICKET", new TicketOrder.Item.ProductId(selectedTicketProduct.getProductInstanceId()), i2, arrayListI3, this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.Item.Configuration((String) null, (String) null, (String) null, "theme-park", string, selectedTicketProducts.getNumberOfSelectedDays()) : new TicketOrder.Item.Configuration()));
            }
        }
        return new TicketOrder(str, arrayListI, this.commerceHybridConfiguration.getUseMock().booleanValue() ? new TicketOrder.PaymentSessionInfo(this.profileManager.getAggregatedProfile().getEmail()) : null, this.commerceHybridConfiguration.getBypassPayment(), this.commerceHybridConfiguration.getUseMock());
    }

    public void disableConfirmPanel() {
    }

    public void enableConfirmPanel() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    protected final Class<?> getAssignFriendActivityClass() {
        return this.assignFriendActivityClass;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment.SalesDownActions
    public int getButtonTextResourceIdForMobileWebUrl() {
        return this.hostContext.getButtonTextResourceIdForMobileWebUrl(this.ticketSalesParams.getProductCategoryDetails().getProductCategoryType());
    }

    public ConfirmationConfiguration getConfirmationConfiguration() {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.TICKET_BRICK).addSection(ConfirmationPresenterSection.ORDER_PENDING).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.BLOCKOUT_CALENDAR).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA).addSection(ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addSection(ConfirmationPresenterSection.FINE_PRINT);
        builderAddSection.withResetEntryPoint();
        return builderAddSection.build();
    }

    protected final NavigationEntry<?> getExitNavigation() {
        return this.confirmationExitNavigation;
    }

    protected abstract GuestGroup getGuestGroup();

    protected final NavigationEntry<?> getHomeNavigation() {
        return this.homeNavigation;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public MessageControllerBuilder getMessageControllerBuilder() {
        return this.messageControllerBuilderFactory.getMessageControllerBuilder().withFragmentActivity(this);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public Formatters getMessageFormatter() {
        return new Formatters(this.hostContext.getHelpDeskPhoneNumber(this.ticketSalesParams.getProductCategoryDetails().getProductCategoryType()));
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment.SalesDownActions
    public String getMobileWebTicketsUrl() {
        return this.hostContext.getMobileWebTicketsUrl(this.ticketSalesParams.getProductCategoryDetails().getProductCategoryType());
    }

    protected abstract FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams);

    protected abstract BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l);

    protected abstract BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar);

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public PricePerTicketViewCreator getPricePerViewCreator() {
        checkError(this.ticketSalesParams);
        return ComponentProvider.getPricePerTicketViewCreator(this.ticketSalesParams.getProductCategoryDetails());
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public ProductCategoryDetails getProductCategoryDetails() {
        checkError(this.ticketSalesParams);
        return this.ticketSalesParams.getProductCategoryDetails();
    }

    protected abstract Set<TicketProductType.ProductId> getProductIds(ProductCategoryType productCategoryType);

    protected final Set<TicketProductType.ProductId> getProductIdsForProductCategoryType(ProductCategoryType productCategoryType) {
        return this.productCategoryTypeToProductIdsMap.get(productCategoryType);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public PurchaseFlowType getPurchaseFlowType() {
        checkError(this.purchaseFlowType);
        return this.purchaseFlowType;
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResetFlowEnabled().withErrorBannerRetryButton().addSection(ReviewAndPurchasePresenterSection.SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_GUEST);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.TOTAL);
        return builderAddSection.build();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public Phone getSelectedBillingPhone() {
        return this.selectedBillingPhone;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public CardPaymentMethod getSelectedCardPaymentMethod() {
        return this.selectedCardPaymentMethod;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public String getSelectedCvv2() {
        Card card = this.selectedCard;
        String cvv2 = card != null ? card.getCvv2() : "";
        return y.b(cvv2) ? this.cvv2 : cvv2;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public Card getSelectedPaymentCard() {
        return this.selectedCard;
    }

    protected Class<?> getSupportedPaymentTypeHandlerClass(SupportedPaymentType supportedPaymentType) {
        return this.supportedPaymentTypeMap.get(supportedPaymentType);
    }

    protected final HashMap<SupportedPaymentType, Class<?>> getSupportedPaymentTypeMap() {
        return this.supportedPaymentTypeMap;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public TicketUpgradeEntitlementManager getTicketUpgradeEntitlementManager() {
        return this.ticketUpgradeEntitlementManager;
    }

    protected UniversalCheckoutAnalyticsConfiguration getUCAnalyticsConfiguration() {
        return new UniversalCheckoutAnalyticsConfiguration("TktSales", TicketSalesAnalyticsConstants.TICKET_SALES_STATE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment.SalesDownActions
    public void goToBrowser(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.SalesActions
    public void goToHome() {
        finish();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment.SalesDownActions
    public void goToMarket() {
        String str;
        String str2;
        String str3 = (this.parkAppConfiguration.h().equals(CheckoutConstants.DLR_DESTINATION_CODE) || this.parkAppConfiguration.h().equals(CheckoutConstants.DLR_DESTINATION_CODE_NAME)) ? TicketSalesConstants.DLR_PARK_APP_PACKAGE_NAME : TicketSalesConstants.WDW_PARK_APP_PACKAGE_NAME;
        try {
            if (y.b(str3)) {
                str2 = TicketSalesConstants.MARKET_HOME_URL;
            } else {
                str2 = TicketSalesConstants.MARKET_ID_URL + str3;
            }
            ((d) this).navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str2))).m());
        } catch (ActivityNotFoundException unused) {
            c cVar = ((d) this).navigator;
            if (y.b(str3)) {
                str = TicketSalesConstants.PLAY_STORE_HOME_URL;
            } else {
                str = TicketSalesConstants.PLAY_STORE_ID_URL + str3;
            }
            cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
        }
    }

    protected void goToNativeCheckout(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        if (ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.equals(selectedTicketProducts.getProductCategoryType())) {
            ((d) this).navigator.w(createCheckoutIntent(selectedTicketProducts, xVar, str)).w(com.disney.wdpro.aligator.d.STACK).v(COMMERCE_CHECKOUT_REQUEST_CODE).navigate();
        } else {
            ((d) this).navigator.v(getOrderSummaryFragment(selectedTicketProducts, i, this.supportedPaymentTypeMap, calendar)).navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void goToUnifiedCheckout(SelectedTicketProducts selectedTicketProducts) {
        ((d) this).navigator.w(UniversalCheckoutActivity.createIntent(this, createTicketOrder(selectedTicketProducts).encodeTicketOrder(), (Calendar) this.ticketSalesParams.getSellableOnDate().h(), getUCAnalyticsConfiguration(), true)).v(9687).navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void hideHeaderNoAnimation() {
        getStackComponent().hideHeaderNoAnimation();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void hideHeaderTitle() {
        hideHeaderNoAnimation();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public boolean isFetchingProfile() {
        return this.isFetchingProfile;
    }

    protected abstract boolean isInOrderSummaryScreen();

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public boolean isInPurchaseFlow() {
        return this.inPurchaseFlow;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public final boolean isItSafeToCleanupPaymentData() {
        return (isInPurchaseFlow() || this.isInExternalTicketAssignmentFlow) ? false : true;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public boolean isPaymentAccountsRefreshNeeded() {
        return this.paymentAccountsNeedRefresh;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public boolean isPaymentMethodsUpdated() {
        return this.paymentMethodUpdated;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public void navigateOneStepBack() {
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public void navigateToSalesChatScreen(Bundle bundle) {
        try {
            ((d) this).navigator.o(new DeepLinkNavigationEntry.b().m(this.parkAppConfiguration.h().toLowerCase()).j(e.ASYNC_MESSAGING.getLink()).o(bundle).k());
        } catch (ActivityNotFoundException unused) {
            goToMarket();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 55) {
            this.resetFlowStates = ResetFlowStates.BACK_FROM_ASSIGN_FRIEND_NO_RESET;
            setInExternalTicketAssignmentFlow(false);
            handleOnActivityResultOnFragment(i, i2, intent);
            return;
        }
        if (i == 56) {
            this.resetFlowStates = ResetFlowStates.BACK_FROM_ALIPAY_NO_RESET;
            handleOnActivityResultOnFragment(i, i2, intent);
            return;
        }
        if (i == 1822) {
            this.isInResidencyValidation = true;
            handleOnActivityResultOnFragment(i, i2, intent);
            return;
        }
        if (i == 109) {
            handleOnActivityResultOnFragment(i, i2, intent);
            return;
        }
        if (i != 9687) {
            this.cardScanningState = CardScanningState.NO_SCAN;
            this.resetFlowStates = ResetFlowStates.UNKNOWN_BACK_ENTRY_RESET_FLOW;
            super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        } else {
            if (i2 == 1) {
                this.universalCheckoutErrorBannerHelper.showCreateOrderErrorBanner();
                return;
            }
            if (i2 == 2) {
                this.universalCheckoutErrorBannerHelper.showUnderAgeErrorBanner();
            } else if (i2 == 3) {
                setResult(-1);
                finish();
            }
        }
    }

    public void onAddEditPaymentMethodDismissed() {
    }

    public final void onBackPressed() {
        beforeBackPressHandled();
        if (isInPurchaseFlow()) {
            return;
        }
        if (shouldBackPressResultInResetFlow()) {
            resetFlow();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onCreate(Bundle bundle) {
        ((TicketSalesUIComponentProvider) getApplication()).getTicketSalesUIComponent().inject(this);
        super.onCreate(bundle);
        getStackComponent().showDismissNavigation();
        this.ticketSalesConfiguration = ((TicketSalesUIComponentProvider) getApplicationContext()).getTicketSalesUIComponent().getTicketSalesConfiguration();
        this.hostContext = this.ticketSalesUIComponent.getHostContext();
        this.messageControllerBuilderFactory = this.ticketSalesUIComponent.getMessageControllerBuilderFactory();
        setWindowFlags(bundle);
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent == null || intent.getExtras() == null) {
                throw new IllegalArgumentException("Ticket Sales should be launched using Ticket Sales Launcher");
            }
            this.purchaseFlowType = (PurchaseFlowType) intent.getSerializableExtra(TicketSalesConstants.KEY_ARG_PURCHASE_FLOW_TYPE);
            populateFromIntent(intent);
            setPurchaseFlowTypeFromIntent(intent);
            this.ticketSalesParams = createTicketSalesParamsFromIntent(intent, this.supportedPaymentTypeMap);
            NavigationEntry<?> navigationEntry = this.confirmationExitNavigation;
            if (navigationEntry != null) {
                ((d) this).navigator.c(TicketSalesConstants.KEY_CONFIRMATION_EXIT_NAVIGATION_ENTRY, navigationEntry);
            }
            NavigationEntry<?> navigationEntry2 = this.homeNavigation;
            if (navigationEntry2 != null) {
                ((d) this).navigator.c(TicketSalesConstants.KEY_HOME_NAVIGATION_ENTRY, navigationEntry2);
            }
            boolean z = this.beginWithOrderSummary;
            if (z) {
                this.resetFlowStates = ResetFlowStates.START_ORDER_SUMMARY_NO_RESET;
            }
            FragmentNavigationEntry.b navigationBuilderForFirstFragment = getNavigationBuilderForFirstFragment(z, this.sessionId, this.ticketSalesParams);
            if (navigationBuilderForFirstFragment != null) {
                navigationBuilderForFirstFragment.navigate();
            }
        } else {
            this.purchaseFlowType = (PurchaseFlowType) bundle.getSerializable(KEY_PURCHASE_FLOW_TYPE);
            this.inPurchaseFlow = bundle.getBoolean(KEY_IN_PURCHASE_FLOW);
            this.beginWithOrderSummary = bundle.getBoolean(KEY_BEGIN_WITH_ORDER_SUMMARY);
            this.cardScanningState = (CardScanningState) bundle.getSerializable(KEY_CARD_SCANNING_STATE);
            this.permissionShowed = bundle.getBoolean(KEY_PERMISSION_SHOWED);
            this.resetFlowStates = (ResetFlowStates) bundle.getSerializable(KEY_RESET_FLOW_STATES_KEY);
            this.assignFriendActivityClass = (Class) bundle.getSerializable(TicketSalesConstants.KEY_ARG_ASSIGN_FRIEND_ACTIVITY_CLASS);
            this.supportedPaymentTypeMap = (HashMap) bundle.getSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
            this.ticketSalesParams = bundle.getSerializable(KEY_TICKET_SALES_PARAMS);
            this.ticketUpgradeEntitlementManager = (TicketUpgradeEntitlementManager) bundle.getParcelable(TicketSalesConstants.KEY_ARG_TICKET_UPGRADE_ENTITLEMENTS_MANAGER);
        }
        this.ticketSalesAnalyticsHelper.initHelper(this.ticketSalesParams.getWebStoreId());
        this.universalCheckoutErrorBannerHelper = new UniversalCheckoutErrorBannerHelper(this, this.commerceHybridConfiguration, this.globalResourceManager, WebStoreId.isWDW(this.ticketSalesParams.getWebStoreId()) ? getString(R.string.wdw_help_desk_dial_phone_number) : getString(R.string.help_desk_dial_phone_number));
        TicketSalesParams ticketSalesParams = this.ticketSalesParams;
        if (ticketSalesParams == null || ticketSalesParams.getProductCategoryDetails() == null || this.ticketSalesParams.getProductCategoryDetails().getProductCategoryType() == null) {
            return;
        }
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[this.ticketSalesParams.getProductCategoryDetails().getProductCategoryType().ordinal()];
        if (i == 1) {
            if (UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketSalesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
                startUCContentBundleDownload();
            }
        } else if (i == 2 && UniversalCheckoutToggleUtils.isUnifiedCheckoutMemoryMakerEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
            startUCContentBundleDownload();
        }
    }

    @Subscribe
    public void onFetchJwtToken(UniversalCheckoutDataManager.JwtTokenResponseEvent jwtTokenResponseEvent) {
        if (jwtTokenResponseEvent.isSuccess()) {
            this.universalCheckoutDataManager.setJwt(jwtTokenResponseEvent.getJwtToken());
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onPause() {
        super.onPause();
        if (isItSafeToCleanupPaymentData()) {
            cleanupData();
        }
    }

    public void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        if (shouldResetFlow()) {
            resetFlow();
        }
        this.cardScanningState = CardScanningState.NO_SCAN;
        this.permissionShowed = false;
        this.resetFlowStates = ResetFlowStates.UNKNOWN_BACK_ENTRY_RESET_FLOW;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(KEY_PURCHASE_FLOW_TYPE, this.purchaseFlowType);
        bundle.putBoolean(KEY_IN_PURCHASE_FLOW, this.inPurchaseFlow);
        bundle.putBoolean(KEY_BEGIN_WITH_ORDER_SUMMARY, this.beginWithOrderSummary);
        bundle.putSerializable(KEY_CARD_SCANNING_STATE, this.cardScanningState);
        bundle.putSerializable(KEY_PERMISSION_SHOWED, Boolean.valueOf(this.permissionShowed));
        bundle.putSerializable(KEY_RESET_FLOW_STATES_KEY, this.resetFlowStates);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_ASSIGN_FRIEND_ACTIVITY_CLASS, this.assignFriendActivityClass);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES, this.supportedPaymentTypeMap);
        bundle.putParcelable(TicketSalesConstants.KEY_ARG_TICKET_UPGRADE_ENTITLEMENTS_MANAGER, this.ticketUpgradeEntitlementManager);
        bundle.putSerializable(KEY_TICKET_SALES_PARAMS, this.ticketSalesParams);
    }

    public void onSavePayment(PaymentReference paymentReference, Card card, Phone phone, boolean z) {
        s.e((card == null || paymentReference == null) ? false : true, "missing card info");
        CardPaymentMethod cardPaymentMethodBuild = CardPaymentMethodUtils.cardPaymentMethodBuilder().withCard(card).withRetrievalReferenceKey(paymentReference.getKey()).withRetrievalReferenceNumber(paymentReference.getId()).build();
        this.paymentMethodUpdated = true;
        this.selectedCard = card;
        this.selectedCardPaymentMethod = cardPaymentMethodBuild;
        this.selectedBillingPhone = phone;
        this.billingPhoneType = null;
        ((d) this).navigator.j();
        if (this.cardScanningState == CardScanningState.SCAN_COMPLETED) {
            trackCreditCardAddedByScan();
        }
        if (z) {
            this.paymentAccountsNeedRefresh = true;
        }
        if (this.paymentAccountsNeedRefresh) {
            clearPayments();
            this.cvv2 = card.getCvv2();
        }
    }

    public void preventBackPress(boolean z) {
    }

    protected void sendUnifiedCheckoutABTestingRequest(final SelectedTicketProducts selectedTicketProducts, final int i, final Calendar calendar, final x xVar, final String str) {
        this.abTestingHelper.a(this.parkAppConfiguration.h().equals(CheckoutConstants.WDW_DESTINATION_CODE) || this.parkAppConfiguration.h().equals(CheckoutConstants.WDW_DESTINATION_CODE_NAME) ? ABTestingConstants.MOBILE_MDX_UNIFIED_CHECKOUT : ABTestingConstants.MOBILE_DLR_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.base_sales_ui_lib.activities.b
            public final void processResponse(String str2) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$1(selectedTicketProducts, i, calendar, xVar, str, str2);
            }
        });
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setCvv2(String str) {
        this.cvv2 = str;
    }

    protected void setExitNavigation(NavigationEntry<?> navigationEntry) {
        this.confirmationExitNavigation = navigationEntry;
        ((d) this).navigator.c(TicketSalesConstants.KEY_CONFIRMATION_EXIT_NAVIGATION_ENTRY, navigationEntry);
    }

    protected final void setInExternalTicketAssignmentFlow(boolean z) {
        this.isInExternalTicketAssignmentFlow = z;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setIsFetchingProfile(boolean z) {
        this.isFetchingProfile = z;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setIsInPurchaseFlow(boolean z) {
        this.inPurchaseFlow = z;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setPaymentAccountsRefreshNeeded(boolean z) {
        this.paymentAccountsNeedRefresh = z;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setPaymentMethodUpdated(boolean z) {
        this.paymentMethodUpdated = z;
    }

    public void setScreenTitleContentDescription(String str) {
        getStackComponent().setTitleAndContentDescription(str, str);
    }

    @Deprecated
    public void setScreenTitleContentDescriptionWithoutHeading(String str) {
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setSelectedBillingPhone(Phone phone) {
        this.selectedBillingPhone = phone;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void setSelectedPaymentMethod(Card card, CardPaymentMethod cardPaymentMethod) {
        s.d(!(card == null || cardPaymentMethod == null) || (card == null && cardPaymentMethod == null));
        this.selectedCard = card;
        this.selectedCardPaymentMethod = cardPaymentMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void setTitle(CharSequence charSequence, View view) {
        getStackComponent().setTitleAndContentDescription(charSequence, charSequence);
        setScreenTitleContentDescription(charSequence.toString());
        announceScreenName(charSequence.toString());
        getWindow().getDecorView().sendAccessibilityEvent(32);
    }

    protected abstract boolean shouldBackPressResultInResetFlow();

    protected boolean shouldResetFlow() {
        boolean zIsShowingJumioScanner = isShowingJumioScanner();
        boolean zIsShowingPermissionDialog = isShowingPermissionDialog();
        boolean zIsInPurchaseFlow = isInPurchaseFlow();
        boolean zBackFromUnknownFlow = backFromUnknownFlow();
        boolean zShouldBackPressResultInResetFlow = shouldBackPressResultInResetFlow();
        boolean zIsInOrderSummaryScreen = isInOrderSummaryScreen();
        boolean zIsFetchingProfile = isFetchingProfile();
        boolean z = this.isInResidencyValidation;
        this.isInResidencyValidation = false;
        if (!zIsInOrderSummaryScreen || zShouldBackPressResultInResetFlow || zIsInPurchaseFlow || zIsFetchingProfile || z) {
            return false;
        }
        if (this.cardScanningState == CardScanningState.SCAN_CANCELED_APP_BACKGROUNDED) {
            return true;
        }
        return (zIsShowingJumioScanner || zIsShowingPermissionDialog || !zBackFromUnknownFlow) ? false : true;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void showAddCreditCardScreen(PaymentAccountsResult paymentAccountsResult, Card card, Phone phone, String str, boolean z) {
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void showEditSelectedCreditCardScreen(PaymentAccountsResult paymentAccountsResult, Phone phone, String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void showHeaderTitle() {
        getStackComponent().showHeaderNoAnimation(false);
        int dimension = (int) getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize}).getDimension(0, 0.0f);
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.toolbar_container);
        if (appBarLayoutFindViewById != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) appBarLayoutFindViewById.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) fVar).height = dimension;
            appBarLayoutFindViewById.setLayoutParams(fVar);
            TextSwitcher headerViewTitle = getStackComponent().getToolbar().getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.setMeasureAllChildren(false);
            }
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public void showHomeScreen() {
        super.finish();
        if (this.homeNavigation != null) {
            ((d) this).navigator.e(TicketSalesConstants.KEY_HOME_NAVIGATION_ENTRY);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment.BaseOrderConfirmationActions
    public void showNextCallToActionScreen() {
        super.finish();
        if (this.confirmationExitNavigation != null) {
            ((d) this).navigator.e(TicketSalesConstants.KEY_CONFIRMATION_EXIT_NAVIGATION_ENTRY);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l) {
        ((d) this).navigator.v(getOrderConfirmationFragment(selectedTicketProducts, l)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.SalesActions
    public void showOrderSummaryScreen(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        ProductCategoryType productCategoryType = selectedTicketProducts.getProductCategoryType();
        boolean z = ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.equals(productCategoryType) && UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketSalesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig);
        boolean z2 = ProductCategoryType.MEMORY_MAKER.equals(productCategoryType) && UniversalCheckoutToggleUtils.isUnifiedCheckoutMemoryMakerEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig);
        if (!z && !z2) {
            goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
        } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest(selectedTicketProducts, i, calendar, xVar, str);
        } else {
            goToUnifiedCheckout(selectedTicketProducts);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public boolean showSalesDownScreenIfNeeded() {
        ProductCategoryDetails productCategoryDetails = this.ticketSalesParams.getProductCategoryDetails();
        boolean zIsForceUpgradeRequired = RemoteConfigurationUtils.isForceUpgradeRequired(productCategoryDetails, this.remoteConfiguration, this.appVersionUtils);
        boolean z = !RemoteConfigurationUtils.isSalesEnabled(productCategoryDetails, this.remoteConfiguration, this.appVersionUtils) || zIsForceUpgradeRequired;
        if (z) {
            showSalesDownScreen(zIsForceUpgradeRequired ? SalesBaseFragment.DownScreenReasons.FORCE_UPGRADE_REQUIRED : SalesBaseFragment.DownScreenReasons.TICKET_SALES_DISABLED, this.purchaseFlowType);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment.SalesActions
    public void showSignInActivity() {
        ((d) this).navigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity.1
            public boolean onCancel() {
                return false;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                SalesActivity.this.resetFlowStates = ResetFlowStates.BACK_FROM_SIGN_IN_NO_RESET;
                SalesActivity.this.onSignInSuccess();
                return true;
            }
        }).build());
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void showTermsAndConditionsScreen(Fragment fragment, boolean z, boolean z2, y0<Policy> y0Var, WebStoreId webStoreId) {
        TicketSalesTermsAndConditionsFragment ticketSalesTermsAndConditionsFragmentNewInstance = TicketSalesTermsAndConditionsFragment.newInstance(y0Var, z, z2, webStoreId);
        ticketSalesTermsAndConditionsFragmentNewInstance.setTargetFragment(fragment, 1);
        FragmentNavigationEntry.b bVarV = ((d) this).navigator.v(ticketSalesTermsAndConditionsFragmentNewInstance);
        int i = R.anim.ts_slide_in_right;
        int i2 = R.anim.ts_slide_out_left;
        bVarV.withAnimations(new NavigationEntry.b(i, i2, i, i2)).navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.BaseOrderSummaryActions
    public void showingPermission() {
        this.permissionShowed = true;
    }

    protected void trackCreditCardAddedByScan() {
        TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper = this.ticketSalesAnalyticsHelper;
        ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_ADDED_CARD_VIA_SCAN, ticketSalesAnalyticsHelper.getDefaultContext());
    }
}
