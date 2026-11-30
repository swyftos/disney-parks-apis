package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class E extends View.AccessibilityDelegate {
    public final /* synthetic */ I a;

    public E(I i) {
        this.a = i;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.g();
        return true;
    }
}
