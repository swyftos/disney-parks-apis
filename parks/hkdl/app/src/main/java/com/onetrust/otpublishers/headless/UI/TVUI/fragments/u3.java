package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class u3 extends View.AccessibilityDelegate {
    public final /* synthetic */ r a;

    public u3(r rVar) {
        this.a = rVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r rVar = this.a;
        HashMap map = rVar.k;
        h3 h3Var = new h3();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        h3Var.setArguments(bundle2);
        h3Var.c = rVar;
        h3Var.g = map;
        h3Var.show(rVar.getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        return true;
    }
}
