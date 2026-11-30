package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class u extends View.AccessibilityDelegate {
    public final /* synthetic */ i0 a;

    public u(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a.g)) {
            accessibilityNodeInfo.setChecked(this.a.t.isChecked());
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!com.onetrust.otpublishers.headless.accessibility.d.m(this.a.g) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.G2();
        return true;
    }
}
