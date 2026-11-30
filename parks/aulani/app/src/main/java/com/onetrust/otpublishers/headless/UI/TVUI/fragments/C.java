package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C extends View.AccessibilityDelegate {
    public final /* synthetic */ I a;

    public C(I i) {
        this.a = i;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a.g)) {
            accessibilityNodeInfo.setChecked(this.a.t.isChecked());
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(this.a.g) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.i();
        return true;
    }
}
