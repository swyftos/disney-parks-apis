package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Spinner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AccessibilitySpinner extends Spinner {
    public AccessibilitySpinner(Context context) {
        super(context);
    }

    public AccessibilitySpinner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AccessibilitySpinner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = super.createAccessibilityNodeInfo();
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(getAccessibilityClassName());
        return accessibilityNodeInfoCreateAccessibilityNodeInfo;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getSimpleName();
    }
}
