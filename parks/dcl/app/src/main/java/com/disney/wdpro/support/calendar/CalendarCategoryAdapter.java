package com.disney.wdpro.support.calendar;

import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CalendarCategoryAdapter {
    public abstract List<DateRange> getDateRangeListForCategory(CalendarCategoryInformation calendarCategoryInformation);
}
