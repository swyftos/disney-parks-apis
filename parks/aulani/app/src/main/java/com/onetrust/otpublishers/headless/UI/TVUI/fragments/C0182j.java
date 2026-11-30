package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0182j extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0183k a;

    public C0182j(ViewOnKeyListenerC0183k viewOnKeyListenerC0183k) {
        this.a = viewOnKeyListenerC0183k;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        accessibilityNodeInfo.setChecked(this.a.k.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0183k viewOnKeyListenerC0183k = this.a;
        viewOnKeyListenerC0183k.m = true;
        CheckBox checkBox = viewOnKeyListenerC0183k.k;
        checkBox.setChecked(!checkBox.isChecked());
        return true;
    }
}
