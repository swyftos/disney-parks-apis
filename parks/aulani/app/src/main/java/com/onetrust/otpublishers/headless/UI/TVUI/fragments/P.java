package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class P extends View.AccessibilityDelegate {
    public final /* synthetic */ O a;

    public P(O o) {
        this.a = o;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        O o = this.a;
        o.c.a(o.g);
        o.dismiss();
        return true;
    }
}
