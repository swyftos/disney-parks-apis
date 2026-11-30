package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AccessibilityEditText extends EditText {
    public AccessibilityEditText(Context context) {
        super(context);
    }

    public AccessibilityEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AccessibilityEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = super.createAccessibilityNodeInfo();
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(getAccessibilityClassName());
        return accessibilityNodeInfoCreateAccessibilityNodeInfo;
    }

    @Override // android.widget.EditText, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getSimpleName();
    }
}
