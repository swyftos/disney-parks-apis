package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class h0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a1 a;

    public h0(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        a1 a1Var = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = a1.H;
        a1Var.s0();
        return true;
    }
}
