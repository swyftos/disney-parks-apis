package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class w0 extends View.AccessibilityDelegate {
    public final /* synthetic */ z0 a;

    public w0(z0 z0Var) {
        this.a = z0Var;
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
        if (!com.onetrust.otpublishers.headless.accessibility.d.m(this.a.i) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        z0 z0Var = this.a;
        if (z0Var.o.o()) {
            boolean z = !z0Var.k.isChecked();
            z0Var.k.setChecked(z);
            z0Var.r2(z);
        } else if (!z0Var.l.isChecked()) {
            z0Var.r2(true);
            z0Var.l.setChecked(true);
            z0Var.m.setChecked(false);
        }
        return true;
    }
}
