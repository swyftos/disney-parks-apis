package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.gcm.consent.OTGCMConsentStatus;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    public static OTGoogleConsentModeData a(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        g gVar = null;
        OTGoogleConsentModeData oTGoogleConsentModeData = new OTGoogleConsentModeData(null, null, 3, null);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        String string2 = sharedPreferences.getString("OT_CMP_GCM_DATA", "");
        if (string2 != null && string2.length() != 0) {
            JSONObject jSONObject = new JSONObject(string2);
            oTGoogleConsentModeData.setSdkStatus(jSONObject.optBoolean("userConsented") ? OTSDKStatus.CONSENT_GIVEN : OTSDKStatus.NOT_CONSENTED);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gcmConsents");
            if (jSONObjectOptJSONObject != null) {
                oTGoogleConsentModeData.getConsentType().setAdStorage(a("adStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAdUserData(a("adUserData", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAdPersonalization(a("adPersonalization", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setFunctionalityStorage(a("functionalityStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setPersonalizationStorage(a("personalizationStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setSecurityStorage(a("securityStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAnalyticsStorage(a("analyticsStorage", jSONObjectOptJSONObject));
            }
        }
        return oTGoogleConsentModeData;
    }

    public static OTGCMConsentStatus a(String str, JSONObject jSONObject) {
        if (StringsKt.equals(jSONObject.optString(str), "GRANTED", true)) {
            return OTGCMConsentStatus.GRANTED;
        }
        return OTGCMConsentStatus.DENIED;
    }
}
