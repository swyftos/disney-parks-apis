package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.OnMonthChangeListener;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DayModeRecyclerView extends RecyclerView implements DayModeAdapter.DateSelectionHandler, DisneyCalendarView.CalendarModeSelectionHandler {
    public static final int SELECTION_SCROLL_DELAY = 500;
    private DayModeAdapter adapter;
    private Calendar firstVisibleDate;
    boolean isUpdateDateNeeded;
    private OnMonthChangeListener onMonthChangeListener;

    public DayModeRecyclerView(Context context) {
        super(context);
        this.isUpdateDateNeeded = false;
    }

    public DayModeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isUpdateDateNeeded = false;
    }

    public DayModeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isUpdateDateNeeded = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getFirstVisibleDate() {
        return this.firstVisibleDate;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getSelectedDate() {
        return this.adapter.getSelectedDate();
    }

    public void init(DayModeAdapter dayModeAdapter, OnMonthChangeListener onMonthChangeListener) {
        this.adapter = dayModeAdapter;
        this.onMonthChangeListener = onMonthChangeListener;
        dayModeAdapter.setDateSelectionHandler(this);
        setHasFixedSize(true);
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setAdapter(this.adapter);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.calendar.internal.DayModeRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    DayModeRecyclerView.this.isUpdateDateNeeded = false;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                DayModeRecyclerView dayModeRecyclerView = DayModeRecyclerView.this;
                if (dayModeRecyclerView.isUpdateDateNeeded) {
                    return;
                }
                dayModeRecyclerView.refreshSelection();
            }
        });
    }

    @Override // com.disney.wdpro.support.calendar.internal.DayModeAdapter.DateSelectionHandler
    public void onDayViewSelected(View view, Calendar calendar) {
        smoothScrollBy(view.getLeft(), 0);
        OnMonthChangeListener onMonthChangeListener = this.onMonthChangeListener;
        if (onMonthChangeListener != null) {
            onMonthChangeListener.onMonthChanged(calendar);
        }
    }

    public void refreshSelection() {
        Calendar calendarDate = ((DayModeAdapter.DayViewHolder) getChildViewHolder(findChildViewUnder(0.0f, 0.0f))).getCalendarDate();
        this.firstVisibleDate = calendarDate;
        this.onMonthChangeListener.onMonthChanged(calendarDate);
    }

    @Override // com.disney.wdpro.support.calendar.internal.DayModeAdapter.DateSelectionHandler, com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void scrollToDate(final Calendar calendar) {
        if (calendar != null) {
            final int iFindPositionForDate = ((DayModeAdapter) getAdapter()).findPositionForDate(calendar);
            scrollToPosition(iFindPositionForDate);
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.DayModeRecyclerView.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    View viewFindViewByPosition = DayModeRecyclerView.this.getLayoutManager().findViewByPosition(iFindPositionForDate);
                    if (viewFindViewByPosition != null) {
                        DayModeRecyclerView.this.onDayViewSelected(viewFindViewByPosition, calendar);
                        viewFindViewByPosition.sendAccessibilityEvent(8);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 500L);
        }
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void setSelectedDate(Calendar calendar, boolean z) {
        this.adapter.setSelectedDate(calendar, z);
        this.onMonthChangeListener.onMonthChanged(calendar);
    }

    public void setUpdateDateNeeded(boolean z) {
        this.isUpdateDateNeeded = z;
    }
}
