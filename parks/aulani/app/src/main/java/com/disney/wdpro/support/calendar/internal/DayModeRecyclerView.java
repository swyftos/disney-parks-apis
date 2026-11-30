package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.OnMonthChangeListener;
import java.util.Calendar;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DayModeRecyclerView extends RecyclerView implements DayModeAdapter.DateSelectionHandler, DisneyCalendarView.CalendarModeSelectionHandler, DisneyCalendarView.CalendarDaySelectorHandler {
    public static final int SELECTION_SCROLL_DELAY = 500;
    private DayModeAdapter adapter;
    private Calendar firstVisibleDate;
    private boolean initialAccessibilityFocusSelectedDate;
    private OnMonthChangeListener onMonthChangeListener;

    public DayModeRecyclerView(Context context) {
        super(context);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    public DayModeRecyclerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    public DayModeRecyclerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    public void init(DayModeAdapter dayModeAdapter, final OnMonthChangeListener onMonthChangeListener) {
        this.adapter = dayModeAdapter;
        this.onMonthChangeListener = onMonthChangeListener;
        dayModeAdapter.setDateSelectionHandler(this);
        setHasFixedSize(true);
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setAdapter(this.adapter);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.calendar.internal.DayModeRecyclerView.1
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                DayModeRecyclerView.this.refreshSelection();
            }
        });
    }

    @Override // com.disney.wdpro.support.calendar.internal.DayModeAdapter.DateSelectionHandler
    public void onDayViewSelected(View dayView) {
        smoothScrollBy(dayView.getLeft(), 0);
    }

    @Override // com.disney.wdpro.support.calendar.internal.DayModeAdapter.DateSelectionHandler, com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void scrollToDate(Calendar date) {
        if (date != null) {
            final int iFindPositionForDate = ((DayModeAdapter) getAdapter()).findPositionForDate(date);
            scrollToPosition(iFindPositionForDate);
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.DayModeRecyclerView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m36x5d00c4f(iFindPositionForDate);
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: lambda$scrollToDate$0$com-disney-wdpro-support-calendar-internal-DayModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m36x5d00c4f(int i) {
        View viewFindViewByPosition = getLayoutManager().findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            onDayViewSelected(viewFindViewByPosition);
            if (this.initialAccessibilityFocusSelectedDate) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            }
            this.initialAccessibilityFocusSelectedDate = true;
        }
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getSelectedDate() {
        return this.adapter.getSelectedDate();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void setSelectedDate(Calendar selectedDate, boolean callOnDateSelectedListener) {
        this.adapter.setSelectedDate(selectedDate, callOnDateSelectedListener);
        this.onMonthChangeListener.onMonthChanged(selectedDate);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarDaySelectorHandler
    public void markDateOnCalendar(Calendar selectedDate) {
        setSelectedDate(selectedDate, true);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getFirstVisibleDate() {
        return this.firstVisibleDate;
    }

    public void refreshSelection() {
        DayModeAdapter.DayViewHolder dayViewHolder = (DayModeAdapter.DayViewHolder) getChildViewHolder(findChildViewUnder(0.0f, 0.0f));
        Calendar calendarDate = dayViewHolder.getCalendarDate();
        this.firstVisibleDate = calendarDate;
        if (calendarDate.get(5) == this.firstVisibleDate.getActualMaximum(5)) {
            Rect rect = new Rect();
            dayViewHolder.itemView.getGlobalVisibleRect(rect);
            if (rect.width() <= dayViewHolder.itemView.getWidth() / 2) {
                this.firstVisibleDate.add(5, 1);
            }
        }
        this.onMonthChangeListener.onMonthChanged(this.firstVisibleDate);
    }
}
