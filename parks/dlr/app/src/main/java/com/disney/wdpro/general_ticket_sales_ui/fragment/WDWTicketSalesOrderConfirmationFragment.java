package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.ThemeParkPricePerTicketCreator;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.views.CreditCardInformation;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.ui.providers.GeneralBrickTitleCreator;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import com.google.common.base.p;
import com.google.common.base.y;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class WDWTicketSalesOrderConfirmationFragment extends TicketSalesOrderConfirmationFragment {
    private static final String ANALYTICS_TICKET_SALES_M_PURCHASE_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_ORDER_PENDING_DEFAULT = "1";
    private static final float RELATIVE_SIZE_SPAN_PROPORTION = 1.6f;
    private LinearLayout accessibilityConfirmationCodeLayout;
    private CreditCardInformation ccInfo;
    private LinearLayout orderConfirmationCalendarLayout;
    private TextView orderConfirmationCodeHeader;
    private TextView orderConfirmationCodeText;
    private TextView orderDate;
    private TextView orderPlacedHeader;
    private TextView orderPlacedText;

    @Inject
    protected ResidentOfferManager residentOfferManager;
    private ViewGroup selectedProductsHeader;
    private View selectedProductsView;
    private TextView whatsNextButton;
    private TextView whatsNextHeader;
    private View whatsNextSeparator;
    private TextView whatsNextText;
    private TextView willCallDescription;
    private TextView willCallHeader;
    private View willCallSeparator;

    public static WDWTicketSalesOrderConfirmationFragment newInstance(SelectedTicketProducts selectedTicketProducts, Long l) {
        WDWTicketSalesOrderConfirmationFragment wDWTicketSalesOrderConfirmationFragment = new WDWTicketSalesOrderConfirmationFragment();
        wDWTicketSalesOrderConfirmationFragment.setArguments(BaseConfirmationFragment.ArgumentBuilder.createInstance().withSelectedTicket(selectedTicketProducts).withTicketOrderForm(l).build());
        return wDWTicketSalesOrderConfirmationFragment;
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        return new SelectedProductsUIHelper((FlipCardAnimationUtils.FlippedViewVisibilityNotifier) null, ticketSalesAnalyticsHelper, new GeneralBrickTitleCreator(), new ThemeParkPricePerTicketCreator(), this.residentOfferManager);
    }

    protected BaseCreditCardInformation getCCInfo() {
        return this.ccInfo;
    }

    protected BaseConfirmationManagerFragment.ConfirmationTitles getConfirmationTitles(PurchaseConfirmation purchaseConfirmation) {
        return new BaseConfirmationManagerFragment.ConfirmationTitles(R.string.ticket_sales_order_confirmation_title, R.string.ticket_sales_order_pending_title);
    }

    protected CharSequence getDeliveryInstructionsBodySpanned(String str, String str2) {
        String string = getString(R.string.ticket_sales_confirmation_number_placeholder);
        if (str2 == null) {
            return str;
        }
        if (str.contains(string)) {
            str = str.replace(string, str2);
        }
        StyleSpan styleSpan = new StyleSpan(1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(styleSpan, str.indexOf(str2), str.indexOf(str2) + str2.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(RELATIVE_SIZE_SPAN_PROPORTION), str.indexOf(str2), str.indexOf(str2) + str2.length(), 33);
        return spannableStringBuilder;
    }

    protected View getTicketBrickView() {
        if (this.selectedProductsView == null) {
            View selectedProductView = getSelectedProductView(getLayoutInflater(), this.selectedProductsHeader);
            this.selectedProductsView = selectedProductView;
            this.selectedProductsHeader.addView(selectedProductView);
        }
        return this.selectedProductsView;
    }

    protected CharSequence getTitle() {
        return null;
    }

    public void onAttach(Context context) {
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
        ((GeneralTicketSalesUiComponentProvider) context.getApplicationContext()).getGeneralTicketSalesUiComponent().inject(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.wdw_ticket_sales_fragment_order_confirmation, viewGroup, false);
        this.selectedProductsHeader = (ViewGroup) viewInflate.findViewById(R.id.order_confirmation_header);
        this.orderPlacedHeader = (TextView) viewInflate.findViewById(R.id.order_placed_header);
        this.orderPlacedText = (TextView) viewInflate.findViewById(R.id.order_placed_text);
        this.accessibilityConfirmationCodeLayout = (LinearLayout) viewInflate.findViewById(R.id.accessibility_confirmation_code_layout);
        this.orderConfirmationCodeHeader = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_header);
        this.orderConfirmationCodeText = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_text);
        this.willCallHeader = (TextView) viewInflate.findViewById(R.id.will_call_header);
        this.willCallDescription = (TextView) viewInflate.findViewById(R.id.will_call_text);
        this.willCallSeparator = viewInflate.findViewById(R.id.will_call_separator);
        this.orderDate = (TextView) viewInflate.findViewById(R.id.confirmation_date_value);
        this.ccInfo = viewInflate.findViewById(R.id.credit_card_information);
        this.orderConfirmationCalendarLayout = (LinearLayout) viewInflate.findViewById(R.id.confirmation_calendar_layout);
        this.whatsNextHeader = (TextView) viewInflate.findViewById(R.id.whats_next_header);
        this.whatsNextText = (TextView) viewInflate.findViewById(R.id.whats_next_text);
        this.whatsNextButton = (TextView) viewInflate.findViewById(R.id.btn_book_fast_pass);
        this.whatsNextSeparator = viewInflate.findViewById(R.id.whats_next_separator);
        this.whatsNextButton.setContentDescription(getString(R.string.ticket_sales_cd_button_postfix, new Object[]{getString(R.string.ticket_sales_order_confirmation_book_fast_pass)}));
        this.whatsNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.WDWTicketSalesOrderConfirmationFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WDWTicketSalesOrderConfirmationFragment.this.setNextButtonAction();
            }
        });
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
                ((DisneyCalendarView) next.second).setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.WDWTicketSalesOrderConfirmationFragment.2
                    public boolean onDateSelected(Calendar calendar, n70.c cVar) {
                        return false;
                    }

                    public void onNonSelectableDateTapped() {
                        WDWTicketSalesOrderConfirmationFragment.this.getView().findViewById(R.id.will_call_header).sendAccessibilityEvent(8);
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
    }

    protected void sendAnalyticsOrderConfirmationState(PurchaseConfirmation purchaseConfirmation, SelectedTicketProducts selectedTicketProducts) {
        int numberOfAdultTickets = selectedTicketProducts.getNumberOfAdultTickets();
        int numberOfChildTickets = selectedTicketProducts.getNumberOfChildTickets();
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        defaultContext.put("&&currencyCode", ((Price) selectedTicketProducts.getCombinedSubtotal().c()).getCurrency().getCurrencyCode());
        defaultContext.put("party.size", String.valueOf(numberOfAdultTickets + numberOfChildTickets));
        defaultContext.put("party.makeup", String.format("%1$sA:%2$sC", Integer.valueOf(numberOfAdultTickets), Integer.valueOf(numberOfChildTickets)));
        defaultContext.put("ticket.days", String.valueOf(selectedTicketProducts.getNumberOfSelectedDays()));
        defaultContext.put("store", "Consumer");
        p paymentUsed = purchaseConfirmation.getPaymentUsed();
        defaultContext.put("paymentmethod", paymentUsed.d() ? y.e(((PaymentUsed) paymentUsed.c()).getCardSubType()) : StringUtils.EMPTY);
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.PENDED) {
            defaultContext.put("orderpending", "1");
            defaultContext.put("m.purchaseid", purchaseConfirmation.getOrderId());
        } else {
            defaultContext.put("m.purchaseid", formatConfirmationNumbers(purchaseConfirmation));
        }
        defaultContext.put("m.purchase", "1");
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM("commerce/tktsales/confirmation", getClass().getSimpleName(), defaultContext);
    }

    protected void setConfirmationDate(CharSequence charSequence) {
        this.orderDate.setText(charSequence);
    }

    protected void trackNextAction() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(getSelectedTicketProducts()));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("ticketsales.bookfp", defaultContext);
    }

    protected void updateConfirmationNumberUi(String str) {
        String string = getString(R.string.ticket_sales_order_confirmation_code_header);
        this.accessibilityConfirmationCodeLayout.setContentDescription(((Object) string) + "\n" + com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils.separate(y.e(str), getString(R.string.ticket_sales_non_breaking_space)));
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeHeader, string), BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeText, y.a(str)), (View) null);
    }

    protected void updateDeliveryInstructionsUi(CharSequence charSequence, CharSequence charSequence2, String str) {
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.willCallHeader, charSequence), BaseConfirmationManagerFragment.TextViewPair.create(this.willCallDescription, charSequence2), this.willCallSeparator);
    }

    protected void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation) {
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED) {
            this.whatsNextHeader.setVisibility(0);
            this.whatsNextText.setVisibility(0);
            this.whatsNextButton.setVisibility(0);
            this.whatsNextSeparator.setVisibility(0);
            return;
        }
        this.whatsNextHeader.setVisibility(8);
        this.whatsNextText.setVisibility(8);
        this.whatsNextButton.setVisibility(8);
        this.whatsNextSeparator.setVisibility(8);
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment
    protected void updateOrderPlacedUiWithText(String str, String str2) {
        this.orderPlacedHeader.setText(str);
        this.orderPlacedText.setText(str2);
    }
}
