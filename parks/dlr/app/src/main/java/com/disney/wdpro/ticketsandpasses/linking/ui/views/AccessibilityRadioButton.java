package com.disney.wdpro.ticketsandpasses.linking.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.disney.wdpro.ticketsandpasses.linking.R;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AccessibilityRadioButton extends RadioButton {
    public AccessibilityRadioButton(Context context) {
        super(context);
    }

    private String getContentDescriptionAppend() {
        return isChecked() ? getContext().getString(R.string.accessibility_selected) : getContext().getString(R.string.word_plus_white_space);
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(getText().toString());
        dVar.k(R.string.tickets_and_passes_tab_label);
        dVar.m(String.valueOf(((RadioGroup) getParent()).indexOfChild(this) + 1));
        dVar.f(String.valueOf(((RadioGroup) getParent()).getChildCount()));
        dVar.m(getContentDescriptionAppend());
        return dVar.toString();
    }

    @Override // android.widget.RadioButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(false);
        accessibilityNodeInfo.setClassName(AccessibilityRadioButton.class.getName());
    }

    public AccessibilityRadioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AccessibilityRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
