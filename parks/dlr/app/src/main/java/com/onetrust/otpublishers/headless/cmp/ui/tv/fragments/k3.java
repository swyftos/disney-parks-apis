package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class k3 extends View.AccessibilityDelegate {
    public final /* synthetic */ j4 a;

    public k3(j4 j4Var) {
        this.a = j4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        j4 j4Var = this.a;
        int i2 = j4.x0;
        FragmentManager childFragmentManager = j4Var.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentO0 = childFragmentManager.o0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        if (fragmentO0 == null || !fragmentO0.isAdded()) {
            y2 y2Var = new y2();
            y2Var.g = j4Var.q0;
            JSONObject jSONObject = j4Var.u;
            if (jSONObject != null) {
                Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                boolean z = y2Var.f != null;
                y2Var.f = jSONObject;
                if (z) {
                    y2Var.V();
                }
            }
            y2Var.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
        return true;
    }
}
