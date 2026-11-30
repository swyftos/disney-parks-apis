package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0197x extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0199z a;

    public C0197x(ViewOnKeyListenerC0199z viewOnKeyListenerC0199z) {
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
            boolean z = !viewOnKeyListenerC0199z.Q.isChecked();
            viewOnKeyListenerC0199z.Q.setChecked(z);
            Log.d("TVPCDetail", "updateStatusForConsentCheckBox: " + z);
            viewOnKeyListenerC0199z.c(z);
        } else if (!viewOnKeyListenerC0199z.S.isChecked()) {
            viewOnKeyListenerC0199z.c(true);
            viewOnKeyListenerC0199z.S.setChecked(true);
            viewOnKeyListenerC0199z.T.setChecked(false);
        }
        return true;
    }
}
