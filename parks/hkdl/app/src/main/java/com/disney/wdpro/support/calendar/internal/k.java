package com.disney.wdpro.support.calendar.internal;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.w;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class k extends w {
    private boolean contentChanged;
    private MonthModeRecyclerView monthModeRecyclerView;

    k(MonthModeRecyclerView monthModeRecyclerView) {
        super(monthModeRecyclerView);
        this.contentChanged = false;
        this.monthModeRecyclerView = monthModeRecyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView] */
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        ?? r0 = (MonthModeRecyclerView) view;
        Object objT2 = r0.t2();
        if (objT2 != null) {
            int eventType = accessibilityEvent.getEventType();
            if (eventType == 4096) {
                r0.C2();
            } else if (eventType == 32768) {
                r0.setContentDescription(r0.getAccessibleMonthFormatter().format(((MonthCellRecyclerView) objT2).getFirstDayOfMonth().getTime()));
            }
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        this.monthModeRecyclerView.b(jVar);
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        this.monthModeRecyclerView.f(i);
        return super.performAccessibilityAction(view, i, bundle);
    }
}
