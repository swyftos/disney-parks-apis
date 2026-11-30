package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class n2 extends View.AccessibilityDelegate {
    public final /* synthetic */ t2 a;

    public n2(t2 t2Var) {
        this.a = t2Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        t2 t2Var = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = t2.s;
        t2Var.getClass();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = y.g;
        JSONObject jSONObject = t2Var.j;
        String strOptString = jSONObject != null ? jSONObject.optString("policyUrl") : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = t2Var.q;
        String str = cVar != null ? cVar.c : null;
        Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
        y yVar = new y();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        yVar.setArguments(bundle2);
        yVar.b = strOptString;
        yVar.c = str;
        y.g = t2.s;
        yVar.show(t2Var.getChildFragmentManager(), "QRCode");
        return true;
    }
}
