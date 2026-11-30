package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class p0 extends View.AccessibilityDelegate {
    public final /* synthetic */ A0 a;

    public p0(A0 a0) {
        this.a = a0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        A0 a0 = this.a;
        HashMap map = a0.k;
        k0 k0Var = new k0();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        k0Var.setArguments(bundle2);
        k0Var.c = a0;
        k0Var.g = map;
        k0Var.show(a0.getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        return true;
    }
}
