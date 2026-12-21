package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.calendar.DisneyCalendarView$OnDateSelectedListener;
import com.disney.wdpro.support.util.ViewUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MonthModeRecyclerView extends PeekingRecyclerView {
    private SimpleDateFormat accessibleMonthFormatter;
    private MonthModeAdapter adapter;
    private MonthsViewAccessibilityDelegate monthsViewAccessibilityDelegate;
    private int position;
    private Runnable scrollToDateRunnable;

    public class SelectionManager {
    }

    public void setOnDateSelectedListener(DisneyCalendarView$OnDateSelectedListener onDateSelectedListener) {
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public /* bridge */ /* synthetic */ View findFocus() {
        return super.findFocus();
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, com.disney.wdpro.support.calendar.internal.PeekingLayoutParamsBuilder
    public /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams getMarginLayoutParams(int width, int height) {
        return super.getMarginLayoutParams(width, height);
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
        return R$dimen.calendar_month_peek;
    }

    public Calendar getFirstVisibleDate() {
        MonthCellRecyclerView monthCellRecyclerViewFindSelectedMonthCell = findSelectedMonthCell(findSelectedView());
        if (monthCellRecyclerViewFindSelectedMonthCell != null) {
            return monthCellRecyclerViewFindSelectedMonthCell.getFirstDayOfMonth();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onAttachedToWindow$0();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$onAttachedToWindow$0() {
        View viewFindSelectedView = findSelectedView();
        if (viewFindSelectedView == null) {
            viewFindSelectedView = getChildAt(0);
        }
        adjustComponentHeight(viewFindSelectedView, 0);
    }

    public void refreshSelection() {
        refreshSelection(null);
    }

    private void refreshSelection(Runnable callback) {
        View viewFindSelectedView = findSelectedView();
        if (viewFindSelectedView == null) {
            return;
        }
        getChildAdapterPosition(viewFindSelectedView);
        throw null;
    }

    private void adjustViewHeight(View view, int oldHeight, int newHeight) {
        view.getLayoutParams().height = newHeight;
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

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    private void scrollToPosition(int position, final Runnable callback) {
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$scrollToPosition$2(callback);
            }
        };
        this.scrollToDateRunnable = runnable;
        postDelayed(runnable, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollToPosition$2(Runnable runnable) {
        refreshSelection();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View findSelectedView() {
        return findChildViewUnder(getWidth() / 2, 0.0f);
    }

    public SimpleDateFormat getAccessibleMonthFormatter() {
        return this.accessibleMonthFormatter;
    }

    public boolean performScrollAction(int action) {
        if (action == R$id.action_next_month) {
            scrollToPosition(Math.min(getChildAdapterPosition(findSelectedView()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (action != R$id.action_previous_month) {
            return false;
        }
        scrollToPosition(Math.max(getChildAdapterPosition(findSelectedView()) - 1, 0));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initializeActions(AccessibilityNodeInfoCompat info) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R$id.action_previous_month, GlueTextUtilKt.asGlueText(getResources().getString(R$string.calendar_accessibility_previous_month)));
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R$id.action_next_month, GlueTextUtilKt.asGlueText(getResources().getString(R$string.calendar_accessibility_next_month)));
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

    public Calendar getSelectedDate() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MonthCellRecyclerView findSelectedMonthCell(View selectedView) {
        int childAdapterPosition = getChildAdapterPosition(selectedView);
        if (childAdapterPosition == -1 || !this.adapter.isItemMonthType(childAdapterPosition)) {
            return null;
        }
        return (MonthCellRecyclerView) selectedView;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public boolean isLastChild(View child) {
        return getChildAdapterPosition(child) == getAdapter().getItemCount() - 1;
    }
}
