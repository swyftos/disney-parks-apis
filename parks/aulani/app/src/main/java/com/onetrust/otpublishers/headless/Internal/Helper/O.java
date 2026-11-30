package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class O {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final com.onetrust.otpublishers.headless.Internal.a b = new com.onetrust.otpublishers.headless.Internal.a();
    public final Context c;
    public JSONObject d;
    public JSONObject e;
    public JSONObject f;

    public O(Context context) {
        this.c = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    public final int a(String str, String str2, String str3) {
        int iOptInt;
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            int iA = N.a(str.trim() + str2.trim() + str3.trim(), this.e);
            OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Custom Preference Options id " + str + " : " + iA);
            return iA;
        }
        JSONObject jSONObject = this.d;
        if (jSONObject.has(str2)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) && jSONObjectOptJSONObject.has("userConsentOptions")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) && jSONObjectOptJSONObject2.has(str)) {
                    iOptInt = jSONObjectOptJSONObject2.optInt(str);
                } else if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    iOptInt = -1;
                } else {
                    iOptInt = -1;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) || !jSONObjectOptJSONObject.has("options")) {
                iOptInt = -1;
            } else {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3) || !jSONObjectOptJSONObject3.has(str)) {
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

    public final void b(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has("options")) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray("options");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.a("id", jSONObject4, jSONObject5);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.a("name", jSONObject4, jSONObject5);
                    this.b.getClass();
                    com.onetrust.otpublishers.headless.Internal.a.a("integrationKey", jSONObject4, jSONObject5);
                    jSONObject4.put("purposeId", strOptString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString("id") + strOptString);
                    a(jSONObject5.optString("id") + strOptString, jSONObject4, this.f);
                    jSONObject.put(jSONObject5.optString("id") + strOptString, jSONObject4);
                }
                this.a.b().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    public final JSONArray c(String str) {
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
            C0159i.a(e, new StringBuilder("Error in fetching topics data by purpose :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public final int d(String str) {
        int iA;
        JSONObject jSONObjectOptJSONObject;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            JSONObject jSONObject = this.d;
            if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
                iA = -1;
            } else {
                iA = jSONObjectOptJSONObject.has("userConsentStatus") ? jSONObjectOptJSONObject.optInt("userConsentStatus") : jSONObjectOptJSONObject.optInt("consentStatus");
                OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str + " : " + iA);
            }
        } else {
            iA = N.a(str, this.d);
        }
        OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Purpose id " + str + " : " + iA);
        return iA;
    }

    public final void d(String str, String str2, boolean z) {
        try {
            if (this.f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
                N.a(str2, jSONObjectOptJSONObject.optString("id"), jSONObjectOptJSONObject, z);
                OTLogger.a("UCPurposesDataHandler", 3, "Updated topic id: " + str2 + " with status: " + z);
                return;
            }
            OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update topics");
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in updating consent for topics :"), 6, "UCPurposesDataHandler");
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0080  */
    /* JADX WARN: Code duplicated, block: B:15:0x0086  */
    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a5  */
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string = this.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.a.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            Context context = this.c;
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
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
            C0159i.a(e, new StringBuilder("Error in initializing user state object :"), 6, "UCPurposesDataHandler");
        }
    }

    public final JSONArray b(String str) {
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
            C0159i.a(e, new StringBuilder("Error in fetching CP options data by purposeCPId  :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String strOptString = jSONObject.optString("id");
        jSONObject3.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, d(strOptString));
        if (jSONObject.has("topics")) {
            JSONArray jSONArray = jSONObject.getJSONObject("topics").getJSONArray("options");
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString2 = jSONArray.getJSONObject(i).optString("id", "");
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
                String string = jSONObject6.getString("id");
                JSONArray jSONArray3 = jSONObject6.getJSONArray("customPreferenceOptions");
                JSONObject jSONObject7 = new JSONObject();
                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                    String string2 = jSONArray3.getJSONObject(i3).getString("id");
                    int iA2 = a(string2, strOptString, string);
                    if (iA2 == -1) {
                        iA2 = 0;
                    }
                    jSONObject7.put(string2, iA2);
                }
                jSONObject5.put(string, jSONObject7);
            }
        }
        jSONObject3.put("custom_preferences", jSONObject5);
        jSONObject2.put(strOptString, jSONObject3);
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject2.put(OTVendorListMode.GENERAL, jSONObject.getJSONObject(OTVendorListMode.GENERAL));
        }
        if (jSONObject.has("description")) {
            jSONObject2.put("description", jSONObject.getJSONObject("description"));
        }
        if (jSONObject.has("title")) {
            jSONObject2.put("title", jSONObject.getJSONObject("title"));
        }
        if (jSONObject.has("buttons")) {
            jSONObject2.put("buttons", jSONObject.getJSONObject("buttons"));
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
                com.onetrust.otpublishers.headless.Internal.a.a("id", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("version", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("label", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("description", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("newVersionAvailable", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("purposeType", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("consentLifeSpan", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("externalReference", jSONObject5, jSONObject6);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("order", jSONObject5, jSONObject6);
                a(jSONObject6.optString("id"), jSONObject5, this.d);
                jSONObject5.put("defaultConsentStatus", "OPT_OUT");
                jSONObject4.put(jSONObject6.optString("id"), jSONObject5);
            }
            this.a.b().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject4)).apply();
            OTLogger.a("UCPurposesDataHandler", 3, "Saved UC Purpose Server Data :" + this.a.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject7 = new JSONObject();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                try {
                    b(jSONArrayOptJSONArray2, jSONObject7, i2);
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error in saving topics data :"), 6, "UCPurposesDataHandler");
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Topic Data :" + this.a.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject8 = new JSONObject();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    a(jSONArrayOptJSONArray3, jSONObject8, i3);
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Custom Pref Data :" + this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error in saving custom pref data :"), 6, "UCPurposesDataHandler");
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject9 = this.e;
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                try {
                    JSONObject jSONObject10 = jSONArrayOptJSONArray4.getJSONObject(i4);
                    String strOptString = jSONObject10.optString("id");
                    if (jSONObject10.has("customPreferences")) {
                        JSONArray jSONArray = jSONObject10.getJSONArray("customPreferences");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            a(strOptString, jSONObject9, jSONArray, i5);
                        }
                    }
                } catch (JSONException e3) {
                    C0159i.a(e3, new StringBuilder("Error in saving CP options data :"), 6, "UCPurposesDataHandler");
                }
                OTLogger.a("UCPurposesDataHandler", 3, "Saved server Custom Pref options Data :" + this.a.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        a();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("purposes");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                try {
                    a(jSONArrayOptJSONArray5.getJSONObject(i6), jSONObject3);
                } catch (JSONException e4) {
                    C0161k.a(e4, new StringBuilder("UCP: error while creating broadcasting object:"), 6, "UCPurposesDataHandler");
                }
            }
        }
        this.a.b().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).apply();
        new r(this.c).d(jSONObject3);
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            jSONObject.put("transactionType", jSONObject2.optJSONObject(str).optString("transactionType"));
        } else {
            jSONObject.put("userConsentStatus", "OPT_OUT");
            jSONObject.put("transactionType", "OPT_OUT");
        }
    }

    public final void a(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("id", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("name", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("description", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("selectionType", jSONObject3, jSONObject4);
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("displayAs", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("required", jSONObject3, jSONObject4);
                jSONObject3.put("purposeId", strOptString);
                jSONObject.put(jSONObject4.optString("id"), jSONObject3);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "customPrefObjectToSave :" + jSONObject);
            this.a.b().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void a(String str, JSONObject jSONObject, JSONArray jSONArray, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.a("UCPurposesDataHandler", 3, "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                String str2 = jSONObject4.optString("id") + str + strOptString;
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("id", jSONObject3, jSONObject4);
                this.b.getClass();
                com.onetrust.otpublishers.headless.Internal.a.a("label", jSONObject3, jSONObject4);
                jSONObject3.put("customPreferenceId", strOptString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                a(str2, jSONObject3, this.e);
                jSONObject.put(str2, jSONObject3);
            }
            this.a.b().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final JSONArray a(String str) {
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
            C0159i.a(e, new StringBuilder("Error in fetching CP data by purpose  :"), 6, "UCPurposesDataHandler");
        }
        OTLogger.a("UCPurposesDataHandler", 3, "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public final void c(String str, String str2, boolean z) {
        try {
            if (this.f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
                N.a(str2, jSONObjectOptJSONObject.optString("id"), jSONObjectOptJSONObject, z);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "Updated topic object : " + this.f.optJSONObject(str));
            N.a(this.a, this.d, this.f, this.e);
            b(this.f);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in updating consent for topics :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void b(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("topics"))) {
                JSONArray jSONArrayNames = jSONObject2.getJSONObject("topics").names();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string = jSONArrayNames.getString(i);
                    d(string.trim() + str.trim(), string, false);
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("custom_preferences");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                return;
            }
            for (int i2 = 0; i2 < jSONObject3.length(); i2++) {
                String string2 = jSONObject3.names().getString(i2);
                JSONObject jSONObject4 = jSONObject3.getJSONObject(string2);
                for (int i3 = 0; i3 < jSONObject4.length(); i3++) {
                    String string3 = jSONObject4.names().getString(i3);
                    a(string2, string3.trim() + str.trim() + string2.trim(), string3, false);
                }
            }
        }
    }

    public final void b(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("transactionType", jSONObjectOptJSONObject.optString("userConsentStatus"));
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error while updating previous selection to latest selection :"), 6, "UCPurposesDataHandler");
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

    public final JSONArray a(JSONArray jSONArray, String str, JSONObject jSONObject, JSONArray jSONArray2, int i) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
        OTLogger.a("UCPurposesDataHandler", 3, "purposeObject :" + jSONObject2);
        String string = jSONObject.names().get(i).toString();
        JSONArray jSONArrayC = c(string);
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        for (int i2 = 0; i2 < jSONArrayC.length(); i2++) {
            JSONObject jSONObject4 = jSONArrayC.getJSONObject(i2);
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
        JSONArray jSONArrayA = a(string);
        JSONArray jSONArray6 = new JSONArray();
        JSONArray jSONArrayB = jSONArray2;
        for (int i3 = 0; i3 < jSONArrayA.length(); i3++) {
            JSONObject jSONObject6 = jSONArrayA.getJSONObject(i3);
            String strOptString = jSONObject6.optString("id");
            JSONArray jSONArray7 = new JSONArray();
            if (string.equals(jSONObject6.optString("purposeId"))) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    strOptString = jSONObject6.optString("id");
                    jSONArrayB = b(strOptString);
                }
                if (jSONArrayB != null) {
                    for (int i4 = 0; i4 < jSONArrayB.length(); i4++) {
                        JSONObject jSONObject7 = jSONArrayB.getJSONObject(i4);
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
        return jSONArrayB;
    }

    public final void a(String str, boolean z) {
        try {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                JSONObject jSONObjectOptJSONObject = this.d.optJSONObject(str);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    return;
                }
                jSONObjectOptJSONObject.put("userConsentStatus", z ? 1 : 0);
                if (z) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                    return;
                }
                JSONArray jSONArrayNames = jSONObjectOptJSONObject2.names();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    jSONObjectOptJSONObject2.put(jSONArrayNames.getString(i), 0);
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = this.d.optJSONObject(str);
            JSONObject jSONObject = this.d;
            String str2 = ConstantsKt.DEVICE_STATUS_ACTIVE;
            if (jSONObject.has(str)) {
                if (!z) {
                    str2 = "OPT_OUT";
                }
                jSONObjectOptJSONObject3.put("userConsentStatus", str2);
                OTLogger.a("UCPurposesDataHandler", 3, "Updated purpose id: " + str + " with status: " + z);
                if (z) {
                    return;
                }
                b(str, this.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
                return;
            }
            OTLogger.a("UCPurposesDataHandler", 5, "Invalid ID passed to update UCP Consent values");
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in updating consent for purposes :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void b(String str, String str2, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.e.has(str2) && (jSONObjectOptJSONObject = this.e.optJSONObject(str2)) != null) {
                N.a(str, jSONObjectOptJSONObject.optString("customPreferenceId"), jSONObjectOptJSONObject, z);
            }
            OTLogger.a("UCPurposesDataHandler", 3, "Updated CustomPref options object : " + this.e.optJSONObject(str2));
            N.a(this.a, this.d, this.f, this.e);
            b(this.e);
            a();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in updating consent for CP options :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void a(String str, String str2, String str3, boolean z) {
        try {
            if (this.e.has(str2)) {
                JSONObject jSONObjectOptJSONObject = this.e.optJSONObject(str2);
                if (N.a(str, jSONObjectOptJSONObject.optString("customPreferenceId"), jSONObjectOptJSONObject, z)) {
                    OTLogger.a("UCPurposesDataHandler", 3, "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z);
                    return;
                } else {
                    OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update custom preference options");
                    return;
                }
            }
            OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update custom preference options");
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in updating consent for CP options :"), 6, "UCPurposesDataHandler");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0390  */
    /* JADX WARN: Code duplicated, block: B:151:0x0396  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:180:0x04de A[PHI: r16
  0x04de: PHI (r16v3 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r16v1 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r16v6 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:202:0x0566, B:179:0x04dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x04e4 A[PHI: r15
  0x04e4: PHI (r15v14 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r15v12 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r15v17 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:204:0x056a, B:181:0x04e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:191:0x0536  */
    /* JADX WARN: Code duplicated, block: B:193:0x053a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0541  */
    /* JADX WARN: Code duplicated, block: B:197:0x0553  */
    /* JADX WARN: Code duplicated, block: B:198:0x055f  */
    /* JADX WARN: Code duplicated, block: B:220:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x010a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138 A[PHI: r3
  0x0138: PHI (r3v41 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r3v11 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r3v51 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:73:0x01ae, B:50:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x013d A[PHI: r14
  0x013d: PHI (r14v12 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r14v5 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r14v40 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:75:0x01b1, B:52:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:68:0x019b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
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
    public final void b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String string;
        String str;
        String str2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        String str4;
        ?? r35;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str5;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        this = this;
        Context context = this.c;
        String str6 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
        String str7 = "activeprofileId = ";
        String str8 = "OTCMP";
        String str9 = "OT_ACTIVE_PROFILE_ID";
        String str10 = "OT_ENABLE_MULTI_PROFILE";
        String str11 = ".OT_CMP_DEFAULT_USER";
        String str12 = "OTT_DEFAULT_USER";
        String str13 = "";
        if (z6) {
            if (z6) {
                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences3 = aVar;
        } else if (z) {
            sharedPreferences3 = hVar;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
        JSONObject jSONObject7 = this.d;
        editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", !(jSONObject7 instanceof JSONObject) ? jSONObject7.toString() : JSONObjectInstrumentation.toString(jSONObject7)).apply();
        OTLogger.a("OTCMP", 3, "UCP: saved user selections as " + this.d);
        String string3 = sharedPreferences3.getString("OT_CMP_UCP_HIERARCHY", "");
        Context context2 = this.c;
        String str14 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z7) {
                if (z7) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string4);
                    z5 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z5 = true;
                } else {
                    aVar2 = null;
                    z5 = false;
                    hVar2 = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                sharedPreferences = aVar2;
            } else if (z5) {
                sharedPreferences = hVar2;
            }
        } else {
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z8 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z8) {
                if (z8) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string5);
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    z2 = false;
                    hVar2 = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences = aVar2;
            } else if (z2) {
                sharedPreferences = hVar2;
            }
        }
        int i = sharedPreferences.getInt("OT_UCP_USER_CONSENT_STATUS", -1);
        JSONObject jSONObject8 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            jSONObject8 = new JSONObject(string3);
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
                String str19 = str12;
                String str20 = str11;
                if (iOptInt != iOptInt2) {
                    jSONObject12.put("id", next);
                    jSONObject12.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, iOptInt2 == 1);
                    jSONObject13.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, iOptInt2);
                } else if (i == 0) {
                    jSONObject13.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, iOptInt2);
                }
                if (jSONObjectOptJSONObject.has("userConsentOptions") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject8)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                    str4 = str6;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject8.optJSONObject(next);
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject4)) {
                            jSONObject4 = jSONObject8;
                            JSONArray jSONArrayNames = jSONObjectOptJSONObject4.names();
                            if (jSONArrayNames == null) {
                                str7 = str15;
                                str9 = str16;
                                str13 = str17;
                                str10 = str18;
                                str12 = str19;
                                str11 = str20;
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
                                    String string6 = jSONArrayNames.getString(i2);
                                    int i3 = i2;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(string6);
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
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
                                                jSONObject18.put("id", strOptString);
                                                jSONObject18.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, iOptInt3 == 1);
                                                jSONArray3.put(jSONObject18);
                                            }
                                            jSONObject16.put(strOptString, iOptInt3);
                                            i4++;
                                            jSONArrayOptJSONArray = jSONArray4;
                                            jSONObjectOptJSONObject2 = jSONObject17;
                                        }
                                        jSONObject6 = jSONObjectOptJSONObject2;
                                        if (jSONArray3.length() > 0) {
                                            jSONObject15.put("id", string6);
                                            jSONObject15.put("options", jSONArray3);
                                        }
                                        if (jSONObject15.length() > 0) {
                                            jSONArray2.put(jSONObject15);
                                        }
                                        jSONObject14.put(string6, jSONObject16);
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
                                    jSONObject12.put("id", next);
                                    jSONObject12.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, i5 == 1);
                                    jSONObject12.put("customPreferences", jSONArray2);
                                }
                                jSONObject3 = jSONObject19;
                                r35 = r36;
                                if (jSONObject3.has(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)) {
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
                                    ?? r0 = r35;
                                    r0.put(jSONObject12);
                                    jSONArray = r0;
                                    jSONObject11 = jSONObject5;
                                    str7 = str15;
                                    str9 = str16;
                                    str13 = str17;
                                    str10 = str18;
                                    str12 = str19;
                                    str11 = str20;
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
                                    str12 = str19;
                                    str11 = str20;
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
                        ?? r1 = r35;
                        r1.put(jSONObject12);
                        jSONArray = r1;
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str12 = str19;
                        str11 = str20;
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
                        str12 = str19;
                        str11 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject4;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = jSONObject2;
                        jSONArray = r35;
                    }
                } else {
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
                        ?? r2 = r35;
                        r2.put(jSONObject12);
                        jSONArray = r2;
                        jSONObject11 = jSONObject5;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str12 = str19;
                        str11 = str20;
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
                        str12 = str19;
                        str11 = str20;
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
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            sharedPreferences2 = context3.getSharedPreferences(str21, 0);
            boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z9) {
                if (z9) {
                    str3 = str26;
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0);
                    str2 = str27;
                } else {
                    str3 = str26;
                    str2 = str27;
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0);
                }
                str = str25;
                if (C0158h.a(Boolean.FALSE, eVar7.b(), str)) {
                    String string7 = sharedPreferences2.getString(str24, str28);
                    OTLogger.a(str23, 3, str22 + string7);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string7);
                    hVar3 = null;
                }
                z4 = true;
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z4) {
                    sharedPreferences2 = aVar3;
                } else if (z4) {
                    sharedPreferences2 = hVar3;
                }
            } else {
                str = str25;
                str2 = str27;
                str3 = str26;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0);
            } else {
                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar6.b(), str)) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                aVar3 = null;
                z4 = true;
            } else {
                hVar3 = null;
                aVar3 = null;
                z4 = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            }
            if (z4) {
                sharedPreferences2 = hVar3;
            }
        } else {
            sharedPreferences2 = context3.getSharedPreferences(str29, 0);
            boolean z10 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z10) {
                if (z10) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar5.b(), str25)) {
                    String string8 = sharedPreferences2.getString(str24, str28);
                    OTLogger.a(str23, 3, str22 + string8);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string8);
                    z3 = true;
                    hVar3 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        z3 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0);
                    } else {
                        z3 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), str25)) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                        z3 = true;
                    } else {
                        hVar3 = null;
                    }
                    aVar3 = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    z3 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str26, 0);
                } else {
                    z3 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str27, 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), str25)) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str24, str28));
                    z3 = true;
                } else {
                    hVar3 = null;
                }
                aVar3 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                sharedPreferences2 = aVar3;
            } else if (z3) {
                sharedPreferences2 = hVar3;
            }
        }
        sharedPreferences2.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
        com.onetrust.otpublishers.headless.cmp.api.o oVar = new com.onetrust.otpublishers.headless.cmp.api.o(this.c);
        if (r33 instanceof JSONObject) {
            string = JSONObjectInstrumentation.toString((JSONObject) r33);
        } else {
            string = r33.toString();
        }
        oVar.a(string, com.onetrust.otpublishers.headless.cmp.g.b);
    }

    public final int a(String str, String str2) {
        int iA = N.a(str.trim() + str2.trim(), this.f);
        OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Topic id " + str + " : " + iA);
        return iA;
    }

    public final void a(String str, String str2, boolean z) {
        if (this.d.has(str)) {
            try {
                JSONObject jSONObjectOptJSONObject = this.d.optJSONObject(str);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str2, z ? 1 : 0);
                    jSONObjectOptJSONObject.put("userConsentOptions", jSONObject);
                    return;
                }
                jSONObjectOptJSONObject2.put(str2, z ? 1 : 0);
            } catch (JSONException e) {
                C0164n.a("updateCMPCustomPrefOptions : ", e, 3, "OTCMP");
            }
        }
    }
}
