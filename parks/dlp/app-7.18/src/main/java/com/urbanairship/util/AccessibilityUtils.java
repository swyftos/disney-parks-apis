package com.urbanairship.util;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class AccessibilityUtils {
    public static void setClickActionLabel(@NonNull View view, @NonNull String str) {
        ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, str, (AccessibilityViewCommand) null);
    }

    public static void setClickActionLabel(@NonNull View view, @StringRes int i) {
        setClickActionLabel(view, view.getResources().getString(i));
    }
}
