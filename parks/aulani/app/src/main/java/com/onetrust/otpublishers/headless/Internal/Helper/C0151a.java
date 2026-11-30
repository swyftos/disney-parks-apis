package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0151a {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public C0151a(Context context) {
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        } else {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        }
    }

    public final void a(String str) {
        if (str.equals("OPT_IN")) {
            this.a.b().edit().putInt("OT_AGE_GATE_USER_CONSENT_STATUS", 1).apply();
        } else if (str.equals("OPT_OUT")) {
            this.a.b().edit().putInt("OT_AGE_GATE_USER_CONSENT_STATUS", 0).apply();
        } else {
            this.a.b().edit().putInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1).apply();
        }
        OTLogger.a("AgeGateConsentHandler", 3, "Saving Age Gate Consent :" + this.a.b().getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1));
    }
}
