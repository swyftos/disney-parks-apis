package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class t1 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public t1(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.p2(42, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        return true;
    }
}
