package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes28.dex */
public interface CalendarDelegate {
    void clearCurrentCalendar();

    String dateCurrentCalendarFormat();

    String dateCurrentMonthFormat();

    String dateFormat(Date date);

    String dateMonthFormat(Date date);

    List<CalendarDate> getCalendarDatesForNumberOfDays(int i);

    TreeMap<Date, CalendarDate> getCalendarDatesMapForNumberOfDays(int i);

    int getCalendarWindow();

    Calendar getCurrentCalendar();

    ProductPricing getCurrentCalendarProductPricing(CalendarItem calendarItem, AgeGroup ageGroup);

    Calendar getCurrentVisibleMonth();

    Calendar getMaxCalendarDate();

    List<PartyMixItem> getPartyMixItems(CalendarParams calendarParams);

    String getProductInstanceId(AgeGroup ageGroup, CalendarDate calendarDate);

    Date getProductSpecificEndDateFromCalendar(String str, int i);

    CalendarDate getStartCalendarDate(int i);

    String getStringCurrentCalendar();

    String getValidDateTextCalendar(DayItem dayItem, String str);

    void init(SellableProduct sellableProduct, boolean z);

    boolean isContentMissing();

    void loadMonthData(CalendarParams calendarParams, CalendarDelegateImpl.ChangeMonthListener changeMonthListener);

    void onCalendarDateSelected(Calendar calendar, CalendarDelegateImpl.ScreenListener screenListener);

    void setupCalendar(CalendarParams calendarParams, CalendarDelegateImpl.SetupCalendarListener setupCalendarListener);

    void setupSelectedTicket(CalendarParams calendarParams, CalendarDelegateImpl.SelectedTicketListener selectedTicketListener, DisneyThemePark disneyThemePark, ProductInfoHelper productInfoHelper);

    List<PartyMixItem> updatePartyMixItems(CalendarParams calendarParams);
}
