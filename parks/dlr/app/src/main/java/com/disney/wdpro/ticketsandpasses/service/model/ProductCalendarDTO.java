package com.disney.wdpro.ticketsandpasses.service.model;

import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductCalendarDTO {
    public TicketProductCalendarDTO calendar;

    public static class CalendarDate {
        public String calendarName;
        public Date date;
        public String tier;
    }

    public static class CalendarName {
        public String text;
    }

    public static class TicketProductCalendarDTO {
        public Map<String, CalendarName> calendarNames;
        public List<CalendarDate> dates;
        public String timeZone;
    }
}
