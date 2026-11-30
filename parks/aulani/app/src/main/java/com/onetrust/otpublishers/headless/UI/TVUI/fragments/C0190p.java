package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0190p extends AccessibilityDelegateCompat {
    public final /* synthetic */ ViewOnKeyListenerC0199z a;

    public C0190p(ViewOnKeyListenerC0199z viewOnKeyListenerC0199z) {
        this.a = viewOnKeyListenerC0199z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        accessibilityNodeInfoCompat.setChecked(!this.a.T.isChecked());
        accessibilityNodeInfoCompat.setClassName(CheckBox.class.getName());
    }
}
