package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C0131i extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0133k a;

    public C0131i(ViewOnKeyListenerC0133k viewOnKeyListenerC0133k) {
        this.a = viewOnKeyListenerC0133k;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = ViewOnKeyListenerC0133k.t;
        viewOnKeyListenerC0133k.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = C.g;
        JSONObject jSONObject = viewOnKeyListenerC0133k.j;
        String strOptString = jSONObject != null ? jSONObject.optString("policyUrl") : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = viewOnKeyListenerC0133k.q;
        String str = kVar != null ? kVar.c : null;
        Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
        C c = new C();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        c.setArguments(bundle2);
        c.b = strOptString;
        c.c = str;
        C.g = ViewOnKeyListenerC0133k.t;
        c.show(viewOnKeyListenerC0133k.getChildFragmentManager(), "QRCode");
        return true;
    }
}
