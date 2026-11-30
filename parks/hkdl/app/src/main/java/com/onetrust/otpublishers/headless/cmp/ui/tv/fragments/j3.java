package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class j3 extends View.AccessibilityDelegate {
    public final /* synthetic */ z3 a;

    public j3(z3 z3Var) {
        this.a = z3Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        z3 z3Var = this.a;
        Button button = z3Var.w;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button = null;
        }
        z3Var.y2("A_F", button);
        return true;
    }
}
