package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class p {
    public final Context a;

    public p(Context context) {
        this.a = context;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, jSONObject.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE));
                } else {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }

    public String a(JSONObject jSONObject) {
        if (jSONObject.has("PCIABVendorsText")) {
            return jSONObject.getString("PCIABVendorsText");
        }
        return jSONObject.has("PCenterVendorsListText") ? jSONObject.getString("PCenterVendorsListText") : "";
    }

    public void a(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str2, str).apply();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ab A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:3:0x000c, B:5:0x0012, B:8:0x0049, B:14:0x005e, B:22:0x0090, B:24:0x009b, B:26:0x00a1, B:27:0x00a5, B:29:0x00ab, B:30:0x00af, B:34:0x00bc, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e4, B:43:0x00e7, B:44:0x00ea, B:21:0x008b, B:20:0x0073, B:16:0x006a), top: B:54:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8 A[Catch: JSONException -> 0x0056, LOOP:0: B:36:0x00c8->B:43:0x00e7, LOOP_START, PHI: r6
  0x00c8: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:35:0x00c6, B:43:0x00e7] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {JSONException -> 0x0056, blocks: (B:3:0x000c, B:5:0x0012, B:8:0x0049, B:14:0x005e, B:22:0x0090, B:24:0x009b, B:26:0x00a1, B:27:0x00a5, B:29:0x00ab, B:30:0x00af, B:34:0x00bc, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e4, B:43:0x00e7, B:44:0x00ea, B:21:0x008b, B:20:0x0073, B:16:0x006a), top: B:54:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:3:0x000c, B:5:0x0012, B:8:0x0049, B:14:0x005e, B:22:0x0090, B:24:0x009b, B:26:0x00a1, B:27:0x00a5, B:29:0x00ab, B:30:0x00af, B:34:0x00bc, B:36:0x00c8, B:38:0x00ce, B:40:0x00d8, B:42:0x00e4, B:43:0x00e7, B:44:0x00ea, B:21:0x008b, B:20:0x0073, B:16:0x006a), top: B:54:0x000c, inners: #1 }] */
    public final void a(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, JSONObject jSONObject, JSONObject jSONObject2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str;
        JSONArray jSONArrayNames;
        String string;
        try {
            if (!jSONObject2.has("vendors")) {
                return;
            }
            jSONObject2 = jSONObject2.getJSONObject("vendors");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
                z = false;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            String string2 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                jSONObject3 = new JSONObject();
                jSONObject4 = new JSONObject();
                if (jSONObject3.has("OverridenGoogleVendors")) {
                    jSONObject4 = jSONObject3.getJSONObject("OverridenGoogleVendors");
                }
                if ("opt-out".equals(jSONObject3.has("VendorConsentModel") ? jSONObject3.getString("VendorConsentModel") : "")) {
                    str = "1";
                } else {
                    str = "0";
                }
                OTLogger.a(3, "GoogleVendorHelper", "domain id contains overridden vendors");
                jSONArrayNames = jSONObject4.names();
                if (jSONArrayNames != null) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        string = jSONArrayNames.getString(i);
                        if (!jSONObject2.has(string)) {
                        }
                    }
                }
                a(jSONObject, jSONObject2, str);
            } else {
                try {
                    jSONObject3 = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject3 = new JSONObject();
                }
                jSONObject4 = new JSONObject();
                if (jSONObject3.has("OverridenGoogleVendors") && !jSONObject3.isNull("OverridenGoogleVendors")) {
                    jSONObject4 = jSONObject3.getJSONObject("OverridenGoogleVendors");
                }
                if ("opt-out".equals(jSONObject3.has("VendorConsentModel") ? jSONObject3.getString("VendorConsentModel") : "")) {
                    str = "1";
                } else {
                    str = "0";
                }
                OTLogger.a(3, "GoogleVendorHelper", "domain id contains overridden vendors");
                jSONArrayNames = jSONObject4.names();
                if (jSONArrayNames != null) {
                    while (i < jSONArrayNames.length()) {
                        string = jSONArrayNames.getString(i);
                        if (!jSONObject2.has(string) && !jSONObject4.getJSONObject(string).getBoolean("active")) {
                            jSONObject2.remove(string);
                        }
                    }
                }
                a(jSONObject, jSONObject2, str);
            }
        } catch (JSONException e2) {
            OTLogger.a(6, "GoogleVendorHelper", "error on parsing google vendors, error = " + e2.getMessage());
        }
        a(dVar.a(), jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2), "OT_GOOGLE_ACTIVE_VENDOR_LIST");
    }

    public String a(Context context) {
        JSONObject jSONObject;
        try {
            String string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
        }
        if (!jSONObject.has("preferenceCenterData")) {
            return "";
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
        if (!jSONObject2.has("googleVendors")) {
            return "";
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
        return jSONObject3.has(OTVendorListMode.GENERAL) ? jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString("text") : "";
    }

    public void a(Context context, String str) {
        JSONObject jSONObject;
        OTLogger.a(3, "GoogleVendorHelper", "Parsing Google vendor list.");
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
        JSONObject jSONObject2 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                jSONObject2 = new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on savedGoogleActiveVendorList, error = " + e.getMessage());
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
            try {
                a(dVar.a(), JSONObjectInstrumentation.toString(jSONObject), "OT_GOOGLE_GVL_COMPLETE_OBJECT");
            } catch (JSONException e2) {
                e = e2;
                jSONObject3 = jSONObject;
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on newGoogleActiveVendorList, error = " + e.getMessage());
                jSONObject = jSONObject3;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        a(context, dVar, jSONObject2, jSONObject);
    }
}
