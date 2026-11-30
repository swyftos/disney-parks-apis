package com.disney.wdpro.support.input;

import android.content.Context;
import android.text.Selection;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyEditText extends EditText {
    public DisneyEditText(Context context) {
        super(context);
    }

    public DisneyEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public DisneyEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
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

    protected void setSpanInternal(Object span, int start, int end, int flags) {
        getText().setSpan(span, start, Math.min(end, getText().length()), flags);
    }

    protected void setCursorPositionInternal(int start, int end) {
        int length = getText().length();
        Selection.setSelection(getText(), Math.min(start, length), Math.min(end, length));
    }
}
