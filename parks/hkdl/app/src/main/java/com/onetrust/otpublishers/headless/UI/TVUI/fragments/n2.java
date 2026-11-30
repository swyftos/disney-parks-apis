package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class n2 extends View.AccessibilityDelegate {
    public final /* synthetic */ e2 a;

    public n2(e2 e2Var) {
        this.a = e2Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.h.a(15);
        return true;
    }
}
