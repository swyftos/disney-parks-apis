package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.i;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Internal.Helper.q;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.R$string;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class d {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.d a;
    public final b b;
    public final Context c;

    public d(Context context) {
        this.c = context;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false);
        this.a = dVar;
        this.b = new b(context, dVar);
    }

    public static boolean a(JSONArray jSONArray, String str) {
        return -1 != b(jSONArray, str);
    }

    public String a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return d();
            }
        }
        return this.a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    public final boolean a(OTRenameProfileParams oTRenameProfileParams, String str) {
        boolean z;
        boolean z2;
        JSONArray jSONArray = new JSONArray(str);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (a(jSONArray, oldProfileID)) {
            z = true;
        } else {
            OTLogger.a(5, "MultiprofileConsent", "No user profile found with ID " + oldProfileID + ". Please pass a valid user ID to update");
            z = false;
        }
        if (a(jSONArray, newProfileID)) {
            OTLogger.a(5, "MultiprofileConsent", "Two users cannot have the same user ID " + newProfileID + ". Thus, pass a unique user ID");
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && z2) {
            OTLogger.a(5, "MultiprofileConsent", "Renaming profile ID from  " + oldProfileID + " , to " + newProfileID + " .");
            String strC = c();
            String strF = f();
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = this.a;
            String string = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
            JSONArray jSONArray2 = new JSONArray();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                try {
                    jSONArray2 = new JSONArray(string);
                } catch (JSONException e) {
                    OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e.getMessage());
                }
            }
            Locale locale = Locale.US;
            String lowerCase = newProfileID.toLowerCase(locale);
            if (!a(jSONArray2, lowerCase)) {
                String strC2 = c(oldProfileID.toLowerCase(locale));
                b(oldProfileID);
                OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
                jSONArray2.put(lowerCase);
                String string2 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
                JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
                jSONObject.put(lowerCase, strC2);
                dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray2)).apply();
                dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
                String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
                String newProfileID2 = oTRenameProfileParams.getNewProfileID();
                if (oldProfileID2.equalsIgnoreCase(strC)) {
                    this.b.a(newProfileID2);
                }
                if (oldProfileID2.equalsIgnoreCase(strF)) {
                    this.a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
                }
                try {
                    i iVar = new i(this.c);
                    iVar.a(this.c, newProfileID2);
                    iVar.a(2);
                    String identifierType = oTRenameProfileParams.getIdentifierType();
                    com.onetrust.otpublishers.headless.Internal.Preferences.d dVar2 = iVar.b.a;
                    dVar2.getClass();
                    if (com.onetrust.otpublishers.headless.Internal.b.c(identifierType)) {
                        return true;
                    }
                    dVar2.a().edit().putString("OTT_IDENTIFIER_TYPE", identifierType).apply();
                    return true;
                } catch (JSONException e2) {
                    OTLogger.a(6, "MultiprofileConsent", "error in updating consent : " + e2.getMessage());
                }
            }
        }
        return false;
    }

    public boolean b() {
        String string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return true;
        }
        JSONArray jSONArray = new JSONArray(string);
        for (int i = 0; i < jSONArray.length(); i++) {
            a(jSONArray.getString(i));
        }
        return true;
    }

    public final boolean b(String str) {
        String string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string) || com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray(string);
        JSONObject jSONObject = new JSONObject(string2);
        int iB = b(jSONArray, str);
        if (-1 == iB) {
            return false;
        }
        jSONObject.remove(jSONArray.getString(iB));
        jSONArray.remove(iB);
        this.a.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray)).apply();
        this.a.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        return true;
    }

    public String c() {
        return this.a.a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public String c(String str) {
        String strD = d(str);
        return strD != null ? strD : d();
    }

    public String d() {
        String string = this.a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        g(string2);
        return string2;
    }

    public final String d(String str) {
        String string = this.a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    return string2;
                }
            } catch (JSONException e) {
                OTLogger.a(6, "MultiprofileConsent", "Error on profile ID file name map. Error = " + e.getMessage());
            }
        }
        Context context = this.c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        String string3 = sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string3) && com.onetrust.otpublishers.headless.Internal.b.c(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e2) {
                OTLogger.a(6, "MultiprofileConsent", "Error on file creation, file name = " + str);
                OTLogger.a(6, "MultiprofileConsent", "Error on file creation, error = " + e2.getMessage());
            }
        }
        return null;
    }

    public int e() {
        String string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e) {
            OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap JSON. Error = " + e.getMessage());
            return -1;
        }
    }

    public int f(String str) {
        String strC = c();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(strC) && strC.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            this.b.a(strC, str, true, true);
            return 1;
        }
        if (str == null && com.onetrust.otpublishers.headless.Internal.b.c(strC)) {
            this.b.a(strC, d(), false, false);
            return 2;
        }
        if (str == null && !com.onetrust.otpublishers.headless.Internal.b.c(strC)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.b.a(strC, d(), true, true);
        return 4;
    }

    public String f() {
        return this.a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
    }

    public void g(String str) {
        this.a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", str).apply();
    }

    public boolean g() {
        return u.a(this.a.a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false);
    }

    public static int b(JSONArray jSONArray, String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (int i = 0; i < jSONArray.length(); i++) {
            if (lowerCase.equalsIgnoreCase(jSONArray.getString(i))) {
                return i;
            }
        }
        return -1;
    }

    public boolean e(String str) {
        if (str == null) {
            return false;
        }
        String string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return !a(new JSONArray(string), str);
            } catch (JSONException e) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap. Error = " + e.getMessage());
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[Catch: Exception -> 0x0029, TRY_LEAVE, TryCatch #0 {Exception -> 0x0029, blocks: (B:3:0x0013, B:5:0x0023, B:12:0x0049, B:14:0x004f, B:11:0x0044, B:10:0x002c), top: B:70:0x0013, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    public boolean b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        String string;
        int iE;
        int i;
        JSONObject jSONObject;
        try {
            String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.c, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = "";
                }
            } else {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = "";
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            OTLogger.a(5, "MultiprofileConsent", "Domain data not exist.");
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, this.c.getResources().getString(R$string.ott_profile_sdk_not_initialized), ""));
            }
            return false;
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.c).b();
        String strD = str.isEmpty() ? d() : str;
        SharedPreferences sharedPreferences = this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (sharedPreferences.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            if (e(strD) && (iE = e()) >= (i = sharedPreferences.getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6))) {
                OTLogger.a(5, "MultiprofileConsent", "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
                OTLogger.a(3, "MultiprofileConsent", "multiProfileCount = " + iE + ", multiProfileLimit = " + i);
            } else {
                int iF = f(strD);
                if (iF >= 0 && !g()) {
                    OTLogger.a(3, "multiProfileEnabled", "switchProfile flow ,calling enableMultiProfile.");
                    com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.c, "OTT_DEFAULT_USER", false);
                    OTLogger.a(3, "multiProfileEnabled", "enableMultiProfile called.");
                    dVar.a().edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
                }
                if (iF > 0) {
                    OTLogger.a(3, "MultiprofileConsent", "Switch profile for the user : : " + strD);
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.c, "OTT_DEFAULT_USER"));
                    eVar.a.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strD).apply();
                    eVar.a.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                    if (!z) {
                        OTLogger.a(3, "MultiprofileConsent", "Switch profile without data download.");
                        a(strD, oTPublishersHeadlessSDK);
                        if (oTCallback != null) {
                            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R$string.ott_data_parsed_with_existing_data), ""));
                        }
                    } else {
                        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download.");
                        String string3 = this.a.a().getString("OTT_BLOBLOCATION", "");
                        String string4 = this.a.a().getString("OTT_DOMAIN", "");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string3) || com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                            OTLogger.a(5, "MultiprofileConsent", "empty parameters passed");
                        } else if (new com.onetrust.otpublishers.headless.Internal.Network.d().a(this.c)) {
                            String string5 = this.a.a().getString("OTT_LANG_CODE", "");
                            if (!com.onetrust.otpublishers.headless.Internal.b.g(string5)) {
                                OTLogger.a(5, "MultiprofileConsent", this.c.getResources().getString(R$string.warn_invalid_lang));
                            }
                            new com.onetrust.otpublishers.headless.Internal.Network.b(this.c).a(string3, string4, string5, new c(this, oTCallback, strD, oTPublishersHeadlessSDK), str2, str3, oTPublishersHeadlessSDK);
                        } else {
                            OTLogger.a(6, "MultiprofileConsent", "Server not reachable");
                        }
                        a(strD, oTPublishersHeadlessSDK, oTCallback);
                    }
                    return true;
                }
                OTLogger.a(3, "MultiprofileConsent", "Profile already active for the user : " + strD);
                if (oTCallback == null) {
                    return false;
                }
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 10, this.c.getResources().getString(R$string.ott_profile_already_active), ""));
                return false;
            }
        } else {
            OTLogger.a(5, "MultiprofileConsent", "Multi Profile Consent is disabled. Please enable Multi Profile Consent from OneTrust Admin.");
        }
        if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 12, this.c.getResources().getString(R$string.ott_profile_switch_profile_not_supported), ""));
        }
        return false;
    }

    public void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.c, "OTT_DEFAULT_USER", false);
        String string = dVar.a().getString("OT_MULTI_PROFILE_DELETE_ID", null);
        if (string == null || com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return;
        }
        try {
            a(string);
            OTLogger.a(4, "authenticatedConsentFlow", "Deleting the old profile : " + string);
            dVar.a().edit().remove("OT_MULTI_PROFILE_DELETE_ID").apply();
        } catch (JSONException e) {
            OTLogger.a(6, "authenticatedConsentFlow", "Error on profile delete : " + string + " , error = " + e.getMessage());
        }
    }

    public boolean a(String str) {
        String str2;
        String lowerCase = str.toLowerCase(Locale.US);
        String strD = d(lowerCase);
        boolean z = true;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(strD)) {
            String str3 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + strD;
            this.c.getSharedPreferences(str3, 0).edit().clear().apply();
            if (this.c.deleteSharedPreferences(str3)) {
                OTLogger.a(4, "MultiprofileConsent", "Profile file " + str3 + " deleted.");
                str2 = "Profile " + lowerCase + " deleted.";
            } else {
                OTLogger.a(4, "MultiprofileConsent", "Failed to delete profile file " + str3 + " .");
                str2 = "Failed to delete profile " + lowerCase + " .";
                z = false;
            }
            OTLogger.a(4, "MultiprofileConsent", str2);
        }
        b(lowerCase);
        return z;
    }

    public boolean a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        boolean zA;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zA = a(lowerCase);
        } catch (JSONException e) {
            OTLogger.a(6, "MultiprofileConsent", "Exception on profile delete for id = " + lowerCase + " . Exception = " + e.getMessage());
            zA = false;
        }
        if (zA) {
            if (lowerCase.equalsIgnoreCase(f())) {
                this.a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
            }
            if (lowerCase.equalsIgnoreCase(c())) {
                this.a.a().edit().putString("OT_ACTIVE_PROFILE_ID", "".toLowerCase(Locale.US)).apply();
                b(d(), oTPublishersHeadlessSDK, oTCallback, z, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.c.getResources().getString(R$string.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.c.getResources().getString(R$string.ott_profile_delete_profile_error), ""));
        }
        return zA;
    }

    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download failed, so switching profile without data download now.");
        a(str, oTPublishersHeadlessSDK);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(R$string.ott_data_parsed_with_existing_data), ""));
        }
    }

    public boolean a(OTRenameProfileParams oTRenameProfileParams) {
        boolean z;
        String string;
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        if (com.onetrust.otpublishers.headless.Internal.b.c(oldProfileID)) {
            OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            oldProfileID = c();
            oTRenameProfileParams = OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(oldProfileID).setNewProfileID(oTRenameProfileParams.getNewProfileID()).setIdentifierType(oTRenameProfileParams.getIdentifierType()).build();
        }
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (com.onetrust.otpublishers.headless.Internal.b.c(oldProfileID)) {
            OTLogger.a(5, "OneTrust", "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
        } else {
            if (com.onetrust.otpublishers.headless.Internal.b.c(newProfileID)) {
                OTLogger.a(5, "OneTrust", "Empty newProfileID passed,  Please pass a valid user ID to update.");
            } else {
                z = true;
            }
            string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (z && !com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                try {
                    return a(oTRenameProfileParams, string);
                } catch (JSONException e) {
                    OTLogger.a(6, "MultiprofileConsent", "JSON error on renameProfile. Error = " + e.getMessage());
                }
            }
            return false;
        }
        z = false;
        string = this.a.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (z) {
            return a(oTRenameProfileParams, string);
        }
        return false;
    }

    public final void a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.c, "OTT_DEFAULT_USER", false);
        Context context = this.c;
        new com.onetrust.otpublishers.headless.Internal.Network.b(context).a((Response<String>) null, u.a(dVar), (OTCallback) null, (Handler) null, oTPublishersHeadlessSDK, false);
        new q(context).a(context, dVar.a().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        new p(context).a(context, dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null));
        OTLogger.a(4, "MultiprofileConsent", "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    public static boolean a(String str, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        String string = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e.getMessage());
            }
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (a(jSONArray, lowerCase)) {
            return false;
        }
        OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        String string3 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!lowerCase.equalsIgnoreCase(string3)) {
            string3 = UUID.randomUUID().toString();
        }
        jSONObject.put(lowerCase, string3);
        dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray)).apply();
        dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        return true;
    }
}
