package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e0 extends View.AccessibilityDelegate {
    public final /* synthetic */ j0 a;

    public e0(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        j0 j0Var = this.a;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = j0Var.F;
        String str = eVar.d;
        String str2 = eVar.f;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = j0Var.v;
        K k = new K();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        k.setArguments(bundle2);
        k.b = str;
        k.c = str2;
        k.f = cVar;
        k.d = cVar.j.N;
        k.show(j0Var.getChildFragmentManager(), "QRCode");
        return true;
    }
}
