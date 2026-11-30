package com.disney.wdpro.support.calendar.internal;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/* JADX INFO: loaded from: classes3.dex */
class MonthsViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
    private boolean contentChanged;
    private MonthModeRecyclerView monthModeRecyclerView;

    MonthsViewAccessibilityDelegate(MonthModeRecyclerView recyclerView) {
        super(recyclerView);
        this.contentChanged = false;
        this.monthModeRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View host, int action, Bundle args) {
        this.monthModeRecyclerView.performScrollAction(action);
        return super.performAccessibilityAction(host, action, args);
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        super.onInitializeAccessibilityNodeInfo(host, info);
        this.monthModeRecyclerView.initializeActions(info);
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        MonthModeRecyclerView monthModeRecyclerView = (MonthModeRecyclerView) host;
        View viewFindSelectedView = monthModeRecyclerView.findSelectedView();
        if (viewFindSelectedView != null) {
            int eventType = event.getEventType();
            if (eventType == 4096) {
                monthModeRecyclerView.refreshSelection();
            } else if (eventType == 32768) {
                monthModeRecyclerView.setContentDescription(monthModeRecyclerView.getAccessibleMonthFormatter().format(((MonthCellRecyclerView) viewFindSelectedView).getFirstDayOfMonth().getTime()));
            }
            super.onInitializeAccessibilityEvent(host, event);
        }
    }
}
