package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class v1 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public v1(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        androidx.fragment.app.r activity = this.a.getActivity();
        r1 r1Var = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, r1Var.w, r1Var.x, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, r1Var.d);
        return true;
    }
}
