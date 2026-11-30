package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class x0 extends View.AccessibilityDelegate {
    public final /* synthetic */ z0 a;

    public x0(z0 z0Var) {
        this.a = z0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.a.m.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!com.onetrust.otpublishers.headless.accessibility.d.m(this.a.i) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        z0 z0Var = this.a;
        if (z0Var.o.o()) {
            CheckBox checkBox = z0Var.m;
            checkBox.setChecked(!checkBox.isChecked());
        } else if (!z0Var.m.isChecked()) {
            z0Var.r2(false);
            z0Var.l.setChecked(false);
            z0Var.m.setChecked(true);
        }
        return true;
    }
}
