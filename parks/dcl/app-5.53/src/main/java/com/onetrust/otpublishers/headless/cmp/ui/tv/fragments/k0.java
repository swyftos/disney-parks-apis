package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class k0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a0 a;

    public k0(a0 a0Var) {
        this.a = a0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        a0 a0Var = this.a;
        Button button = a0Var.w;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button = null;
        }
        a0Var.a("G_L", button);
        return true;
    }
}
