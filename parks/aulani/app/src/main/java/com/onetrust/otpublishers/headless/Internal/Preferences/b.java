package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Helper.L;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public final SharedPreferences a;

    public b(Context context) {
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public final void a(String str, String str2) {
        C0165o.a(this.a, str, str2);
    }

    public final void a(int i, String str) {
        this.a.edit().putInt(str, i).apply();
    }

    public final void a(String str) {
        if (this.a.contains(str)) {
            this.a.edit().remove(str).apply();
        }
    }

    public static void a(Context context) {
        new com.onetrust.otpublishers.headless.gpp.c(context).a();
        L.a(true).getClass();
        L.a(context);
        new b(context).a(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new b(context).a("IABGPP_TCFEU2_AddtlConsent");
    }
}
