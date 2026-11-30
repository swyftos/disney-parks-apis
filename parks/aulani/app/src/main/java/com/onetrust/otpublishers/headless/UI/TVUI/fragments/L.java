package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class L extends View.AccessibilityDelegate {
    public final /* synthetic */ N a;

    public L(N n) {
        this.a = n;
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
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(this.a.i) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        N n = this.a;
        if (n.o.d()) {
            boolean z = !n.k.isChecked();
            n.k.setChecked(z);
            n.a(z);
        } else if (!n.l.isChecked()) {
            n.a(true);
            n.l.setChecked(true);
            n.m.setChecked(false);
        }
        return true;
    }
}
