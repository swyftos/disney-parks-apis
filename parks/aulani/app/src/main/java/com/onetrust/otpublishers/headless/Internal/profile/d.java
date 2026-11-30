package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0156f;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Helper.D;
import com.onetrust.otpublishers.headless.Internal.Helper.E;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final b b;
    public final Context c;

    public d(Context context) {
        this.c = context;
        if (g.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        this.b = new b(context, this.a);
    }

    public final boolean a(String str) {
        boolean z;
        String lowerCase = str.toLowerCase(Locale.US);
        String strD = d(lowerCase);
        if (com.onetrust.otpublishers.headless.Internal.d.d(strD)) {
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

    public final boolean b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        boolean z2;
        int iE;
        int i;
        if (!g.a && com.onetrust.otpublishers.headless.Internal.d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.c).h())) {
            OTLogger.a("MultiprofileConsent", 5, "Domain data not exist.");
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, this.c.getResources().getString(R.string.ott_profile_sdk_not_initialized), ""));
            }
            return false;
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.c).b();
        String strD = str.isEmpty() ? d() : str;
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        if (!eVar.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            OTLogger.a("MultiprofileConsent", 5, "Multi Profile Consent is disabled. Please enable Multi Profile Consent from OneTrust Admin.");
        } else {
            if (!e(strD) || (iE = e()) < (i = eVar.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6))) {
                int iF = f(strD);
                if (iF >= 0 && !f()) {
                    OTLogger.a("multiProfileEnabled", 3, "switchProfile flow ,calling enableMultiProfile.");
                    new d(this.c).b();
                }
                if (iF <= 0) {
                    C0154d.a("Profile already active for the user : ", 3, strD, "MultiprofileConsent");
                    if (oTCallback != null) {
                        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 10, this.c.getResources().getString(R.string.ott_profile_already_active), ""));
                    }
                    return false;
                }
                C0154d.a("Switch profile for the user : : ", 3, strD, "MultiprofileConsent");
                Context context2 = this.c;
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER");
                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER");
                eVar2.b().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strD).apply();
                eVar2.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                if (!z) {
                    OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
                    a(strD, oTPublishersHeadlessSDK);
                    if (oTCallback != null) {
                        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R.string.ott_data_parsed_with_existing_data), ""));
                    }
                    return true;
                }
                OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download.");
                String string = this.a.b().getString("OTT_BLOBLOCATION", "");
                String string2 = this.a.b().getString("OTT_DOMAIN", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string) || com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    z2 = true;
                    OTLogger.a("MultiprofileConsent", 5, "empty parameters passed");
                } else {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
                    boolean z3 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                    z2 = true;
                    C0155e.a("isConnected = ", z3, 4, "NWUtils");
                    if (z3) {
                        String string3 = this.a.b().getString("OTT_LANG_CODE", "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.h(string3)) {
                            OTLogger.a("MultiprofileConsent", 5, this.c.getResources().getString(R.string.warn_invalid_lang));
                        }
                        c cVar = new c(this, oTCallback, strD, oTPublishersHeadlessSDK);
                        if (!g.a) {
                            new com.onetrust.otpublishers.headless.Internal.Network.c(this.c).a(string, string2, string3, cVar, str2, str3, oTPublishersHeadlessSDK);
                            return true;
                        }
                        com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(this.c);
                        String str4 = g.b;
                        Intrinsics.checkNotNullParameter(str4, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                        aVar.a(aVar.a, (LifecycleOwner) null, new com.onetrust.otpublishers.headless.cmp.api.g(aVar, str4, oTCallback));
                        return true;
                    }
                    OTLogger.a("MultiprofileConsent", 6, "Server not reachable");
                }
                OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download failed, so switching profile without data download now.");
                a(strD, oTPublishersHeadlessSDK);
                if (oTCallback == null) {
                    return z2;
                }
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R.string.ott_data_parsed_with_existing_data), ""));
                return z2;
            }
            OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
            OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iE + ", multiProfileLimit = " + i);
        }
        if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 12, this.c.getResources().getString(R.string.ott_profile_switch_profile_not_supported), ""));
        }
        return 0;
    }

    public final String c(String str) {
        String strD = d(str);
        return strD != null ? strD : d();
    }

    public final String d() {
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        h(string2);
        return string2;
    }

    public final boolean e(String str) {
        if (str == null) {
            return false;
        }
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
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
                C0159i.a(e, new StringBuilder("Error on getting profilemap. Error = "), 6, "MultiprofileConsent");
            }
        }
        return false;
    }

    public final boolean f() {
        return C0158h.a(Boolean.FALSE, this.a.b(), "OT_ENABLE_MULTI_PROFILE");
    }

    public final void g(String str) {
        this.a.b().edit().putString("OT_ACTIVE_PROFILE_ID", str.toLowerCase(Locale.US)).apply();
    }

    public final void h(String str) {
        C0153c.a(this.a, "OT_GENERIC_PROFILE_IDENTIFIER", str);
    }

    public final String c() {
        return this.a.b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public final String d(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    return string2;
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Profile ID file name map, not found e = "), 3, "MultiprofileConsent");
            }
        }
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        String string3 = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = eVar.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string3) && com.onetrust.otpublishers.headless.Internal.d.d(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e2) {
                OTLogger.a("MultiprofileConsent", 6, C0152b.a("Error on file creation, file name = ", str, 6, "MultiprofileConsent", "Error on file creation, error = ").append(e2.getMessage()).toString());
            }
        }
        return null;
    }

    public final boolean a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        boolean zA;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zA = a(lowerCase);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Exception on profile delete for id = ").append(lowerCase).append(" . Exception = "), 6, "MultiprofileConsent");
            zA = false;
        }
        if (zA) {
            if (lowerCase.equalsIgnoreCase(this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null))) {
                h("");
            }
            if (lowerCase.equalsIgnoreCase(c())) {
                g("");
                b(d(), oTPublishersHeadlessSDK, oTCallback, z, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.c.getResources().getString(R.string.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.c.getResources().getString(R.string.ott_profile_delete_profile_error), ""));
        }
        return zA;
    }

    public final boolean a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        if (!g.a && com.onetrust.otpublishers.headless.Internal.d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.c).h())) {
            OTLogger.a("MultiprofileConsent", 5, "Domain data not exist.");
            if (oTCallback == null) {
                return false;
            }
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, this.c.getResources().getString(R.string.ott_profile_sdk_not_initialized), ""));
            return false;
        }
        String strC = c();
        if (strC.isEmpty()) {
            strC = d();
        }
        if (f(strC) >= 0 && !f()) {
            OTLogger.a("multiProfileEnabled", 3, "setOfflineDataForProfile flow ,calling enableMultiProfile.");
            new d(this.c).b();
        }
        C0154d.a("Setting offline data for the user : : ", 3, strC, "MultiprofileConsent");
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        eVar.b().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strC).apply();
        eVar.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
        OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
        try {
            new d(this.c).a(this.c, oTPublishersHeadlessSDK);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Failed to parse offline CMP data while switching to profile. Error: "), 6, "MultiprofileConsent");
        }
        C0154d.a("The user’s profile has been switched successfully. Profile switched to : ", 4, strC, "MultiprofileConsent");
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Offline OT data set  successful.", this.a.b().getString("OT_CMP_BANNER_DATA", "")));
        }
        return true;
    }

    public final int f(String str) {
        String strC = c();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(strC) && strC.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            this.b.a(strC, str, true, true);
            return 1;
        }
        if (str == null && com.onetrust.otpublishers.headless.Internal.d.d(strC)) {
            this.b.a(strC, d(), false, false);
            return 2;
        }
        if (str == null && !com.onetrust.otpublishers.headless.Internal.d.d(strC)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.b.a(strC, d(), true, true);
        return 4;
    }

    public final int e() {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on getting profilemap JSON. Error = "), 6, "MultiprofileConsent");
            return -1;
        }
    }

    public final void b() {
        OTLogger.a("multiProfileEnabled", 3, "enableMultiProfile called.");
        this.a.b().edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
    }

    public final void b(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string) || com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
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
            this.a.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", !(jSONArray instanceof JSONArray) ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)).apply();
            C0157g.a(jSONObject, this.a.b().edit(), "OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP");
        }
    }

    public final String a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return d();
            }
        }
        return this.a.b().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    public final boolean a(OTRenameProfileParams oTRenameProfileParams) {
        boolean z;
        String string;
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        if (com.onetrust.otpublishers.headless.Internal.d.d(oldProfileID)) {
            OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            oldProfileID = c();
            oTRenameProfileParams = OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(oldProfileID).setNewProfileID(oTRenameProfileParams.getNewProfileID()).setIdentifierType(oTRenameProfileParams.getIdentifierType()).build();
        }
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (com.onetrust.otpublishers.headless.Internal.d.d(oldProfileID)) {
            OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
        } else {
            if (com.onetrust.otpublishers.headless.Internal.d.d(newProfileID)) {
                OTLogger.a("OneTrust", 5, "Empty newProfileID passed,  Please pass a valid user ID to update.");
            } else {
                z = true;
            }
            string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (z && !com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                try {
                    return a(oTRenameProfileParams, string);
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("JSON error on renameProfile. Error = "), 6, "MultiprofileConsent");
                }
            }
            return false;
        }
        z = false;
        string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (z) {
            return a(oTRenameProfileParams, string);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x021e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0222  */
    /* JADX WARN: Code duplicated, block: B:89:0x0228  */
    /* JADX WARN: Code duplicated, block: B:92:0x0239  */
    /* JADX WARN: Code duplicated, block: B:94:0x0247  */
    public final boolean a(OTRenameProfileParams oTRenameProfileParams, String str) throws JSONException {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONArray jSONArray = new JSONArray(str);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        String lowerCase = oldProfileID.toLowerCase(Locale.US);
        boolean z4 = false;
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
        h hVar = null;
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = this.a;
        String string2 = eVar3.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray2 = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            try {
                jSONArray2 = new JSONArray(string2);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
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
        eVar3.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", !(jSONArray2 instanceof JSONArray) ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2)).apply();
        eVar3.b().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
        String newProfileID2 = oTRenameProfileParams.getNewProfileID();
        if (oldProfileID2.equalsIgnoreCase(strC)) {
            this.b.a(newProfileID2);
        }
        if (oldProfileID2.equalsIgnoreCase(string)) {
            h("");
        }
        if (g.a) {
            Context context = this.c;
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z5 = g.a;
            if (z5) {
                if (z5) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string4);
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z4 = true;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z4 = true;
                } else {
                    aVar = null;
                }
            }
            Intrinsics.checkNotNullParameter(newProfileID2, "dataSubjectIdentifier");
            if (g.a && z4) {
                sharedPreferences = aVar;
            } else {
                sharedPreferences = z4 ? hVar : sharedPreferences4;
            }
            C0165o.a(sharedPreferences, "OTT_DATA_SUBJECT_IDENTIFIER", newProfileID2);
            if (g.a && z4) {
                sharedPreferences2 = aVar;
            } else {
                sharedPreferences2 = z4 ? hVar : sharedPreferences4;
            }
            sharedPreferences2.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(oTRenameProfileParams.getIdentifierType())) {
                String identifierType = oTRenameProfileParams.getIdentifierType();
                Intrinsics.checkNotNullParameter(identifierType, "dataSubjectIdentifierType");
                if (g.a && z4) {
                    sharedPreferences3 = aVar;
                } else {
                    sharedPreferences3 = z4 ? hVar : sharedPreferences4;
                }
                C0165o.a(sharedPreferences3, "OTT_IDENTIFIER_TYPE", identifierType);
            }
            if (g.a && z4) {
                sharedPreferences4 = aVar;
            } else if (z4) {
                sharedPreferences4 = hVar;
            }
            z3 = true;
            sharedPreferences4.edit().putBoolean("OT_CMP_ADD_RENAME_HEADER", true).apply();
        } else {
            z3 = true;
            try {
                w wVar = new w(this.c);
                wVar.a(this.c, newProfileID2);
                wVar.b.a(2);
                String identifierType2 = oTRenameProfileParams.getIdentifierType();
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = wVar.b.a;
                eVar4.getClass();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(identifierType2)) {
                    eVar4.b().edit().putString("OTT_IDENTIFIER_TYPE", identifierType2).apply();
                }
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("error in updating consent : "), 6, "MultiprofileConsent");
                return false;
            }
        }
        return z3;
    }

    public static boolean a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) throws JSONException {
        JSONObject jSONObject;
        String string = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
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
        eVar.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", !(jSONArray instanceof JSONArray) ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)).apply();
        C0157g.a(jSONObject, eVar.b().edit(), "OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        d dVar;
        String strD;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        d dVar2 = new d(this.c);
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = dVar2.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = g.a;
        if (z) {
            if (z) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = C0152b.a("activeprofileId = ", string, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                d dVar3 = new d(context);
                String strD2 = dVar3.d(string);
                if (strD2 == null) {
                    strD2 = dVar3.d();
                }
                C0156f.a(sbA, strD2, context, 0, sharedPreferences);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new d(context);
                    strD = dVar.d(string2);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    C0156f.a(sb, strD, context, 0, sharedPreferences);
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new d(context);
                strD = dVar.d(string3);
                if (strD == null) {
                    strD = dVar.d();
                }
                C0156f.a(sb2, strD, context, 0, sharedPreferences);
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            String string4 = eVar3.b().getString("OT_API_FETCH_STATUS_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                jSONObject = new JSONObject(string4);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting status data json, err: "), 6, "OneTrust");
        }
        String string5 = eVar3.b().getString("OTT_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
            try {
                jSONObject2 = new JSONObject(string5);
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        try {
            String string6 = eVar3.b().getString("OT_CULTURE_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                jSONObject3 = new JSONObject(string6);
            } else {
                jSONObject3 = new JSONObject();
            }
        } catch (JSONException e3) {
            C0159i.a(e3, new StringBuilder("Error while getting culture data json on getCultureData, err: "), 6, "OneTrust");
        }
        f.a(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, jSONObject4, jSONObject);
        f.a("domain", jSONObject4, jSONObject2);
        f.a("culture", jSONObject4, jSONObject3);
        new com.onetrust.otpublishers.headless.Internal.Network.c(context).a((Response<String>) null, !(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4), (OTCallback) null, (Handler) null, oTPublishersHeadlessSDK, false);
        new E(context).a(context, dVar2.a.b().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        D.a(context, dVar2.a.b().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null));
        OTLogger.a("MultiprofileConsent", 4, "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
    public final void a(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject = new JSONObject();
        String string = this.a.b().getString("OT_CMP_BANNER_DATA", "");
        String string2 = this.a.b().getString("OT_CMP_PC_DATA", "");
        String string3 = this.a.b().getString("OT_CMP_VENDOR_DATA", "");
        if (!TextUtils.isEmpty(string)) {
            jSONObject.put("bannerData", new JSONObject(string));
        }
        if (!TextUtils.isEmpty(string2)) {
            jSONObject.put("preferenceCenterData", new JSONObject(string2));
        }
        if (!TextUtils.isEmpty(string3)) {
            jSONObject.put("vendorListData", new JSONObject(string3));
        }
        oTPublishersHeadlessSDK.setOTOfflineData(jSONObject);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = g.a;
        boolean z2 = true;
        h hVar = null;
        if (z) {
            if (z) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        sharedPreferences.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
        OTLogger.a("MultiprofileConsent", 3, "The user’s profile Offline data set successfully for CMP flow");
    }

    public final void a() {
        e eVar = new e(this.c);
        String string = eVar.a.b().getString("OT_MULTI_PROFILE_DELETE_ID", null);
        if (string == null || com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return;
        }
        try {
            a(string);
            OTLogger.a("authenticatedConsentFlow", 4, "Deleting the old profile : ".concat(string));
            eVar.a();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on profile delete : ").append(string).append(" , error = "), 6, "authenticatedConsentFlow");
        }
    }
}
