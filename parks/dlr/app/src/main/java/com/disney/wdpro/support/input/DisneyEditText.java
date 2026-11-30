package com.disney.wdpro.support.input;

import android.content.Context;
import android.text.Selection;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DisneyEditText extends EditText {
    public DisneyEditText(Context context) {
        super(context);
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

    protected void setCursorPositionInternal(int i, int i2) {
        int length = getText().length();
        Selection.setSelection(getText(), Math.min(i, length), Math.min(i2, length));
    }

    protected void setSpanInternal(Object obj, int i, int i2, int i3) {
        getText().setSpan(obj, i, Math.min(i2, getText().length()), i3);
    }

    public DisneyEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DisneyEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
