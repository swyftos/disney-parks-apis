package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Helper.m;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b {
    public final SharedPreferences a;

    public b(Context context) {
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public final void a(String str, String str2) {
        this.a.edit().putString(str, str2).apply();
    }

    public final void a(int i, String str) {
        this.a.edit().putInt(str, i).apply();
    }

    public final void a(String str) {
        if (this.a.contains(str)) {
            this.a.edit().remove(str).apply();
        }
    }

    public final void a(Context context) {
        new com.onetrust.otpublishers.headless.gpp.a(context).a();
        m.a(true).getClass();
        m.a(context);
        new b(context).a(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new b(context).a("IABGPP_TCFEU2_AddtlConsent");
        a(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING);
    }
}
