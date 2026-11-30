package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.anim.AnimationListenerAdapter;
import com.disney.wdpro.support.anim.ResizeHeightAnimation;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.OnMonthChangeListener;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.disney.wdpro.support.util.ViewUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MonthModeRecyclerView extends PeekingRecyclerView implements AccessibilityComponent, DisneyCalendarView.CalendarModeSelectionHandler, DisneyCalendarView.CalendarDaySelectorHandler {
    private static final int HEIGHT_ANIMATION_DURATION = 200;
    private static final int SCROLL_DURATION = 500;
    private SimpleDateFormat accessibleMonthFormatter;
    private MonthModeAdapter adapter;
    private CalendarConfiguration configuration;
    private MonthsViewAccessibilityDelegate monthsViewAccessibilityDelegate;
    private DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
    private OnMonthChangeListener onMonthChangeListener;
    private int position;
    private Runnable scrollToDateRunnable;
    private SelectionManager selectionManager;

    public interface LegendViewSelectionListener {
        void onLegendViewSelected(CalendarCategoryInformation calendarCategoryInformation);
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public /* bridge */ /* synthetic */ View findFocus() {
        return super.findFocus();
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, com.disney.wdpro.support.calendar.internal.PeekingLayoutParamsBuilder
    public /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams getMarginLayoutParams(int width, int height) {
        return super.getMarginLayoutParams(width, height);
    }

    public MonthModeRecyclerView(Context context) {
        this(context, null, 0);
    }

    public MonthModeRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MonthModeRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.position = -1;
        initialize();
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public int getPeekDimension() {
        return R.dimen.calendar_month_peek;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getFirstVisibleDate() {
        MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = findSelectedMonthCell(findSelectedView());
        if (monthCellRecyclerViewFindSelectedMonthCell != null) {
            return monthCellRecyclerViewFindSelectedMonthCell.getFirstDayOfMonth();
        }
        return null;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m41x34f0e4db();
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: lambda$onAttachedToWindow$0$com-disney-wdpro-support-calendar-internal-MonthModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m41x34f0e4db() {
        View viewFindSelectedView = findSelectedView();
        if (viewFindSelectedView == null) {
            viewFindSelectedView = getChildAt(0);
        }
        adjustComponentHeight(viewFindSelectedView, 0);
    }

    /* JADX INFO: renamed from: lambda$smoothAdjustComponentHeight$1$com-disney-wdpro-support-calendar-internal-MonthModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m44x57481b() {
        smoothAdjustComponentHeight(getChildAt(0), 0, null);
    }

    public void smoothAdjustComponentHeight() {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m44x57481b();
            }
        }, 500L);
    }

    public void refreshSelection() {
        refreshSelection(null);
    }

    private void refreshSelection(Runnable callback) {
        View viewFindSelectedView = findSelectedView();
        if (viewFindSelectedView != null) {
            int childAdapterPosition = getChildAdapterPosition(viewFindSelectedView);
            if (!this.configuration.isEndOfCalendarOn() || childAdapterPosition != this.adapter.getItemCount() - 1) {
                smoothAdjustComponentHeight(viewFindSelectedView, childAdapterPosition, callback);
            }
            this.onMonthChangeListener.onMonthChanged(getFirstVisibleDate());
        }
    }

    private void adjustViewHeight(View view, int oldHeight, int newHeight) {
        view.getLayoutParams().height = newHeight;
    }

    private Animation smoothAdjustViewHeight(View view, int oldHeight, int newHeight) {
        return new ResizeHeightAnimation(view, oldHeight, newHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void adjustComponentHeight(View child, int position) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int realHeight = ViewUtil.getRealHeight(child);
        if (measuredHeight == realHeight || getVisibility() != 0) {
            return;
        }
        adjustViewHeight((View) getParent(), measuredHeight, realHeight);
        adjustViewHeight(this, measuredHeight, realHeight);
        for (int i = position - 1; i <= position + 1; i++) {
            MonthModeAdapter monthModeAdapter = this.adapter;
            if (monthModeAdapter != null && i > -1 && i < monthModeAdapter.getItemCount() && (viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i)) != null) {
                adjustViewHeight(viewHolderFindViewHolderForAdapterPosition.itemView, measuredHeight, realHeight);
            }
        }
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void smoothAdjustComponentHeight(View child, int position, final Runnable callback) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int realHeight = ViewUtil.getRealHeight(child);
        if (measuredHeight == realHeight || getVisibility() != 0) {
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(smoothAdjustViewHeight((View) getParent(), measuredHeight, realHeight));
        animationSet.addAnimation(smoothAdjustViewHeight(this, measuredHeight, realHeight));
        for (int i = position - 1; i <= position + 1; i++) {
            MonthModeAdapter monthModeAdapter = this.adapter;
            if (monthModeAdapter != null && i > -1 && i < monthModeAdapter.getItemCount() && (viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i)) != null) {
                animationSet.addAnimation(smoothAdjustViewHeight(viewHolderFindViewHolderForAdapterPosition.itemView, measuredHeight, realHeight));
            }
        }
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.1
            @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MonthModeRecyclerView.this.requestLayout();
                Runnable runnable = callback;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        startAnimation(animationSet);
    }

    private void initialize() {
        setImportantForAccessibility(1);
        setFocusable(false);
        setVerticalScrollBarEnabled(false);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.2
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                if (newState == 0) {
                    MonthModeRecyclerView.this.refreshSelection();
                }
            }
        });
        this.monthsViewAccessibilityDelegate = new MonthsViewAccessibilityDelegate(this);
    }

    public boolean fling(int velocityX, int velocityY) {
        LinearLayoutManager layoutManager = getLayoutManager();
        int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.findFirstVisibleItemPosition());
        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        int width = (getWidth() - viewFindViewByPosition2.getWidth()) / 2;
        int width2 = ((getWidth() - viewFindViewByPosition.getWidth()) / 2) + viewFindViewByPosition.getWidth();
        int left = viewFindViewByPosition2.getLeft() - width;
        int right = width2 - viewFindViewByPosition.getRight();
        if (velocityX > 0) {
            smoothScrollBy(left, 0);
            return true;
        }
        smoothScrollBy(-right, 0);
        return true;
    }

    public void scrollToPosition(int position) {
        super.scrollToPosition(position);
        scrollToPosition(position, null);
    }

    public void smoothScrollToPosition(int position) {
        super.smoothScrollToPosition(position);
        scrollToPosition(position, null);
    }

    private void scrollToPosition(int position, final Runnable callback) {
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m42xede34396(callback);
            }
        };
        this.scrollToDateRunnable = runnable;
        postDelayed(runnable, 500L);
    }

    /* JADX INFO: renamed from: lambda$scrollToPosition$2$com-disney-wdpro-support-calendar-internal-MonthModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m42xede34396(Runnable runnable) {
        refreshSelection();
        if (runnable != null) {
            runnable.run();
        }
    }

    public View findSelectedView() {
        return findChildViewUnder(getWidth() / 2, 0.0f);
    }

    public MonthModeAdapter setUpAdapter(DateRange dateRange, OnMonthChangeListener onMonthChangeListener, CalendarConfiguration configuration, FrameLayout legendsContainer) {
        this.onMonthChangeListener = onMonthChangeListener;
        this.configuration = configuration;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(configuration.getAccessibleMonthFormatId()), configuration.getLocale());
        this.accessibleMonthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(configuration.getTimeZone());
        this.selectionManager = new SelectionManager();
        MonthModeAdapter monthModeAdapter = new MonthModeAdapter(dateRange, this.selectionManager, configuration, this);
        this.adapter = monthModeAdapter;
        setAdapter(monthModeAdapter);
        this.adapter.notifyDataSetChanged();
        onMonthChangeListener.onMonthChanged(dateRange.getStart());
        setAccessibilityDelegateCompat(this.monthsViewAccessibilityDelegate);
        if (configuration.getShowLegend()) {
            LegendView legendView = new LegendView(getContext(), configuration.getCalendarCategoryList(), configuration.getLegendStyle(), configuration.getLegendNote(), configuration.geMaxLegendsPerLine());
            legendsContainer.addView(legendView);
            this.selectionManager.setLegendViewSelectionListener(legendView);
        }
        return this.adapter;
    }

    public SimpleDateFormat getAccessibleMonthFormatter() {
        return this.accessibleMonthFormatter;
    }

    @Override // com.disney.wdpro.support.calendar.internal.AccessibilityComponent
    public boolean performScrollAction(int action) {
        if (action == R.id.action_next_month) {
            scrollToPosition(Math.min(getChildAdapterPosition(findSelectedView()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (action != R.id.action_previous_month) {
            return false;
        }
        scrollToPosition(Math.max(getChildAdapterPosition(findSelectedView()) - 1, 0));
        return true;
    }

    @Override // com.disney.wdpro.support.calendar.internal.AccessibilityComponent
    public boolean performSmoothScrollAction(int action) {
        if (action == R.id.action_next_month) {
            smoothScrollToPosition(Math.min(getChildAdapterPosition(findSelectedView()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (action != R.id.action_previous_month) {
            return false;
        }
        smoothScrollToPosition(Math.max(getChildAdapterPosition(findSelectedView()) - 1, 0));
        return true;
    }

    @Override // com.disney.wdpro.support.calendar.internal.AccessibilityComponent
    public void initializeActions(AccessibilityNodeInfoCompat info) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.action_previous_month, getResources().getString(R.string.calendar_accessibility_previous_month));
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.action_next_month, getResources().getString(R.string.calendar_accessibility_next_month));
        int childAdapterPosition = getChildAdapterPosition(findSelectedView());
        if (childAdapterPosition == 0) {
            if (info.getActionList().contains(accessibilityActionCompat)) {
                info.removeAction(accessibilityActionCompat);
            }
            info.addAction(accessibilityActionCompat2);
        } else if (childAdapterPosition == getAdapter().getItemCount() - 1) {
            if (info.getActionList().contains(accessibilityActionCompat2)) {
                info.removeAction(accessibilityActionCompat2);
            }
            info.addAction(accessibilityActionCompat);
        } else {
            info.addAction(accessibilityActionCompat);
            info.addAction(accessibilityActionCompat2);
        }
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getSelectedDate() {
        return this.selectionManager.getSelectedDate();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void scrollToDate(Calendar date) {
        if (date != null) {
            super.scrollToPosition(this.adapter.findMonthPosition(date));
            scrollToPosition(this.adapter.findMonthPosition(date), null);
        }
    }

    private void scrollToDate(Calendar date, Runnable callback) {
        int iFindMonthPosition = this.adapter.findMonthPosition(date);
        this.position = iFindMonthPosition;
        super.scrollToPosition(iFindMonthPosition);
        scrollToPosition(iFindMonthPosition, callback);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void setSelectedDate(final Calendar selectedDate, final boolean callOnDateSelectedListener) {
        if (selectedDate != null) {
            scrollToDate(selectedDate, new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m43xb51ebad5(selectedDate, callOnDateSelectedListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setSelectedDate$3$com-disney-wdpro-support-calendar-internal-MonthModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m43xb51ebad5(Calendar calendar, boolean z) {
        Object obj;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(this.position);
        if (viewHolderFindViewHolderForAdapterPosition == null || (obj = viewHolderFindViewHolderForAdapterPosition.itemView) == null || !this.adapter.isItemMonthType(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).setSelectDate(calendar, z);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarDaySelectorHandler
    public void markDateOnCalendar(final Calendar selectedDate) {
        if (selectedDate != null) {
            scrollToDate(selectedDate, new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m40xf4e70c6d(selectedDate);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$markDateOnCalendar$4$com-disney-wdpro-support-calendar-internal-MonthModeRecyclerView, reason: not valid java name */
    /* synthetic */ void m40xf4e70c6d(Calendar calendar) {
        Object obj;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(this.position);
        if (viewHolderFindViewHolderForAdapterPosition == null || (obj = viewHolderFindViewHolderForAdapterPosition.itemView) == null || !this.adapter.isItemMonthType(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).markDateOnCalendar(calendar);
    }

    public void updateStyles() {
        this.adapter.updateStyles();
        this.adapter.notifyDataSetChanged();
    }

    public void setOnDateSelectedListener(DisneyCalendarView.OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public MonthCellRecyclerView findSelectedMonthCell(View selectedView) {
        int childAdapterPosition = getChildAdapterPosition(selectedView);
        if (childAdapterPosition == -1 || !this.adapter.isItemMonthType(childAdapterPosition)) {
            return null;
        }
        return (MonthCellRecyclerView) selectedView;
    }

    public boolean isFirstChild(View child) {
        return getChildAdapterPosition(child) == 0;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public boolean isLastChild(View child) {
        return getChildAdapterPosition(child) == getAdapter().getItemCount() - 1;
    }

    public class SelectionManager {
        private LegendViewSelectionListener legendViewSelectionListener;
        private int oldPosition;
        private Calendar selectedDate;

        public SelectionManager() {
        }

        void setLegendViewSelectionListener(LegendViewSelectionListener legendViewSelectionListener) {
            this.legendViewSelectionListener = legendViewSelectionListener;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
        void selectDate(Calendar date, boolean callOnDateSelectedListener) {
            boolean zOnDateSelected;
            LegendViewSelectionListener legendViewSelectionListener;
            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
            monthModeRecyclerView.removeCallbacks(monthModeRecyclerView.scrollToDateRunnable);
            CalendarCategory calendarCategoryFindCalendarCategory = MonthModeRecyclerView.this.adapter.findCalendarCategory(date);
            CalendarCategoryInformation calendarCategoryInformation = calendarCategoryFindCalendarCategory != null ? calendarCategoryFindCalendarCategory.getCalendarCategoryInformation() : null;
            if (callOnDateSelectedListener) {
                zOnDateSelected = MonthModeRecyclerView.this.onDateSelectedListener != null ? MonthModeRecyclerView.this.onDateSelectedListener.onDateSelected(date, calendarCategoryInformation) : true;
                if (zOnDateSelected) {
                    this.selectedDate = date;
                    legendViewSelectionListener = this.legendViewSelectionListener;
                    if (legendViewSelectionListener != null) {
                        legendViewSelectionListener.onLegendViewSelected(calendarCategoryInformation);
                    }
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                    MonthModeRecyclerView monthModeRecyclerView2 = MonthModeRecyclerView.this;
                    int childAdapterPosition = monthModeRecyclerView2.getChildAdapterPosition(monthModeRecyclerView2.findSelectedView());
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(childAdapterPosition);
                    this.oldPosition = childAdapterPosition;
                }
            }
            MonthModeRecyclerView monthModeRecyclerView3 = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = monthModeRecyclerView3.findSelectedMonthCell(monthModeRecyclerView3.findSelectedView());
            if (monthCellRecyclerViewFindSelectedMonthCell != null) {
                monthCellRecyclerViewFindSelectedMonthCell.focusDayOfMonth(date.get(5), 500);
            }
            if (zOnDateSelected) {
                this.selectedDate = date;
                legendViewSelectionListener = this.legendViewSelectionListener;
                if (legendViewSelectionListener != null) {
                    legendViewSelectionListener.onLegendViewSelected(calendarCategoryInformation);
                }
                MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                MonthModeRecyclerView monthModeRecyclerView4 = MonthModeRecyclerView.this;
                int childAdapterPosition2 = monthModeRecyclerView4.getChildAdapterPosition(monthModeRecyclerView4.findSelectedView());
                MonthModeRecyclerView.this.adapter.notifyItemChanged(childAdapterPosition2);
                this.oldPosition = childAdapterPosition2;
            }
        }

        private void setFocusAtDayOfMonth(Calendar date) {
            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = monthModeRecyclerView.findSelectedMonthCell(monthModeRecyclerView.findSelectedView());
            if (monthCellRecyclerViewFindSelectedMonthCell != null) {
                monthCellRecyclerViewFindSelectedMonthCell.getAdapter().notifyDataSetChanged();
                monthCellRecyclerViewFindSelectedMonthCell.focusDayOfMonth(date.get(5), 500);
            }
        }

        void markDateOnCalendar(Calendar date) {
            this.selectedDate = date;
            setFocusAtDayOfMonth(date);
        }

        void clearSelection(boolean shouldNotifyDataSetChanged) {
            this.selectedDate = null;
            if (shouldNotifyDataSetChanged) {
                MonthModeRecyclerView.this.adapter.notifyDataSetChanged();
            }
            LegendViewSelectionListener legendViewSelectionListener = this.legendViewSelectionListener;
            if (legendViewSelectionListener != null) {
                legendViewSelectionListener.onLegendViewSelected(null);
            }
            if (MonthModeRecyclerView.this.onDateSelectedListener != null) {
                MonthModeRecyclerView.this.onDateSelectedListener.onSelectionCleared();
            }
        }

        Calendar getSelectedDate() {
            return this.selectedDate;
        }

        void onNonInteractiveDateClicked() {
            MonthModeRecyclerView.this.onDateSelectedListener.onNonSelectableDateTapped();
        }
    }
}
