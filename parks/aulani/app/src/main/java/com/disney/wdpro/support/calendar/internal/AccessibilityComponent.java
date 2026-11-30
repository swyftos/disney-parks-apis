package com.disney.wdpro.support.calendar.internal;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface AccessibilityComponent {
    void initializeActions(AccessibilityNodeInfoCompat info);

    boolean performScrollAction(int action);

    default boolean performSmoothScrollAction(int action) {
        return false;
    }
}
