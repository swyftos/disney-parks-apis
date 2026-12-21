package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class V extends View.AccessibilityDelegate {
    public final /* synthetic */ T a;

    public V(T t) {
        this.a = t;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        T t = this.a;
        JSONObject jSONObject = t.x;
        String strOptString = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("legIntClaim");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.a.I;
        t.a(strOptString, kVar != null ? kVar.d : null);
        return true;
    }
}
