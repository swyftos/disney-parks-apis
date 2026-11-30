package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class M extends View.AccessibilityDelegate {
    public final /* synthetic */ N a;

    public M(N n) {
        this.a = n;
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
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(this.a.i) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        N n = this.a;
        if (n.o.d()) {
            CheckBox checkBox = n.m;
            checkBox.setChecked(!checkBox.isChecked());
        } else if (!n.m.isChecked()) {
            n.a(false);
            n.l.setChecked(false);
            n.m.setChecked(true);
        }
        return true;
    }
}
