package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b3 extends View.AccessibilityDelegate {
    public final /* synthetic */ z3 a;

    public b3(z3 z3Var) {
        this.a = z3Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        z3 z3Var = this.a;
        int i2 = z3.Q;
        z3Var.M2(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        return true;
    }
}
