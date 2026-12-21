package com.disney.cruise.disneycruise.utils;

import android.view.accessibility.AccessibilityManager;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
