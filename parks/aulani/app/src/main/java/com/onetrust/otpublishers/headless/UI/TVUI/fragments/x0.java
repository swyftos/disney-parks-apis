package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class x0 extends View.AccessibilityDelegate {
    public final /* synthetic */ A0 a;

    public x0(A0 a0) {
        this.a = a0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        A0 a0 = this.a;
        a0.a("A_F", a0.x);
        return true;
    }
}
