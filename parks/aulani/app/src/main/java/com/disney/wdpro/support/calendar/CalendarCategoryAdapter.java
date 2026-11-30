package com.disney.wdpro.support.calendar;

import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class CalendarCategoryAdapter {
    private DataObserver dataObserver;

    public abstract List<DateRange> getDateRangeListForCategory(CalendarCategoryInformation calendarCategoryInformation);

    void bindDataObserver(DataObserver dataObserver) {
        this.dataObserver = dataObserver;
    }

    public final void notifyDataSetChanged() {
        DataObserver dataObserver = this.dataObserver;
        if (dataObserver != null) {
            dataObserver.onDataSetChange();
        }
    }
}
