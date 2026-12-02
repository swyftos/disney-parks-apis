package com.disney.cruise.disneycruise.utils;

import android.view.accessibility.AccessibilityManager;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AccessibilityHelper {
    public static AccessibilityManager accessibilityManager;

    public static boolean isAccessibilityEnabled() {
        return getAccessibilityManager().isEnabled();
    }

    public static AccessibilityManager getAccessibilityManager() {
        if (accessibilityManager == null) {
            accessibilityManager = (AccessibilityManager) DclApplication.getInstance().getSystemService("accessibility");
        }
        return accessibilityManager;
    }
}
