package com.disney.wdpro.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CheckableButton extends CompoundButton {
    public CheckableButton(Context context) {
        super(context);
        setClickable(true);
    }

    public CheckableButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        setClickable(true);
    }

    public CheckableButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        setClickable(true);
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getSimpleName();
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = super.createAccessibilityNodeInfo();
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setCheckable(false);
        return accessibilityNodeInfoCreateAccessibilityNodeInfo;
    }
}
