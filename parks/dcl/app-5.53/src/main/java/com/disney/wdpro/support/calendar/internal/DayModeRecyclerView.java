package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
