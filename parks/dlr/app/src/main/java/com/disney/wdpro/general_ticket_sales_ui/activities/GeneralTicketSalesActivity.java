package com.disney.wdpro.general_ticket_sales_ui.activities;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesBaseActivity;
import com.disney.wdpro.base_sales_ui_lib.activities.TicketSalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.Parties;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.ui.models.OrderWarning;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commercecheckout.ui.utils.SalesChatSharedInformationUtil;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.general_ticket_sales_ui.GeneralTicketSalesLauncher;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.MaxPassSalesDownFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderWarningFragment;
import com.disney.wdpro.support.activities.l;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParams;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_managers.activities.AssignTicketIntentHelper;
import com.disney.wdpro.ticket_sales_managers.fragments.MaxPassLearnMoreFragment;
import com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProductGroup;
import com.disney.wdpro.ticket_sales_managers.util.CommerceCheckoutMaxPassIntentProvider;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class GeneralTicketSalesActivity extends TicketSalesActivity implements GeneralTicketSalesOrderSummaryFragment.GeneralOrderSummaryActions, PartyFilterFragment.PartyFilterFragmentActions, TicketSalesOrderWarningFragment.OrderWarningFragmentActions, TicketSalesOrderConfirmationFragment.TicketSalesOrderConfirmationFragmentActions, l {
    private AnimatedFloatingButton chatCTA;

    @Inject
    CommerceCheckoutEnvironment commerceCheckoutEnvironment;

    @Inject
    CommerceCheckoutMaxPassIntentProvider commerceCheckoutMaxPassIntentProvider;
    private PartyFilterFragment partyFilterFragment;

    @Inject
    ResidentOfferManager residentOfferManager;

    private void bounceChatButton() {
        if (this.chatCTA == null || !((SalesActivity) this).appVersionUtils.b((String) ((SalesActivity) this).remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            return;
        }
        this.chatCTA.h();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    private Bundle generateSalesChatSharedInformation() {
        Bundle bundle = new Bundle();
        BaseSelectionFragment baseSelectionFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (baseSelectionFragmentN0 == null || !(baseSelectionFragmentN0 instanceof BaseSelectionFragment)) {
            bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo("commerce/tktsales/choosetkts"));
        } else {
            BaseSelectionFragment baseSelectionFragment = baseSelectionFragmentN0;
            if (baseSelectionFragment.getSalesChatErrorInformation() != null) {
                bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo("commerce/tktsales/choosetkts", baseSelectionFragment.getSalesChatErrorInformation()));
            } else {
                bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo("commerce/tktsales/choosetkts"));
            }
        }
        bundle.putString("SDE", SalesChatSharedInformationUtil.getPageIdInfo("commerce/tktsales/choosetkts"));
        bundle.putBoolean("permissionsExtension", true);
        bundle.putBoolean("LiveChatTileExtension", true);
        bundle.putLong("campaignId", this.commerceCheckoutEnvironment.getSalesChatCampaignId());
        bundle.putLong("engagementId", this.commerceCheckoutEnvironment.getSalesChatTicketSalesEngagementId());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        trackSalesChatClickAction();
        navigateToSalesChatScreen(generateSalesChatSharedInformation());
    }

    private void trackSalesChatClickAction() {
        Map mapR = ((d) this).analyticsHelper.r();
        mapR.put("link.category", "TicketSales");
        mapR.put("page.detailname", "ChooseTickets");
        ((SalesBaseActivity) this).ticketSalesAnalyticsHelper.trackAction("Chat_Start", mapR);
    }

    public v0<TicketProductParameters> getDatedTicketProducts(Parties parties, Calendar calendar) {
        return v0.y();
    }

    public int getLayoutResourceId() {
        return R.layout.activity_general_ticket_sales;
    }

    public int getMaxNumberOfTicketsSupported() {
        return new TicketSalesLayoutProvider(((SalesActivity) this).ticketSalesParams.getWebStoreId()).getMaxNumberOfTicketsSupported();
    }

    protected FragmentNavigationEntry.b getNavigationBuilderForFirstFragment(boolean z, String str, TicketSalesParams ticketSalesParams) {
        FragmentNavigationEntry.b bVarV;
        if (ticketSalesParams.getProductCategoryDetails().getProductCategoryType() != ProductCategoryType.MAX_PASS) {
            bVarV = ((d) this).navigator.v(GeneralTicketSalesFragment.newInstance(ticketSalesParams.getProductCategoryDetails(), ticketSalesParams.getWebStoreId(), ticketSalesParams.getDestinationId(), ticketSalesParams.getAffiliationType(), str, (Calendar) ticketSalesParams.getSellableOnDate().h()));
        } else if (z) {
            bVarV = (FragmentNavigationEntry.b) ((d) this).navigator.v(GeneralTicketSalesOrderSummaryFragment.newInstance(str, Integer.MIN_VALUE, getSupportedPaymentTypeMap(), ticketSalesParams)).withLoginCheck();
        } else {
            PartyFilterFragment partyFilterFragmentNewInstance = PartyFilterFragment.newInstance(str, ticketSalesParams.getWebStoreId(), ticketSalesParams.getProductCategoryDetails(), ticketSalesParams.getDestinationId(), ticketSalesParams.getAffiliationType(), (Calendar) ticketSalesParams.getSellableOnDate().h());
            this.partyFilterFragment = partyFilterFragmentNewInstance;
            bVarV = (FragmentNavigationEntry.b) ((d) this).navigator.v(partyFilterFragmentNewInstance).withLoginCheck();
        }
        return bVarV.m();
    }

    public abstract TicketSalesOrderConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str);

    protected BaseOrderSummaryFragment getOrderSummaryFragment(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar) {
        return GeneralTicketSalesOrderSummaryFragment.newInstance(selectedTicketProducts, i, map, calendar, getProductCategoryDetails());
    }

    public ProductCategoryDetails getProductCategoryDetails() {
        ProductCategoryDetails productCategoryDetails = super/*com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity*/.getProductCategoryDetails();
        return this.residentOfferManager.shouldHandleResidentOffer() ? new ProductCategoryDetails(productCategoryDetails.getProductCategoryType(), t2.h(this.residentOfferManager.getSelectedOffer().getProductTypeIds())) : productCategoryDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected SalesLauncher getTicketSalesLauncher() {
        return new GeneralTicketSalesLauncher(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToCommerceCheckout(MaxPassProductGroup maxPassProductGroup) {
        ((d) this).navigator.w(this.commerceCheckoutMaxPassIntentProvider.getIntent(maxPassProductGroup, this, ((SalesActivity) this).ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements(), getMaxNumberOfTicketsSupported(), (Calendar) ((SalesActivity) this).ticketSalesParams.getSellableOnDate().h(), ((SalesActivity) this).ticketSalesParams.isNewRelicAnalyticsTrackerEnabled())).w(com.disney.wdpro.aligator.d.STACK).v(109).navigate();
    }

    public void navigateToOrderSummaryFragment(String str) {
        ((d) this).navigator.v(GeneralTicketSalesOrderSummaryFragment.newInstance(str, Integer.MIN_VALUE, getSupportedPaymentTypeMap(), ((SalesActivity) this).ticketSalesParams)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToTicketSalesOrderWarning(String str) {
        ((d) this).navigator.v(TicketSalesOrderWarningFragment.newInstance(new OrderWarning(getString(R.string.ticket_sales_order_warning_header), getString(R.string.ticket_sales_order_warning_title), getString(R.string.ticket_sales_order_warning_text)), str, ((SalesActivity) this).ticketSalesParams.getWebStoreId(), ((SalesActivity) this).ticketSalesParams.getProductCategoryDetails().getProductCategoryType())).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment.TicketSalesOrderConfirmationFragmentActions
    public void onBuyMoreTickets(String str) {
        if (((SalesActivity) this).purchaseFlowType != PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            throw new UnsupportedOperationException("Right now only MP upgrade flow has usecase of more that 15 tickets.");
        }
        resetFlow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity*/.onCreate(bundle);
        ((GeneralTicketSalesUiComponentProvider) getApplication()).getGeneralTicketSalesUiComponent().inject(this);
        if (((SalesActivity) this).appVersionUtils.b((String) ((SalesActivity) this).remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = findViewById(R.id.tixsale_chat_button);
            this.chatCTA = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById != null) {
                animatedFloatingButtonFindViewById.l(getString(R.string.animated_chat_button_chat_text), new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.activities.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onCreate$0(view);
                    }
                });
                this.chatCTA.n();
                this.chatCTA.setAccessibilityTraversalAfter(com.disney.wdpro.commercecheckout.R.id.snowball_header_screen_name);
            }
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderWarningFragment.OrderWarningFragmentActions
    public void proceedToNextActionAfterOrderWarning(String str) {
        ((d) this).navigator.j();
        PartyFilterFragment partyFilterFragment = this.partyFilterFragment;
        if (partyFilterFragment != null) {
            partyFilterFragment.navigateToCheckoutFlow(str);
        } else {
            navigateToOrderSummaryFragment(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment.GeneralOrderSummaryActions
    public void showAssignFriendScreen(TicketOrderForm ticketOrderForm, TicketAssignModel ticketAssignModel) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(((d) this).navigator, AssignTicketIntentHelper.constructIntent(this, getAssignFriendActivityClass(), ticketOrderForm, ticketAssignModel));
        setInExternalTicketAssignmentFlow(true);
        ((d) this).navigator.o(bVar.v(55).m());
    }

    public void showMaxPassLearnMoreScreen() {
        ((d) this).navigator.v(new MaxPassLearnMoreFragment()).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment.GeneralOrderSummaryActions
    public void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str) {
        ((d) this).navigator.v(getOrderConfirmationFragment(selectedTicketProducts, l, z, str)).withAnimations(new e()).navigate();
        bounceChatButton();
    }

    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
        if (purchaseFlowType != PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            super.showSalesDownScreen(downScreenReasons, purchaseFlowType);
            return;
        }
        navigateOneStepBack();
        ((d) this).navigator.v(MaxPassSalesDownFragment.newInstance(downScreenReasons, ((SalesActivity) this).ticketSalesParams.getWebStoreId(), ((SalesActivity) this).ticketSalesParams.getProductCategoryDetails())).m().navigate();
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment.GeneralOrderSummaryActions
    public void updateActivityResult() {
        setActivityResult();
    }
}
