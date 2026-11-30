package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.analytics.ResidentOffersAnalyticsUtils;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.SafeLinkMovementMethod;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.views.CreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.views.TicketEntitlementViewPager;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.ui.providers.GeneralBrickTitleCreator;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ConfirmationPolicy;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class DLRTicketSalesOrderConfirmationFragment extends TicketSalesOrderConfirmationFragment {
    private static final String ANALYTICS_TICKET_SALES_M_PURCHASE_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_ORDER_PENDING_DEFAULT = "1";
    private static final int NO_RESOURCE = -1;
    private LinearLayout accessibilityConfirmationCodeLayout;
    private LinearLayout calendarLegendsContainer;
    private CreditCardInformation ccInfo;
    private TextView makeFastPassSelection;
    private LinearLayout orderConfirmationCalendarLayout;
    private TextView orderConfirmationCodeHeader;
    private TextView orderConfirmationCodeText;
    private View orderConfirmationSeparator;
    private TextView orderConfirmationText;
    private TextView orderDate;
    private TextView orderPlacedHeader;
    private TextView orderPlacedText;

    @Inject
    protected ResidentOfferManager residentOfferManager;
    private View selectedTicketInnerBrickView;
    private ViewGroup selectedTicketOuterBrickView;
    private TicketEntitlementViewPager selectedTicketsViewPager;
    private List<TicketEntitlement> ticketEntitlements;
    private TextView ticketInstructionsHeader;
    private View ticketInstructionsSeparator;
    private TextView ticketInstructionsText;
    private RelativeLayout ticketsAndPassesButton;
    private LinearLayout ticketsAndPassesContainer;
    private TextView ticketsAndPassesHeader;
    private View ticketsAndPassesSeparator;
    private TextView ticketsAndPassesText;
    private TextView ticketsViewPagerIndex;

    /* JADX INFO: renamed from: com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$PurchaseFlowType;

        static {
            int[] iArr = new int[PurchaseFlowType.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$PurchaseFlowType = iArr;
            try {
                iArr[PurchaseFlowType.PURCHASE_STANDALONE_FP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private String buildConfirmationPolicy(List<ConfirmationPolicy> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<ConfirmationPolicy> it = list.iterator();
        while (it.hasNext()) {
            Iterator it2 = it.next().getPolicyContent().iterator();
            while (it2.hasNext()) {
                sb.append((String) it2.next());
            }
        }
        return sb.toString();
    }

    private String createCommaVisualIds(PurchaseConfirmation purchaseConfirmation) {
        if (!purchaseConfirmation.getTicketEntitlements().d()) {
            return null;
        }
        d3 d3VarJ = ((v0) purchaseConfirmation.getTicketEntitlements().c()).j();
        StringBuilder sb = new StringBuilder();
        if (d3VarJ.hasNext()) {
            sb.append(((TicketEntitlement) d3VarJ.next()).getBarcodeId());
            while (d3VarJ.hasNext()) {
                sb.append(",");
                sb.append(((TicketEntitlement) d3VarJ.next()).getBarcodeId());
            }
        }
        return sb.toString();
    }

    public static final DLRTicketSalesOrderConfirmationFragment newInstance(SelectedTicketProducts selectedTicketProducts, Long l) {
        DLRTicketSalesOrderConfirmationFragment dLRTicketSalesOrderConfirmationFragment = new DLRTicketSalesOrderConfirmationFragment();
        dLRTicketSalesOrderConfirmationFragment.setArguments(BaseConfirmationFragment.ArgumentBuilder.createInstance().withSelectedTicket(selectedTicketProducts).withTicketOrderForm(l).build());
        return dLRTicketSalesOrderConfirmationFragment;
    }

    private void setMakeFastPassSelectionButton() {
        if (((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType() != ProductCategoryType.MAX_PASS || ((BaseConfirmationManagerFragment) this).confirmation.getOrderStatus() != BookingStatus.BOOKED) {
            this.makeFastPassSelection.setVisibility(8);
            return;
        }
        this.makeFastPassSelection.setVisibility(0);
        this.makeFastPassSelection.setText(this.buyMoreTickets ? R.string.ticket_sales_confirmation_btn_continue : R.string.ticket_sales_order_confirmation_make_fast_pass_selection);
        this.makeFastPassSelection.setContentDescription(this.buyMoreTickets ? getString(R.string.continue_text) : getString(R.string.ticket_sales_accessibility_order_confirmation_make_fast_pass_selection));
        this.makeFastPassSelection.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DLRTicketSalesOrderConfirmationFragment dLRTicketSalesOrderConfirmationFragment = DLRTicketSalesOrderConfirmationFragment.this;
                if (dLRTicketSalesOrderConfirmationFragment.buyMoreTickets) {
                    dLRTicketSalesOrderConfirmationFragment.actionListener.onBuyMoreTickets(dLRTicketSalesOrderConfirmationFragment.sessionId);
                } else {
                    dLRTicketSalesOrderConfirmationFragment.setNextButtonAction();
                }
            }
        });
    }

    private void trackConfirmationPage(Map<String, String> map) {
        if (!this.residentOfferManager.shouldHandleResidentOffer()) {
            ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM(((SalesBaseFragment) this).analyticsManager.getConfirmationState(), getClass().getSimpleName(), map);
        } else {
            ResidentOffersAnalyticsUtils.addConfirmationScreenContextAnalytics(map, this.residentOfferManager);
            ResidentOffersAnalyticsUtils.trackStateConfirmationScreen(map, ((SalesBaseFragment) this).ticketSalesAnalyticsHelper, ((SalesBaseFragment) this).analyticsManager, getClass().getSimpleName(), this.residentOfferManager);
        }
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        return new SelectedProductsUIHelper((FlipCardAnimationUtils.FlippedViewVisibilityNotifier) null, ticketSalesAnalyticsHelper, new GeneralBrickTitleCreator(), this.actionListener.getPricePerViewCreator(), this.residentOfferManager);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected BaseCreditCardInformation getCCInfo() {
        return this.ccInfo;
    }

    protected BaseConfirmationManagerFragment.ConfirmationTitles getConfirmationTitles(PurchaseConfirmation purchaseConfirmation) {
        return new BaseConfirmationManagerFragment.ConfirmationTitles(R.string.dlr_ticket_sales_order_confirmation_admission_flow_title, R.string.ticket_sales_order_pending_title);
    }

    protected CharSequence getDeliveryInstructionsBodySpanned(String str, String str2) {
        return str;
    }

    protected View getTicketBrickView() {
        if (this.selectedTicketInnerBrickView == null) {
            View selectedProductView = getSelectedProductView(getLayoutInflater(), this.selectedTicketOuterBrickView);
            this.selectedTicketInnerBrickView = selectedProductView;
            this.selectedTicketOuterBrickView.addView(selectedProductView);
        }
        return this.selectedTicketInnerBrickView;
    }

    protected CharSequence getTitle() {
        return null;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setMakeFastPassSelectionButton();
    }

    public void onAttach(Context context) {
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
        ((GeneralTicketSalesUiComponentProvider) context.getApplicationContext()).getGeneralTicketSalesUiComponent().inject(this);
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.ticketEntitlements = new ArrayList();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dlr_ticket_sales_fragment_order_confirmation, viewGroup, false);
        this.selectedTicketOuterBrickView = (ViewGroup) viewInflate.findViewById(R.id.order_confirmation_pending_order_ticket_brick);
        this.orderPlacedHeader = (TextView) viewInflate.findViewById(R.id.order_placed_header);
        this.orderPlacedText = (TextView) viewInflate.findViewById(R.id.order_placed_text);
        this.ticketInstructionsHeader = (TextView) viewInflate.findViewById(R.id.ticket_instructions_header);
        this.ticketInstructionsText = (TextView) viewInflate.findViewById(R.id.ticket_instructions_text);
        this.ticketInstructionsSeparator = viewInflate.findViewById(R.id.ticket_instructions_separator);
        this.orderDate = (TextView) viewInflate.findViewById(R.id.confirmation_date_value);
        this.makeFastPassSelection = (TextView) viewInflate.findViewById(R.id.btn_make_fast_pass_selection);
        this.accessibilityConfirmationCodeLayout = (LinearLayout) viewInflate.findViewById(R.id.accessibility_confirmation_code_layout);
        this.orderConfirmationCodeHeader = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_header);
        this.orderConfirmationCodeText = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_text);
        this.ticketsAndPassesButton = (RelativeLayout) viewInflate.findViewById(R.id.btn_tickets_and_passes);
        this.ticketsAndPassesSeparator = viewInflate.findViewById(R.id.tickets_and_passes_separator);
        this.ticketsAndPassesHeader = (TextView) viewInflate.findViewById(R.id.tickets_and_passes_header);
        this.ticketsAndPassesText = (TextView) viewInflate.findViewById(R.id.tickets_and_passes_text);
        this.ticketsAndPassesButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DLRTicketSalesOrderConfirmationFragment.this.getActivity().setResult(DLRTicketSalesOrderConfirmationFragment.NO_RESOURCE);
                DLRTicketSalesOrderConfirmationFragment.this.setNextButtonAction();
            }
        });
        this.orderConfirmationSeparator = viewInflate.findViewById(R.id.fine_print_text_separator);
        this.orderConfirmationText = (TextView) viewInflate.findViewById(R.id.order_confirmation_text);
        this.selectedTicketsViewPager = viewInflate.findViewById(R.id.order_confirmation_tickets_view_pager);
        this.ticketsViewPagerIndex = (TextView) viewInflate.findViewById(R.id.ticket_view_pager_index);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.confirmation_calendar_layout);
        this.orderConfirmationCalendarLayout = linearLayout;
        this.calendarLegendsContainer = (LinearLayout) linearLayout.findViewById(R.id.good_to_go_days_calendar_legends);
        this.selectedTicketsViewPager.setData(this.ticketEntitlements, com.google.common.primitives.g.c(getResources().getIntArray(R.array.confirmation_ticket_header_background_colors_array)));
        this.selectedTicketsViewPager.addOnPageChangeListener(new ViewPager.j() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment.2
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                DLRTicketSalesOrderConfirmationFragment.this.ticketsViewPagerIndex.setText(DLRTicketSalesOrderConfirmationFragment.this.getActivity().getResources().getString(R.string.tickets_view_pager_index, Integer.valueOf(i + 1), Integer.valueOf(DLRTicketSalesOrderConfirmationFragment.this.ticketEntitlements.size())));
            }
        });
        this.ccInfo = viewInflate.findViewById(R.id.credit_card_information);
        this.ticketsAndPassesContainer = (LinearLayout) viewInflate.findViewById(R.id.tickets_and_passes_container);
        return viewInflate;
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment
    protected void renderCalendars(PurchaseConfirmation purchaseConfirmation) {
        Iterator<Pair<TicketOrderResponse.OrderItem, DisneyCalendarView>> it = createCollectionOfCalendarViews(purchaseConfirmation).iterator();
        if (it.hasNext()) {
            Pair<TicketOrderResponse.OrderItem, DisneyCalendarView> next = it.next();
            if (next.second != null) {
                this.orderConfirmationCalendarLayout.setVisibility(0);
                FrameLayout frameLayout = (FrameLayout) this.orderConfirmationCalendarLayout.findViewById(R.id.confirmation_calendar_container);
                ((DisneyCalendarView) next.second).setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.DLRTicketSalesOrderConfirmationFragment.4
                    public boolean onDateSelected(Calendar calendar, n70.c cVar) {
                        return false;
                    }

                    public void onNonSelectableDateTapped() {
                        DLRTicketSalesOrderConfirmationFragment.this.getView().findViewById(R.id.ticket_instructions_header).sendAccessibilityEvent(8);
                    }

                    public void onSelectionCleared() {
                    }
                });
                frameLayout.addView((View) next.second);
            }
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment
    protected void renderParkSpecificUi(PurchaseConfirmation purchaseConfirmation) {
        if (AnonymousClass5.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$PurchaseFlowType[((SalesBaseFragment) this).purchaseFlowType.ordinal()] == 1) {
            if (purchaseConfirmation.getOrderStatus() != BookingStatus.BOOKED) {
                Objects.toString(purchaseConfirmation.getOrderStatus());
            }
            this.selectedTicketsViewPager.setVisibility(8);
            this.selectedTicketOuterBrickView.setVisibility(0);
            this.ticketsAndPassesContainer.setVisibility(8);
            return;
        }
        if (purchaseConfirmation.getOrderStatus() != BookingStatus.BOOKED) {
            this.selectedTicketOuterBrickView.setVisibility(0);
            this.selectedTicketsViewPager.setVisibility(8);
            return;
        }
        if (purchaseConfirmation.getTicketEntitlements().d()) {
            this.ticketEntitlements.addAll((Collection) purchaseConfirmation.getTicketEntitlements().c());
        }
        if (purchaseConfirmation.getConfirmationPolicy().d() || purchaseConfirmation.getFinePrint().d()) {
            this.orderConfirmationSeparator.setVisibility(0);
            this.orderConfirmationText.setVisibility(0);
            this.orderConfirmationText.setMovementMethod(SafeLinkMovementMethod.getInstance());
            if (purchaseConfirmation.getConfirmationPolicy().d()) {
                this.orderConfirmationText.setText(Html.fromHtml(buildConfirmationPolicy((List) purchaseConfirmation.getConfirmationPolicy().c())));
            } else {
                this.orderConfirmationText.setText(Html.fromHtml((String) purchaseConfirmation.getFinePrint().c()));
            }
        }
        this.selectedTicketsViewPager.notifyDataSetChanged();
        this.ticketsViewPagerIndex.setText(getActivity().getResources().getString(R.string.tickets_view_pager_index, 1, Integer.valueOf(this.ticketEntitlements.size())));
        this.selectedTicketsViewPager.setVisibility(0);
        this.selectedTicketOuterBrickView.setVisibility(8);
    }

    protected void sendAnalyticsOrderConfirmationState(PurchaseConfirmation purchaseConfirmation, SelectedTicketProducts selectedTicketProducts) {
        int numberOfAdultTickets = selectedTicketProducts.getNumberOfAdultTickets();
        int numberOfChildTickets = selectedTicketProducts.getNumberOfChildTickets();
        int numberOfAllAgesTickets = selectedTicketProducts.getNumberOfAllAgesTickets();
        Map<String, String> defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        if (((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            defaultContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductStringWithEvar36(selectedTicketProducts));
        } else {
            defaultContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        }
        defaultContext.put("&&currencyCode", ((Price) selectedTicketProducts.getCombinedSubtotal().c()).getCurrency().getCurrencyCode());
        int i = numberOfAdultTickets + numberOfAllAgesTickets;
        defaultContext.put("party.size", String.valueOf(i + numberOfChildTickets));
        defaultContext.put("party.makeup", String.format("%1$sA:%2$sC", Integer.valueOf(i), Integer.valueOf(numberOfChildTickets)));
        defaultContext.put("ticket.days", String.valueOf(selectedTicketProducts.getNumberOfSelectedDays()));
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            defaultContext.put("store", "DLRAPP_Consumer");
        } else {
            defaultContext.put("store", "Consumer");
        }
        p paymentUsed = purchaseConfirmation.getPaymentUsed();
        defaultContext.put("paymentmethod", paymentUsed.d() ? y.e(((PaymentUsed) paymentUsed.c()).getCardSubType()) : StringUtils.EMPTY);
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.PENDED) {
            defaultContext.put("orderpending", "1");
            defaultContext.put("m.purchaseid", purchaseConfirmation.getOrderId());
        } else {
            defaultContext.put("m.purchaseid", formatConfirmationNumbers(purchaseConfirmation));
            String strCreateCommaVisualIds = createCommaVisualIds(purchaseConfirmation);
            if (!y.b(strCreateCommaVisualIds)) {
                defaultContext.put("visualid", strCreateCommaVisualIds);
            }
        }
        defaultContext.put("m.purchase", "1");
        defaultContext.put("affiliation", selectedTicketProducts.getDiscountGroupType());
        trackConfirmationPage(defaultContext);
    }

    protected void setConfirmationDate(CharSequence charSequence) {
        this.orderDate.setText(charSequence);
    }

    protected void trackNextAction() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(getSelectedTicketProducts()));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(((SalesBaseFragment) this).analyticsManager.getConfirmationNextAction(), defaultContext);
    }

    protected void updateConfirmationNumberUi(String str) {
        String string = getString(R.string.ticket_sales_order_confirmation_code_header);
        this.accessibilityConfirmationCodeLayout.setContentDescription(((Object) string) + "\n" + com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils.separate(y.e(str), getString(R.string.ticket_sales_non_breaking_space)));
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeHeader, string), BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeText, y.a(str)), (View) null);
    }

    protected void updateDeliveryInstructionsUi(CharSequence charSequence, CharSequence charSequence2, String str) {
        if (charSequence == null) {
            charSequence = PurchaseFlowType.PURCHASE_STANDALONE_FP.equals(((SalesBaseFragment) this).purchaseFlowType) ? getString(R.string.dlr_ticket_sales_order_confirmation_order_ticket_instructions_header) : getString(R.string.dlr_ticket_sales_order_confirmation_order_max_pass_instructions_header);
        }
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.ticketInstructionsHeader, charSequence), BaseConfirmationManagerFragment.TextViewPair.create(this.ticketInstructionsText, charSequence2), this.ticketInstructionsSeparator);
    }

    protected void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation) {
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED) {
            this.ticketsAndPassesButton.setVisibility(0);
            this.ticketsAndPassesSeparator.setVisibility(0);
            this.ticketsAndPassesHeader.setVisibility(0);
            this.ticketsAndPassesText.setVisibility(0);
            return;
        }
        this.ticketsAndPassesButton.setVisibility(8);
        this.ticketsAndPassesSeparator.setVisibility(8);
        this.ticketsAndPassesHeader.setVisibility(8);
        this.ticketsAndPassesText.setVisibility(8);
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment
    protected void updateOrderPlacedUiWithText(String str, String str2) {
        this.orderPlacedHeader.setText(str);
        this.orderPlacedText.setText(str2);
    }

    public static final DLRTicketSalesOrderConfirmationFragment newInstance(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str) {
        DLRTicketSalesOrderConfirmationFragment dLRTicketSalesOrderConfirmationFragment = new DLRTicketSalesOrderConfirmationFragment();
        dLRTicketSalesOrderConfirmationFragment.setArguments(TicketSalesOrderConfirmationFragment.TicketSalesOrderConfirmationArgumentBuilder.createInstance().withBuyMoreTickets(z).withSessionId(str).withSelectedTicket(selectedTicketProducts).withTicketOrderForm(l).build());
        return dLRTicketSalesOrderConfirmationFragment;
    }
}
