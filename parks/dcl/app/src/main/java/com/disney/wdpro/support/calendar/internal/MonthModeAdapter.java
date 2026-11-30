package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class MonthModeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final DateRange dateRange;
    private final Calendar focusedMonth;
    private final int itemCount;
    private final int monthCount;
    private final PeekingLayoutParamsBuilder peekingLayoutParamsBuilder;

    /* JADX INFO: renamed from: -$$Nest$fgetconfiguration, reason: not valid java name */
    static /* bridge */ /* synthetic */ CalendarConfiguration m3837$$Nest$fgetconfiguration(MonthModeAdapter monthModeAdapter) {
        monthModeAdapter.getClass();
        return null;
    }

    boolean isItemMonthType(int position) {
        return getItemViewType(position) >= 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == -1) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.peekingLayoutParamsBuilder.getMarginLayoutParams(parent.getWidth(), -1);
            CalendarMessageView calendarMessageView = new CalendarMessageView(parent.getContext());
            calendarMessageView.setLayoutParams(marginLayoutParams);
            return new MessageViewHolder(calendarMessageView);
        }
        new MonthCellRecyclerView(parent.getContext());
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder.getItemViewType() == -1) {
            throw null;
        }
        this.focusedMonth.setTime(this.dateRange.getStart().getTime());
        this.focusedMonth.add(2, position);
        ((MonthViewHolder) holder).stylize(position, this.monthCount, this.focusedMonth);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position < this.monthCount) {
            return position;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemCount;
    }

    private class MonthViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MonthModeAdapter this$0;

        public void stylize(int position, int itemCount, Calendar month) {
            MonthModeAdapter.m3837$$Nest$fgetconfiguration(this.this$0);
            throw null;
        }
    }

    private class MessageViewHolder extends RecyclerView.ViewHolder {
        private final CalendarMessageView calendarMessageView;

        MessageViewHolder(View itemView) {
            super(itemView);
            this.calendarMessageView = (CalendarMessageView) itemView;
        }
    }
}
