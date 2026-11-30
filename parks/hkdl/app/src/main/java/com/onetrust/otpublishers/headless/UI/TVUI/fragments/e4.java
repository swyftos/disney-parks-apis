package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e4 extends View.AccessibilityDelegate {
    public final /* synthetic */ r a;

    public e4(r rVar) {
        this.a = rVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        androidx.fragment.app.r activity = this.a.getActivity();
        r rVar = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, rVar.b, rVar.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, rVar.f);
        return true;
    }
}
