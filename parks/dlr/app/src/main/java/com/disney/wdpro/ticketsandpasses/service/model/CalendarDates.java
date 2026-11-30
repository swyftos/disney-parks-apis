package com.disney.wdpro.ticketsandpasses.service.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CalendarDates implements Serializable {
    private final String calendarName;
    private final String date;
    private final String tier;

    public CalendarDates(String str, String str2, String str3) {
        this.date = str;
        this.tier = str2;
        this.calendarName = str3;
    }

    public String getCalendarName() {
        return this.calendarName;
    }

    public String getDate() {
        return this.date;
    }

    public String getTier() {
        return this.tier;
    }

    public CalendarDates(String str, String str2) {
        this.date = str;
        this.tier = "";
        this.calendarName = str2;
    }
}
