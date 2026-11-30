package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0194u extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0199z a;

    public C0194u(ViewOnKeyListenerC0199z viewOnKeyListenerC0199z) {
        this.a = viewOnKeyListenerC0199z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.c();
        return true;
    }
}
