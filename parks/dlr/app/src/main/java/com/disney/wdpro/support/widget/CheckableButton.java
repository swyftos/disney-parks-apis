package com.disney.wdpro.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CheckableButton extends CompoundButton {
    public CheckableButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
    }

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = super.createAccessibilityNodeInfo();
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfoCreateAccessibilityNodeInfo.setCheckable(false);
        return accessibilityNodeInfoCreateAccessibilityNodeInfo;
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getSimpleName();
    }
}
