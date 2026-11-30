package com.onetrust.otpublishers.headless.UI.Helper;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.UI.UIProperty.p;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0205a;
import org.json.JSONException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public static void a(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        p pVarA;
        try {
            pVarA = new y(fragmentActivity).a();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in getting age gate data :"), 6, "OneTrust");
            pVarA = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
            return;
        }
        if (pVarA == null || com.onetrust.otpublishers.headless.Internal.d.d(pVarA.a) || !"true".equals(pVarA.a)) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, you need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        ViewOnClickListenerC0205a viewOnClickListenerC0205a = new ViewOnClickListenerC0205a();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        viewOnClickListenerC0205a.k = oTConfiguration;
        viewOnClickListenerC0205a.n = oTConsentUICallback;
        viewOnClickListenerC0205a.setArguments(bundle);
        try {
            viewOnClickListenerC0205a.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        } catch (IllegalStateException e2) {
            OTLogger.a("OneTrust", 3, "Activity in illegal state to add a AG fragment " + e2.toString());
            fragmentActivity.getLifecycle().addObserver(new d(viewOnClickListenerC0205a, fragmentActivity));
        }
        OTLogger.a("OneTrust", 4, "Showing Age-Gate Consent UI");
    }
}
