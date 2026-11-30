package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g0 extends View.AccessibilityDelegate {
    public final /* synthetic */ j0 a;

    public g0(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        accessibilityNodeInfo.setChecked(this.a.w.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(this.a.r) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        j0 j0Var = this.a;
        j0Var.B = true;
        j0Var.w.setChecked(!j0Var.w.isChecked());
        return true;
    }
}
