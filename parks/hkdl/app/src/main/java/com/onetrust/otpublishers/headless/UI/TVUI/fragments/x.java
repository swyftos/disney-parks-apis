package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class x extends View.AccessibilityDelegate {
    public final /* synthetic */ i0 a;

    public x(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        i0 i0Var = this.a;
        i0Var.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(i0Var.j.optString("CustomGroupId"));
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = i0Var.i;
        r1 r1Var = new r1();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        r1Var.setArguments(bundle2);
        r1Var.b = null;
        r1Var.i = arrayList;
        r1Var.w = oTPublishersHeadlessSDK;
        r1Var.x = null;
        r1Var.show(i0Var.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        return true;
    }
}
