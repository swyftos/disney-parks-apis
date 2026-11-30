package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.q0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.v;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class d {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final b b;
    public final Context c;

    public d(Context context) {
        this.c = context;
        if (h.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        this.b = new b(context, this.a);
    }

    public static boolean d(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) throws JSONException {
        String string = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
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
        JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        String string3 = eVar.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (lowerCase.equalsIgnoreCase(string3)) {
            jSONObject.put(lowerCase, string3);
        } else {
            jSONObject.put(lowerCase, UUID.randomUUID().toString());
        }
        eVar.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray)).apply();
        z.a(jSONObject, eVar.b().edit(), "OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP");
        return true;
    }

    public final String a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return o();
            }
        }
        return this.a.b().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    public final void b() {
        e eVar = new e(this.c);
        String string = eVar.a.b().getString("OT_MULTI_PROFILE_DELETE_ID", null);
        if (string == null || com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return;
        }
        try {
            h(string);
            OTLogger.a("authenticatedConsentFlow", 4, "Deleting the old profile : ".concat(string));
            eVar.a();
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Error on profile delete : ");
            sb.append(string);
            sb.append(" , error = ");
            b0.a(e, sb, 6, "authenticatedConsentFlow");
        }
    }

    public final void c(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        d dVar = new d(this.c);
        Context context = this.c;
        new com.onetrust.otpublishers.headless.Internal.Network.h(context).n(null, f.a(context, dVar.a), null, null, oTPublishersHeadlessSDK, false);
        new com.onetrust.otpublishers.headless.Internal.Helper.f(context).h(context, dVar.a.b().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        com.onetrust.otpublishers.headless.Internal.Helper.e.d(context, dVar.a.b().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null));
        OTLogger.a("MultiprofileConsent", 4, "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    public final boolean e(OTRenameProfileParams oTRenameProfileParams) {
        boolean z;
        String string;
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        if (com.onetrust.otpublishers.headless.Internal.d.v(oldProfileID)) {
            OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            oldProfileID = m();
            oTRenameProfileParams = OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(oldProfileID).setNewProfileID(oTRenameProfileParams.getNewProfileID()).setIdentifierType(oTRenameProfileParams.getIdentifierType()).build();
        }
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(oldProfileID)) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(newProfileID)) {
                OTLogger.a("OneTrust", 5, "Empty newProfileID passed,  Please pass a valid user ID to update.");
            } else {
                z = true;
            }
            string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (z && !com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                try {
                    return f(oTRenameProfileParams, string);
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("JSON error on renameProfile. Error = "), 6, "MultiprofileConsent");
                }
            }
            return false;
        }
        OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
        z = false;
        string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (z) {
            return f(oTRenameProfileParams, string);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:86:0x0224  */
    public final boolean f(OTRenameProfileParams oTRenameProfileParams, String str) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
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
        String strM = m();
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = this.a;
        String string2 = eVar2.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray2 = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            try {
                jSONArray2 = new JSONArray(string2);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on getting multi-profile id maps. Error = "), 6, "MultiprofileConsent");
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
        String strP = p(oldProfileID.toLowerCase(locale));
        if (strP == null) {
            strP = o();
        }
        k(oldProfileID);
        OTLogger.a("MultiprofileConsent", 3, "Adding profileID " + lowerCase3 + " to the profile map.");
        jSONArray2.put(lowerCase3);
        String string3 = eVar2.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        JSONObject jSONObject = string3 != null ? new JSONObject(string3) : new JSONObject();
        jSONObject.put(lowerCase3, strP);
        eVar2.b().edit().putString("OT_MULTI_PROFILE_ID_MAP", JSONArrayInstrumentation.toString(jSONArray2)).apply();
        eVar2.b().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
        String newProfileID2 = oTRenameProfileParams.getNewProfileID();
        if (oldProfileID2.equalsIgnoreCase(strM)) {
            this.b.a(newProfileID2);
        }
        if (oldProfileID2.equalsIgnoreCase(string)) {
            v("");
        }
        if (h.a) {
            Context context = this.c;
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z5 = h.a;
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string4);
                } else {
                    if (h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z4 = true;
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z4 = true;
                } else {
                    aVar = null;
                }
            }
            Intrinsics.checkNotNullParameter(newProfileID2, "dataSubjectIdentifier");
            if (h.a && z4) {
                sharedPreferences = aVar;
            } else {
                sharedPreferences = z4 ? hVar : sharedPreferences4;
            }
            h0.a(sharedPreferences, "OTT_DATA_SUBJECT_IDENTIFIER", newProfileID2);
            if (h.a && z4) {
                sharedPreferences2 = aVar;
            } else {
                sharedPreferences2 = z4 ? hVar : sharedPreferences4;
            }
            sharedPreferences2.edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(oTRenameProfileParams.getIdentifierType())) {
                String identifierType = oTRenameProfileParams.getIdentifierType();
                Intrinsics.checkNotNullParameter(identifierType, "dataSubjectIdentifierType");
                if (h.a && z4) {
                    sharedPreferences3 = aVar;
                } else {
                    sharedPreferences3 = z4 ? hVar : sharedPreferences4;
                }
                h0.a(sharedPreferences3, "OTT_IDENTIFIER_TYPE", identifierType);
            }
            if (h.a && z4) {
                sharedPreferences4 = aVar;
            } else if (z4) {
                sharedPreferences4 = hVar;
            }
            z3 = true;
            sharedPreferences4.edit().putBoolean("OT_CMP_ADD_RENAME_HEADER", true).apply();
        } else {
            z3 = true;
            try {
                q0 q0Var = new q0(this.c);
                q0Var.b(this.c, newProfileID2);
                q0Var.b.d(2);
                String identifierType2 = oTRenameProfileParams.getIdentifierType();
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = q0Var.b.a;
                eVar3.getClass();
                if (!com.onetrust.otpublishers.headless.Internal.d.v(identifierType2)) {
                    eVar3.b().edit().putString("OTT_IDENTIFIER_TYPE", identifierType2).apply();
                }
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("error in updating consent : "), 6, "MultiprofileConsent");
                return false;
            }
        }
        return z3;
    }

    public final boolean g(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        if (!h.a && com.onetrust.otpublishers.headless.Internal.d.v(new g(this.c).x())) {
            OTLogger.a("MultiprofileConsent", 5, "Domain data not exist.");
            if (oTCallback == null) {
                return false;
            }
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, this.c.getResources().getString(mi0.f.ott_profile_sdk_not_initialized), ""));
            return false;
        }
        String strM = m();
        if (strM.isEmpty()) {
            strM = o();
        }
        if (s(strM) >= 0 && !t()) {
            OTLogger.a("multiProfileEnabled", 3, "setOfflineDataForProfile flow ,calling enableMultiProfile.");
            new d(this.c).j();
        }
        w.a("Setting offline data for the user : : ", 3, strM, "MultiprofileConsent");
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        eVar.b().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strM).apply();
        eVar.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
        OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
        c(strM, oTPublishersHeadlessSDK);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Offline OT data set  successful.", f.a(this.c, this.a)));
        }
        return true;
    }

    public final boolean h(String str) {
        boolean z;
        String lowerCase = str.toLowerCase(Locale.US);
        String strP = p(lowerCase);
        if (com.onetrust.otpublishers.headless.Internal.d.v(strP)) {
            z = true;
        } else {
            String str2 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + strP;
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
        k(lowerCase);
        return z;
    }

    public final boolean i(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        boolean zH;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zH = h(lowerCase);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Exception on profile delete for id = ");
            sb.append(lowerCase);
            sb.append(" . Exception = ");
            b0.a(e, sb, 6, "MultiprofileConsent");
            zH = false;
        }
        if (zH) {
            if (lowerCase.equalsIgnoreCase(this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null))) {
                v("");
            }
            if (lowerCase.equalsIgnoreCase(m())) {
                u("");
                l(o(), oTPublishersHeadlessSDK, oTCallback, z, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.c.getResources().getString(mi0.f.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.c.getResources().getString(mi0.f.ott_profile_delete_profile_error), ""));
        }
        return zH;
    }

    public final void j() {
        OTLogger.a("multiProfileEnabled", 3, "enableMultiProfile called.");
        this.a.b().edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
    }

    public final void k(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string) || com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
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
            z.a(jSONObject, this.a.b().edit(), "OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP");
        }
    }

    public final boolean l(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z, String str2, String str3) {
        boolean z2;
        int iQ;
        int i;
        if (!h.a && com.onetrust.otpublishers.headless.Internal.d.v(new g(this.c).x())) {
            OTLogger.a("MultiprofileConsent", 5, "Domain data not exist.");
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, this.c.getResources().getString(mi0.f.ott_profile_sdk_not_initialized), ""));
            }
            return false;
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.c).c();
        String strO = str.isEmpty() ? o() : str;
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        if (!eVar.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            OTLogger.a("MultiprofileConsent", 5, "Multi Profile Consent is disabled. Please enable Multi Profile Consent from OneTrust Admin.");
        } else {
            if (!r(strO) || (iQ = q()) < (i = eVar.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6))) {
                int iS = s(strO);
                if (iS >= 0 && !t()) {
                    OTLogger.a("multiProfileEnabled", 3, "switchProfile flow ,calling enableMultiProfile.");
                    new d(this.c).j();
                }
                if (iS <= 0) {
                    w.a("Profile already active for the user : ", 3, strO, "MultiprofileConsent");
                    if (oTCallback != null) {
                        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 10, this.c.getResources().getString(mi0.f.ott_profile_already_active), ""));
                    }
                    return false;
                }
                w.a("Switch profile for the user : : ", 3, strO, "MultiprofileConsent");
                Context context2 = this.c;
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER");
                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER");
                eVar2.b().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strO).apply();
                eVar2.b().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
                if (!z) {
                    OTLogger.a("MultiprofileConsent", 3, "Switch profile without data download.");
                    c(strO, oTPublishersHeadlessSDK);
                    if (oTCallback != null) {
                        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(mi0.f.ott_data_parsed_with_existing_data), ""));
                    }
                    return true;
                }
                OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download.");
                String string = this.a.b().getString("OTT_BLOBLOCATION", "");
                String string2 = this.a.b().getString("OTT_DOMAIN", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string) || com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    z2 = true;
                    OTLogger.a("MultiprofileConsent", 5, "empty parameters passed");
                } else {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
                    boolean z3 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                    z2 = true;
                    x.a("isConnected = ", z3, 4, "NWUtils");
                    if (z3) {
                        String string3 = this.a.b().getString("OTT_LANG_CODE", "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.D(string3)) {
                            OTLogger.a("MultiprofileConsent", 5, this.c.getResources().getString(mi0.f.warn_invalid_lang));
                        }
                        c cVar = new c(this, oTCallback, strO, oTPublishersHeadlessSDK);
                        if (!h.a) {
                            new com.onetrust.otpublishers.headless.Internal.Network.h(this.c).i(string, string2, string3, cVar, str2, str3, oTPublishersHeadlessSDK);
                            return true;
                        }
                        com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(this.c);
                        String str4 = h.b;
                        Intrinsics.checkNotNullParameter(str4, "environment");
                        bVar.e(bVar.a, null, new com.onetrust.otpublishers.headless.cmp.api.h(bVar, str4, oTCallback));
                        return true;
                    }
                    OTLogger.a("MultiprofileConsent", 6, "Server not reachable");
                }
                OTLogger.a("MultiprofileConsent", 3, "Switch profile with data download failed, so switching profile without data download now.");
                c(strO, oTPublishersHeadlessSDK);
                if (oTCallback == null) {
                    return z2;
                }
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.c.getResources().getString(mi0.f.ott_data_parsed_with_existing_data), ""));
                return z2;
            }
            OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
            OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iQ + ", multiProfileLimit = " + i);
        }
        if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 12, this.c.getResources().getString(mi0.f.ott_profile_switch_profile_not_supported), ""));
        }
        return 0;
    }

    public final String m() {
        return this.a.b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public final String n(String str) {
        String strP = p(str);
        return strP != null ? strP : o();
    }

    public final String o() {
        String string = this.a.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        v(string2);
        return string2;
    }

    public final String p(String str) {
        String string = this.a.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    return string2;
                }
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Profile ID file name map, not found e = "), 3, "MultiprofileConsent");
            }
        }
        Context context = this.c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        String string3 = eVar.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = eVar.b().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string3) && com.onetrust.otpublishers.headless.Internal.d.v(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e2) {
                StringBuilder sbA = u.a("Error on file creation, file name = ", str, 6, "MultiprofileConsent", "Error on file creation, error = ");
                sbA.append(e2.getMessage());
                OTLogger.a("MultiprofileConsent", 6, sbA.toString());
            }
        }
        return null;
    }

    public final int q() {
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error on getting profilemap JSON. Error = "), 6, "MultiprofileConsent");
            return -1;
        }
    }

    public final boolean r(String str) {
        if (str == null) {
            return false;
        }
        String string = this.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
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
                b0.a(e, new StringBuilder("Error on getting profilemap. Error = "), 6, "MultiprofileConsent");
            }
        }
        return false;
    }

    public final int s(String str) {
        String strM = m();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strM) && strM.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.b.b(strM, str, true, true);
            return 1;
        }
        if (str == null && com.onetrust.otpublishers.headless.Internal.d.v(strM)) {
            this.b.b(strM, o(), false, false);
            return 2;
        }
        if (str == null && !com.onetrust.otpublishers.headless.Internal.d.v(strM)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.b.b(strM, o(), true, true);
        return 4;
    }

    public final boolean t() {
        return a0.a(Boolean.FALSE, this.a.b(), "OT_ENABLE_MULTI_PROFILE");
    }

    public final void u(String str) {
        this.a.b().edit().putString("OT_ACTIVE_PROFILE_ID", str.toLowerCase(Locale.US)).apply();
    }

    public final void v(String str) {
        v.a(this.a, "OT_GENERIC_PROFILE_IDENTIFIER", str);
    }
}
