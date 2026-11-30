package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.m;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b {
    public final SharedPreferences a;

    public b(Context context) {
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static void b(Context context) {
        new com.onetrust.otpublishers.headless.gpp.c(context).a();
        m.b(true).getClass();
        m.h(context);
        new b(context).c(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        new b(context).c("IABGPP_TCFEU2_AddtlConsent");
    }

    public final void a(int i, String str) {
        this.a.edit().putInt(str, i).apply();
    }

    public final void c(String str) {
        if (this.a.contains(str)) {
            this.a.edit().remove(str).apply();
        }
    }

    public final void d(String str, String str2) {
        h0.a(this.a, str, str2);
    }
}
