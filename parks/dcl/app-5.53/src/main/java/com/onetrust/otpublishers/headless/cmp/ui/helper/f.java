package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class f {
    public static void a(FragmentActivity fragmentActivity, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        x xVarA;
        try {
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            xVarA = com.onetrust.otpublishers.headless.cmp.f.a((Context) fragmentActivity);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error in getting consent preferences data :"), 6, "OneTrust");
            xVarA = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
            return;
        }
        if (xVarA != null && com.onetrust.otpublishers.headless.Internal.b.b(xVarA.a)) {
            if (xVarA.g.size() > 0) {
                int i = com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a.$r8$clinit;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK1");
                com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar = new com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                aVar.setArguments(bundle);
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                aVar.k = oTPublishersHeadlessSDK;
                try {
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(aVar, fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                } catch (Exception e2) {
                    OTLogger.a("OneTrust", 3, "Error showing UCP fragment, will retry on foreground: " + e2);
                    if (fragmentActivity.isDestroyed()) {
                        OTLogger.a("OneTrust", 6, "showUIOnForeground UCP: Activity is destroyed");
                    } else {
                        fragmentActivity.getLifecycle().addObserver(new e(aVar, fragmentActivity));
                    }
                }
                OTLogger.a("OTCMP", 4, "Showing Consent Preferences");
                return;
            }
            OTLogger.a("OneTrust", 6, "Please enable to Universal Consent Purposes from Template Configuration and add purposes to display the UC Purposes Preference Center.");
        }
        OTLogger.a("OneTrust", 6, "Consent Preferences UI is not configured to show for this app id.\n Please enable it from admin UI and try again");
    }
}
