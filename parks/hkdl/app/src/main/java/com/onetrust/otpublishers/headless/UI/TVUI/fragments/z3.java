package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class z3 extends View.AccessibilityDelegate {
    public final /* synthetic */ r4 a;

    public z3(r4 r4Var) {
        this.a = r4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r4 r4Var = this.a;
        FragmentManager childFragmentManager = r4Var.getChildFragmentManager();
        Fragment fragmentO0 = childFragmentManager.o0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        if (fragmentO0 == null || !fragmentO0.isAdded()) {
            n3 n3Var = new n3();
            JSONObject jSONObject = r4Var.s;
            boolean z = n3Var.e != null;
            n3Var.e = jSONObject;
            if (z) {
                n3Var.s2();
            }
            n3Var.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
        return true;
    }
}
