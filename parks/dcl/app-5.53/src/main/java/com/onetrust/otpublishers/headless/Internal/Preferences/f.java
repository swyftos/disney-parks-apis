package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class f {
    public final e a;
    public final e b;
    public final c c;

    public f(Context context) {
        e eVar = new e(context, "OTT_DEFAULT_USER");
        this.a = eVar;
        this.b = new e(context, ".OT_CMP_DEFAULT_USER");
        this.c = new c(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static int a(FragmentActivity fragmentActivity) {
        e eVar;
        a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new a(fragmentActivity, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        int i = sharedPreferences.getInt("OT_UI_MODE_TYPE", 102);
        OTLogger.a("OneTrust", 4, "ui type " + i);
        return i;
    }

    public final String b() {
        try {
            JSONObject jSONObjectA = a();
            return jSONObjectA.length() > 0 ? JSONObjectInstrumentation.toString(jSONObjectA) : "";
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("empty data as SDK not yet initialized "), 3, "OneTrust");
            return "";
        }
    }

    public final boolean c() {
        try {
            String string = this.a.b().getString("OTT_PC_DATA", null);
            JSONObject jSONObject = com.onetrust.otpublishers.headless.Internal.d.a(string) ? null : new JSONObject(string);
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("IabType");
                boolean zEqualsIgnoreCase = com.onetrust.otpublishers.headless.Internal.d.a(strOptString) ? false : "IAB2V2".equalsIgnoreCase(strOptString);
                OTLogger.a("IAB2V2Flow", 3, "Is Iab2v2type = " + zEqualsIgnoreCase);
                return zEqualsIgnoreCase;
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on getting iab type : "), 6, "IAB2V2Flow");
        }
        OTLogger.a("IAB2V2Flow", 3, "Iab2v2type false.");
        return false;
    }

    public final void d() {
        OTLogger.a("authenticatedConsentFlow", 3, "saveOTSDKAuthenticatedConsentConfiguration = 0");
        this.a.b().edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0").apply();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static void a(int i, Context context) {
        e eVar;
        a aVar;
        e eVar2;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        g gVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        sharedPreferences.edit().putInt("OT_UI_MODE_TYPE", i).apply();
    }

    public final JSONObject a() {
        String string = this.a.b().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    public final boolean a(String str) {
        e eVar = this.b;
        Intrinsics.checkNotNullParameter(eVar, "cmpSharedPref");
        SharedPreferences sharedPreferencesB = eVar.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        String strValueOf = String.valueOf(sharedPreferencesB.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", ""));
        if (com.onetrust.otpublishers.headless.Internal.d.a(strValueOf)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(strValueOf.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error in getting always active groups "), 6, "OTSPUtils");
            return false;
        }
    }

    public final boolean a(boolean z) {
        String string = this.a.b().getString("OT_IS_LIMIT_AD_TRACKING_ENABLED", "");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            this.a.b().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(z)).apply();
            OTLogger.a("GoogleAdInfo", 4, "Saving Google Ad isLimitAdTrackingEnabled, value = " + z);
            return true;
        }
        if (Boolean.parseBoolean(string) != z) {
            this.a.b().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(z)).apply();
            OTLogger.a("GoogleAdInfo", 4, "Updating Google Ad isLimitAdTrackingEnabled, value = " + z);
            return true;
        }
        OTLogger.a("GoogleAdInfo", 4, "Google Ad isLimitAdTrackingEnabled status not changed.");
        return false;
    }
}
