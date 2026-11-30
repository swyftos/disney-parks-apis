package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g1 extends View.AccessibilityDelegate {
    public final /* synthetic */ r1 a;

    public g1(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r1 r1Var = this.a;
        ArrayList arrayList = r1Var.i;
        c1 c1Var = new c1();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        c1Var.setArguments(bundle2);
        c1Var.g = arrayList;
        c1Var.c = r1Var;
        c1Var.show(r1Var.getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        return true;
    }
}
