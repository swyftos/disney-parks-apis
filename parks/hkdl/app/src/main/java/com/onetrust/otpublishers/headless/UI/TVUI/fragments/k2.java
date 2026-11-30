package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class k2 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public k2(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r1 r1Var = this.a;
        r1Var.u2("S_Z", r1Var.s);
        return true;
    }
}
