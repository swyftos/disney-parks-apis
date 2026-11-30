package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class i2 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public i2(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r1 r1Var = this.a;
        r1Var.X("M_R", r1Var.r);
        return true;
    }
}
