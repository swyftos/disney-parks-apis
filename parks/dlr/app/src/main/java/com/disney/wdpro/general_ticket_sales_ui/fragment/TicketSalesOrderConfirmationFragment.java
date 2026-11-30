package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.ViewGroup;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.product.manager.OrderConfirmationCalendarResourceBundle;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketsCalendar;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.VisitDayName;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_booking_lib.business.calendar.Name;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import com.google.common.base.k;
import com.google.common.collect.h1;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public abstract class TicketSalesOrderConfirmationFragment extends BaseConfirmationManagerFragment {
    private static final String SAVE_SESSION_ID = "SAVE_SESSION_ID";
    private static final String SAVE_SHOW_PARTY_FILTER_SCREEN = "SAVE_SHOW_PARTY_FILTER_SCREEN";
    protected TicketSalesOrderConfirmationFragmentActions actionListener;
    protected boolean buyMoreTickets;
    protected String sessionId;

    protected static class TicketSalesOrderConfirmationArgumentBuilder extends BaseConfirmationFragment.ArgumentBuilder {
        private boolean buyMoreTickets;
        private String sessionId;

        protected TicketSalesOrderConfirmationArgumentBuilder() {
        }

        public static TicketSalesOrderConfirmationArgumentBuilder createInstance() {
            return new TicketSalesOrderConfirmationArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundleBuild = super.build();
            bundleBuild.putBoolean(TicketSalesOrderConfirmationFragment.SAVE_SHOW_PARTY_FILTER_SCREEN, this.buyMoreTickets);
            bundleBuild.putString(TicketSalesOrderConfirmationFragment.SAVE_SESSION_ID, this.sessionId);
            return bundleBuild;
        }

        public TicketSalesOrderConfirmationArgumentBuilder withBuyMoreTickets(boolean z) {
            this.buyMoreTickets = z;
            return this;
        }

        public TicketSalesOrderConfirmationArgumentBuilder withSessionId(String str) {
            this.sessionId = str;
            return this;
        }
    }

    public interface TicketSalesOrderConfirmationFragmentActions extends BaseConfirmationFragment.BaseOrderConfirmationActions {
        void onBuyMoreTickets(String str);
    }

    private void addRangeByCategory(TieredTicketsCalendar.TieredTicketDate tieredTicketDate, TieredTicketsCalendar.TieredTicketDate tieredTicketDate2, List<n70.e> list, List<n70.e> list2) {
        if (((VisitDayName) tieredTicketDate.getCalendarName().c()).getId().equals(VisitDayName.GOOD_TO_GO.getId())) {
            list.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        } else if (((VisitDayName) tieredTicketDate.getCalendarName().c()).getId().equals(VisitDayName.BLOCKED_OUT.getId())) {
            list2.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        }
    }

    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter(final Map<VisitDayName, OrderConfirmationCalendarResourceBundle> map, final List<n70.e> list, final List<n70.e> list2) {
        return new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment.2
            public List<n70.e> getDateRangeListForCategory(n70.c cVar) {
                TicketSalesOrderConfirmationFragment ticketSalesOrderConfirmationFragment = TicketSalesOrderConfirmationFragment.this;
                Map map2 = map;
                VisitDayName visitDayName = VisitDayName.GOOD_TO_GO;
                if (ticketSalesOrderConfirmationFragment.hasTextName(map2, visitDayName) && ((String) ((OrderConfirmationCalendarResourceBundle) map.get(visitDayName)).getNameText().c()).equals(cVar.d())) {
                    return list;
                }
                TicketSalesOrderConfirmationFragment ticketSalesOrderConfirmationFragment2 = TicketSalesOrderConfirmationFragment.this;
                Map map3 = map;
                VisitDayName visitDayName2 = VisitDayName.BLOCKED_OUT;
                return (ticketSalesOrderConfirmationFragment2.hasTextName(map3, visitDayName2) && ((String) ((OrderConfirmationCalendarResourceBundle) map.get(visitDayName2)).getNameText().c()).equals(cVar.d())) ? list2 : new ArrayList();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.disney.wdpro.support.calendar.a getCalendarCategoryAdapter(TieredTicketsCalendar tieredTicketsCalendar, Map<VisitDayName, OrderConfirmationCalendarResourceBundle> map) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = tieredTicketsCalendar.getDateToTicketTierNameMap().entrySet().iterator();
        if (it.hasNext()) {
            TieredTicketsCalendar.TieredTicketDate tieredTicketDate = (TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
            TieredTicketsCalendar.TieredTicketDate tieredTicketDate2 = tieredTicketDate;
            String id = ((VisitDayName) tieredTicketDate.getCalendarName().c()).getId();
            TieredTicketsCalendar.TieredTicketDate tieredTicketDate3 = tieredTicketDate2;
            while (it.hasNext()) {
                if (!id.equals(((VisitDayName) tieredTicketDate.getCalendarName().c()).getId())) {
                    addRangeByCategory(tieredTicketDate, tieredTicketDate3, arrayList, arrayList2);
                    tieredTicketDate = tieredTicketDate2;
                    tieredTicketDate3 = tieredTicketDate;
                } else if (((VisitDayName) tieredTicketDate3.getCalendarName().c()).getId().equals(id)) {
                    tieredTicketDate3 = tieredTicketDate2;
                }
                tieredTicketDate2 = (TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
                id = ((VisitDayName) tieredTicketDate2.getCalendarName().c()).getId();
                if (!it.hasNext()) {
                    addRangeByCategory(tieredTicketDate, tieredTicketDate3, arrayList, arrayList2);
                    addRangeByCategory(tieredTicketDate2, tieredTicketDate2, arrayList, arrayList2);
                }
            }
        }
        return calendarCategoryAdapter(map, arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<VisitDayName, OrderConfirmationCalendarResourceBundle> getDayLegends(PurchaseConfirmation purchaseConfirmation) {
        LinkedHashMap linkedHashMapX = q1.x();
        if (purchaseConfirmation.getCalendarNamesMap().d()) {
            for (Map.Entry entry : ((Map) purchaseConfirmation.getCalendarNamesMap().c()).entrySet()) {
                linkedHashMapX.put((VisitDayName) entry.getKey(), new OrderConfirmationCalendarResourceBundle((VisitDayName) entry.getKey(), (String) ((Name) entry.getValue()).getText().f(((Name) entry.getValue()).getHtml()).h()));
            }
        }
        return linkedHashMapX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasTextName(Map<VisitDayName, OrderConfirmationCalendarResourceBundle> map, VisitDayName visitDayName) {
        return map.get(visitDayName).getNameText().d();
    }

    protected Iterable<Pair<TicketOrderResponse.OrderItem, DisneyCalendarView>> createCollectionOfCalendarViews(final PurchaseConfirmation purchaseConfirmation) {
        return h1.t(purchaseConfirmation.getOrderItems(), new k<TicketOrderResponse.OrderItem, Pair<TicketOrderResponse.OrderItem, DisneyCalendarView>>() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment.1
            public Pair<TicketOrderResponse.OrderItem, DisneyCalendarView> apply(TicketOrderResponse.OrderItem orderItem) {
                String str = (String) orderItem.getCalendarId().h();
                if (!purchaseConfirmation.getTieredTicketCalendarMap().d()) {
                    return Pair.create(orderItem, null);
                }
                TieredTicketsCalendar tieredTicketsCalendar = (TieredTicketsCalendar) ((TieredTicketCalendarMap) purchaseConfirmation.getTieredTicketCalendarMap().c()).get(str);
                if (tieredTicketsCalendar == null) {
                    return Pair.create(orderItem, null);
                }
                Map dayLegends = TicketSalesOrderConfirmationFragment.this.getDayLegends(purchaseConfirmation);
                DisneyCalendarView disneyCalendarView = new DisneyCalendarView(TicketSalesOrderConfirmationFragment.this.getActivity(), (AttributeSet) null);
                disneyCalendarView.configure(new com.disney.wdpro.support.calendar.configurations.a.a().h(new n70.c.a().j((String) ((OrderConfirmationCalendarResourceBundle) dayLegends.get(VisitDayName.GOOD_TO_GO)).getNameText().c()).i()).g(new n70.c.a().j((String) ((OrderConfirmationCalendarResourceBundle) dayLegends.get(VisitDayName.BLOCKED_OUT)).getNameText().c()).i()).b(TicketSalesOrderConfirmationFragment.this.getLastDate(tieredTicketsCalendar.getDateToTicketTierNameMap())).e(tieredTicketsCalendar.getTimeZone()).a(TicketSalesOrderConfirmationFragment.this.getCalendarCategoryAdapter(tieredTicketsCalendar, dayLegends)).f());
                disneyCalendarView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                disneyCalendarView.setVisibility(0);
                return Pair.create(orderItem, disneyCalendarView);
            }
        });
    }

    public Calendar getLastDate(Map<Calendar, TieredTicketsCalendar.TieredTicketDate> map) {
        Iterator<Map.Entry<Calendar, TieredTicketsCalendar.TieredTicketDate>> it = map.entrySet().iterator();
        TieredTicketsCalendar.TieredTicketDate value = it.next().getValue();
        TieredTicketsCalendar.TieredTicketDate tieredTicketDate = value;
        while (it.hasNext()) {
            if (value.getDate().getTimeInMillis() >= tieredTicketDate.getDate().getTimeInMillis()) {
                tieredTicketDate = value;
                value = it.next().getValue();
            }
        }
        return value.getDate();
    }

    protected BaseConfirmationManagerFragment.OrderPlacedUiHelper getOrderPlacedHelper() {
        return new BaseConfirmationManagerFragment.OrderPlacedUiHelper() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment.3
            public void updateOrderPlacedUi(PurchaseConfirmation purchaseConfirmation) {
                if (purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED) {
                    TicketSalesOrderConfirmationFragment ticketSalesOrderConfirmationFragment = TicketSalesOrderConfirmationFragment.this;
                    ticketSalesOrderConfirmationFragment.updateOrderPlacedUiWithText(ticketSalesOrderConfirmationFragment.getString(R.string.ticket_sales_order_confirmation_placed_header), TicketSalesOrderConfirmationFragment.this.getString(R.string.ticket_sales_order_confirmation_placed_text, new Object[]{purchaseConfirmation.getConfirmationEmail()}));
                } else if (((SalesBaseFragment) TicketSalesOrderConfirmationFragment.this).productCategoryDetails.getProductCategoryType() == ProductCategoryType.MAX_PASS) {
                    TicketSalesOrderConfirmationFragment ticketSalesOrderConfirmationFragment2 = TicketSalesOrderConfirmationFragment.this;
                    ticketSalesOrderConfirmationFragment2.updateOrderPlacedUiWithText(ticketSalesOrderConfirmationFragment2.getString(R.string.ticket_sales_fast_pass_order_confirmation_pending_header), TicketSalesOrderConfirmationFragment.this.getString(R.string.ticket_sales_fast_pass_order_confirmation_pending_text));
                } else {
                    TicketSalesOrderConfirmationFragment ticketSalesOrderConfirmationFragment3 = TicketSalesOrderConfirmationFragment.this;
                    ticketSalesOrderConfirmationFragment3.updateOrderPlacedUiWithText(ticketSalesOrderConfirmationFragment3.getString(R.string.ticket_sales_order_confirmation_pending_header), TicketSalesOrderConfirmationFragment.this.getString(R.string.ticket_sales_order_confirmation_pending_text));
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (TicketSalesOrderConfirmationFragmentActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement TicketSalesOrderConfirmationFragmentActions");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.buyMoreTickets = bundle.getBoolean(SAVE_SHOW_PARTY_FILTER_SCREEN);
            this.sessionId = bundle.getString(SAVE_SESSION_ID);
        } else {
            this.buyMoreTickets = arguments.getBoolean(SAVE_SHOW_PARTY_FILTER_SCREEN);
            this.sessionId = arguments.getString(SAVE_SESSION_ID);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(SAVE_SESSION_ID, this.sessionId);
        bundle.putBoolean(SAVE_SHOW_PARTY_FILTER_SCREEN, this.buyMoreTickets);
    }

    protected abstract void renderCalendars(PurchaseConfirmation purchaseConfirmation);

    protected abstract void renderParkSpecificUi(PurchaseConfirmation purchaseConfirmation);

    protected final void renderRemainingUi(PurchaseConfirmation purchaseConfirmation) {
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.BOOKED) {
            renderCalendars(purchaseConfirmation);
        }
        renderParkSpecificUi(purchaseConfirmation);
    }

    protected abstract void updateOrderPlacedUiWithText(String str, String str2);
}
