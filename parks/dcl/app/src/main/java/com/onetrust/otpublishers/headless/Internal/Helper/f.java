package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class f {
    public Context a;
    public com.onetrust.otpublishers.headless.Internal.Preferences.d b;
    public SharedPreferences c;

    public f(Context context) {
        this.a = context;
        this.c = PreferenceManager.getDefaultSharedPreferences(context);
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
    }

    public String a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getString("OT_CCPA_CATEGORY_ID", "");
    }

    public void b() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    public void c() {
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.gpp.b(context);
        if (dVar.a().getBoolean("OT_GPP_IS_ENABLED", false)) {
            b();
        } else {
            this.c.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    public static boolean a(OTGeolocationModel oTGeolocationModel, String str, boolean z) {
        String str2 = oTGeolocationModel.country;
        String str3 = oTGeolocationModel.state;
        OTLogger.a(3, "IABCCPA_Consent", "bannerLoaded country = " + str2 + " state = " + str3);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            OTLogger.a(4, "IABCCPA_Consent", "Initialized location for CCPA = " + str);
            if (OTCCPAGeolocationConstants.CA.equalsIgnoreCase(str) && (!"US".equalsIgnoreCase(str2) || !"CA".equalsIgnoreCase(str3))) {
                return false;
            }
            if (OTCCPAGeolocationConstants.US.equalsIgnoreCase(str) && !"US".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(JSONObject jSONObject) {
        String str;
        Object[] objArr;
        String strOptString = jSONObject.optString("parentCCPACategory", "");
        String strOptString2 = jSONObject.optString("ccpaGeo", "");
        boolean zOptBoolean = jSONObject.optBoolean("ccpaLspa", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("ccpaExpNotice", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("computeCCPA", false);
        this.b.a().edit().putBoolean("OT_COMPUTE_CCPA_REGION", zOptBoolean3).apply();
        OTGeolocationModel oTGeolocationModel = null;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar = null;
        if (zOptBoolean3) {
            if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                if (com.onetrust.otpublishers.headless.Internal.b.b(strOptString, this.b.a().getString("OT_UI_VALID_GROUP_IDS", ""))) {
                    Context context = this.a;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                        fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                    new com.onetrust.otpublishers.headless.gpp.b(context);
                    if (objArr != false) {
                        sharedPreferences = fVar;
                    }
                    String str2 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                    if (!this.c.contains(str2)) {
                        this.c.edit().putString(str2, "1---").apply();
                        OTLogger.a(4, "IABCCPA_Consent", "CCPA initialized? = " + this.c.contains(str2));
                    }
                    SharedPreferences.Editor editorEdit = this.b.a().edit();
                    editorEdit.putString("OT_CCPA_CATEGORY_ID", strOptString);
                    editorEdit.putString("OTT_CCPA_GEOLOCATIONS", strOptString2);
                    editorEdit.putBoolean("OTT_EXPLICIT_NOTICE", zOptBoolean2);
                    editorEdit.putBoolean("OTT_AGREEMENT_TERMS_APPLIES", zOptBoolean);
                    editorEdit.apply();
                    a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).a(strOptString) == 1, false);
                } else {
                    OTLogger.a(5, "OneTrust", "Invalid CCPA configuration. Please assign SDKs to the CCPA category or its subgroups.");
                }
            }
        } else {
            c();
            String string = this.b.a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                str = "Compute CCPA disabled for this template from OneTrust UI";
            } else {
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    oTGeolocationModel = new OTGeolocationModel();
                    try {
                        JSONObject jSONObject2 = new JSONObject(string);
                        oTGeolocationModel.country = jSONObject2.optString("country");
                        oTGeolocationModel.state = jSONObject2.optString("state");
                    } catch (JSONException e) {
                        OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e.getMessage());
                    }
                }
                if (!OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(strOptString2) && (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2) || oTGeolocationModel == null || !oTGeolocationModel.compareLocation(strOptString2))) {
                    str = "CCPA string not updated for location " + strOptString2 + " as user's location " + string + " is out of ccpa configured region";
                }
            }
            OTLogger.a(5, "OneTrust", str);
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(a())) {
            return;
        }
        new JSONArray();
        String strA = a();
        try {
            JSONObject jSONObject3 = new JSONObject(this.b.a().getString("OTT_PARENT_GROUPS", ""));
            if (jSONObject3.has(strA)) {
                JSONArray jSONArray = jSONObject3.getJSONArray(strA);
                this.b.a().edit().putString("OTT_CCPA_CUSTOM_GROUP_IDS", jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)).apply();
            }
        } catch (JSONException e2) {
            OTLogger.a(6, "IABCCPA_Consent", "Error when CCPA subgroups are fetched, err : " + e2.getMessage());
        }
    }

    public final void a(String str) {
        if (str.equals("1---")) {
            b();
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, str).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(str.charAt(1))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(str.charAt(2))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(str.charAt(3))).apply();
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x034e A[Catch: JSONException -> 0x02e5, TryCatch #0 {JSONException -> 0x02e5, blocks: (B:89:0x028e, B:90:0x0299, B:92:0x029f, B:94:0x02da, B:98:0x02ea, B:101:0x02f5, B:103:0x02fd, B:105:0x0303, B:118:0x033a, B:121:0x0359, B:120:0x034e, B:112:0x031e, B:115:0x0334, B:122:0x035d), top: B:146:0x028e }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0391  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a2  */
    public boolean a(boolean z, boolean z2) {
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean zA;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        boolean z5;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar4;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar5;
        String str;
        boolean z9;
        JSONObject jSONObject;
        String str2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z3 = true;
        } else {
            z3 = false;
            fVar = null;
        }
        new com.onetrust.otpublishers.headless.gpp.b(context);
        if (z3) {
            sharedPreferences = fVar;
        }
        if (!this.c.contains(sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            OTLogger.a(5, "IABCCPA_Consent", "Update called without initializing CCPA");
            return false;
        }
        m mVar = new m(this.a);
        OTGeolocationModel oTGeolocationModelA = mVar.a(2);
        if (oTGeolocationModelA == null) {
            oTGeolocationModelA = mVar.a(1);
        }
        OTGeolocationModel oTGeolocationModel = oTGeolocationModelA;
        String string = this.b.a().getString("OTT_CCPA_GEOLOCATIONS", OTCCPAGeolocationConstants.ALL);
        if (OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(string)) {
            zA = true;
        } else if (oTGeolocationModel != null) {
            zA = a(oTGeolocationModel, string, true);
        } else {
            OTLogger.a(6, "IABCCPA_Consent", "Geolocation data is not available");
            zA = true;
        }
        if (!zA) {
            OTLogger.a(4, "IABCCPA_Consent", "CCPA not updated for the location = " + string + " . Banner loaded location = " + oTGeolocationModel);
            return false;
        }
        String strA = a();
        if (TextUtils.isEmpty(strA)) {
            OTLogger.a(5, "IABCCPA_Consent", "CCPA Parent ID not found. Please configure CCPA Parent and its subgroups in OneTrust UI");
            return false;
        }
        StringBuilder sb = new StringBuilder("1---");
        sb.setCharAt(1, this.b.a().getBoolean("OTT_EXPLICIT_NOTICE", false) ? 'Y' : 'N');
        sb.setCharAt(3, this.b.a().getBoolean("OTT_AGREEMENT_TERMS_APPLIES", false) ? 'Y' : 'N');
        Context context2 = this.a;
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z4 = true;
        } else {
            z4 = false;
            fVar2 = null;
        }
        String strA2 = a();
        if (z4) {
            sharedPreferences2 = fVar2;
        }
        String string2 = sharedPreferences2.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            z5 = false;
        } else {
            try {
                Locale locale = Locale.ENGLISH;
                if (new JSONObject(string2.toLowerCase(locale)).has(strA2.toLowerCase(locale))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } catch (Exception e) {
                OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e.getMessage());
            }
        }
        sb.setCharAt(2, (z5 || z) ? 'N' : 'Y');
        Context context3 = this.a;
        SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, "OTT_DEFAULT_USER", false).a();
        Boolean bool2 = Boolean.FALSE;
        if (u.a(sharedPreferencesA2.getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
            fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z6 = true;
        } else {
            z6 = false;
            fVar3 = null;
        }
        new com.onetrust.otpublishers.headless.gpp.b(context3);
        if (z6) {
            sharedPreferences3 = fVar3;
        }
        boolean z10 = sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false);
        String string3 = sb.toString();
        if (string3.equals("1---")) {
            b();
        } else if (com.onetrust.otpublishers.headless.Internal.b.c(string3) || !z10) {
            this.c.edit().putString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, string3).apply();
        } else {
            a(string3);
        }
        OTLogger.a(4, "IABCCPA_Consent", "IAB CCPA string set with value = " + string3);
        if (!z2) {
            return true;
        }
        Context context4 = this.a;
        SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
            fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z7 = true;
        } else {
            z7 = false;
            fVar4 = null;
        }
        if (z7) {
            sharedPreferences4 = fVar4;
        }
        String string4 = sharedPreferences4.getString("OTT_CCPA_CUSTOM_GROUP_IDS", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
            jSONArray2 = null;
        } else {
            try {
                JSONArray jSONArray3 = new JSONArray(string4);
                jSONArray = new JSONArray();
                for (int i = 0; i < jSONArray3.length(); i++) {
                    Context context5 = this.a;
                    SharedPreferences sharedPreferences5 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (u.a(context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                        fVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context5, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z8 = true;
                    } else {
                        z8 = false;
                        fVar5 = null;
                    }
                    String string5 = jSONArray3.get(i).toString();
                    if (z8) {
                        sharedPreferences5 = fVar5;
                    }
                    String string6 = sharedPreferences5.getString("OTT_CONSENT_STATUS", "");
                    if (string6 == null || com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                        str = "customGroup Value not set.";
                    } else {
                        Locale locale2 = Locale.ENGLISH;
                        String lowerCase = string5.toLowerCase(locale2);
                        try {
                            jSONObject = new JSONObject(string6.toLowerCase(locale2));
                            try {
                                z9 = jSONObject.has(lowerCase);
                            } catch (JSONException unused) {
                                str = "error in json parsing for customGroup Value = " + jSONObject;
                                OTLogger.a(4, "OTSPUtils", str);
                            }
                        } catch (JSONException unused2) {
                            jSONObject = null;
                        }
                        if (z9 || com.onetrust.otpublishers.headless.Internal.b.b(jSONArray3.get(i).toString(), sharedPreferences4.getString("OT_UI_VALID_GROUP_IDS", ""))) {
                            jSONArray.put(jSONArray3.get(i).toString());
                        }
                    }
                    OTLogger.a(4, "OTSPUtils", str);
                    if (z9) {
                        jSONArray.put(jSONArray3.get(i).toString());
                    } else {
                        jSONArray.put(jSONArray3.get(i).toString());
                    }
                }
                OTLogger.a(3, "IABCCPA_Consent", "Groups belong to CCPA category : " + jSONArray);
            } catch (JSONException e2) {
                OTLogger.a(6, "IABCCPA_Consent", "Error while fetching CCPA groups, err : " + e2.toString());
                jSONArray = null;
            }
            if (jSONArray != null) {
                jSONArray2 = jSONArray;
            } else {
                jSONArray2 = null;
            }
        }
        if (jSONArray2 == null || jSONArray2.length() == 0) {
            str2 = "Subgroups belong to CCPA category not found";
        } else {
            try {
                j jVar = new j(this.a);
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    jVar.a(jSONArray2.get(i2).toString(), z);
                }
                jVar.a(strA, z);
                jVar.a(false, false);
                return true;
            } catch (JSONException e3) {
                str2 = "Could not update the consent for CCPA groups, err : " + e3.getMessage();
            }
        }
        OTLogger.a(6, "IABCCPA_Consent", str2);
        return true;
    }
}
