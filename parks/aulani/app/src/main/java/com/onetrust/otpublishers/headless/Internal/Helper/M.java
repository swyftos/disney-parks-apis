package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class M {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public final O c;

    public M(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new O(context);
    }

    public final JSONArray a() {
        String string = this.b.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        String string2 = this.b.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        String string3 = this.b.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            a(new JSONObject(string), new JSONObject(string2), new JSONObject(string3), jSONArray);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in fetching saved ucp data :"), 6, "UCPConsentLoggingData");
        }
        OTLogger.a("UCPConsentLoggingData", 3, "UCP consent payload :" + jSONArray);
        return jSONArray;
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray) {
        int i;
        char c;
        JSONArray jSONArrayA = null;
        JSONObject jSONObjectOptJSONObject = null;
        int i2 = 0;
        while (i2 < jSONObject.length()) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                String strOptString = jSONObject.getJSONObject(jSONObject.names().get(i2).toString()).optString("id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject(strOptString);
                String strOptString2 = ((JSONObject) Objects.requireNonNull(jSONObjectOptJSONObject)).optString("id");
                jSONObject4.put("id", strOptString2);
                if (jSONObjectOptJSONObject.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE)) {
                    jSONObject4.put("TransactionType", "CONFIRMED");
                } else {
                    jSONObject4.put("TransactionType", "OPT_OUT");
                }
                try {
                    a(jSONObject3, jSONObject4, jSONObjectOptJSONObject, strOptString2, new JSONArray());
                    jSONArrayA = this.c.a(strOptString);
                } catch (JSONException e) {
                    e = e;
                    C0159i.a(e, new StringBuilder("Error in constructing UCP purpose object :"), 6, "UCPConsentLoggingData");
                }
            } catch (JSONException e2) {
                e = e2;
            }
            JSONObject jSONObject5 = jSONObjectOptJSONObject;
            JSONArray jSONArray2 = new JSONArray();
            if (jSONArrayA != null) {
                int i3 = 0;
                while (i3 < jSONArrayA.length()) {
                    try {
                        String strOptString3 = jSONArrayA.getJSONObject(i3).optString("id");
                        JSONArray jSONArrayB = this.c.b(strOptString3);
                        int i4 = i3;
                        try {
                            JSONArray jSONArray3 = new JSONArray();
                            JSONArray jSONArray4 = new JSONArray();
                            JSONObject jSONObject6 = new JSONObject();
                            JSONObject jSONObject7 = new JSONObject();
                            i = 0;
                            while (i < jSONArrayB.length()) {
                                JSONObject jSONObject8 = jSONArrayB.getJSONObject(i);
                                JSONArray jSONArray5 = jSONArrayB;
                                int i5 = i;
                                try {
                                    i = i4;
                                    try {
                                        a(jSONObject5, jSONObject4, jSONArray3, jSONArray4, new JSONObject(), jSONObject2.optJSONObject(jSONObject8.optString("purposeOptionsId")));
                                        i4 = i;
                                        i = i5 + 1;
                                        jSONArrayB = jSONArray5;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        c = 6;
                                        C0159i.a(e, new StringBuilder("Error in constructing UCP consent payload :"), 6, "UCPConsentLoggingData");
                                        int i6 = i + 1;
                                        this = this;
                                        i3 = i6;
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    i = i4;
                                    c = 6;
                                    C0159i.a(e, new StringBuilder("Error in constructing UCP consent payload :"), 6, "UCPConsentLoggingData");
                                    int i7 = i + 1;
                                    this = this;
                                    i3 = i7;
                                }
                            }
                            i = i4;
                            if (jSONArray3.length() > 0) {
                                jSONObject6.put("Id", strOptString3);
                                jSONObject6.put("Choices", jSONArray3);
                                jSONArray2.put(jSONObject6);
                            } else if (jSONArray4.length() > 0) {
                                jSONObject7.put("Id", strOptString3);
                                jSONObject7.put("Options", jSONArray4);
                                jSONArray2.put(jSONObject7);
                            }
                            jSONObject4.put("CustomPreferences", jSONArray2);
                            c = 6;
                        } catch (JSONException e5) {
                            e = e5;
                        }
                    } catch (JSONException e6) {
                        e = e6;
                        i = i3;
                    }
                    int i8 = i + 1;
                    this = this;
                    i3 = i8;
                }
            }
            jSONArray.put(jSONObject4);
            i2++;
            jSONObjectOptJSONObject = jSONObject5;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        if ((!(jSONObject.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject.optString("transactionType").equals("OPT_OUT")) && jSONObject.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject.optString("transactionType").equals(ConstantsKt.DEVICE_STATUS_ACTIVE)) ? !jSONObject4.optString("userConsentStatus").equals(jSONObject4.optString("transactionType")) : false) {
            jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
            jSONObject3.put("OptionId", jSONObject4.optString("id"));
            jSONObject3.put("TransactionType", jSONObject4.optString("userConsentStatus").equals("OPT_IN") ? "OPT_IN" : "OPT_OUT");
            jSONArray.put(jSONObject3);
            return;
        }
        if (!jSONObject.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) || jSONObject2.getString("TransactionType").equals("CHANGE_PREFERENCES")) {
            return;
        }
        jSONObject2.put("TransactionType", "CONFIRMED");
        if (jSONObject4.getString("userConsentStatus").equals("OPT_IN")) {
            jSONArray2.put(jSONObject4.optString("id"));
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, JSONArray jSONArray) throws JSONException {
        int i;
        int i2 = 0;
        while (i2 < jSONObject.length()) {
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(jSONObject.getJSONObject(jSONObject.names().get(i2).toString()).optString("purposeTopicId"));
            String strOptString = jSONObjectOptJSONObject.optString("id");
            if (jSONObjectOptJSONObject.optString("purposeId").equals(str)) {
                i = i2;
                if (jSONObject3.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("transactionType").equals("OPT_IN")) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject2.put("TransactionType", "CONFIRMED");
                } else if (jSONObject3.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject2.put("TransactionType", "CONFIRMED");
                } else if (jSONObject3.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject3.optString("transactionType").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                    if (!jSONObjectOptJSONObject.optString("userConsentStatus").equals(jSONObjectOptJSONObject.optString("transactionType"))) {
                        jSONObject4.put("TopicId", strOptString);
                        jSONObject4.put("TransactionType", "OPT_IN");
                        jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
                    }
                } else if (jSONObject3.optString("userConsentStatus").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObject3.optString("transactionType").equals(ConstantsKt.DEVICE_STATUS_ACTIVE) && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_OUT") && !jSONObjectOptJSONObject.optString("userConsentStatus").equals(jSONObjectOptJSONObject.optString("transactionType"))) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject4.put("TransactionType", "OPT_OUT");
                    jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
                }
                if (!(!(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4)).equals("{}")) {
                    jSONArray.put(jSONObject4);
                }
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        jSONObject2.put("Preferences", jSONArray);
    }

    public final void a(int i, String str) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayNames = jSONObject.names();
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            boolean z = false;
            for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                String string2 = jSONArrayNames.getString(i2);
                boolean zA = a(string2, jSONObject.getJSONObject(string2), jSONObject2);
                if (zA && !z) {
                    z = zA;
                }
            }
            if (z) {
                new r(this.a).d(jSONObject2);
            } else if (i != 1) {
                new r(this.a).d(jSONObject);
            }
            SharedPreferences.Editor editorEdit = this.b.b().edit();
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            editorEdit.putString("OT_UCP_PURPOSE_RELATION_DATA", string).apply();
        } catch (JSONException e) {
            C0161k.a(e, new StringBuilder("failed to trigger broadcast for UC Purposes,"), 6, "OneTrust");
        }
    }

    public final boolean a(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        boolean z;
        int i = jSONObject.getInt(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        int iD = this.c.d(str);
        if (i != iD) {
            jSONObject.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, iD);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("topics");
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
            JSONArray jSONArrayNames = jSONObject3.names();
            for (int i2 = 0; i2 < jSONObject3.length(); i2++) {
                String string = jSONArrayNames.getString(i2);
                int i3 = jSONObject3.getInt(string);
                int iA = this.c.a(string, str);
                if (i3 != iA) {
                    jSONObject3.put(string, iA);
                    z = true;
                }
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("custom_preferences");
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject4)) {
            for (int i4 = 0; i4 < jSONObject4.length(); i4++) {
                String string2 = jSONObject4.names().getString(i4);
                JSONObject jSONObject5 = jSONObject4.getJSONObject(string2);
                for (int i5 = 0; i5 < jSONObject5.length(); i5++) {
                    String string3 = jSONObject5.names().getString(i5);
                    int i6 = jSONObject5.getInt(string3);
                    int iA2 = this.c.a(string3, str, string2);
                    if (i6 != iA2) {
                        jSONObject5.put(string3, iA2);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            jSONObject2.put(str, jSONObject);
        }
        return z;
    }
}
