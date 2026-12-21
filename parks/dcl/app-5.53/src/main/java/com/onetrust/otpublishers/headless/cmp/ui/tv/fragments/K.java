package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class K extends View.AccessibilityDelegate {
    public final /* synthetic */ H a;

    public K(H h) {
        this.a = h;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i == 1 || i == 64) {
            this.a.e();
        }
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        H h = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = H.V;
        h.a(42, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        return true;
    }
}
