package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class o0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a1 a;

    public o0(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        a1 a1Var = this.a;
        Button button = a1Var.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button = null;
        }
        a1Var.a0("G_L", button);
        return true;
    }
}
