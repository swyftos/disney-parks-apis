package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0181i extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0183k a;

    public C0181i(ViewOnKeyListenerC0183k viewOnKeyListenerC0183k) {
        this.a = viewOnKeyListenerC0183k;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0183k viewOnKeyListenerC0183k = this.a;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = viewOnKeyListenerC0183k.p;
        String str = eVar.d;
        String str2 = eVar.f;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = viewOnKeyListenerC0183k.j;
        K k = new K();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        k.setArguments(bundle2);
        k.b = str;
        k.c = str2;
        k.f = cVar;
        k.d = cVar.j.N;
        k.show(viewOnKeyListenerC0183k.getChildFragmentManager(), "QRCode");
        return true;
    }
}
