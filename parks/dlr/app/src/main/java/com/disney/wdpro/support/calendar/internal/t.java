package com.disney.wdpro.support.calendar.internal;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.w;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
class t extends w {
    private boolean contentChanged;
    private MonthModeRecyclerView monthModeRecyclerView;

    t(MonthModeRecyclerView monthModeRecyclerView) {
        super(monthModeRecyclerView);
        this.contentChanged = false;
        this.monthModeRecyclerView = monthModeRecyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView] */
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        ?? r0 = (MonthModeRecyclerView) view;
        Object objY = r0.y();
        if (objY != null) {
            int eventType = accessibilityEvent.getEventType();
            if (eventType == 4096) {
                r0.H();
            } else if (eventType == 32768) {
                r0.setContentDescription(r0.getAccessibleMonthFormatter().format(((MonthCellRecyclerView) objY).getFirstDayOfMonth().getTime()));
            }
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        this.monthModeRecyclerView.h(jVar);
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        this.monthModeRecyclerView.d(i);
        return super.performAccessibilityAction(view, i, bundle);
    }
}
