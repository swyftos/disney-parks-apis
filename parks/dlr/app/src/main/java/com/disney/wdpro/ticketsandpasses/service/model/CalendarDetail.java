package com.disney.wdpro.ticketsandpasses.service.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CalendarDetail implements Serializable {
    private final List<CalendarDates> dates;
    private final String timeZone;

    public CalendarDetail(String str, List<CalendarDates> list) {
        this.timeZone = str;
        this.dates = list;
    }

    public List<CalendarDates> getDates() {
        return this.dates;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public CalendarDetail(List<CalendarDates> list) {
        this.dates = list;
        this.timeZone = "";
    }
}
