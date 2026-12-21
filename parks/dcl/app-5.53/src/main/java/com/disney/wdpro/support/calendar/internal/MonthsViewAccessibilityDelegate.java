package com.disney.wdpro.support.calendar.internal;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView] */
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        ?? r0 = (MonthModeRecyclerView) host;
        Object objFindSelectedView = r0.findSelectedView();
        if (objFindSelectedView != null) {
            int eventType = event.getEventType();
            if (eventType == 4096) {
                r0.refreshSelection();
            } else if (eventType == 32768) {
                r0.setContentDescription(r0.getAccessibleMonthFormatter().format(((MonthCellRecyclerView) objFindSelectedView).getFirstDayOfMonth().getTime()));
            }
            super.onInitializeAccessibilityEvent(host, event);
        }
    }
}
