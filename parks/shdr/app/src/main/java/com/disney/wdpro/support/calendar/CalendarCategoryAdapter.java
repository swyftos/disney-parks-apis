package com.disney.wdpro.support.calendar;

import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class CalendarCategoryAdapter {
    private DataObserver dataObserver;

    interface DataObserver {
        void onDataSetChange();
    }

    void bindDataObserver(DataObserver dataObserver) {
        this.dataObserver = dataObserver;
    }

    public abstract List<DateRange> getDateRangeListForCategory(CalendarCategoryInformation calendarCategoryInformation);

    public final void notifyDataSetChanged() {
        DataObserver dataObserver = this.dataObserver;
        if (dataObserver != null) {
            dataObserver.onDataSetChange();
        }
    }
}
