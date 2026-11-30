package com.disney.wdpro.support.calendar;

import android.view.ViewGroup;
import com.disney.wdpro.support.calendar.internal.DayViewHolder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CalendarMonthCellViewAdapter<H extends DayViewHolder> {
    public abstract H createMonthCellViewHolder(ViewGroup parent, int viewType);
}
