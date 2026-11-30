package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class o1 extends View.AccessibilityDelegate {
    public final /* synthetic */ n1 a;

    public o1(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        n1 n1Var = this.a;
        JSONObject jSONObject = n1Var.x;
        String strOptString = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("privacy");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.a.I;
        n1Var.X(strOptString, cVar != null ? cVar.c : null);
        return true;
    }
}
