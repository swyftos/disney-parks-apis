package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0176d extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0169a a;

    public C0176d(ViewOnKeyListenerC0169a viewOnKeyListenerC0169a) {
        this.a = viewOnKeyListenerC0169a;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.h.a(12);
        return true;
    }
}
