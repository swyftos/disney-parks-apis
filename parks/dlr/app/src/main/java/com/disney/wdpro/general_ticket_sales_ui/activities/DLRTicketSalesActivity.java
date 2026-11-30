package com.disney.wdpro.general_ticket_sales_ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.Parties;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.base_sales_ui_lib.providers.DLRCommerceCheckoutResourceProvider;
import com.disney.wdpro.bookingservices.model.TicketBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.p;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment;
import com.disney.wdpro.general_ticket_sales_ui.helpers.SalesConfigurationHelper;
import com.disney.wdpro.general_ticket_sales_ui.helpers.TicketOrderItemHelper;
import com.disney.wdpro.m;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AddOnOption;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DiscountGroupType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.common.base.t;
import com.google.common.collect.f1;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Instrumented
public class DLRTicketSalesActivity extends GeneralTicketSalesActivity {
    private static final String URI_DLR = "dlr://";

    @Inject
    SalesConfigurationHelper salesConfigurationHelper;

    @Inject
    TicketOrderItemHelper ticketOrderItemHelper;
    private m ticketSalesConfiguration;

    /* JADX WARN: Multi-variable type inference failed */
    private CheckoutConfig buildCheckoutConfig(TicketBody ticketBody, String str) {
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(this.salesConfigurationHelper.getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(this.salesConfigurationHelper.getConfirmationConfiguration()).setAnalyticsConfiguration(this.salesConfigurationHelper.getAnalyticsConfiguration(((SalesActivity) this).ticketSalesParams.isNewRelicAnalyticsTrackerEnabled())).setCheckoutBody(ticketBody).setSellableOnDate((Calendar) ((SalesActivity) this).ticketSalesParams.getSellableOnDate().h()).setCommerceCheckoutResourceProvider(DLRCommerceCheckoutResourceProvider.getCommerceResourceProvider(this).setTermsAndConditionsContent(str).build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ExitCtaAction buildExitCtaAction() {
        return new ExitCtaAction.Builder().setText(getString(R.string.confirmation_exit_cta_text)).setNavigationEntry(this.ticketSalesConfiguration.getTicketAndPassesNavigationEntry()).setActionForAnalytics("MyTickets").setIconResource(R.drawable.barcodescan).setTextResource(R.string.confirmation_exit_cta_text).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent createCheckoutIntent(SelectedTicketProducts selectedTicketProducts, x xVar, String str) {
        HashMap mapT = q1.t();
        return new CheckoutLauncher(this, buildCheckoutConfig(new TicketBody(selectedTicketProducts.getDestinationId().getId(), selectedTicketProducts.getWebStoreId().getId(), selectedTicketProducts.getDtiStoreId(), ((d) this).authenticationManager.getUserSwid(), false, this.ticketOrderItemHelper.getTicketOrderItems(selectedTicketProducts, getResources().getString(R.string.dlr_ticket_sales_learn_more_header)), mapT, TimeUtility.SERVICE_YEAR_MONTH_DAY), str), buildExitCtaAction()).buildCheckoutIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$0(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str, String str2) {
        if (str2 != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str2, Map.class);
                    if (!map.containsKey("enableUnifiedCheckout") || !((Boolean) map.get("enableUnifiedCheckout")).booleanValue()) {
                        goToNativeCheckout(selectedTicketProducts, i, calendar, xVar, str);
                        return;
                    } else {
                        goToUnifiedCheckout(selectedTicketProducts);
                        Objects.toString(map.get("enableUnifiedCheckout"));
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

    private void navigateToConfirmAndPurchase(SelectedTicketProducts selectedTicketProducts, String str, int i, Calendar calendar) {
        ProductCategoryType productCategoryType = selectedTicketProducts.getProductCategoryType();
        if (!UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketSalesEnabled(((SalesActivity) this).appVersionUtils, ((SalesActivity) this).remoteConfiguration, ((SalesActivity) this).unifiedCheckoutSecretConfig) || !ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.equals(productCategoryType)) {
            goToNativeCheckout(selectedTicketProducts, i, calendar, ((f) this).time, str);
        } else if (((SalesActivity) this).appVersionUtils.b((String) ((SalesActivity) this).remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest(selectedTicketProducts, i, calendar, ((f) this).time, str);
        } else {
            goToUnifiedCheckout(selectedTicketProducts);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<AboutElement> getAboutTierTicketsContent(String str) {
        return n1.l(new AboutElement[]{new AboutElement((String) null, getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_about_header)), new AboutElement(getString(com.disney.wdpro.general_ticket_sales_ui.R.string.ticket_sales_for_peak_title), getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_for_peak_content)), new AboutElement(getString(com.disney.wdpro.general_ticket_sales_ui.R.string.ticket_sales_for_regular_title), getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_for_regular_content)), new AboutElement(getString(com.disney.wdpro.general_ticket_sales_ui.R.string.ticket_sales_for_value_title), getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_for_value_content)), new AboutElement((String) null, getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_about_sub_footer, str)), new AboutElement(getString(com.disney.wdpro.general_ticket_sales_ui.R.string.ticket_sales_about_multi_day_title), getString(com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_about_multi_day_content))});
    }

    public int getDaySelectorPricePerDayContentDescriptionStringId() {
        return com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_cd_per_day;
    }

    public int getDaySelectorPricePerDayStringId() {
        return com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_per_day;
    }

    public int getDaySelectorPricePerDayStringIdForChild() {
        return com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_per_day_child;
    }

    protected GuestGroup getGuestGroup() {
        return GuestGroup.DLR;
    }

    public int getLegendPricePerDayStringId() {
        return com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_price_per_ticket_note;
    }

    public int getOneDayVaryNoteStringId() {
        return Boolean.TRUE.equals(((SalesActivity) this).remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class)) ? com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_delta_one_day_note : com.disney.wdpro.general_ticket_sales_ui.R.string.dlr_ticket_sales_bravo_one_day_note;
    }

    public BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        return DLRTicketSalesOrderConfirmationFragment.newInstance(selectedTicketProducts, l);
    }

    protected Set<TicketProductType.ProductId> getProductIds(ProductCategoryType productCategoryType) {
        HashSet hashSetG = t2.g();
        if (productCategoryType != ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS) {
            if (productCategoryType == ProductCategoryType.MAX_PASS) {
                hashSetG.add(TicketProductType.ProductId.DLR_MAX_PASS);
            }
            return hashSetG;
        }
        hashSetG.add(TicketProductType.ProductId.DLR_THEME_PARK);
        hashSetG.add(TicketProductType.ProductId.DLR_THEME_PARK_VALUE);
        hashSetG.add(TicketProductType.ProductId.DLR_THEME_PARK_REGULAR);
        hashSetG.add(TicketProductType.ProductId.DLR_THEME_PARK_PEAK);
        return hashSetG;
    }

    public TicketProductParameters getTicketProductParameterForPricePerDay(int i, String str, String str2) {
        return TicketProductParameters.builder().setTicketProductType(i == 1 ? new TicketProductType(str2) : new TicketProductType(TicketProductType.ProductId.DLR_THEME_PARK.getId())).setNumberOfDays(i).setTier(str).setDiscountGroupType(DiscountGroupType.STD_GST.getDiscountGroupId()).build();
    }

    public v0<TicketProductParameters> getTicketProducts(int i, Parties parties, String str, ResidentOfferManager residentOfferManager, Set<String> set) {
        v0.a aVarM = v0.m();
        ArrayList arrayList = new ArrayList();
        if (!residentOfferManager.isResidentOffersEnabled()) {
            arrayList = new ArrayList(set);
        } else if (residentOfferManager.getSelectedOffer() != null) {
            arrayList.addAll(residentOfferManager.getSelectedOffer().getProductTypeIds());
        } else {
            arrayList.addAll(residentOfferManager.getProductIdSetByDiscountGroup(DiscountGroupType.STD_GST.getDiscountGroupId()));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DLRTicketSalesActivity dLRTicketSalesActivity = this;
            aVarM.i(dLRTicketSalesActivity.getTicketParams(i, parties, new TicketProductType((String) it.next()), str, new HashSet()));
            this = dLRTicketSalesActivity;
        }
        DLRTicketSalesActivity dLRTicketSalesActivity2 = this;
        HashSet hashSet = new HashSet();
        hashSet.add(AddOnOption.PARK_HOPPER);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVarM.i(dLRTicketSalesActivity2.getTicketParams(i, parties, new TicketProductType((String) it2.next()), str, hashSet));
        }
        HashSet hashSet2 = new HashSet();
        hashSet2.add(AddOnOption.MAX_PASS);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            aVarM.i(dLRTicketSalesActivity2.getTicketParams(i, parties, new TicketProductType((String) it3.next()), str, hashSet2));
        }
        HashSet hashSet3 = new HashSet();
        hashSet3.add(AddOnOption.MAX_PASS);
        hashSet3.add(AddOnOption.PARK_HOPPER);
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            aVarM.i(dLRTicketSalesActivity2.getTicketParams(i, parties, new TicketProductType((String) it4.next()), str, hashSet3));
        }
        return aVarM.m();
    }

    protected void goToNativeCheckout(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        ((d) this).navigator.w(createCheckoutIntent(selectedTicketProducts, xVar, str)).w(com.disney.wdpro.aligator.d.STACK).v(109).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void goToUnifiedCheckout(SelectedTicketProducts selectedTicketProducts) {
        ((d) this).navigator.w(UniversalCheckoutActivity.createIntent(this, createTicketOrder(selectedTicketProducts).encodeTicketOrder(), (Calendar) ((SalesActivity) this).ticketSalesParams.getSellableOnDate().h(), this.salesConfigurationHelper.getUCAnalyticsConfiguration(), true)).v(9687).navigate();
    }

    protected final boolean isInOrderSummaryScreen() {
        return getSupportFragmentManager().o0(GeneralTicketSalesOrderSummaryFragment.class.getSimpleName()) != null;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        TicketUpgradeEntitlementManager ticketUpgradeEntitlementManager;
        super/*com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity*/.onActivityResult(i, i2, intent);
        if (i == 109 && i2 == 101 && intent != null && intent.hasExtra("FINISH_FLOW_EXTRA_DATA") && (ticketUpgradeEntitlementManager = ((SalesActivity) this).ticketUpgradeEntitlementManager) != null) {
            f1 chosenForUpgradeEntitlements = ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements();
            Iterator it = intent.getSerializableExtra("FINISH_FLOW_EXTRA_DATA").getEntitlementIds().iterator();
            while (it.hasNext()) {
                for (final String str : (List) it.next()) {
                    TicketUpgradeEntitlement ticketUpgradeEntitlement = (TicketUpgradeEntitlement) h1.g(chosenForUpgradeEntitlements, new t() { // from class: com.disney.wdpro.general_ticket_sales_ui.activities.b
                        public final boolean apply(Object obj) {
                            return str.equals(((TicketUpgradeEntitlement) obj).getEntitlementId());
                        }
                    }, (Object) null);
                    if (ticketUpgradeEntitlement != null) {
                        ((SalesActivity) this).ticketUpgradeEntitlementManager.updateEntitlementState(ticketUpgradeEntitlement, TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT);
                    }
                }
            }
            updateActivityResult();
            if (((SalesActivity) this).ticketUpgradeEntitlementManager.hasAllEntitlementsUpgraded()) {
                showNextCallToActionScreen();
            } else {
                onBuyMoreTickets(((SalesActivity) this).sessionId);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.general_ticket_sales_ui.activities.GeneralTicketSalesActivity
    public void onCreate(Bundle bundle) {
        ((GeneralTicketSalesUiComponentProvider) getApplication()).getGeneralTicketSalesUiComponent().inject(this);
        super.onCreate(bundle);
        this.ticketSalesConfiguration = ((GeneralTicketSalesUiComponentProvider) getApplicationContext()).getGeneralTicketSalesUiComponent().getTicketSalesConfiguration();
    }

    protected void sendUnifiedCheckoutABTestingRequest(final SelectedTicketProducts selectedTicketProducts, final int i, final Calendar calendar, final x xVar, final String str) {
        ((SalesActivity) this).abTestingHelper.a(((SalesActivity) this).parkAppConfiguration.h().equals("WDW") || ((SalesActivity) this).parkAppConfiguration.h().equals("Walt Disney World") ? "MDX_Mobile_Unified_Checkout_Mbox" : "DLR_Mobile_Unified_Checkout_Mbox", StringUtils.EMPTY, new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.general_ticket_sales_ui.activities.a
            public final void processResponse(String str2) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$0(selectedTicketProducts, i, calendar, xVar, str, str2);
            }
        });
    }

    protected boolean shouldBackPressResultInResetFlow() {
        return getSupportFragmentManager().o0(DLRTicketSalesOrderConfirmationFragment.class.getSimpleName()) != null;
    }

    public void showFastPassAvailabilityList() {
        DeepLinkNavigationEntry.b bVarJ = new DeepLinkNavigationEntry.b().j(p.AVAILABILITY_LIST.getLink());
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
        bVarJ.o(bundle);
        ((d) this).navigator.o(bVarJ.k());
    }

    public void showOrderSummaryScreen(SelectedTicketProducts selectedTicketProducts, int i, Calendar calendar, x xVar, String str) {
        if (this.residentOfferManager.isSpecialOfferSelected()) {
            navigateToConfirmAndPurchase(selectedTicketProducts, str, i, calendar);
        } else {
            navigateToConfirmAndPurchase(selectedTicketProducts, str, i, calendar);
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.activities.GeneralTicketSalesActivity
    public TicketSalesOrderConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str) {
        return DLRTicketSalesOrderConfirmationFragment.newInstance(selectedTicketProducts, l, z, str);
    }
}
