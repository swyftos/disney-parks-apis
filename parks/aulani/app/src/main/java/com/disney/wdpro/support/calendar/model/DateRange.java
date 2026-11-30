package com.disney.wdpro.support.calendar.model;

import java.util.Calendar;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DateRange {
    private final Calendar end;
    private final Calendar start;

    public DateRange(Calendar start, Calendar end) {
        this.start = start;
        this.end = end;
    }

    public Calendar getStart() {
        return this.start;
    }

    public Calendar getEnd() {
        return this.end;
    }
}
