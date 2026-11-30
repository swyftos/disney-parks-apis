package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c3 extends View.AccessibilityDelegate {
    public final /* synthetic */ j4 a;

    public c3(j4 j4Var) {
        this.a = j4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        k2 k2Var = this.a.x;
        Intrinsics.checkNotNull(k2Var);
        k2Var.F2(18);
        return true;
    }
}
