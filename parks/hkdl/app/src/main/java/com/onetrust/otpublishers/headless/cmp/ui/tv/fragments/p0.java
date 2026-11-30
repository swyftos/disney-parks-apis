package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class p0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a1 a;

    public p0(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        a1 a1Var = this.a;
        Button button = a1Var.p;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button = null;
        }
        a1Var.w2("M_R", button);
        return true;
    }
}
