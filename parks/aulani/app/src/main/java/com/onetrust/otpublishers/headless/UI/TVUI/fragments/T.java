package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class T extends View.AccessibilityDelegate {
    public final /* synthetic */ U a;

    public T(U u) {
        this.a = u;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        U u = this.a;
        ArrayList arrayList = u.i;
        O o = new O();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        o.setArguments(bundle2);
        o.g = arrayList;
        o.c = u;
        o.show(u.getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        return true;
    }
}
