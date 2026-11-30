package com.disney.wdpro.support.calendar.internal;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class MonthsViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
    private boolean contentChanged;
    private MonthModeRecyclerView monthModeRecyclerView;

    MonthsViewAccessibilityDelegate(MonthModeRecyclerView recyclerView) {
        super(recyclerView);
        this.contentChanged = false;
        this.monthModeRecyclerView = recyclerView;
    }

    public boolean performAccessibilityAction(View host, int action, Bundle args) {
        this.monthModeRecyclerView.performScrollAction(action);
        return super.performAccessibilityAction(host, action, args);
    }

    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        super.onInitializeAccessibilityNodeInfo(host, info);
        this.monthModeRecyclerView.initializeActions(info);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        MonthModeRecyclerView monthModeRecyclerView = (MonthModeRecyclerView) host;
        Object objFindSelectedView = monthModeRecyclerView.findSelectedView();
        if (objFindSelectedView != null) {
            int eventType = event.getEventType();
            if (eventType == 4096) {
                monthModeRecyclerView.refreshSelection();
            } else if (eventType == 32768) {
                monthModeRecyclerView.setContentDescription(monthModeRecyclerView.getAccessibleMonthFormatter().format(((MonthCellRecyclerView) objFindSelectedView).getFirstDayOfMonth().getTime()));
            }
            super.onInitializeAccessibilityEvent(host, event);
        }
    }
}
