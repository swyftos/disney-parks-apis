package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b0 extends View.AccessibilityDelegate {
    public final /* synthetic */ U a;

    public b0(U u) {
        this.a = u;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        U u = this.a;
        u.a("G_L", u.q);
        return true;
    }
}
