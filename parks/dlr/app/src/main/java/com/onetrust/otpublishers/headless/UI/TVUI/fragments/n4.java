package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class n4 extends View.AccessibilityDelegate {
    public final /* synthetic */ r4 a;

    public n4(r4 r4Var) {
        this.a = r4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r4 r4Var = this.a;
        if (r4Var.y.o()) {
            CheckBox checkBox = r4Var.S;
            checkBox.setChecked(!checkBox.isChecked());
        } else if (!r4Var.V.isChecked()) {
            r4Var.f0(false);
            r4Var.T.setChecked(false);
            r4Var.V.setChecked(true);
        }
        return true;
    }
}
