package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0179g extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0169a a;

    public C0179g(ViewOnKeyListenerC0169a viewOnKeyListenerC0169a) {
        this.a = viewOnKeyListenerC0169a;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.h.a(13);
        return true;
    }
}
