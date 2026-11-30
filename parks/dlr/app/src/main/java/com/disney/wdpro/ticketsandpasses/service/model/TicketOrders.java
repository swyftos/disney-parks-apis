package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketOrders {
    private p<List<String>> calendarIds;
    private p<Map<String, CalendarNameDetail>> calendarNames;
    private p<Map<String, CalendarDetail>> calendars;
    private final String swid;

    @SerializedName("entries")
    private final List<TicketOrder> ticketOrderList;

    public TicketOrders(List<TicketOrder> list, List<String> list2, Map<String, CalendarDetail> map, Map<String, CalendarNameDetail> map2, String str) {
        this.ticketOrderList = list;
        this.calendarIds = p.b(list2);
        this.calendars = p.b(map);
        this.calendarNames = p.b(map2);
        this.swid = str;
    }

    public p<List<String>> getCalendarIds() {
        return this.calendarIds;
    }

    public p<Map<String, CalendarNameDetail>> getCalendarNames() {
        return this.calendarNames;
    }

    public p<Map<String, CalendarDetail>> getCalendars() {
        return this.calendars;
    }

    public String getSwid() {
        return this.swid;
    }

    public List<TicketOrder> getTicketOrders() {
        return this.ticketOrderList;
    }
}
