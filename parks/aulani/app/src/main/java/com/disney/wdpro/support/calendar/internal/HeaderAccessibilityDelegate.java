package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.support.util.AccessibilityUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HeaderAccessibilityDelegate extends AccessibilityUtil.HintAccessibilityDelegate {
    private AccessibilityComponent accessibilityComponent;

    public HeaderAccessibilityDelegate(Context context, AccessibilityComponent accessibilityComponent, int hintId) {
        super(context, hintId);
        this.accessibilityComponent = accessibilityComponent;
    }

    public boolean performAccessibilityAction(View host, int action, Bundle args) {
        AccessibilityComponent accessibilityComponent = this.accessibilityComponent;
        if (accessibilityComponent != null) {
            accessibilityComponent.performScrollAction(action);
        }
        return super.performAccessibilityAction(host, action, args);
    }

    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        AccessibilityComponent accessibilityComponent = this.accessibilityComponent;
        if (accessibilityComponent != null) {
            accessibilityComponent.initializeActions(info);
        }
        super.onInitializeAccessibilityNodeInfo(host, info);
    }
}
