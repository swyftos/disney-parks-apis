package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class u0 extends View.AccessibilityDelegate {
    public final /* synthetic */ A0 a;

    public u0(A0 a0) {
        this.a = a0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        FragmentActivity activity = this.a.getActivity();
        A0 a0 = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, a0.b, a0.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, a0.f);
        return true;
    }
}
