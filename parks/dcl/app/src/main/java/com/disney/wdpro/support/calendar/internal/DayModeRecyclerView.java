package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class DayModeRecyclerView extends RecyclerView implements DayModeAdapter.DateSelectionHandler {
    private DayModeAdapter adapter;
    private Calendar firstVisibleDate;
    private boolean initialAccessibilityFocusSelectedDate;

    public DayModeRecyclerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    @Override // com.disney.wdpro.support.calendar.internal.DayModeAdapter.DateSelectionHandler
    public void onDayViewSelected(View dayView) {
        smoothScrollBy(dayView.getLeft(), 0);
    }

    public Calendar getSelectedDate() {
        return this.adapter.getSelectedDate();
    }

    public Calendar getFirstVisibleDate() {
        return this.firstVisibleDate;
    }
}
