package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class w1 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public w1(r1 r1Var) {
        this.a = r1Var;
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
        androidx.fragment.app.r activity = this.a.getActivity();
        r1 r1Var = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, r1Var.w, r1Var.x, OTConsentInteractionType.VENDOR_LIST_CLOSE, r1Var.d);
        return true;
    }
}
