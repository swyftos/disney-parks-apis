package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class r extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0199z a;

    public r(ViewOnKeyListenerC0199z viewOnKeyListenerC0199z) {
        this.a = viewOnKeyListenerC0199z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0199z viewOnKeyListenerC0199z = this.a;
        FragmentManager childFragmentManager = viewOnKeyListenerC0199z.getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            ViewOnFocusChangeListenerC0186l viewOnFocusChangeListenerC0186l = new ViewOnFocusChangeListenerC0186l();
            JSONObject jSONObject = viewOnKeyListenerC0199z.s;
            boolean z = viewOnFocusChangeListenerC0186l.e != null;
            viewOnFocusChangeListenerC0186l.e = jSONObject;
            if (z) {
                viewOnFocusChangeListenerC0186l.b();
            }
            viewOnFocusChangeListenerC0186l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
        return true;
    }
}
