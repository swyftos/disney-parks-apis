package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class n {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public final p c;

    public n(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new p(context);
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        if ((!(jSONObject.optString("userConsentStatus").equals("ACTIVE") && jSONObject.optString("transactionType").equals("OPT_OUT")) && jSONObject.optString("userConsentStatus").equals("ACTIVE") && jSONObject.optString("transactionType").equals("ACTIVE")) ? !jSONObject4.optString("userConsentStatus").equals(jSONObject4.optString("transactionType")) : false) {
            jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
            jSONObject3.put("OptionId", jSONObject4.optString("id"));
            jSONObject3.put("TransactionType", jSONObject4.optString("userConsentStatus").equals("OPT_IN") ? "OPT_IN" : "OPT_OUT");
            jSONArray.put(jSONObject3);
            return;
        }
        if (!jSONObject.optString("userConsentStatus").equals("ACTIVE") || jSONObject2.getString("TransactionType").equals("CHANGE_PREFERENCES")) {
            return;
        }
        jSONObject2.put("TransactionType", ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY);
        if (jSONObject4.getString("userConsentStatus").equals("OPT_IN")) {
            jSONArray2.put(jSONObject4.optString("id"));
        }
    }

    public static void d(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, JSONArray jSONArray) throws JSONException {
        int i;
        int i2 = 0;
        while (i2 < jSONObject.length()) {
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(jSONObject.getJSONObject(jSONObject.names().get(i2).toString()).optString("purposeTopicId"));
            String strOptString = jSONObjectOptJSONObject.optString("id");
            if (jSONObjectOptJSONObject.optString("purposeId").equals(str)) {
                i = i2;
                if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("transactionType").equals("OPT_IN")) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject2.put("TransactionType", ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY);
                } else if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject2.put("TransactionType", ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY);
                } else if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                    if (!jSONObjectOptJSONObject.optString("userConsentStatus").equals(jSONObjectOptJSONObject.optString("transactionType"))) {
                        jSONObject4.put("TopicId", strOptString);
                        jSONObject4.put("TransactionType", "OPT_IN");
                        jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
                    }
                } else if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_OUT") && !jSONObjectOptJSONObject.optString("userConsentStatus").equals(jSONObjectOptJSONObject.optString("transactionType"))) {
                    jSONObject4.put("TopicId", strOptString);
                    jSONObject4.put("TransactionType", "OPT_OUT");
                    jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
                }
                if (!JSONObjectInstrumentation.toString(jSONObject4).equals("{}")) {
                    jSONArray.put(jSONObject4);
                }
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        jSONObject2.put("Preferences", jSONArray);
    }

    public final JSONArray a() {
        String string = this.b.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        String string2 = this.b.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        String string3 = this.b.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            e(new JSONObject(string), new JSONObject(string2), new JSONObject(string3), jSONArray);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in fetching saved ucp data :"), 6, "UCPConsentLoggingData");
        }
        OTLogger.a("UCPConsentLoggingData", 3, "UCP consent payload :" + jSONArray);
        return jSONArray;
    }

    public final void b(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayNames = jSONObject.names();
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            boolean z = false;
            for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                String string = jSONArrayNames.getString(i2);
                boolean zF = f(string, jSONObject.getJSONObject(string), jSONObject2);
                if (zF && !z) {
                    z = zF;
                }
            }
            if (z) {
                new l0(this.a).g(jSONObject2);
            } else if (i != 1) {
                new l0(this.a).g(jSONObject);
            }
            this.b.b().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("failed to trigger broadcast for UC Purposes,"), 6, "OneTrust");
        }
    }

    public final void e(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray) {
        int i;
        char c;
        JSONArray jSONArrayC = null;
        JSONObject jSONObjectOptJSONObject = null;
        int i2 = 0;
        while (i2 < jSONObject.length()) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                String strOptString = jSONObject.getJSONObject(jSONObject.names().get(i2).toString()).optString("id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject(strOptString);
                Objects.requireNonNull(jSONObjectOptJSONObject);
                String strOptString2 = jSONObjectOptJSONObject.optString("id");
                jSONObject4.put("id", strOptString2);
                if (jSONObjectOptJSONObject.optString("userConsentStatus").equals("ACTIVE")) {
                    jSONObject4.put("TransactionType", ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY);
                } else {
                    jSONObject4.put("TransactionType", "OPT_OUT");
                }
                try {
                    d(jSONObject3, jSONObject4, jSONObjectOptJSONObject, strOptString2, new JSONArray());
                    jSONArrayC = this.c.c(strOptString);
                } catch (JSONException e) {
                    e = e;
                    b0.a(e, new StringBuilder("Error in constructing UCP purpose object :"), 6, "UCPConsentLoggingData");
                }
            } catch (JSONException e2) {
                e = e2;
            }
            JSONObject jSONObject5 = jSONObjectOptJSONObject;
            JSONArray jSONArray2 = new JSONArray();
            if (jSONArrayC != null) {
                int i3 = 0;
                while (i3 < jSONArrayC.length()) {
                    try {
                        String strOptString3 = jSONArrayC.getJSONObject(i3).optString("id");
                        JSONArray jSONArrayN = this.c.n(strOptString3);
                        int i4 = i3;
                        try {
                            JSONArray jSONArray3 = new JSONArray();
                            JSONArray jSONArray4 = new JSONArray();
                            JSONObject jSONObject6 = new JSONObject();
                            JSONObject jSONObject7 = new JSONObject();
                            i = 0;
                            while (i < jSONArrayN.length()) {
                                JSONObject jSONObject8 = jSONArrayN.getJSONObject(i);
                                JSONArray jSONArray5 = jSONArrayN;
                                int i5 = i;
                                try {
                                    i = i4;
                                    try {
                                        c(jSONObject5, jSONObject4, jSONArray3, jSONArray4, new JSONObject(), jSONObject2.optJSONObject(jSONObject8.optString("purposeOptionsId")));
                                        i4 = i;
                                        i = i5 + 1;
                                        jSONArrayN = jSONArray5;
                                    } catch (JSONException e3) {
                                        e = e3;
                                        c = 6;
                                        b0.a(e, new StringBuilder("Error in constructing UCP consent payload :"), 6, "UCPConsentLoggingData");
                                        int i6 = i + 1;
                                        this = this;
                                        i3 = i6;
                                    }
                                } catch (JSONException e4) {
                                    e = e4;
                                    i = i4;
                                    c = 6;
                                    b0.a(e, new StringBuilder("Error in constructing UCP consent payload :"), 6, "UCPConsentLoggingData");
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

    public final boolean f(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        boolean z;
        int i = jSONObject.getInt("status");
        int iV = this.c.v(str);
        if (i != iV) {
            jSONObject.put("status", iV);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("topics");
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject3)) {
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
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject4)) {
            for (int i4 = 0; i4 < jSONObject4.length(); i4++) {
                String string2 = jSONObject4.names().getString(i4);
                JSONObject jSONObject5 = jSONObject4.getJSONObject(string2);
                for (int i5 = 0; i5 < jSONObject5.length(); i5++) {
                    String string3 = jSONObject5.names().getString(i5);
                    int i6 = jSONObject5.getInt(string3);
                    int iB = this.c.b(string3, str, string2);
                    if (i6 != iB) {
                        jSONObject5.put(string3, iB);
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
