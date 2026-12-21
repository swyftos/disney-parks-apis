package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import android.widget.CheckBox;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C0139q extends AccessibilityDelegateCompat {
    public final /* synthetic */ ViewOnKeyListenerC0135m a;

    public C0139q(ViewOnKeyListenerC0135m viewOnKeyListenerC0135m) {
        this.a = viewOnKeyListenerC0135m;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        CheckBox checkBox = this.a.T;
        Intrinsics.checkNotNull(checkBox);
        accessibilityNodeInfoCompat.setChecked(!checkBox.isChecked());
        accessibilityNodeInfoCompat.setClassName("android.widget.CheckBox");
    }
}
