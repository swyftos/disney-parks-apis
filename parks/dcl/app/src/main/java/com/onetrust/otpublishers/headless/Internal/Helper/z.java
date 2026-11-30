package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Iterator;
import org.jivesoftware.smackx.xdata.FormField;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class z {
    public com.onetrust.otpublishers.headless.Internal.Preferences.d a;
    public com.onetrust.otpublishers.headless.Internal.a b = new com.onetrust.otpublishers.headless.Internal.a();
    public Context c;
    public JSONObject d;
    public JSONObject e;
    public JSONObject f;

    public z(Context context) {
        this.c = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        a();
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String strOptString;
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            strOptString = jSONObject2.optJSONObject(str).optString("transactionType");
        } else {
            strOptString = "OPT_OUT";
            jSONObject.put("userConsentStatus", "OPT_OUT");
        }
        jSONObject.put("transactionType", strOptString);
    }

    public JSONArray a(JSONArray jSONArray, String str, JSONObject jSONObject, JSONArray jSONArray2, int i) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i).toString());
        OTLogger.a(3, "UCPurposesDataHandler", "purposeObject :" + jSONObject2);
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
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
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

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String strOptString = jSONObject.optString("id");
        jSONObject3.put("status", d(strOptString));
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

    public JSONArray b(String str) {
        String string = this.a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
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
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP options data by purposeCPId  :" + e.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    public final void b(String str, String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("topics"))) {
                JSONArray jSONArrayNames = jSONObject2.getJSONObject("topics").names();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string = jSONArrayNames.getString(i);
                    c(string.trim() + str.trim(), string, false);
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
                    a(string2, string3.trim() + str.trim() + string2.trim(), false, string3);
                }
            }
        }
    }

    public JSONArray c(String str) {
        String string = this.a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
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
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching topics data by purpose :" + e.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public int d(String str) {
        int iA = u.a(this.d, str);
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Purpose id " + str + " : " + iA);
        return iA;
    }

    public final void b(JSONArray jSONArray, JSONObject jSONObject, int i) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has("options")) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray("options");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                    this.b.a(jSONObject4, jSONObject5, "id");
                    this.b.a(jSONObject4, jSONObject5, "name");
                    this.b.a(jSONObject4, jSONObject5, "integrationKey");
                    jSONObject4.put("purposeId", strOptString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString("id") + strOptString);
                    a(jSONObject4, this.f, jSONObject5.optString("id") + strOptString);
                    jSONObject.put(jSONObject5.optString("id") + strOptString, jSONObject4);
                }
                this.a.a().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    public void c(String str, String str2, boolean z) {
        try {
            if (this.f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
                u.a(z, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
                OTLogger.a(3, "UCPurposesDataHandler", "Updated topic id: " + str2 + " with status: " + z);
                return;
            }
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update topics");
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e.getMessage());
        }
    }

    public void b(String str, String str2, boolean z) {
        try {
            if (this.f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f.optJSONObject(str);
                u.a(z, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated topic object : " + this.f.optJSONObject(str));
            u.a(this.a, this.d, this.f, this.e);
            b(this.f);
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e.getMessage());
        }
    }

    public JSONArray a(String str) {
        String string = this.a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", "");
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
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP data by purpose  :" + e.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public void b(JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit;
        String strValueOf;
        String str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("transactionType", jSONObjectOptJSONObject.optString("userConsentStatus"));
                } catch (JSONException e) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error while updating previous selection to latest selection :" + e.getMessage());
                }
            }
        }
        if (jSONObject.equals(this.d)) {
            editorEdit = this.a.a().edit();
            strValueOf = String.valueOf(this.d);
            str = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA";
        } else if (jSONObject.equals(this.f)) {
            editorEdit = this.a.a().edit();
            strValueOf = String.valueOf(this.f);
            str = "OT_UC_PURPOSES_TOPIC_SERVER_DATA";
        } else {
            if (!jSONObject.equals(this.e)) {
                return;
            }
            editorEdit = this.a.a().edit();
            strValueOf = String.valueOf(this.e);
            str = "OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA";
        }
        editorEdit.putString(str, strValueOf).apply();
    }

    public int a(String str, String str2) {
        int iA = u.a(this.f, str.trim() + str2.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Topic id " + str + " : " + iA);
        return iA;
    }

    public int a(String str, String str2, String str3) {
        int iA = u.a(this.e, str.trim() + str2.trim() + str3.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Custom Preference Options id " + str + " : " + iA);
        return iA;
    }

    public final void a() {
        String string = this.a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        try {
            this.d = new JSONObject(string);
            this.e = new JSONObject(string2);
            this.f = new JSONObject(string3);
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in initializing user state object :" + e.getMessage());
        }
    }

    public final void a(JSONArray jSONArray, JSONObject jSONObject, int i) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                this.b.a(jSONObject3, jSONObject4, "id");
                this.b.a(jSONObject3, jSONObject4, "name");
                this.b.a(jSONObject3, jSONObject4, "description");
                this.b.a(jSONObject3, jSONObject4, "selectionType");
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.b.a(jSONObject3, jSONObject4, "displayAs");
                this.b.a(jSONObject3, jSONObject4, FormField.Required.ELEMENT);
                jSONObject3.put("purposeId", strOptString);
                jSONObject.put(jSONObject4.optString("id"), jSONObject3);
            }
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefObjectToSave :" + jSONObject);
            this.a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void a(JSONObject jSONObject, JSONArray jSONArray, int i, String str) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                String str2 = jSONObject4.optString("id") + str + strOptString;
                this.b.a(jSONObject3, jSONObject4, "id");
                this.b.a(jSONObject3, jSONObject4, "label");
                jSONObject3.put("customPreferenceId", strOptString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                a(jSONObject3, this.e, str2);
                jSONObject.put(str2, jSONObject3);
            }
            this.a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArrayNames;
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
        this.a.a().edit().putString("OT_UC_PURPOSES_UI_SERVER_DATA", String.valueOf(jSONObject2)).apply();
        OTLogger.a(3, "UCPurposesDataHandler", "Saved server UCPurpose UI Data :" + this.a.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject4 = this.d;
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            while (i < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i);
                this.b.a(jSONObject5, jSONObject6, "id");
                this.b.a(jSONObject5, jSONObject6, "version");
                this.b.a(jSONObject5, jSONObject6, "label");
                this.b.a(jSONObject5, jSONObject6, "description");
                this.b.a(jSONObject5, jSONObject6, "status");
                this.b.a(jSONObject5, jSONObject6, "newVersionAvailable");
                this.b.a(jSONObject5, jSONObject6, "purposeType");
                this.b.a(jSONObject5, jSONObject6, "consentLifeSpan");
                this.b.a(jSONObject5, jSONObject6, "externalReference");
                this.b.a(jSONObject5, jSONObject6, "order");
                a(jSONObject5, this.d, jSONObject6.optString("id"));
                jSONObject5.put("defaultConsentStatus", "OPT_OUT");
                jSONObject4.put(jSONObject6.optString("id"), jSONObject5);
                i++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            this.a.a().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject4)).apply();
            OTLogger.a(3, "UCPurposesDataHandler", "Saved UC Purpose Server Data :" + this.a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject7 = new JSONObject();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                try {
                    b(jSONArrayOptJSONArray2, jSONObject7, i2);
                } catch (JSONException e) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving topics data :" + e.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Topic Data :" + this.a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject8 = new JSONObject();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    a(jSONArrayOptJSONArray3, jSONObject8, i3);
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref Data :" + this.a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e2) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in saving custom pref data :" + e2.getMessage());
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
                            a(jSONObject9, jSONArray, i5, strOptString);
                        }
                    }
                } catch (JSONException e3) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving CP options data :" + e3.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref options Data :" + this.a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        a();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("purposes");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                try {
                    a(jSONArrayOptJSONArray5.getJSONObject(i6), jSONObject3);
                } catch (JSONException e4) {
                    OTLogger.a(6, "UCPurposesDataHandler", "UCP: error while creating broadcasting object:" + e4.toString());
                }
            }
        }
        this.a.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject3)).apply();
        Context context = this.c;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3) || (jSONArrayNames = jSONObject3.names()) == null) {
            return;
        }
        for (int i7 = 0; i7 < jSONArrayNames.length(); i7++) {
            try {
                String string = jSONArrayNames.getString(i7);
                JSONObject jSONObject11 = jSONObject3.getJSONObject(string);
                OTLogger.a(4, "OTConsentChanges", "UCP: Sending " + string + " broadcast, value = " + jSONObject11);
                Intent intent = new Intent(string);
                intent.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, jSONObject11 == null ? jSONObject11.toString() : JSONObjectInstrumentation.toString(jSONObject11));
                intent.setPackage(context.getApplicationContext().getPackageName());
                context.sendBroadcast(intent);
            } catch (JSONException e5) {
                OTLogger.a(6, "OTConsentChanges", "UCP: Failed to broadcast UCP consent changes," + e5.toString());
                return;
            }
        }
    }

    public void a(String str, String str2, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.e.has(str2) && (jSONObjectOptJSONObject = this.e.optJSONObject(str2)) != null) {
                u.a(z, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated CustomPref options object : " + this.e.optJSONObject(str2));
            u.a(this.a, this.d, this.f, this.e);
            b(this.e);
            a();
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e.getMessage());
        }
    }

    public void a(String str, String str2, boolean z, String str3) {
        try {
            if (this.e.has(str2)) {
                JSONObject jSONObjectOptJSONObject = this.e.optJSONObject(str2);
                if (u.a(z, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"))) {
                    OTLogger.a(3, "UCPurposesDataHandler", "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z);
                    return;
                }
            }
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update custom preference options");
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e.getMessage());
        }
    }

    public void a(String str, boolean z) {
        try {
            if (u.a(z, this.d.optJSONObject(str), "ACTIVE", "OPT_OUT", this.d, str)) {
                OTLogger.a(3, "UCPurposesDataHandler", "Updated purpose id: " + str + " with status: " + z);
                if (z) {
                    return;
                }
                b(str, this.a.a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
            }
        } catch (JSONException e) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for purposes :" + e.getMessage());
        }
    }
}
