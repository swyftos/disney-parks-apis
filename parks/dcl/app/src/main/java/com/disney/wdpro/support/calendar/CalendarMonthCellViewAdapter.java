package com.disney.wdpro.support.calendar;

import android.view.ViewGroup;
import com.disney.wdpro.support.calendar.internal.DayViewHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public abstract class CalendarMonthCellViewAdapter<H extends DayViewHolder> {
    public abstract H createMonthCellViewHolder(ViewGroup parent, int viewType);
}
