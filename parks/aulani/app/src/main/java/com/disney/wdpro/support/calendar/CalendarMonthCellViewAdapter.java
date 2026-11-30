package com.disney.wdpro.support.calendar;

import android.view.ViewGroup;
import com.disney.wdpro.support.calendar.internal.DayViewHolder;
import com.disney.wdpro.support.calendar.internal.MonthCellViewStyle;
import java.util.Calendar;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class CalendarMonthCellViewAdapter<H extends DayViewHolder> {
    private DataObserver dataObserver;

    public abstract H createMonthCellViewHolder(ViewGroup parent, int viewType);

    public abstract void onBindViewHolder(H holder, Calendar date, boolean isSelectedDay, MonthCellViewStyle style);

    public void bindDataObserver(DataObserver dataObserver) {
        this.dataObserver = dataObserver;
    }

    public final void notifyDataSetChanged() {
        DataObserver dataObserver = this.dataObserver;
        if (dataObserver != null) {
            dataObserver.onDataSetChange();
        }
    }
}
