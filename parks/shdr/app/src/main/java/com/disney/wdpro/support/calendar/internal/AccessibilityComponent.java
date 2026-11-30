package com.disney.wdpro.support.calendar.internal;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface AccessibilityComponent {
    void initializeActions(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    boolean performScrollAction(int i);
}
