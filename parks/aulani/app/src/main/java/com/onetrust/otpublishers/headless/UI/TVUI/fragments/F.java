package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class F extends View.AccessibilityDelegate {
    public final /* synthetic */ I a;

    public F(I i) {
        this.a = i;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        I i2 = this.a;
        i2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(i2.j.optString("CustomGroupId"));
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = i2.i;
        U u = new U();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        u.setArguments(bundle2);
        u.b = null;
        u.i = arrayList;
        u.w = oTPublishersHeadlessSDK;
        u.x = null;
        u.show(i2.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        return true;
    }
}
