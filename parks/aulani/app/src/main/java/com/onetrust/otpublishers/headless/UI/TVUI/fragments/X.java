package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class X extends View.AccessibilityDelegate {
    public final /* synthetic */ U a;

    public X(U u) {
        this.a = u;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.a(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        return true;
    }
}
