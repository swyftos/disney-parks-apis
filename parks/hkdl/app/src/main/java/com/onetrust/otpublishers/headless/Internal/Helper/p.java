package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class p {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final com.onetrust.otpublishers.headless.Internal.a b = new com.onetrust.otpublishers.headless.Internal.a();
    public final Context c;
    public JSONObject d;
    public JSONObject e;
    public JSONObject f;

    public p(Context context) {
        this.c = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        e();
    }

    public static void i(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            jSONObject.put("transactionType", jSONObject2.optJSONObject(str).optString("transactionType"));
        } else {
            jSONObject.put("userConsentStatus", "OPT_OUT");
            jSONObject.put("transactionType", "OPT_OUT");
        }
    }

    public final int a(String str, String str2) {
        int iA = o.a(str.trim() + str2.trim(), this.f);
        OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Topic id " + str + " : " + iA);
        return iA;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    public final int b(String str, String str2, String str3) {
        int iOptInt;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            int iA = o.a(str.trim() + str2.trim() + str3.trim(), this.e);
            OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Custom Preference Options id " + str + " : " + iA);
            return iA;
        }
        JSONObject jSONObject = this.d;
        if (jSONObject.has(str2)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject) && jSONObjectOptJSONObject.has("userConsentOptions")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2) && jSONObjectOptJSONObject2.has(str)) {
                    iOptInt = jSONObjectOptJSONObject2.optInt(str);
                } else if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    iOptInt = -1;
                } else {
                    iOptInt = -1;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject) || !jSONObjectOptJSONObject.has("options")) {
                iOptInt = -1;
            } else {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3) || !jSONObjectOptJSONObject3.has(str)) {
                    iOptInt = -1;
                } else {
                    iOptInt = jSONObjectOptJSONObject3.optInt(str);
                }
            }
        } else {
            iOptInt = -1;
        }
        OTLogger.a("OTCMP", 3, "UCP: Consent Status for Purpose option id " + str + " : " + iOptInt);
        return iOptInt;
    }

    public final JSONArray c(String str) {
        String string = this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONObject.length(); i++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in fetching CP data by purpose  :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public final JSONArray d(JSONArray jSONArray, String str, JSONObject jSONObject, JSONArray jSONArray2, int i) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
        OTLogger.a("UCPurposesDataHandler", 3, "purposeObject :" + jSONObject2);
        String string = jSONObject.names().get(i).toString();
        JSONArray jSONArrayT = t(string);
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        for (int i2 = 0; i2 < jSONArrayT.length(); i2++) {
            JSONObject jSONObject4 = jSONArrayT.getJSONObject(i2);
            if (string.equals(jSONObject4.optString("purposeId"))) {
                jSONObject3.put("name", str);
                jSONArray4.put(jSONObject4);
                jSONObject3.put("options", jSONArray4);
            } else {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArray5 = new JSONArray();
                jSONObject2.put("topics", jSONArray5);
                jSONObject3 = jSONObject5;
                jSONArray3 = jSONArray5;
            }
        }
        if (jSONObject3.length() > 0) {
            jSONArray3.put(jSONObject3);
        }
        jSONObject2.put("topics", jSONArray3);
        JSONArray jSONArrayC = c(string);
        JSONArray jSONArray6 = new JSONArray();
        JSONArray jSONArrayN = jSONArray2;
        for (int i3 = 0; i3 < jSONArrayC.length(); i3++) {
            JSONObject jSONObject6 = jSONArrayC.getJSONObject(i3);
            String strOptString = jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE);
            JSONArray jSONArray7 = new JSONArray();
            if (string.equals(jSONObject6.optString("purposeId"))) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    strOptString = jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                    jSONArrayN = n(strOptString);
                }
                if (jSONArrayN != null) {
                    for (int i4 = 0; i4 < jSONArrayN.length(); i4++) {
                        JSONObject jSONObject7 = jSONArrayN.getJSONObject(i4);
                        if (strOptString != null && strOptString.equals(jSONObject7.optString("customPreferenceId"))) {
                            jSONArray7.put(jSONObject7);
                            jSONObject6.put("customPreferenceOptions", jSONArray7);
                        }
                    }
                }
                jSONArray6.put(jSONObject6);
                jSONObject2.put("customPreferences", jSONArray6);
            } else {
                jSONArray6 = new JSONArray();
            }
        }
        jSONObject2.put("customPreferences", jSONArray6);
        jSONArray.put(jSONObject2);
        return jSONArrayN;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007b  */
    /* JADX WARN: Code duplicated, block: B:15:0x007f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0085  */
    /* JADX WARN: Code duplicated, block: B:19:0x0096  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    public final void e() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string = this.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.a.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            Context context = this.c;
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            string = sharedPreferences.getString("OT_CMP_UCP_CONSENT_STATUS", "{}");
        }
        try {
            this.d = new JSONObject(string);
            this.e = new JSONObject(string2);
            this.f = new JSONObject(string3);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in initializing user state object :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void f(String str, String str2, String str3, boolean z) {
        try {
            if (!this.e.has(str2)) {
                OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update custom preference options");
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.e.optJSONObject(str2);
            if (!o.c(str, jSONObjectOptJSONObject.optString("customPreferenceId"), jSONObjectOptJSONObject, z)) {
                OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update custom preference options");
                return;
            }
            OTLogger.a("UCPurposesDataHandler", 3, "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in updating consent for CP options :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void g(String str, String str2, boolean z) {
        if (this.d.has(str)) {
            try {
                JSONObject jSONObjectOptJSONObject = this.d.optJSONObject(str);
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                    jSONObjectOptJSONObject2.put(str2, z ? 1 : 0);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str2, z ? 1 : 0);
                jSONObjectOptJSONObject.put("userConsentOptions", jSONObject);
            } catch (JSONException e) {
                g0.a("updateCMPCustomPrefOptions : ", e, 3, "OTCMP");
            }
        }
    }

    public final void h(String str, JSONObject jSONObject, JSONArray jSONArray, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString(DistributedTracing.NR_ID_ATTRIBUTE);
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.a("UCPurposesDataHandler", 3, "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                String str2 = jSONObject4.optString(DistributedTracing.NR_ID_ATTRIBUTE) + str + strOptString;
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b(DistributedTracing.NR_ID_ATTRIBUTE, jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("label", jSONObject3, jSONObject4);
                jSONObject3.put("customPreferenceId", strOptString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                i(str2, jSONObject3, this.e);
                jSONObject.put(str2, jSONObject3);
            }
            this.a.b().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void j(String str, boolean z) {
        try {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                JSONObject jSONObjectOptJSONObject = this.d.optJSONObject(str);
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    return;
                }
                jSONObjectOptJSONObject.put("userConsentStatus", z ? 1 : 0);
                if (z) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2)) {
                    return;
                }
                JSONArray jSONArrayNames = jSONObjectOptJSONObject2.names();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    jSONObjectOptJSONObject2.put(jSONArrayNames.getString(i), 0);
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = this.d.optJSONObject(str);
            String str2 = "ACTIVE";
            if (!this.d.has(str)) {
                OTLogger.a("UCPurposesDataHandler", 5, "Invalid ID passed to update UCP Consent values");
                return;
            }
            if (!z) {
                str2 = "OPT_OUT";
            }
            jSONObjectOptJSONObject3.put("userConsentStatus", str2);
            OTLogger.a("UCPurposesDataHandler", 3, "Updated purpose id: " + str + " with status: " + z);
            if (z) {
                return;
            }
            p(str, this.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in updating consent for purposes :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void k(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString(DistributedTracing.NR_ID_ATTRIBUTE);
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b(DistributedTracing.NR_ID_ATTRIBUTE, jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("name", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("description", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("selectionType", jSONObject3, jSONObject4);
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("displayAs", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("required", jSONObject3, jSONObject4);
                jSONObject3.put("purposeId", strOptString);
                jSONObject.put(jSONObject4.optString(DistributedTracing.NR_ID_ATTRIBUTE), jSONObject3);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "customPrefObjectToSave :" + jSONObject);
            this.a.b().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void l(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject2.put(OTVendorListMode.GENERAL, jSONObject.getJSONObject(OTVendorListMode.GENERAL));
        }
        if (jSONObject.has("description")) {
            jSONObject2.put("description", jSONObject.getJSONObject("description"));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TITLE)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_TITLE, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TITLE));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_BUTTONS, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS));
        }
        this.a.b().edit().putString("OT_UC_PURPOSES_UI_SERVER_DATA", String.valueOf(jSONObject2)).apply();
        OTLogger.a("UCPurposesDataHandler", 3, "Saved server UCPurpose UI Data :" + this.a.b().getString("OT_UC_PURPOSES_UI_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject4 = this.d;
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b(DistributedTracing.NR_ID_ATTRIBUTE, jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("version", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("label", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("description", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("status", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("newVersionAvailable", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("purposeType", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("consentLifeSpan", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("externalReference", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.b("order", jSONObject5, jSONObject6);
                i(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE), jSONObject5, this.d);
                jSONObject5.put("defaultConsentStatus", "OPT_OUT");
                jSONObject4.put(jSONObject6.optString(DistributedTracing.NR_ID_ATTRIBUTE), jSONObject5);
            }
            this.a.b().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject4)).apply();
            OTLogger.a("UCPurposesDataHandler", 3, "Saved UC Purpose Server Data :" + this.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject7 = new JSONObject();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                try {
                    r(jSONArrayOptJSONArray2, jSONObject7, i2);
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("Error in saving topics data :"), 6, "UCPurposesDataHandler");
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Topic Data :" + this.a.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject8 = new JSONObject();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    k(jSONArrayOptJSONArray3, jSONObject8, i3);
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Custom Pref Data :" + this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e2) {
            b0.a(e2, new StringBuilder("Error in saving custom pref data :"), 6, "UCPurposesDataHandler");
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject9 = this.e;
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                try {
                    JSONObject jSONObject10 = jSONArrayOptJSONArray4.getJSONObject(i4);
                    String strOptString = jSONObject10.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                    if (jSONObject10.has("customPreferences")) {
                        JSONArray jSONArray = jSONObject10.getJSONArray("customPreferences");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            h(strOptString, jSONObject9, jSONArray, i5);
                        }
                    }
                } catch (JSONException e3) {
                    b0.a(e3, new StringBuilder("Error in saving CP options data :"), 6, "UCPurposesDataHandler");
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Custom Pref options Data :" + this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        e();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("purposes");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                try {
                    m(jSONArrayOptJSONArray5.getJSONObject(i6), jSONObject3);
                } catch (JSONException e4) {
                    d0.a(e4, new StringBuilder("UCP: error while creating broadcasting object:"), 6, "UCPurposesDataHandler");
                }
            }
        }
        this.a.b().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject3)).apply();
        new l0(this.c).g(jSONObject3);
    }

    public final void m(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String strOptString = jSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE);
        jSONObject3.put("status", v(strOptString));
        if (jSONObject.has("topics")) {
            JSONArray jSONArray = jSONObject.getJSONObject("topics").getJSONArray("options");
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString2 = jSONArray.getJSONObject(i).optString(DistributedTracing.NR_ID_ATTRIBUTE, "");
                int iA = a(strOptString2, strOptString);
                if (iA == -1) {
                    iA = 0;
                }
                jSONObject4.put(strOptString2, iA);
            }
        }
        jSONObject3.put("topics", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("customPreferences");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject6 = jSONArray2.getJSONObject(i2);
                String string = jSONObject6.getString(DistributedTracing.NR_ID_ATTRIBUTE);
                JSONArray jSONArray3 = jSONObject6.getJSONArray("customPreferenceOptions");
                JSONObject jSONObject7 = new JSONObject();
                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                    String string2 = jSONArray3.getJSONObject(i3).getString(DistributedTracing.NR_ID_ATTRIBUTE);
                    int iB = b(string2, strOptString, string);
                    if (iB == -1) {
                        iB = 0;
                    }
                    jSONObject7.put(string2, iB);
                }
                jSONObject5.put(string, jSONObject7);
            }
        }
        jSONObject3.put("custom_preferences", jSONObject5);
        jSONObject2.put(strOptString, jSONObject3);
    }

    public final JSONArray n(String str) {
        String string = this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONObject.length(); i++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
                if (str.equals(jSONObject2.optString("customPreferenceId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in fetching CP options data by purposeCPId  :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0389  */
    /* JADX WARN: Code duplicated, block: B:151:0x038f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:181:0x04d5 A[PHI: r16
  0x04d5: PHI (r16v3 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r16v1 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r16v6 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:203:0x055d, B:180:0x04d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x04db A[PHI: r15
  0x04db: PHI (r15v11 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r15v9 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r15v14 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:205:0x0561, B:182:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    /* JADX WARN: Code duplicated, block: B:192:0x052c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0530  */
    /* JADX WARN: Code duplicated, block: B:195:0x0537  */
    /* JADX WARN: Code duplicated, block: B:198:0x0549  */
    /* JADX WARN: Code duplicated, block: B:200:0x0557  */
    /* JADX WARN: Code duplicated, block: B:217:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132 A[PHI: r3
  0x0132: PHI (r3v41 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r3v11 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r3v51 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:73:0x01a8, B:50:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0137 A[PHI: r14
  0x0137: PHI (r14v11 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r14v5 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r14v39 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:75:0x01ab, B:52:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x017c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:69:0x0195  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r34v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r4v10, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, org.json.JSONArray] */
    public final void o() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        String str;
        String str2;
        String str3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String str4;
        ?? r35;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str5;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        boolean z5;
        this = this;
        Context context = this.c;
        String str6 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
        String str7 = "activeprofileId = ";
        String str8 = "OTCMP";
        String str9 = "OT_ACTIVE_PROFILE_ID";
        String str10 = "OT_ENABLE_MULTI_PROFILE";
        String str11 = "OTT_DEFAULT_USER";
        String str12 = ".OT_CMP_DEFAULT_USER";
        String str13 = "";
        if (z6) {
            if (a0.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences3 = aVar;
        } else if (z) {
            sharedPreferences3 = hVar;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
        JSONObject jSONObject7 = this.d;
        editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", jSONObject7 == null ? jSONObject7.toString() : JSONObjectInstrumentation.toString(jSONObject7)).apply();
        OTLogger.a("OTCMP", 3, "UCP: saved user selections as " + this.d);
        String string2 = sharedPreferences3.getString("OT_CMP_UCP_HIERARCHY", "");
        Context context2 = this.c;
        String str14 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z7) {
                if (a0.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string3);
                    z5 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z5 = true;
                    } else {
                        aVar2 = null;
                        z5 = false;
                    }
                }
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z5 = true;
                } else {
                    aVar2 = null;
                    z5 = false;
                    hVar2 = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z5) {
                sharedPreferences = aVar2;
            } else if (z5) {
                sharedPreferences = hVar2;
            }
        } else {
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z8) {
                if (a0.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string4);
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z2 = true;
                    } else {
                        aVar2 = null;
                        z2 = false;
                    }
                }
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    z2 = false;
                    hVar2 = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar2;
            }
        }
        int i = sharedPreferences.getInt("OT_UCP_USER_CONSENT_STATUS", -1);
        JSONObject jSONObject8 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            jSONObject8 = new JSONObject(string2);
        }
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = new JSONObject();
        ?? jSONArray = new JSONArray();
        JSONObject jSONObject11 = new JSONObject();
        Iterator<String> itKeys = this.d.keys();
        while (itKeys.hasNext()) {
            itKeys = itKeys;
            String next = itKeys.next();
            str14 = str14;
            JSONObject jSONObjectOptJSONObject = this.d.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                String str15 = str7;
                int iOptInt = jSONObjectOptJSONObject.optInt("consentStatus");
                String str16 = str9;
                int iOptInt2 = jSONObjectOptJSONObject.optInt("userConsentStatus");
                String str17 = str13;
                ?? jSONObject12 = new JSONObject();
                String str18 = str10;
                JSONObject jSONObject13 = new JSONObject();
                String str19 = str11;
                String str20 = str12;
                if (iOptInt != iOptInt2) {
                    jSONObject12.put(DistributedTracing.NR_ID_ATTRIBUTE, next);
                    jSONObject12.put("status", iOptInt2 == 1);
                    jSONObject13.put("status", iOptInt2);
                } else if (i == 0) {
                    jSONObject13.put("status", iOptInt2);
                }
                if (!jSONObjectOptJSONObject.has("userConsentOptions") || com.onetrust.otpublishers.headless.Internal.a.d(jSONObject8)) {
                    str4 = str6;
                    r35 = jSONArray;
                    jSONObject = jSONObject11;
                    jSONObject2 = jSONObject10;
                    str5 = str8;
                    jSONObject3 = jSONObject13;
                    jSONObject4 = jSONObject8;
                    if (jSONObject3.length() > 0) {
                        jSONObject5 = jSONObject;
                        jSONObject5.put(next, jSONObject3);
                    } else {
                        jSONObject5 = jSONObject;
                    }
                    if (jSONObject12.length() > 0) {
                        ?? r0 = r35;
                        r0.put(jSONObject12);
                        jSONArray = r0;
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject4;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = jSONObject2;
                    } else {
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject4;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = jSONObject2;
                        jSONArray = r35;
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                    str4 = str6;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2) && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3)) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject8.optJSONObject(next);
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject4)) {
                            jSONObject4 = jSONObject8;
                            JSONArray jSONArrayNames = jSONObjectOptJSONObject4.names();
                            if (jSONArrayNames == null) {
                                str7 = str15;
                                str9 = str16;
                                str13 = str17;
                                str10 = str18;
                                str11 = str19;
                                str12 = str20;
                                str6 = str4;
                                jSONObject8 = jSONObject4;
                            } else {
                                str5 = str8;
                                ?? jSONArray2 = new JSONArray();
                                jSONObject9 = jSONObject9;
                                JSONObject jSONObject14 = new JSONObject();
                                ?? r36 = jSONArray;
                                jSONObject2 = jSONObject10;
                                int i2 = 0;
                                while (i2 < jSONObjectOptJSONObject4.length()) {
                                    String string5 = jSONArrayNames.getString(i2);
                                    int i3 = i2;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(string5);
                                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                                        jSONObject6 = jSONObjectOptJSONObject2;
                                    } else {
                                        ?? jSONObject15 = new JSONObject();
                                        JSONArray jSONArray3 = new JSONArray();
                                        JSONObject jSONObject16 = new JSONObject();
                                        int i4 = 0;
                                        while (i4 < jSONArrayOptJSONArray.length()) {
                                            String strOptString = jSONArrayOptJSONArray.optString(i4);
                                            JSONArray jSONArray4 = jSONArrayOptJSONArray;
                                            int iOptInt3 = jSONObjectOptJSONObject2.optInt(strOptString);
                                            JSONObject jSONObject17 = jSONObjectOptJSONObject2;
                                            if (iOptInt3 != jSONObjectOptJSONObject3.optInt(strOptString) && iOptInt3 > -1) {
                                                JSONObject jSONObject18 = new JSONObject();
                                                jSONObject18.put(DistributedTracing.NR_ID_ATTRIBUTE, strOptString);
                                                jSONObject18.put("status", iOptInt3 == 1);
                                                jSONArray3.put(jSONObject18);
                                            }
                                            jSONObject16.put(strOptString, iOptInt3);
                                            i4++;
                                            jSONArrayOptJSONArray = jSONArray4;
                                            jSONObjectOptJSONObject2 = jSONObject17;
                                        }
                                        jSONObject6 = jSONObjectOptJSONObject2;
                                        if (jSONArray3.length() > 0) {
                                            jSONObject15.put(DistributedTracing.NR_ID_ATTRIBUTE, string5);
                                            jSONObject15.put("options", jSONArray3);
                                        }
                                        if (jSONObject15.length() > 0) {
                                            jSONArray2.put(jSONObject15);
                                        }
                                        jSONObject14.put(string5, jSONObject16);
                                    }
                                    i2 = i3 + 1;
                                    jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4;
                                    jSONArrayNames = jSONArrayNames;
                                    jSONObject11 = jSONObject11;
                                    jSONObject13 = jSONObject13;
                                    iOptInt2 = iOptInt2;
                                    jSONObjectOptJSONObject2 = jSONObject6;
                                }
                                jSONObject = jSONObject11;
                                int i5 = iOptInt2;
                                JSONObject jSONObject19 = jSONObject13;
                                if (jSONArray2.length() > 0) {
                                    jSONObject12.put(DistributedTracing.NR_ID_ATTRIBUTE, next);
                                    jSONObject12.put("status", i5 == 1);
                                    jSONObject12.put("customPreferences", jSONArray2);
                                }
                                jSONObject3 = jSONObject19;
                                r35 = r36;
                                if (jSONObject3.has("status")) {
                                    jSONObject3.put("custom_preferences", jSONObject14);
                                    r35 = r36;
                                }
                                if (jSONObject3.length() > 0) {
                                    jSONObject5 = jSONObject;
                                    jSONObject5.put(next, jSONObject3);
                                } else {
                                    jSONObject5 = jSONObject;
                                }
                                if (jSONObject12.length() > 0) {
                                    ?? r1 = r35;
                                    r1.put(jSONObject12);
                                    jSONArray = r1;
                                    jSONObject11 = jSONObject5;
                                    str7 = str15;
                                    str9 = str16;
                                    str13 = str17;
                                    str10 = str18;
                                    str11 = str19;
                                    str12 = str20;
                                    str6 = str4;
                                    jSONObject8 = jSONObject4;
                                    str8 = str5;
                                    jSONObject9 = jSONObject9;
                                    jSONObject10 = jSONObject2;
                                } else {
                                    jSONObject11 = jSONObject5;
                                    str7 = str15;
                                    str9 = str16;
                                    str13 = str17;
                                    str10 = str18;
                                    str11 = str19;
                                    str12 = str20;
                                    str6 = str4;
                                    jSONObject8 = jSONObject4;
                                    str8 = str5;
                                    jSONObject9 = jSONObject9;
                                    jSONObject10 = jSONObject2;
                                    jSONArray = r35;
                                }
                            }
                        }
                    }
                    r35 = jSONArray;
                    jSONObject = jSONObject11;
                    jSONObject2 = jSONObject10;
                    str5 = str8;
                    jSONObject3 = jSONObject13;
                    jSONObject4 = jSONObject8;
                    if (jSONObject3.length() > 0) {
                        jSONObject5 = jSONObject;
                        jSONObject5.put(next, jSONObject3);
                    } else {
                        jSONObject5 = jSONObject;
                    }
                    if (jSONObject12.length() > 0) {
                        ?? r2 = r35;
                        r2.put(jSONObject12);
                        jSONArray = r2;
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject4;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = jSONObject2;
                    } else {
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject4;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = jSONObject2;
                        jSONArray = r35;
                    }
                }
            }
        }
        ?? r33 = jSONObject9;
        String str21 = str6;
        String str22 = str7;
        ?? r34 = jSONObject10;
        String str23 = str8;
        String str24 = str9;
        String str25 = str10;
        String str26 = str11;
        String str27 = str12;
        String str28 = str13;
        String str29 = str14;
        r34.put("ucPurposesStatus", jSONArray);
        r33.put("interactionType", "UC_PREFERENCE_CENTER_CONFIRM");
        r33.put(OTVendorUtils.CONSENT_TYPE, r34);
        OTLogger.a(str23, 3, "UCP: Broadcast Obj : " + jSONObject11);
        OTLogger.a(str23, 3, "UCP: Constructed consent payload: " + r33);
        Context context3 = this.c;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            sharedPreferences2 = context3.getSharedPreferences(str21, 0);
            boolean z9 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z9) {
                if (z9) {
                    str3 = str27;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0);
                    str2 = str26;
                } else {
                    str3 = str27;
                    str2 = str26;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0);
                }
                str = str25;
                if (a0.a(Boolean.FALSE, eVar4.b(), str)) {
                    String string6 = sharedPreferences2.getString(str24, str28);
                    OTLogger.a(str23, 3, str22 + string6);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string6);
                    hVar3 = null;
                }
                z4 = true;
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                    sharedPreferences2 = aVar3;
                } else if (z4) {
                    sharedPreferences2 = hVar3;
                }
            } else {
                str = str25;
                str2 = str26;
                str3 = str27;
            }
            if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0)).b(), str)) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                aVar3 = null;
                z4 = true;
            } else {
                hVar3 = null;
                aVar3 = null;
                z4 = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            }
            if (z4) {
                sharedPreferences2 = hVar3;
            }
        } else {
            sharedPreferences2 = context3.getSharedPreferences(str29, 0);
            boolean z10 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z10) {
                if (a0.a(Boolean.FALSE, (z10 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0)).b(), str25)) {
                    String string7 = sharedPreferences2.getString(str24, str28);
                    OTLogger.a(str23, 3, str22 + string7);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string7);
                    z3 = true;
                    hVar3 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z3 = false;
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0);
                    } else {
                        z3 = false;
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), str25)) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                        z3 = true;
                    } else {
                        hVar3 = null;
                    }
                    aVar3 = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z3 = false;
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0);
                } else {
                    z3 = false;
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), str25)) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                    z3 = true;
                } else {
                    hVar3 = null;
                }
                aVar3 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                sharedPreferences2 = aVar3;
            } else if (z3) {
                sharedPreferences2 = hVar3;
            }
        }
        sharedPreferences2.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
        new com.onetrust.otpublishers.headless.cmp.api.v(this.c).l(JSONObjectInstrumentation.toString(r33), com.onetrust.otpublishers.headless.cmp.h.b);
    }

    public final void p(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2.getJSONObject("topics"))) {
                JSONArray jSONArrayNames = jSONObject2.getJSONObject("topics").names();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string = jSONArrayNames.getString(i);
                    w(string.trim() + str.trim(), string, false);
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("custom_preferences");
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject3)) {
                return;
            }
            for (int i2 = 0; i2 < jSONObject3.length(); i2++) {
                String string2 = jSONObject3.names().getString(i2);
                JSONObject jSONObject4 = jSONObject3.getJSONObject(string2);
                for (int i3 = 0; i3 < jSONObject4.length(); i3++) {
                    String string3 = jSONObject4.names().getString(i3);
                    f(string2, string3.trim() + str.trim() + string2.trim(), string3, false);
                }
            }
        }
    }

    public final void q(String str, String str2, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.e.has(str2) && (jSONObjectOptJSONObject = this.e.optJSONObject(str2)) != null) {
                o.c(str, jSONObjectOptJSONObject.optString("customPreferenceId"), jSONObjectOptJSONObject, z);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "Updated CustomPref options object : " + this.e.optJSONObject(str2));
            o.b(this.a, this.d, this.f, this.e);
            s(this.e);
            e();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in updating consent for CP options :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void r(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString(DistributedTracing.NR_ID_ATTRIBUTE);
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has("options")) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray("options");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.b(DistributedTracing.NR_ID_ATTRIBUTE, jSONObject4, jSONObject5);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.b("name", jSONObject4, jSONObject5);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.b("integrationKey", jSONObject4, jSONObject5);
                    jSONObject4.put("purposeId", strOptString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE) + strOptString);
                    i(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE) + strOptString, jSONObject4, this.f);
                    jSONObject.put(jSONObject5.optString(DistributedTracing.NR_ID_ATTRIBUTE) + strOptString, jSONObject4);
                }
                this.a.b().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    public final void s(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("transactionType", jSONObjectOptJSONObject.optString("userConsentStatus"));
                } catch (JSONException e) {
                    b0.a(e, new StringBuilder("Error while updating previous selection to latest selection :"), 6, "UCPurposesDataHandler");
                }
            }
        }
        if (jSONObject.equals(this.d)) {
            this.a.b().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(this.d)).apply();
        } else if (jSONObject.equals(this.f)) {
            this.a.b().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(this.f)).apply();
        } else if (jSONObject.equals(this.e)) {
            this.a.b().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(this.e)).apply();
        }
    }

    public final JSONArray t(String str) {
        String string = this.a.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONObject.length(); i++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in fetching topics data by purpose :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public final void u(String str, String str2, boolean z) {
        try {
            if (this.f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
                o.c(str2, jSONObjectOptJSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE), jSONObjectOptJSONObject, z);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "Updated topic object : " + this.f.optJSONObject(str));
            o.b(this.a, this.d, this.f, this.e);
            s(this.f);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in updating consent for topics :"), 6, "UCPurposesDataHandler");
        }
    }

    public final int v(String str) {
        int iA;
        JSONObject jSONObjectOptJSONObject;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            JSONObject jSONObject = this.d;
            if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
                iA = -1;
            } else {
                iA = jSONObjectOptJSONObject.has("userConsentStatus") ? jSONObjectOptJSONObject.optInt("userConsentStatus") : jSONObjectOptJSONObject.optInt("consentStatus");
                OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str + " : " + iA);
            }
        } else {
            iA = o.a(str, this.d);
        }
        OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Purpose id " + str + " : " + iA);
        return iA;
    }

    public final void w(String str, String str2, boolean z) {
        try {
            if (!this.f.has(str)) {
                OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update topics");
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
            o.c(str2, jSONObjectOptJSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE), jSONObjectOptJSONObject, z);
            OTLogger.a("UCPurposesDataHandler", 3, "Updated topic id: " + str2 + " with status: " + z);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in updating consent for topics :"), 6, "UCPurposesDataHandler");
        }
    }
}
