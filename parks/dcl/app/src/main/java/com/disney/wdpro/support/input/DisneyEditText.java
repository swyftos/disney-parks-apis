package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class DisneyEditText extends EditText {
    public DisneyEditText(Context context) {
        super(context);
    }

    public DisneyEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.EditText, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getSimpleName();
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = super.createAccessibilityNodeInfo();
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(getAccessibilityClassName());
        return accessibilityNodeInfoCreateAccessibilityNodeInfo;
    }
}
