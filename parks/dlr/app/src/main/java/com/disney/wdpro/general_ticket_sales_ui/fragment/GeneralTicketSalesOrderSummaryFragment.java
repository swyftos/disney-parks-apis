package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketSalesCheckoutManager;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BlockOutDatesActionListener;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.TicketAssignViewItem;
import com.disney.wdpro.base_sales_ui_lib.views.TicketAssignViewItemFactory;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.checkout.errors.BookingApiErrorMessageProvider;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.ui.providers.GeneralBrickTitleCreator;
import com.disney.wdpro.ticket_sales_base_lib.FetchFPTicketEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesParams;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderFormBuilder;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.disney.wdpro.ticket_sales_managers.CreateTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager;
import com.disney.wdpro.ticket_sales_managers.PurchaseTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.activities.AssignTicketIntentHelper;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseOrderSummaryManagersFragment;
import com.google.common.base.s;
import com.google.common.collect.f1;
import com.google.common.collect.n1;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class GeneralTicketSalesOrderSummaryFragment extends BaseOrderSummaryManagersFragment implements TicketAssignViewItem.TicketAssignViewItemActions, BlockOutDatesActionListener {
    private static final String AFFILIATION_TYPE = "TS_ORDER_SUMMARY_AFFILIATION_TYPE";
    private static final String DESTINATION_ID = "TS_ORDER_SUMMARY_DESTINATION_ID";
    private static final String DISCOUNT_GROUP_TYPE = "TS_ORDER_SUMMARY_DISCOUNT_GROUP_TYPE";
    private static final String SESSION_ID = "TS_ORDER_SUMMARY_SESSION_ID";
    private static final int SINGLE_DAY = 1;
    private GeneralOrderSummaryActions actionListener;
    private AffiliationType affiliationType;
    private BookingApiErrorMessageInterface bookingApiErrorMessageProvider;
    private ArrayList<TicketUpgradeEntitlement> currentUpgradeEntitlements;
    private DestinationId destinationId;
    private String discountGroupType;

    @Inject
    protected l locationMonitor;
    private View orderSummaryAssignList;
    private ProductCategoryDetails productCategoryDetails;

    @Inject
    protected ResidentOfferManager residentOfferManager;
    private String sessionId;
    private TextView ticketAssignTitle;
    private ViewGroup ticketAssignViewGroup;
    private TextView ticketNotRefundable;
    private TextView ticketReassignSubtitle;
    private TicketUpgradeEntitlementManager ticketUpgradeEntitlementManager;

    /* JADX INFO: renamed from: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.MAX_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface GeneralOrderSummaryActions extends BaseOrderSummaryFragment.BaseOrderSummaryActions {
        void showAssignFriendScreen(TicketOrderForm ticketOrderForm, TicketAssignModel ticketAssignModel);

        void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str);

        void updateActivityResult();
    }

    protected static class GeneralTicketSalesArgumentBuilder extends BaseOrderSummaryFragment.ArgumentBuilder<GeneralTicketSalesArgumentBuilder> {
        private AffiliationType affiliationType;
        private DestinationId destinationId;
        private String discountGroupType;
        private ProductCategoryDetails productCategoryDetails;
        private String sessionId;

        protected GeneralTicketSalesArgumentBuilder() {
        }

        public static GeneralTicketSalesArgumentBuilder createNewInstance() {
            return new GeneralTicketSalesArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundleBuild = super.build();
            bundleBuild.putSerializable("key_product_category_details", this.productCategoryDetails);
            bundleBuild.putSerializable(GeneralTicketSalesOrderSummaryFragment.AFFILIATION_TYPE, this.affiliationType);
            bundleBuild.putString(GeneralTicketSalesOrderSummaryFragment.DISCOUNT_GROUP_TYPE, this.discountGroupType);
            bundleBuild.putString(GeneralTicketSalesOrderSummaryFragment.SESSION_ID, this.sessionId);
            bundleBuild.putSerializable(GeneralTicketSalesOrderSummaryFragment.DESTINATION_ID, this.destinationId);
            return bundleBuild;
        }

        public GeneralTicketSalesArgumentBuilder withAffiliationType(AffiliationType affiliationType) {
            this.affiliationType = affiliationType;
            return this;
        }

        public GeneralTicketSalesArgumentBuilder withDestinationId(DestinationId destinationId) {
            this.destinationId = destinationId;
            return this;
        }

        public GeneralTicketSalesArgumentBuilder withDiscountGroupType(String str) {
            this.discountGroupType = str;
            return this;
        }

        public GeneralTicketSalesArgumentBuilder withProductCategoryDetails(ProductCategoryDetails productCategoryDetails) {
            this.productCategoryDetails = productCategoryDetails;
            return this;
        }

        public GeneralTicketSalesArgumentBuilder withSessionId(String str) {
            this.sessionId = str;
            return this;
        }
    }

    private TicketAssignModel createTicketAssignModel(SelectedTicketProducts selectedTicketProducts, AgeGroup ageGroup, String str, int i, TicketUpgradeEntitlement ticketUpgradeEntitlement) {
        DisplayNames displayNames = (DisplayNames) selectedTicketProducts.getTicketDisplayNames().c();
        String title = displayNames.getTicketTitle().d() ? ((DisplayNames.TicketTitle) displayNames.getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT) : StringUtils.EMPTY;
        UserDataContainer userDataContainerForTicketIndex = getTicketOrderForm().getUserDataContainerForTicketIndex(i);
        if (userDataContainerForTicketIndex == null) {
            userDataContainerForTicketIndex = UserDataContainer.newBuilder().setGuestLocalId(String.valueOf(i)).build();
        }
        return TicketAssignModel.newBuilder().setTicketDisplayTitle(title).setAgeGroup(ageGroup).setNumberOfSelectedDays(selectedTicketProducts.getNumberOfSelectedDays()).setUserDataContainer(userDataContainerForTicketIndex).setAtsCode(str).setTicketIndex(i).setTicketUpgradeEntitlement(ticketUpgradeEntitlement).setAvatar(userDataContainerForTicketIndex.getAvatar()).build();
    }

    private ArrayList<TicketUpgradeEntitlement> extractUpgradeEntitlements() {
        ArrayList<TicketUpgradeEntitlement> arrayListI = n1.i();
        f1 chosenForUpgradeEntitlements = this.ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements();
        Iterator it = chosenForUpgradeEntitlements.iterator();
        int iMin = Math.min(chosenForUpgradeEntitlements.size(), new TicketSalesLayoutProvider(getWebStoreId()).getMaxNumberOfTicketsSupported());
        for (int i = 0; i < iMin; i++) {
            arrayListI.add((TicketUpgradeEntitlement) it.next());
        }
        return arrayListI;
    }

    private List<TicketAssignModel> getTicketAssignModelList(SelectedTicketProducts selectedTicketProducts, ArrayList<TicketUpgradeEntitlement> arrayList) {
        ArrayList arrayListI = n1.i();
        int numberOfAdultTickets = selectedTicketProducts.getNumberOfAdultTickets();
        int numberOfChildTickets = selectedTicketProducts.getNumberOfChildTickets();
        int numberOfSeniorTickets = selectedTicketProducts.getNumberOfSeniorTickets();
        int numberOfAllAgesTickets = selectedTicketProducts.getNumberOfAllAgesTickets();
        if (((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            Iterator<TicketUpgradeEntitlement> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                arrayListI.add(createTicketAssignModel(selectedTicketProducts, AgeGroup.ADULT, (String) selectedTicketProducts.getAdultATSCode().h(), i, it.next()));
                i++;
            }
        } else {
            int i2 = 0;
            for (int i3 = 0; i3 < numberOfAdultTickets; i3++) {
                arrayListI.add(createTicketAssignModel(selectedTicketProducts, AgeGroup.ADULT, (String) selectedTicketProducts.getAdultATSCode().h(), i2, null));
                i2++;
            }
            for (int i4 = 0; i4 < numberOfSeniorTickets; i4++) {
                arrayListI.add(createTicketAssignModel(selectedTicketProducts, AgeGroup.SENIOR, (String) selectedTicketProducts.getSeniorATSCode().h(), i2, null));
                i2++;
            }
            for (int i5 = 0; i5 < numberOfChildTickets; i5++) {
                arrayListI.add(createTicketAssignModel(selectedTicketProducts, AgeGroup.CHILD, (String) selectedTicketProducts.getChildATSCode().h(), i2, null));
                i2++;
            }
            for (int i6 = 0; i6 < numberOfAllAgesTickets; i6++) {
                arrayListI.add(createTicketAssignModel(selectedTicketProducts, AgeGroup.ALL_AGES, (String) selectedTicketProducts.getAllAgesATSCode().h(), i2, null));
                i2++;
            }
        }
        return arrayListI;
    }

    public static GeneralTicketSalesOrderSummaryFragment newInstance(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map, Calendar calendar, ProductCategoryDetails productCategoryDetails) {
        GeneralTicketSalesOrderSummaryFragment generalTicketSalesOrderSummaryFragment = new GeneralTicketSalesOrderSummaryFragment();
        generalTicketSalesOrderSummaryFragment.setArguments(((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) GeneralTicketSalesArgumentBuilder.createNewInstance().withSelectedTicket(selectedTicketProducts)).withViewLocation(i)).withSellableOnDate(calendar)).withProductCategoryDetails(productCategoryDetails).withSupportedPaymentTypes(map)).build());
        return generalTicketSalesOrderSummaryFragment;
    }

    private void processEntitlementUpgrade() {
        f1 chosenForUpgradeEntitlements = this.ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements();
        for (TicketUpgradeEntitlement ticketUpgradeEntitlement : this.currentUpgradeEntitlements) {
            if (!chosenForUpgradeEntitlements.contains(ticketUpgradeEntitlement)) {
                throw new IllegalStateException("Found a ticket which was not chosen for upgrade.");
            }
            this.ticketUpgradeEntitlementManager.updateEntitlementState(ticketUpgradeEntitlement, TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT);
        }
        this.actionListener.updateActivityResult();
        this.currentUpgradeEntitlements = null;
    }

    public void assignFriends(TicketAssignModel ticketAssignModel) {
        if (getTicketOrderForm() != null) {
            this.actionListener.showAssignFriendScreen(getTicketOrderForm(), ticketAssignModel);
        } else {
            displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), ((SalesBaseFragment) this).formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(R.string.ticket_sales_common_error_message)), BaseOrderSummaryFragment.FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), (String) null);
        }
    }

    protected void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts) {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        s.z(ticketOrderForm.getTicketCount() > 0, "No tickets found in ticket order.");
        if (selectedTicketProducts.getNumberOfAdultTickets() + selectedTicketProducts.getNumberOfAllAgesTickets() <= 0 || ticketOrderForm.getUserDataContainerForTicketIndex(0) != null) {
            return;
        }
        ticketOrderForm.assignTicket(0, (UserDataContainer) ticketOrderForm.getPurchaser().c());
    }

    protected TicketOrderForm buildOrder(TicketSalesCheckoutManager ticketSalesCheckoutManager, SelectedTicketProducts selectedTicketProducts) {
        TicketOrderFormBuilder ticketOrderFormBuilderNewTicketOrderFormBuilder = ticketSalesCheckoutManager.newTicketOrderFormBuilder(getWebStoreId(), this.productCategoryDetails.getProductCategoryType());
        if (selectedTicketProducts == null && ((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            ticketOrderFormBuilderNewTicketOrderFormBuilder.setSessionId(this.sessionId).setPurchaserSwid(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).setDestinationId(this.destinationId).setSellableOnDate(((BaseOrderSummaryFragment) this).sellableOnDate);
        } else {
            ticketSalesCheckoutManager.populateOrderBuilder(ticketOrderFormBuilderNewTicketOrderFormBuilder, selectedTicketProducts, ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
        }
        return ticketOrderFormBuilderNewTicketOrderFormBuilder.build();
    }

    protected final void createOrderOnServer() {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[this.productCategoryDetails.getProductCategoryType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                showGenericError();
                return;
            } else {
                super.createOrderOnServer();
                return;
            }
        }
        this.currentUpgradeEntitlements = extractUpgradeEntitlements();
        if (getTicketOrderForm() == null || ((BaseOrderSummaryManagersFragment) this).ticketSalesCheckoutManager.getSafeOrderId(Long.valueOf(getTicketOrderForm().getFormId())) == null) {
            ((GeneralTicketSalesCheckoutManager) ((BaseOrderSummaryManagersFragment) this).ticketSalesCheckoutManager.noCache()).fetchFPTicketsAndCreateUpgradeTicketOrder(getTicketOrderForm(), this.sessionId, this.destinationId, getWebStoreId(), this.affiliationType, this.discountGroupType, this.productCategoryDetails, this.currentUpgradeEntitlements, ((BaseOrderSummaryFragment) this).sellableOnDate);
            startProgressCreateOrder();
        }
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        return new SelectedProductsUIHelper((FlipCardAnimationUtils.FlippedViewVisibilityNotifier) null, ticketSalesAnalyticsHelper, new GeneralBrickTitleCreator(), this.actionListener.getPricePerViewCreator(), this.residentOfferManager, this, false);
    }

    protected BookingApiErrorMessageInterface getErrorMessageProvider() {
        return this.bookingApiErrorMessageProvider;
    }

    protected CharSequence getTitle() {
        return getText(R.string.ticket_sales_order_summary_title);
    }

    protected void moveToConfirmationScreen() {
        if (((SalesBaseFragment) this).purchaseFlowType != PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.moveToConfirmationScreen();
        } else {
            processEntitlementUpgrade();
            this.actionListener.showOrderConfirmationScreen(((BaseOrderSummaryFragment) this).selectedTicketProducts, Long.valueOf(getTicketOrderForm().getFormId()), !this.ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements().isEmpty(), this.sessionId);
        }
    }

    public void navigateToBlockOutDates(SelectedTicketProducts selectedTicketProducts, boolean z) {
    }

    public void onActivityCreated(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onActivityCreated(bundle);
        if (this.ticketUpgradeEntitlementManager == null) {
            this.ticketUpgradeEntitlementManager = this.actionListener.getTicketUpgradeEntitlementManager();
        }
        this.bookingApiErrorMessageProvider = new BookingApiErrorMessageProvider(getActivity(), ((SalesBaseFragment) this).formatters);
        if (this.ticketAssignTitle == null && ((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            this.ticketAssignTitle = (TextView) getView().findViewById(R.id.ticket_assign_title);
            this.ticketAssignTitle.setContentDescription(String.format(getString(R.string.ticket_sales_accessibility_buy_for_these_guests), Integer.toString(this.ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements().size()), getResources().getQuantityString(R.plurals.ticket_sales_guests, this.ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements().size())));
            this.ticketAssignTitle.setText(getString(R.string.ticket_sales_upgrade_entitlements_title));
            this.ticketNotRefundable.setText(getString(R.string.ticket_sales_bundles_not_refundable));
            this.ticketAssignViewGroup.setImportantForAccessibility(1);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        int ticketIndexFromResult;
        if (i == 55 && i2 == -1 && (ticketIndexFromResult = AssignTicketIntentHelper.getTicketIndexFromResult(intent)) >= 0 && ticketIndexFromResult < getTicketOrderForm().getTicketCount()) {
            getTicketOrderForm().assignTicket(ticketIndexFromResult, AssignTicketIntentHelper.getSelectedFriendFromResult(intent));
        }
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onActivityResult(i, i2, intent);
    }

    public void onAttach(Context context) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onAttach(context);
        ((GeneralTicketSalesUiComponentProvider) context.getApplicationContext()).getGeneralTicketSalesUiComponent().inject(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.productCategoryDetails = bundle.getSerializable("key_product_category_details");
            this.sessionId = bundle.getString(SESSION_ID);
            this.destinationId = bundle.getSerializable(DESTINATION_ID);
            this.affiliationType = bundle.getSerializable(AFFILIATION_TYPE);
            this.discountGroupType = bundle.getString(DISCOUNT_GROUP_TYPE);
            return;
        }
        if (arguments != null) {
            this.affiliationType = arguments.getSerializable(AFFILIATION_TYPE);
            this.productCategoryDetails = arguments.getSerializable("key_product_category_details");
            this.sessionId = arguments.getString(SESSION_ID);
            this.destinationId = arguments.getSerializable(DESTINATION_ID);
            this.discountGroupType = arguments.getString(DISCOUNT_GROUP_TYPE);
        }
    }

    @Subscribe
    public void onCreateTicketOrderEvent(CreateTicketOrderEvent createTicketOrderEvent) {
        super.onCreateTicketOrderEvent(createTicketOrderEvent);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        this.orderSummaryAssignList = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.ticket_sales_fragment_assign_list, (ViewGroup) viewOnCreateView.findViewById(R.id.order_summary_assign_purchaser_container), true);
        this.ticketNotRefundable = (TextView) viewOnCreateView.findViewById(R.id.tickets_not_refundable);
        this.ticketNotRefundable.setText(WebStoreId.DLR_MOBILE.equals(getWebStoreId()) ? getString(R.string.ticket_sales_dlr_non_refundable) : getString(R.string.ticket_sales_tickets_not_refundable));
        this.ticketNotRefundable.setVisibility(0);
        this.ticketAssignViewGroup = (ViewGroup) viewOnCreateView.findViewById(R.id.ticket_assign_view_group);
        TextView textView = (TextView) viewOnCreateView.findViewById(R.id.ticket_reassign_subtitle);
        this.ticketReassignSubtitle = textView;
        textView.setVisibility(WebStoreId.isDLR(getWebStoreId()) ? 0 : 8);
        return viewOnCreateView;
    }

    @Subscribe
    public void onFetchFPTicketAndOrderForm(FetchFPTicketEvent fetchFPTicketEvent) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchFPTicketAndOrderForm(fetchFPTicketEvent);
    }

    @Subscribe
    public void onFetchUserIdentificationProfileAndPayment(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchUserIdentificationProfileAndPayment(userIdProfileAndPaymentEvent);
    }

    public final void onNameAdded(TicketAssignModel ticketAssignModel) {
        getTicketOrderForm().assignTicket(ticketAssignModel.getTicketIndex(), ticketAssignModel.getUserDataContainer());
        validateForm();
    }

    public final void onNameRemoved(TicketAssignModel ticketAssignModel) {
        getTicketOrderForm().removeTicket(ticketAssignModel.getTicketIndex());
        validateForm();
    }

    @Subscribe
    public void onPurchaseTicketOrderEvent(PurchaseTicketOrderEvent purchaseTicketOrderEvent) {
        super.onPurchaseTicketOrderEvent(purchaseTicketOrderEvent);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onSaveInstanceState(bundle);
        bundle.putSerializable("key_product_category_details", this.productCategoryDetails);
        bundle.putString(SESSION_ID, this.sessionId);
        bundle.putSerializable(DESTINATION_ID, this.destinationId);
        bundle.putSerializable(AFFILIATION_TYPE, this.affiliationType);
        bundle.putString(DISCOUNT_GROUP_TYPE, this.discountGroupType);
    }

    protected void populateTicketAssignList(SelectedTicketProducts selectedTicketProducts, TicketSalesConfigManager ticketSalesConfigManager) {
        this.ticketAssignViewGroup.removeAllViews();
        List<TicketAssignModel> ticketAssignModelList = getTicketAssignModelList(((BaseOrderSummaryFragment) this).selectedTicketProducts, this.currentUpgradeEntitlements);
        TicketAssignViewItemFactory ticketAssignViewItemFactory = new TicketAssignViewItemFactory(getActivity(), ticketSalesConfigManager, selectedTicketProducts, ((SalesBaseFragment) this).ticketSalesAnalyticsHelper, this, ((SalesBaseFragment) this).purchaseFlowType);
        Iterator<TicketAssignModel> it = ticketAssignModelList.iterator();
        while (it.hasNext()) {
            this.ticketAssignViewGroup.addView(ticketAssignViewItemFactory.createTicketAssignViewItem(it.next()));
        }
        this.orderSummaryAssignList.setVisibility(ticketAssignModelList.size() > 0 ? 0 : 8);
    }

    protected void trackOrderSummaryState(SelectedTicketProducts selectedTicketProducts) {
        Map mapPopulateOrderSummaryTrackStateContext = ((SalesBaseFragment) this).analyticsManager.populateOrderSummaryTrackStateContext(selectedTicketProducts, this.currentUpgradeEntitlements, ((SalesBaseFragment) this).ticketSalesAnalyticsHelper, ((BaseOrderSummaryManagersFragment) this).ticketSalesCheckoutManager.getOrderId(Long.valueOf(getTicketOrderForm().getFormId())));
        if (((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            mapPopulateOrderSummaryTrackStateContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductStringWithEvar36(selectedTicketProducts));
        } else {
            mapPopulateOrderSummaryTrackStateContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
            if (selectedTicketProducts.getNumberOfSelectedDays().intValue() == 1) {
                mapPopulateOrderSummaryTrackStateContext.put("ticket.tier", (String) ((BaseOrderSummaryManagersFragment) this).ticketSalesCheckoutManager.getCalendarIds(Long.valueOf(getTicketOrderForm().getFormId())).h());
            }
        }
        if (this.residentOfferManager.shouldHandleResidentOffer()) {
            mapPopulateOrderSummaryTrackStateContext.put("offer", this.residentOfferManager.getSelectedOffer().getDisplayName());
            if (this.residentOfferManager.getUserAffiliationIdList() != null) {
                mapPopulateOrderSummaryTrackStateContext.put("affiliation", com.google.common.base.l.k(",").f(this.residentOfferManager.getUserAffiliationIdList()));
            }
            Calendar selectedDate = this.residentOfferManager.getSelectedDate();
            if (selectedDate != null) {
                mapPopulateOrderSummaryTrackStateContext.put("cal.date", new x(selectedDate.getTimeZone(), Locale.US).y().format(selectedDate.getTime()));
                mapPopulateOrderSummaryTrackStateContext.put("cal.window", String.valueOf(DateUtils.subtractDays(selectedDate, Calendar.getInstance(selectedDate.getTimeZone()))));
            }
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM(((SalesBaseFragment) this).analyticsManager.getOrderSummaryState(), getClass().getSimpleName(), mapPopulateOrderSummaryTrackStateContext);
    }

    protected void trackPurchase(SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        defaultContext.put("ticket.days", String.valueOf(selectedTicketProducts.getNumberOfSelectedDays()));
        defaultContext.put("store", "Consumer");
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackLocation(this.locationMonitor.c(true), ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext());
            TicketSalesAnalyticsUtil.addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(defaultContext, selectedTicketProducts);
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(((SalesBaseFragment) this).analyticsManager.getPurchaseAction(), defaultContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onAttach(activity);
        try {
            GeneralOrderSummaryActions generalOrderSummaryActions = (GeneralOrderSummaryActions) activity;
            this.actionListener = generalOrderSummaryActions;
            this.ticketUpgradeEntitlementManager = generalOrderSummaryActions.getTicketUpgradeEntitlementManager();
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement GeneralOrderSummaryActions");
        }
    }

    public static GeneralTicketSalesOrderSummaryFragment newInstance(String str, int i, HashMap<SupportedPaymentType, Class<?>> map, TicketSalesParams ticketSalesParams) {
        GeneralTicketSalesOrderSummaryFragment generalTicketSalesOrderSummaryFragment = new GeneralTicketSalesOrderSummaryFragment();
        generalTicketSalesOrderSummaryFragment.setArguments(((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) ((GeneralTicketSalesArgumentBuilder) GeneralTicketSalesArgumentBuilder.createNewInstance().withAffiliationType(ticketSalesParams.getAffiliationType()).withDiscountGroupType(ticketSalesParams.getDiscountGroupType()).withProductCategoryDetails(ticketSalesParams.getProductCategoryDetails()).withSessionId(str).withDestinationId(ticketSalesParams.getDestinationId()).withViewLocation(i)).withWebstoreId(ticketSalesParams.getWebStoreId())).withSellableOnDate((Calendar) ticketSalesParams.getSellableOnDate().h())).withSupportedPaymentTypes(map)).build());
        return generalTicketSalesOrderSummaryFragment;
    }
}
