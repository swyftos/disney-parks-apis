package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Y extends View.AccessibilityDelegate {
    public final /* synthetic */ U a;

    public Y(U u) {
        this.a = u;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        FragmentActivity activity = this.a.getActivity();
        U u = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, u.w, u.x, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, u.d);
        return true;
    }
}
