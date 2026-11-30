package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes28.dex */
public interface CalendarInteractor {
    public static final int WINDOW_ONE_MONTH = 0;
    public static final int WINDOW_TWO_MONTH = 1;

    public static class PriceCalendarResponseEvent extends t<Void> {
        private Calendar endDate;
        private int numOfDays;
        private Calendar startDate;

        public Calendar getEndDate() {
            return this.endDate;
        }

        public int getNumOfDays() {
            return this.numOfDays;
        }

        public Calendar getStartDate() {
            return this.startDate;
        }

        public void setEndDate(Calendar calendar) {
            this.endDate = calendar;
        }

        public void setNumOfDays(int i) {
            this.numOfDays = i;
        }

        public void setStartDate(Calendar calendar) {
            this.startDate = calendar;
        }
    }

    @UIEvent
    PriceCalendarResponseEvent fetchPriceCalendarData(int i, String str, Calendar calendar, Calendar calendar2, boolean z);

    @UIEvent
    PriceCalendarResponseEvent fetchPriceCalendarData(String str, boolean z);

    List<CalendarDate> getCalendarDatesForNumberOfDays(int i);

    TreeMap<Date, CalendarDate> getCalendarDatesMapForNumberOfDays(int i);

    int getCalendarWindow(Calendar calendar);

    int getCalendarWindowMod(Date date, Calendar calendar);

    Calendar getEndDateCalendar(Calendar calendar, int i);

    Calendar getEndDateCalendar(Calendar calendar, int i, Calendar calendar2);

    Calendar getMaxCalendarDate();

    Calendar getNextMonth(Calendar calendar);

    Calendar getPreviousMonth(Calendar calendar);

    String getProductSpecificEndDateFromCalendar(String str, CalendarDate calendarDate);

    String getProductSpecificStartDateFromCalendar(String str, CalendarDate calendarDate);

    Calendar getStartDateCalendar(Calendar calendar, int i);

    CalendarDate getStartDateInCalendarList(Calendar calendar, int i);

    void init();

    void init(SellableProduct sellableProduct, boolean z);

    boolean isContentMissing();
}
