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
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MonthModeRecyclerView extends PeekingRecyclerView implements AccessibilityComponent, DisneyCalendarView.CalendarModeSelectionHandler {
    private static final int FIRST_DAY_OF_MONTH = 1;
    private static final int HEIGHT_ANIMATION_DURATION = 200;
    private static final int SCROLL_DURATION = 100;
    private AccessibilityUtil accessibilityUtil;
    private SimpleDateFormat accessibleMonthFormatter;
    private MonthModeAdapter adapter;
    private CalendarConfiguration configuration;
    private boolean forceAccessibilityFocus;
    private MonthsViewAccessibilityDelegate monthsViewAccessibilityDelegate;
    private DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
    private OnMonthChangeListener onMonthChangeListener;
    private int position;
    private SelectionManager selectionManager;

    public interface LegendViewSelectionListener {
        void onLegendViewSelected(CalendarCategoryInformation calendarCategoryInformation);
    }

    public class SelectionManager {
        private LegendViewSelectionListener legendViewSelectionListener;
        private Calendar selectedDate;

        public SelectionManager() {
        }

        void clearSelection(boolean z) {
            this.selectedDate = null;
            if (z) {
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

        /* JADX WARN: Code duplicated, block: B:15:0x0040  */
        /* JADX WARN: Code duplicated, block: B:17:0x0046  */
        /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
        void selectDate(Calendar calendar, boolean z) {
            boolean zOnDateSelected;
            LegendViewSelectionListener legendViewSelectionListener;
            CalendarCategory calendarCategoryFindCalendarCategory = MonthModeRecyclerView.this.adapter.findCalendarCategory(calendar);
            CalendarCategoryInformation calendarCategoryInformation = calendarCategoryFindCalendarCategory != null ? calendarCategoryFindCalendarCategory.getCalendarCategoryInformation() : null;
            if (z) {
                zOnDateSelected = MonthModeRecyclerView.this.onDateSelectedListener != null ? MonthModeRecyclerView.this.onDateSelectedListener.onDateSelected(calendar, calendarCategoryInformation) : true;
                if (zOnDateSelected) {
                    this.selectedDate = calendar;
                    legendViewSelectionListener = this.legendViewSelectionListener;
                    if (legendViewSelectionListener != null) {
                        legendViewSelectionListener.onLegendViewSelected(calendarCategoryInformation);
                    }
                    MonthModeRecyclerView.this.adapter.notifyDataSetChanged();
                }
            }
            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = monthModeRecyclerView.findSelectedMonthCell(monthModeRecyclerView.findSelectedView());
            if (monthCellRecyclerViewFindSelectedMonthCell != null) {
                monthCellRecyclerViewFindSelectedMonthCell.focusDayOfMonth(calendar.get(5), 100);
            }
            if (zOnDateSelected) {
                this.selectedDate = calendar;
                legendViewSelectionListener = this.legendViewSelectionListener;
                if (legendViewSelectionListener != null) {
                    legendViewSelectionListener.onLegendViewSelected(calendarCategoryInformation);
                }
                MonthModeRecyclerView.this.adapter.notifyDataSetChanged();
            }
        }

        void setLegendViewSelectionListener(LegendViewSelectionListener legendViewSelectionListener) {
            this.legendViewSelectionListener = legendViewSelectionListener;
        }
    }

    public MonthModeRecyclerView(Context context) {
        this(context, null, 0);
    }

    public MonthModeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MonthModeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.forceAccessibilityFocus = false;
        this.position = -1;
        initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustComponentHeight(View view, int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int realHeight = ViewUtil.getRealHeight(view);
        adjustViewHeight((View) getParent(), measuredHeight, realHeight);
        adjustViewHeight(this, measuredHeight, realHeight);
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            MonthModeAdapter monthModeAdapter = this.adapter;
            if (monthModeAdapter != null && i2 > -1 && i2 < monthModeAdapter.getItemCount() && (viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i2)) != null) {
                adjustViewHeight(viewHolderFindViewHolderForAdapterPosition.itemView, measuredHeight, realHeight);
            }
        }
        requestLayout();
    }

    private void adjustViewHeight(View view, int i, int i2) {
        view.getLayoutParams().height = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MonthCellRecyclerView findSelectedMonthCell(View view) {
        int childAdapterPosition = getChildAdapterPosition(view);
        if (childAdapterPosition == -1 || !this.adapter.isItemMonthType(childAdapterPosition)) {
            return null;
        }
        return (MonthCellRecyclerView) view;
    }

    private void initialize() {
        setImportantForAccessibility(1);
        setFocusable(false);
        setVerticalScrollBarEnabled(false);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    MonthModeRecyclerView.this.refreshSelection();
                }
            }
        });
        this.accessibilityUtil = AccessibilityUtil.getInstance(getContext());
        this.monthsViewAccessibilityDelegate = new MonthsViewAccessibilityDelegate(this);
    }

    private void refreshSelection(Runnable runnable) {
        View viewFindSelectedView = findSelectedView();
        if (viewFindSelectedView != null) {
            int childAdapterPosition = getChildAdapterPosition(viewFindSelectedView);
            if (!this.configuration.isEndOfCalendarOn() || childAdapterPosition != this.adapter.getItemCount() - 1) {
                smoothAdjustComponentHeight(viewFindSelectedView, childAdapterPosition, runnable);
            }
            MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = findSelectedMonthCell(viewFindSelectedView);
            if (monthCellRecyclerViewFindSelectedMonthCell != null) {
                this.onMonthChangeListener.onMonthChanged(getFirstVisibleDate());
                if (this.forceAccessibilityFocus) {
                    monthCellRecyclerViewFindSelectedMonthCell.focusDayOfMonth(childAdapterPosition == 0 ? Calendar.getInstance().get(5) : 1, 100);
                }
            }
        }
    }

    private void scrollToDate(Calendar calendar, Runnable runnable) {
        int iFindMonthPosition = this.adapter.findMonthPosition(calendar);
        this.position = iFindMonthPosition;
        scrollToPosition(iFindMonthPosition, runnable);
    }

    private void scrollToPosition(int i, final Runnable runnable) {
        super.scrollToPosition(i);
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MonthModeRecyclerView.this.refreshSelection();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 100L);
    }

    private void smoothAdjustComponentHeight(View view, int i, final Runnable runnable) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int realHeight = ViewUtil.getRealHeight(view);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(smoothAdjustViewHeight((View) getParent(), measuredHeight, realHeight));
        animationSet.addAnimation(smoothAdjustViewHeight(this, measuredHeight, realHeight));
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            MonthModeAdapter monthModeAdapter = this.adapter;
            if (monthModeAdapter != null && i2 > -1 && i2 < monthModeAdapter.getItemCount() && (viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i2)) != null) {
                animationSet.addAnimation(smoothAdjustViewHeight(viewHolderFindViewHolderForAdapterPosition.itemView, measuredHeight, realHeight));
            }
        }
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new AnimationListenerAdapter() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.2
            @Override // com.disney.wdpro.support.anim.AnimationListenerAdapter, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MonthModeRecyclerView.this.requestLayout();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        startAnimation(animationSet);
    }

    private Animation smoothAdjustViewHeight(View view, int i, int i2) {
        return new ResizeHeightAnimation(view, i, i2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ View findFocus() {
        return super.findFocus();
    }

    public View findSelectedView() {
        return findChildViewUnder(getWidth() / 2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.findFirstVisibleItemPosition());
        View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        int width = (getWidth() - viewFindViewByPosition2.getWidth()) / 2;
        int width2 = ((getWidth() - viewFindViewByPosition.getWidth()) / 2) + viewFindViewByPosition.getWidth();
        int left = viewFindViewByPosition2.getLeft() - width;
        int right = width2 - viewFindViewByPosition.getRight();
        if (i > 0) {
            this.forceAccessibilityFocus = false;
            smoothScrollBy(left, 0);
            return true;
        }
        this.forceAccessibilityFocus = this.accessibilityUtil.isVoiceOverEnabled();
        smoothScrollBy(-right, 0);
        return true;
    }

    public SimpleDateFormat getAccessibleMonthFormatter() {
        return this.accessibleMonthFormatter;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getFirstVisibleDate() {
        MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = findSelectedMonthCell(findSelectedView());
        if (monthCellRecyclerViewFindSelectedMonthCell != null) {
            return monthCellRecyclerViewFindSelectedMonthCell.getFirstDayOfMonth();
        }
        return null;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, com.disney.wdpro.support.calendar.internal.PeekingLayoutParamsBuilder
    public /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams getMarginLayoutParams(int i, int i2) {
        return super.getMarginLayoutParams(i, i2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public int getPeekDimension() {
        return R.dimen.calendar_month_peek;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public Calendar getSelectedDate() {
        return this.selectionManager.getSelectedDate();
    }

    @Override // com.disney.wdpro.support.calendar.internal.AccessibilityComponent
    public void initializeActions(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.action_previous_month, getResources().getString(R.string.calendar_accessibility_previous_month));
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.action_next_month, getResources().getString(R.string.calendar_accessibility_next_month));
        int childAdapterPosition = getChildAdapterPosition(findSelectedView());
        if (childAdapterPosition == 0) {
            if (accessibilityNodeInfoCompat.getActionList().contains(accessibilityActionCompat)) {
                accessibilityNodeInfoCompat.removeAction(accessibilityActionCompat);
            }
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat2);
        } else if (childAdapterPosition != getAdapter().getItemCount() - 1) {
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat2);
        } else {
            if (accessibilityNodeInfoCompat.getActionList().contains(accessibilityActionCompat2)) {
                accessibilityNodeInfoCompat.removeAction(accessibilityActionCompat2);
            }
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
                monthModeRecyclerView.adjustComponentHeight(monthModeRecyclerView.getChildAt(0), 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 100L);
    }

    @Override // com.disney.wdpro.support.calendar.internal.AccessibilityComponent
    public boolean performScrollAction(int i) {
        if (i == R.id.action_next_month) {
            scrollToPosition(Math.min(getChildAdapterPosition(findSelectedView()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (i != R.id.action_previous_month) {
            return false;
        }
        scrollToPosition(Math.max(getChildAdapterPosition(findSelectedView()) - 1, 0));
        return true;
    }

    public void refreshSelection() {
        refreshSelection(null);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void scrollToDate(Calendar calendar) {
        if (calendar != null) {
            scrollToPosition(this.adapter.findMonthPosition(calendar), null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        scrollToPosition(i, null);
    }

    public void setOnDateSelectedListener(DisneyCalendarView.OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.CalendarModeSelectionHandler
    public void setSelectedDate(final Calendar calendar, final boolean z) {
        if (calendar != null) {
            scrollToDate(calendar, new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    MonthModeRecyclerView.this.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.5.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            View view;
                            NBSRunnableInstrumentation.preRunMethod(this);
                            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = monthModeRecyclerView.findViewHolderForAdapterPosition(monthModeRecyclerView.position);
                            if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && MonthModeRecyclerView.this.adapter.isItemMonthType(MonthModeRecyclerView.this.position)) {
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                ((MonthCellRecyclerView) view).setSelectDate(calendar, z);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, 100L);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public MonthModeAdapter setUpAdapter(DateRange dateRange, OnMonthChangeListener onMonthChangeListener, CalendarConfiguration calendarConfiguration, FrameLayout frameLayout) {
        this.onMonthChangeListener = onMonthChangeListener;
        this.configuration = calendarConfiguration;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(calendarConfiguration.getAccessibleMonthFormatId()), calendarConfiguration.getLocale());
        this.accessibleMonthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(calendarConfiguration.getTimeZone());
        SelectionManager selectionManager = new SelectionManager();
        this.selectionManager = selectionManager;
        MonthModeAdapter monthModeAdapter = new MonthModeAdapter(dateRange, selectionManager, calendarConfiguration, this);
        this.adapter = monthModeAdapter;
        setAdapter(monthModeAdapter);
        this.adapter.notifyDataSetChanged();
        onMonthChangeListener.onMonthChanged(dateRange.getStart());
        setAccessibilityDelegateCompat(this.monthsViewAccessibilityDelegate);
        if (calendarConfiguration.getShowLegend()) {
            LegendView legendView = new LegendView(getContext(), calendarConfiguration.getCalendarCategoryList(), calendarConfiguration.getLegendStyle(), calendarConfiguration.getLegendNote());
            frameLayout.addView(legendView);
            this.selectionManager.setLegendViewSelectionListener(legendView);
        }
        return this.adapter;
    }

    public void updateStyles() {
        this.adapter.updateStyles();
        this.adapter.notifyDataSetChanged();
    }
}
