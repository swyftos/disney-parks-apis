package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class t0 extends View.AccessibilityDelegate {
    public final /* synthetic */ A0 a;

    public t0(A0 a0) {
        this.a = a0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.b(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        return true;
    }
}
