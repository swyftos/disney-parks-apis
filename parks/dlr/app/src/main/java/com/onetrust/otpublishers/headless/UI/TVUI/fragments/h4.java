package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class h4 extends View.AccessibilityDelegate {
    public final /* synthetic */ r4 a;

    public h4(r4 r4Var) {
        this.a = r4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.v.e0(17);
        return true;
    }
}
