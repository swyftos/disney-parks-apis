package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.VisitDayName;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.BlockoutCalendarModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n70.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class BlockoutCalendarPresenter extends BaseConfirmationPresenter {
    private BlockoutCalendarModuleView blockoutCalendarModuleView;
    private ExpressCheckoutModel expressCheckoutModel;
    private CommerceCheckoutResourceProvider resourceProvider;

    public BlockoutCalendarPresenter(Bus bus, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CommerceCheckoutDataManager commerceCheckoutDataManager, BlockoutCalendarModuleView blockoutCalendarModuleView) {
        super(bus);
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.blockoutCalendarModuleView = blockoutCalendarModuleView;
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
        blockoutCalendarModuleView.init(this, checkoutResourceManager);
    }

    private void addRangeByCategory(ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate, ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate2, List<e> list, List<e> list2) {
        if (tieredTicketDate.getCalendarName().equals(VisitDayName.GOOD_TO_GO)) {
            list.add(new e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        } else if (tieredTicketDate.getCalendarName().equals(VisitDayName.BLOCKED_OUT)) {
            list2.add(new e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        }
    }

    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter(final Map<VisitDayName, String> map, final List<e> list, final List<e> list2) {
        return new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.BlockoutCalendarPresenter.1
            public List<e> getDateRangeListForCategory(n70.c cVar) {
                BlockoutCalendarPresenter blockoutCalendarPresenter = BlockoutCalendarPresenter.this;
                Map map2 = map;
                VisitDayName visitDayName = VisitDayName.GOOD_TO_GO;
                if (blockoutCalendarPresenter.hasTextName(map2, visitDayName) && ((String) map.get(visitDayName)).equals(cVar.d())) {
                    return list;
                }
                BlockoutCalendarPresenter blockoutCalendarPresenter2 = BlockoutCalendarPresenter.this;
                Map map3 = map;
                VisitDayName visitDayName2 = VisitDayName.BLOCKED_OUT;
                return (blockoutCalendarPresenter2.hasTextName(map3, visitDayName2) && ((String) map.get(visitDayName2)).equals(cVar.d())) ? list2 : new ArrayList();
            }
        };
    }

    private com.disney.wdpro.support.calendar.a getCalendarCategoryAdapter(ExpressCheckoutModel.TieredTicketsCalendar tieredTicketsCalendar, Map<VisitDayName, String> map) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = tieredTicketsCalendar.getDateToTicketTierNameMap().entrySet().iterator();
        if (it.hasNext()) {
            ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate = (ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
            ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate2 = tieredTicketDate;
            VisitDayName calendarName = tieredTicketDate.getCalendarName();
            ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate3 = tieredTicketDate2;
            while (it.hasNext()) {
                if (!calendarName.equals(tieredTicketDate.getCalendarName())) {
                    addRangeByCategory(tieredTicketDate, tieredTicketDate3, arrayList, arrayList2);
                    tieredTicketDate = tieredTicketDate2;
                    tieredTicketDate3 = tieredTicketDate;
                } else if (tieredTicketDate3.getCalendarName().equals(calendarName)) {
                    tieredTicketDate3 = tieredTicketDate2;
                }
                tieredTicketDate2 = (ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
                calendarName = tieredTicketDate2.getCalendarName();
                if (!it.hasNext()) {
                    addRangeByCategory(tieredTicketDate, tieredTicketDate3, arrayList, arrayList2);
                    addRangeByCategory(tieredTicketDate2, tieredTicketDate2, arrayList, arrayList2);
                }
            }
        }
        return calendarCategoryAdapter(map, arrayList, arrayList2);
    }

    private Map<VisitDayName, String> getDayLegends(ExpressCheckoutModel expressCheckoutModel) {
        LinkedHashMap linkedHashMapX = q1.x();
        for (Map.Entry entry : expressCheckoutModel.getCalendarNameItems().entrySet()) {
            linkedHashMapX.put((VisitDayName) entry.getKey(), ((ExpressCheckoutModel.CalendarName) entry.getValue()).getText());
        }
        return linkedHashMapX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasTextName(Map<VisitDayName, String> map, VisitDayName visitDayName) {
        return !y.b(map.get(visitDayName));
    }

    protected com.disney.wdpro.support.calendar.configurations.a getBlockoutCalendarConfiguration(ExpressCheckoutModel expressCheckoutModel) {
        String calendarId = ((ExpressCheckoutModel.OrderItem) expressCheckoutModel.getOrderItems().get(0)).getCalendarId();
        if (calendarId.isEmpty() || expressCheckoutModel.getCalendarItems().isEmpty() || expressCheckoutModel.getCalendarItems().get(calendarId) == null) {
            return null;
        }
        ExpressCheckoutModel.TieredTicketsCalendar tieredTicketsCalendar = (ExpressCheckoutModel.TieredTicketsCalendar) expressCheckoutModel.getCalendarItems().get(calendarId);
        Map<VisitDayName, String> dayLegends = getDayLegends(expressCheckoutModel);
        return new com.disney.wdpro.support.calendar.configurations.a.a().h(new n70.c.a().j(dayLegends.get(VisitDayName.GOOD_TO_GO)).i()).g(new n70.c.a().j(dayLegends.get(VisitDayName.BLOCKED_OUT)).i()).b(getLastDate(tieredTicketsCalendar.getDateToTicketTierNameMap())).e(tieredTicketsCalendar.getTimeZone()).a(getCalendarCategoryAdapter(tieredTicketsCalendar, dayLegends)).f();
    }

    public Calendar getLastDate(Map<Calendar, ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate> map) {
        Iterator<Map.Entry<Calendar, ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate>> it = map.entrySet().iterator();
        ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate value = it.next().getValue();
        ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate = value;
        while (it.hasNext()) {
            if (value.getDate().getTimeInMillis() >= tieredTicketDate.getDate().getTimeInMillis()) {
                tieredTicketDate = value;
                value = it.next().getValue();
            }
        }
        return value.getDate();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.blockoutCalendarModuleView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        if (BookingStatus.BOOKED.equals(this.expressCheckoutModel.getBookingStatus())) {
            this.blockoutCalendarModuleView.setBlockoutCalendarHeader(this.resourceProvider.getUsabilityInfoHeader());
            com.disney.wdpro.support.calendar.configurations.a blockoutCalendarConfiguration = getBlockoutCalendarConfiguration(this.expressCheckoutModel);
            if (blockoutCalendarConfiguration != null) {
                this.blockoutCalendarModuleView.renderCalendars(blockoutCalendarConfiguration);
            }
        }
    }
}
