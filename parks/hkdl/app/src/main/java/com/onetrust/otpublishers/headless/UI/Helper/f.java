package com.onetrust.otpublishers.headless.UI.Helper;

import android.os.Bundle;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.UI.UIProperty.d0;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.fragment.v;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class f {
    public static void a(r rVar, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        u uVarB;
        try {
            uVarB = new d0(rVar).b();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in getting age gate data :"), 6, "OneTrust");
            uVarB = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
            return;
        }
        if (uVarB == null || com.onetrust.otpublishers.headless.Internal.d.v(uVarB.a) || !"true".equals(uVarB.a)) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, you need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        v vVar = new v();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        vVar.k = oTConfiguration;
        vVar.n = oTConsentUICallback;
        vVar.setArguments(bundle);
        try {
            vVar.show(rVar.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        } catch (IllegalStateException e2) {
            OTLogger.a("OneTrust", 3, "Activity in illegal state to add a AG fragment " + e2.toString());
            rVar.getLifecycle().a(new e(vVar, rVar));
        }
        OTLogger.a("OneTrust", 4, "Showing Age-Gate Consent UI");
    }
}
