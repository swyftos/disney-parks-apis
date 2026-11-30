package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g4 extends View.AccessibilityDelegate {
    public final /* synthetic */ r a;

    public g4(r rVar) {
        this.a = rVar;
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
        r rVar = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, rVar.b, rVar.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, rVar.f);
        return true;
    }
}
