package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class r extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0248z a;

    public r(ViewOnKeyListenerC0248z viewOnKeyListenerC0248z) {
        this.a = viewOnKeyListenerC0248z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = this.a;
        int i2 = ViewOnKeyListenerC0248z.k0;
        FragmentManager childFragmentManager = viewOnKeyListenerC0248z.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l = new ViewOnFocusChangeListenerC0235l();
            viewOnFocusChangeListenerC0235l.g = viewOnKeyListenerC0248z.d0;
            JSONObject jSONObject = viewOnKeyListenerC0248z.u;
            if (jSONObject != null) {
                Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                boolean z = viewOnFocusChangeListenerC0235l.f != null;
                viewOnFocusChangeListenerC0235l.f = jSONObject;
                if (z) {
                    viewOnFocusChangeListenerC0235l.b();
                }
            }
            viewOnFocusChangeListenerC0235l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
        return true;
    }
}
