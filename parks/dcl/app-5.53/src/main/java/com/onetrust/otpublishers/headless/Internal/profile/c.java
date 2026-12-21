package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.cmp.api.g;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class c {
    public final e a;
    public final b b;
    public final Context c;

    public c(Context context) {
        this.c = context;
        if (h.a) {
            this.a = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            this.a = new e(context, "OTT_DEFAULT_USER", 0);
        }
        this.b = new b(context, this.a);
    }

    public final boolean a(String str) {
        boolean z;
        String lowerCase = str.toLowerCase(Locale.US);
        String strD = d(lowerCase);
        if (com.onetrust.otpublishers.headless.Internal.d.a(strD)) {
            z = true;
        } else {
            String str2 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + strD;
            z = false;
            this.c.getSharedPreferences(str2, 0).edit().clear().apply();
            if (this.c.deleteSharedPreferences(str2)) {
                OTLogger.a("MultiprofileConsent", 4, "Profile file " + str2 + " deleted.");
                OTLogger.a("MultiprofileConsent", 4, "Profile " + lowerCase + " deleted.");
                z = true;
            } else {
                OTLogger.a("MultiprofileConsent", 4, "Failed to delete profile file " + str2 + " .");
                OTLogger.a("MultiprofileConsent", 4, "Failed to delete profile " + lowerCase + " .");
            }
        }
        b(lowerCase);
        return z;
    }

    public final void b() {
        OTLogger.a("multiProfileEnabled", 3, "enableMultiProfile called.");
        this.a.b().edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
    }

    public final String c(String str) {
        String strD = d(str);
        return strD != null ? strD : d();
    }

    public final String d() {
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        h(string2);
        return string2;
    }

    public final String e() {
        String string = this.a.b().getString("OT_CMP_BANNER_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            OTLogger.a("MultiprofileConsent", 3, "No offline banner data found for geolocation comparison.");
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("appConfig") && !jSONObject.isNull("appConfig")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("appConfig");
                String strE = e(jSONObject2.optString("countryCode", ""));
                String strE2 = e(jSONObject2.optString("regionCode", ""));
                if (com.onetrust.otpublishers.headless.Internal.d.a(strE) || com.onetrust.otpublishers.headless.Internal.d.a(strE2)) {
                    if (com.onetrust.otpublishers.headless.Internal.d.a(strE)) {
                        return !com.onetrust.otpublishers.headless.Internal.d.a(strE2) ? strE2 : "";
                    }
                    return strE;
                }
                return strE + "-" + strE2;
            }
            OTLogger.a("MultiprofileConsent", 3, "No appConfig found in offline banner data for geolocation comparison.");
            return "";
        } catch (JSONException e) {
            f.a(e, new StringBuilder("Error parsing banner data for geolocation check: "), 6, "MultiprofileConsent");
            return "";
        }
    }

    public final boolean f(String str) {
        if (str == null) {
            return false;
        }
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                String lowerCase = str.toLowerCase(Locale.US);
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        i = -1;
                        break;
                    }
                    if (lowerCase.equalsIgnoreCase(jSONArray.getString(i))) {
                        break;
                    }
                    i++;
                }
                return true ^ (-1 != i);
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error on getting profilemap. Error = "), 6, "MultiprofileConsent");
            }
        }
        return false;
    }

    public final int g(String str) {
        String strC = c();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(strC) && strC.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            this.b.a(strC, str, true, true);
            return 1;
        }
        if (str == null && com.onetrust.otpublishers.headless.Internal.d.a(strC)) {
            this.b.a(strC, d(), false, false);
            return 2;
        }
        if (str == null && !com.onetrust.otpublishers.headless.Internal.d.a(strC)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.b.a(strC, d(), true, true);
        return 4;
    }

    public final boolean h() {
        return com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, this.a.b(), "OT_ENABLE_MULTI_PROFILE");
    }

    public final String c() {
        return this.a.b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public final String d(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                    return string2;
                }
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Profile ID file name map, not found e = "), 3, "MultiprofileConsent");
            }
        }
        Context context = this.c;
        e eVar = new e(context, "OTT_DEFAULT_USER", 0);
        String string3 = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = eVar.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string3) && com.onetrust.otpublishers.headless.Internal.d.a(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e2) {
                OTLogger.a("MultiprofileConsent", 6, "Error on file creation, file name = " + str);
                OTLogger.a("MultiprofileConsent", 6, "Error on file creation, error = " + e2.getMessage());
            }
        }
        return null;
    }

    public final void b(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.a(string) || com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
            return;
        }
        JSONArray jSONArray = new JSONArray(string);
        JSONObject jSONObject = new JSONObject(string2);
        String lowerCase = str.toLowerCase(Locale.US);
        int i = 0;
        while (true) {
            if (i >= jSONArray.length()) {
                i = -1;
                break;
            } else if (lowerCase.equalsIgnoreCase(jSONArray.getString(i))) {
                break;
            } else {
                i++;
            }
        }
        if (-1 != i) {
            jSONObject.remove(jSONArray.getString(i));
            jSONArray.remove(i);
            this.a.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray)).apply();
            this.a.b().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
    }

    public final boolean a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z) {
        boolean zA;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zA = a(lowerCase);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Exception on profile delete for id = ");
            sb.append(lowerCase);
            sb.append(" . Exception = ");
            f.a(e, sb, 6, "MultiprofileConsent");
            zA = false;
        }
        if (zA) {
            if (lowerCase.equalsIgnoreCase(this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null))) {
                h("");
            }
            if (lowerCase.equalsIgnoreCase(c())) {
                this.a.b().edit().putString("OT_ACTIVE_PROFILE_ID", "".toLowerCase(Locale.US)).apply();
                b(d(), oTPublishersHeadlessSDK, oTCallback, z);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.c.getResources().getString(R$string.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.c.getResources().getString(R$string.ott_profile_delete_profile_error), ""));
        }
        return zA;
    }

    public final boolean b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z) {
        e eVar;
        int iG;
        int i;
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.c).b();
        String strD = (str == null || str.isEmpty()) ? d() : str;
        Context context = this.c;
        boolean z2 = false;
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (eVar.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            if (f(strD) && (iG = g()) >= (i = eVar.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6))) {
                OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
                OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iG + ", multiProfileLimit = " + i);
            } else {
                int iG2 = g(strD);
                if (iG2 >= 0 && !h()) {
                    OTLogger.a("multiProfileEnabled", 3, "switchProfile flow ,calling enableMultiProfile.");
                    new c(this.c).b();
                }
                if (iG2 > 0) {
                    com.onetrust.otpublishers.headless.Internal.Helper.b.a("Switch profile for the user : : ", 3, strD, "MultiprofileConsent");
                    Context context2 = this.c;
                    e eVar2 = new e(context2, "OTT_DEFAULT_USER");
                    new e(context2, ".OT_CMP_DEFAULT_USER");
                    eVar2.b().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strD).apply();
                    eVar2.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                    if (!z) {
                        OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
                        new c(this.c);
                        com.onetrust.otpublishers.headless.Internal.Helper.b.a("The user’s profile has been switched successfully. Profile switched to : ", 4, strD, "MultiprofileConsent");
                        if (oTCallback != null) {
                            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R$string.ott_data_parsed_with_existing_data), ""));
                        }
                        return true;
                    }
                    OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download.");
                    String string = this.a.b().getString("OTT_BLOBLOCATION", "");
                    String string2 = this.a.b().getString("OTT_DOMAIN", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string) && !com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                            z2 = true;
                        }
                        OTLogger.a("NWUtils", 4, "isConnected = " + z2);
                        if (z2) {
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(this.a.b().getString("OTT_LANG_CODE", ""))) {
                                OTLogger.a("MultiprofileConsent", 5, this.c.getResources().getString(R$string.warn_invalid_lang));
                            }
                            com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(this.c);
                            String str2 = h.b;
                            Intrinsics.checkNotNullParameter(str2, "environment");
                            aVar.a(aVar.a, (LifecycleOwner) null, new g(aVar, str2, oTPublishersHeadlessSDK, oTCallback));
                            return true;
                        }
                        OTLogger.a("MultiprofileConsent", 6, "Server not reachable");
                    } else {
                        OTLogger.a("MultiprofileConsent", 5, "empty parameters passed");
                    }
                    OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download failed, so switching profile without data download now.");
                    new c(this.c);
                    com.onetrust.otpublishers.headless.Internal.Helper.b.a("The user’s profile has been switched successfully. Profile switched to : ", 4, strD, "MultiprofileConsent");
                    if (oTCallback == null) {
                        return true;
                    }
                    oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R$string.ott_data_parsed_with_existing_data), ""));
                    return true;
                }
                com.onetrust.otpublishers.headless.Internal.Helper.b.a("Profile already active for the user : ", 3, strD, "MultiprofileConsent");
                if (oTCallback != null) {
                    oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 10, this.c.getResources().getString(R$string.ott_profile_already_active), ""));
                }
                return false;
            }
        } else {
            OTLogger.a("MultiprofileConsent", 5, "Multi Profile Consent is disabled. Please enable Multi Profile Consent from OneTrust Admin.");
        }
        if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 12, this.c.getResources().getString(R$string.ott_profile_switch_profile_not_supported), ""));
        }
        return false;
    }

    public final int g() {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e) {
            f.a(e, new StringBuilder("Error on getting profilemap JSON. Error = "), 6, "MultiprofileConsent");
            return -1;
        }
    }

    public static String e(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    public final boolean a(OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        boolean z;
        e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        int iC;
        if (h.a && (iC = h.c(this.c)) >= 2 && iC < 5) {
            OTLogger.a("MultiprofileConsent", 5, "Migration is in progress. Cannot use offline data during migration.");
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, -3, "Migration is in progress. A successful API call is required to migrate existing data. Cannot use offline data.", ""));
            }
            return false;
        }
        String strC = c();
        if (strC.isEmpty()) {
            strC = d();
        }
        String str = strC;
        if (g(str) >= 0 && !h()) {
            OTLogger.a("multiProfileEnabled", 3, "setOfflineDataForProfile flow ,calling enableMultiProfile.");
            new c(this.c).b();
        }
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("Setting offline data for the user : : ", 3, str, "MultiprofileConsent");
        try {
            String strF = f();
            if (!strF.isEmpty()) {
                a(strF, e());
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Unexpected error during geolocation mismatch check: "), 6, "MultiprofileConsent");
        }
        OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
        try {
            a(this.c, oTPublishersHeadlessSDK);
            OTLogger.a("MultiprofileConsent", 4, "The user's profile has been switched successfully. Profile switched to : " + str);
        } catch (JSONException e2) {
            f.a(e2, new StringBuilder("Failed to parse offline CMP data while switching to profile. Error: "), 6, "MultiprofileConsent");
        }
        if (oTCallback == null) {
            return true;
        }
        String string = this.a.b().getString("OT_CMP_BANNER_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            OTLogger.a("MultiprofileConsent", 3, "Banner data not found in raw default file, checking profile preferences.");
            Context context = this.c;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
            if (z3) {
                if (z3) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                z = true;
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                }
                z2 = z;
                if (!h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = gVar;
                }
                string = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            } else {
                z = true;
            }
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = z;
            } else {
                z2 = false;
                aVar = null;
            }
            if (!h.a) {
                if (z2) {
                    sharedPreferences = gVar;
                }
            } else if (z2) {
                sharedPreferences = gVar;
            }
            string = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
        } else {
            z = true;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            OTLogger.a("MultiprofileConsent", 6, "Failed to load offline data. Banner data is missing or corrupted.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, -2, "Failed to load offline data. Banner data is missing or corrupted.", ""));
            return false;
        }
        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 20, "Offline OT data set  successful.", string));
        return z;
    }

    public final void h(String str) {
        this.a.b().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", str).apply();
    }

    public final String f() {
        String strE = e(this.a.b().getString("OTT_COUNTRY_CODE", ""));
        String strE2 = e(this.a.b().getString("OTT_REGION_CODE", ""));
        if (com.onetrust.otpublishers.headless.Internal.d.a(strE) && com.onetrust.otpublishers.headless.Internal.d.a(strE2)) {
            OTLogger.a("MultiprofileConsent", 3, "No geolocation passed in startSDK(). Skipping geolocation mismatch check.");
            return "";
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(strE) && !com.onetrust.otpublishers.headless.Internal.d.a(strE2)) {
            return strE + "-" + strE2;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(strE)) {
            return !com.onetrust.otpublishers.headless.Internal.d.a(strE2) ? strE2 : "";
        }
        return strE;
    }

    public final String a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!com.onetrust.otpublishers.headless.Internal.d.a(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return d();
            }
        }
        return this.a.b().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0210  */
    /* JADX WARN: Code duplicated, block: B:84:0x021d  */
    public final boolean a(OTRenameProfileParams oTRenameProfileParams, String str) throws JSONException {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        e eVar2;
        JSONArray jSONArray = new JSONArray(str);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        String lowerCase = oldProfileID.toLowerCase(Locale.US);
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= jSONArray.length()) {
                i = -1;
                break;
            }
            if (lowerCase.equalsIgnoreCase(jSONArray.getString(i))) {
                break;
            }
            i++;
        }
        if (-1 != i) {
            z = true;
        } else {
            OTLogger.a("MultiprofileConsent", 5, "No user profile found with ID " + oldProfileID + ". Please pass a valid user ID to update");
            z = false;
        }
        String lowerCase2 = newProfileID.toLowerCase(Locale.US);
        int i2 = 0;
        while (true) {
            if (i2 >= jSONArray.length()) {
                i2 = -1;
                break;
            }
            if (lowerCase2.equalsIgnoreCase(jSONArray.getString(i2))) {
                break;
            }
            i2++;
        }
        if (-1 != i2) {
            OTLogger.a("MultiprofileConsent", 5, "Two users cannot have the same user ID " + newProfileID + ". Thus, pass a unique user ID");
            z2 = false;
        } else {
            z2 = true;
        }
        if (!(z && z2)) {
            return false;
        }
        OTLogger.a("MultiprofileConsent", 5, "Renaming profile ID from  " + oldProfileID + " , to " + newProfileID + " .");
        String strC = c();
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        e eVar3 = this.a;
        String string2 = eVar3.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray2 = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
            try {
                jSONArray2 = new JSONArray(string2);
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
            }
        }
        Locale locale = Locale.US;
        String lowerCase3 = newProfileID.toLowerCase(locale);
        String lowerCase4 = lowerCase3.toLowerCase(locale);
        int i3 = 0;
        while (true) {
            if (i3 >= jSONArray2.length()) {
                i3 = -1;
                break;
            }
            if (lowerCase4.equalsIgnoreCase(jSONArray2.getString(i3))) {
                break;
            }
            i3++;
        }
        if (-1 != i3) {
            return false;
        }
        String strD = d(oldProfileID.toLowerCase(locale));
        if (strD == null) {
            strD = d();
        }
        b(oldProfileID);
        OTLogger.a("MultiprofileConsent", 3, "Adding profileID " + lowerCase3 + " to the profile map.");
        jSONArray2.put(lowerCase3);
        String string3 = eVar3.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (string3 != null) {
            jSONObject = new JSONObject(string3);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put(lowerCase3, strD);
        eVar3.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray2)).apply();
        eVar3.b().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
        String newProfileID2 = oTRenameProfileParams.getNewProfileID();
        if (oldProfileID2.equalsIgnoreCase(strC)) {
            this.b.a(newProfileID2);
        }
        if (oldProfileID2.equalsIgnoreCase(string)) {
            h("");
        }
        Context context = this.c;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = h.a;
        if (z4) {
            if (z4) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string4);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z3 = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z3 = true;
            } else {
                aVar = null;
            }
        }
        Intrinsics.checkNotNullParameter(newProfileID2, "dataSubjectIdentifier");
        if (h.a && z3) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z3 ? gVar : sharedPreferences4;
        }
        sharedPreferences.edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", newProfileID2).apply();
        if (h.a && z3) {
            sharedPreferences2 = aVar;
        } else {
            sharedPreferences2 = z3 ? gVar : sharedPreferences4;
        }
        sharedPreferences2.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(oTRenameProfileParams.getIdentifierType())) {
            String identifierType = oTRenameProfileParams.getIdentifierType();
            Intrinsics.checkNotNullParameter(identifierType, "dataSubjectIdentifierType");
            if (h.a && z3) {
                sharedPreferences3 = aVar;
            } else {
                sharedPreferences3 = z3 ? gVar : sharedPreferences4;
            }
            sharedPreferences3.edit().putString("OTT_IDENTIFIER_TYPE", identifierType).apply();
        }
        if (h.a && z3) {
            sharedPreferences4 = aVar;
        } else if (z3) {
            sharedPreferences4 = gVar;
        }
        sharedPreferences4.edit().putBoolean("OT_CMP_ADD_RENAME_HEADER", true).apply();
        return true;
    }

    public static boolean a(String str, e eVar) throws JSONException {
        JSONObject jSONObject;
        String string = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e) {
                f.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
            }
        }
        Locale locale = Locale.US;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = lowerCase.toLowerCase(locale);
        int i = 0;
        while (true) {
            if (i >= jSONArray.length()) {
                i = -1;
                break;
            }
            if (lowerCase2.equalsIgnoreCase(jSONArray.getString(i))) {
                break;
            }
            i++;
        }
        if (-1 != i) {
            return false;
        }
        OTLogger.a("MultiprofileConsent", 3, "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = eVar.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (string2 != null) {
            jSONObject = new JSONObject(string2);
        } else {
            jSONObject = new JSONObject();
        }
        String string3 = eVar.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (lowerCase.equalsIgnoreCase(string3)) {
            jSONObject.put(lowerCase, string3);
        } else {
            jSONObject.put(lowerCase, UUID.randomUUID().toString());
        }
        eVar.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray)).apply();
        eVar.b().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:67:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bc  */
    public final void a(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        String str;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z;
        String string;
        String string2;
        String string3;
        e eVar2;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        e eVar4;
        String string4 = this.a.b().getString("OT_CMP_BANNER_DATA", "");
        String string5 = this.a.b().getString("OT_CMP_PC_DATA", "");
        String string6 = this.a.b().getString("OT_CMP_VENDOR_DATA", "");
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = null;
        if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string5) || TextUtils.isEmpty(string6)) {
            OTLogger.a("MultiprofileConsent", 3, "Incomplete data in raw default file, checking profile preferences.");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = h.a;
            if (z3) {
                if (z3) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "activeprofileId = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                    gVar = null;
                } else {
                    str = "activeprofileId = ";
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        gVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                str = "activeprofileId = ";
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    gVar = null;
                    z = false;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            string = TextUtils.isEmpty(string4) ? sharedPreferences.getString("OT_CMP_BANNER_DATA", "") : string4;
            string2 = TextUtils.isEmpty(string5) ? sharedPreferences.getString("OT_CMP_PC_DATA", "") : string5;
            string3 = TextUtils.isEmpty(string6) ? sharedPreferences.getString("OT_CMP_VENDOR_DATA", "") : string6;
        } else {
            string2 = string5;
            str = "activeprofileId = ";
            string3 = string6;
            string = string4;
        }
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bannerData", new JSONObject(string));
            jSONObject.put("preferenceCenterData", new JSONObject(string2));
            jSONObject.put("vendorListData", new JSONObject(string3));
            if (jSONObject.length() == 0) {
                OTLogger.a("MultiprofileConsent", 6, "Failed to construct valid offline data object.");
                return;
            }
            oTPublishersHeadlessSDK.setOTOfflineData(jSONObject);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z4 = h.a;
            if (z4) {
                if (z4) {
                    eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, str + string8);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string8);
                } else {
                    if (h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                        z2 = false;
                    }
                }
                z2 = true;
            } else {
                if (h.a) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    z2 = false;
                }
            }
            if (h.a && z2) {
                sharedPreferences2 = aVar2;
            } else if (z2) {
                sharedPreferences2 = gVar2;
            }
            sharedPreferences2.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            OTLogger.a("MultiprofileConsent", 3, "The user's profile Offline data set successfully for CMP flow");
            return;
        }
        OTLogger.a("MultiprofileConsent", 6, "Incomplete offline data found. Banner, PC, and Vendor data are all required.");
    }

    public final void a() {
        d dVar = new d(this.c);
        String string = dVar.a.b().getString("OT_MULTI_PROFILE_DELETE_ID", null);
        if (string == null || com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return;
        }
        try {
            a(string);
            OTLogger.a("authenticatedConsentFlow", 4, "Deleting the old profile : ".concat(string));
            dVar.a();
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Error on profile delete : ");
            sb.append(string);
            sb.append(" , error = ");
            f.a(e, sb, 6, "authenticatedConsentFlow");
        }
    }

    public static void a(String str, String str2) {
        String strE = e(str2);
        if (str.isEmpty()) {
            return;
        }
        if (str.equalsIgnoreCase(strE)) {
            OTLogger.a("MultiprofileConsent", 3, "Geolocation match confirmed: '" + str + "'");
            return;
        }
        OTLogger.a("MultiprofileConsent", 5, "Geolocation mismatch detected between geolocation passed and the data set. Initializing SDK with the data set by the app. Passed: '" + str + "', Offline data: '" + strE + "'");
    }
}
