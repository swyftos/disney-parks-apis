package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class m2 extends View.AccessibilityDelegate {
    public final /* synthetic */ b3 a;

    public m2(b3 b3Var) {
        this.a = b3Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        b3 b3Var = this.a;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = b3Var.F;
        String str = eVar.d;
        String str2 = eVar.f;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = b3Var.v;
        v0 v0Var = new v0();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        v0Var.setArguments(bundle2);
        v0Var.b = str;
        v0Var.c = str2;
        v0Var.f = cVar;
        v0Var.d = cVar.j.N;
        v0Var.show(b3Var.getChildFragmentManager(), "QRCode");
        return true;
    }
}
