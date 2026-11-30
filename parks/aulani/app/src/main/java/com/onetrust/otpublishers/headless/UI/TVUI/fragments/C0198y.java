package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0198y extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0199z a;

    public C0198y(ViewOnKeyListenerC0199z viewOnKeyListenerC0199z) {
        this.a = viewOnKeyListenerC0199z;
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
        ViewOnKeyListenerC0199z viewOnKeyListenerC0199z = this.a;
        if (viewOnKeyListenerC0199z.y.d()) {
            CheckBox checkBox = viewOnKeyListenerC0199z.R;
            checkBox.setChecked(!checkBox.isChecked());
        } else if (!viewOnKeyListenerC0199z.T.isChecked()) {
            viewOnKeyListenerC0199z.c(false);
            viewOnKeyListenerC0199z.S.setChecked(false);
            viewOnKeyListenerC0199z.T.setChecked(true);
        }
        return true;
    }
}
