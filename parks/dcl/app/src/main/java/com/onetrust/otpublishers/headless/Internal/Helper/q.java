package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.twilio.voice.EventKeys;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class q {
    public Context a;

    public q(Context context) {
        this.a = context;
    }

    public static JSONArray a(JSONArray jSONArray, int i) {
        jSONArray.remove(i);
        return jSONArray;
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(dVar.a().getString("OT_IAB_DEFAULT_AVL", ""))) {
            dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
    }

    public static void a(JSONObject jSONObject, String str, String str2, String str3) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        if (jSONObject2.has(str3)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(str3);
            if (com.onetrust.otpublishers.headless.Internal.b.a(jSONArray, Integer.parseInt(str)) == -1) {
                jSONArray.put(str);
                jSONObject2.put(str3, jSONArray);
                jSONObject.put(str2, jSONObject2);
            }
        }
    }

    public static String d(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.has("Language") || jSONObject.isNull("Language")) {
            return "en";
        }
        try {
            jSONObject2 = jSONObject.getJSONObject("Language");
        } catch (JSONException e) {
            OTLogger.a(6, "IABHelper", "Error while getting lang, err" + e.toString());
        }
        String strOptString = com.onetrust.otpublishers.headless.Internal.b.c(jSONObject2.optString("Culture")) ? "en" : jSONObject2.optString("Culture");
        return (strOptString.length() <= 2 || !strOptString.contains("-")) ? strOptString : strOptString.split("-")[0].toLowerCase(Locale.ENGLISH);
    }

    public static JSONObject e(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(EventKeys.PUBLISHER)) {
            JSONObject jSONObject3 = jSONObject.getJSONObject(EventKeys.PUBLISHER);
            if (jSONObject3.has("restrictions")) {
                return jSONObject3.getJSONObject("restrictions");
            }
        }
        return jSONObject2;
    }

    public final String a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, Map<String, String> map) {
        JSONObject vendorsByPurpose = !map.isEmpty() ? oTPublishersHeadlessSDK.getOtVendorUtils().getVendorsByPurpose(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB)) : oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        return vendorsByPurpose != null ? String.valueOf(vendorsByPurpose.length()) : "";
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e0 A[PHI: r7
  0x00e0: PHI (r7v25 ??) = (r7v30 ??), (r7v31 ??) binds: [B:34:0x00de, B:21:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2 A[PHI: r7
  0x00e2: PHI (r7v21 ??) = (r7v35 ??), (r7v36 ??), (r7v37 ??), (r7v38 ??), (r7v39 ??) binds: [B:28:0x00bc, B:32:0x00d0, B:34:0x00de, B:19:0x008f, B:21:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129 A[PHI: r7
  0x0129: PHI (r7v10 ??) = (r7v42 ??), (r7v43 ??), (r7v44 ??) binds: [B:68:0x017f, B:64:0x016e, B:50:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[PHI: r7
  0x0182: PHI (r7v8 ??) = (r7v48 ??), (r7v49 ??), (r7v50 ??) binds: [B:68:0x017f, B:64:0x016e, B:50:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [int] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.json.JSONObject] */
    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, boolean z) {
        JSONArray jSONArrayNames;
        ?? r7;
        int i;
        ?? r8;
        ?? r9;
        ?? r10;
        ?? r11;
        int i2;
        int i3;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        OTLogger.a(4, "IABHelper", "saved vendors" + jSONObject2);
        OTLogger.a(4, "IABHelper", "overridden vendors" + jSONObject3);
        for (int i4 = 0; i4 < jSONObject.length() && (jSONArrayNames = jSONObject.names()) != null; i4++) {
            String string = jSONArrayNames.get(i4).toString();
            if (jSONObject3.has(string)) {
                OTLogger.a(3, "IABHelper", "adding toggle status ");
                if (jSONObject2.has(string)) {
                    i2 = jSONObject3.getJSONObject(string).getBoolean(OTVendorUtils.CONSENT_TYPE) ? jSONObject2.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE) : -1;
                    r12 = i2;
                    if (jSONObject3.getJSONObject(string).getBoolean("legInt")) {
                        i3 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
                        if (-1 == i3) {
                            if (!jSONObject3.getJSONObject(string).getBoolean("legInt") || jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() <= 0) {
                                r13 = i2;
                                r12 = i2;
                                r14 = i2;
                                r12 = i2;
                                r13 = i2;
                                r12 = i2;
                                r14 = r15;
                                r12 = r15;
                                i3 = -1;
                                r13 = r12;
                            } else {
                                r13 = i2;
                                r12 = i2;
                                r14 = i2;
                                r12 = i2;
                                r14 = r15;
                                r12 = r15;
                                i3 = 1;
                                r13 = r14;
                            }
                        }
                    } else {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r13 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = -1;
                        r13 = r12;
                    }
                } else {
                    boolean zEquals = str.equals("opt-out");
                    if (!jSONObject3.getJSONObject(string).getBoolean(OTVendorUtils.CONSENT_TYPE) || jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r15 = zEquals;
                        r15 = -1;
                    }
                    r15 = zEquals;
                    r12 = r15;
                    if (!jSONObject3.getJSONObject(string).getBoolean("legInt") || jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() <= 0) {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r13 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = -1;
                        r13 = r12;
                    } else {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = 1;
                        r13 = r14;
                    }
                }
                r13 = i2;
                jSONObject.getJSONObject(string).put(OTVendorUtils.CONSENT_TYPE, r13);
                if (z) {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, i3);
                } else {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1);
                }
            }
            if (!jSONObject3.has(string)) {
                boolean zEquals2 = str.equals("opt-out");
                if (jSONObject2.has(string)) {
                    if (jSONObject2.getJSONObject(string).has(OTVendorUtils.CONSENT_TYPE)) {
                        r7 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE);
                    } else if (jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r7 = zEquals2;
                        r7 = -1;
                    }
                    r7 = zEquals2;
                    if (jSONObject2.getJSONObject(string).has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) {
                        int i5 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
                        if (-1 != i5) {
                            i = i5;
                            r9 = r7;
                        } else if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                            r10 = r7;
                            r8 = r7;
                            r10 = r7;
                            r8 = r7;
                            i = 1;
                            r9 = r10;
                        } else {
                            r10 = r7;
                            r8 = r7;
                            r10 = r7;
                            r8 = r7;
                            i = -1;
                            r9 = r8;
                        }
                    } else if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = 1;
                        r9 = r10;
                    } else {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = -1;
                        r9 = r8;
                    }
                } else {
                    if (jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r11 = zEquals2;
                        r11 = -1;
                    }
                    r11 = zEquals2;
                    r10 = r11;
                    r8 = r11;
                    if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = 1;
                        r9 = r10;
                    } else {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = -1;
                        r9 = r8;
                    }
                }
                jSONObject.getJSONObject(string).put(OTVendorUtils.CONSENT_TYPE, r9);
                if (z) {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, i);
                } else {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1);
                }
            }
        }
    }

    public JSONArray b(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                OTLogger.a(6, "IABHelper", "error in getting legInt ids : " + e.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "legInt consent " + JSONArrayInstrumentation.toString(jSONArray));
        return jSONArray;
    }

    public JSONArray c(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                OTLogger.a(6, "IABHelper", "error in getting specialFeatureOptIns ids : " + e.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "specialFeatureOptIns consent " + JSONArrayInstrumentation.toString(jSONArray));
        return jSONArray;
    }

    public boolean e(String str) {
        boolean z = false;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(c(str)) && (c(str).equals("purposes") || c(str).equals("special_feature_opt_ins"))) {
            z = true;
        }
        OTLogger.a(3, "IABHelper", "IAB group " + str + " : " + z);
        return z;
    }

    public int d(String str) {
        OTLogger.a(3, "IABHelper", "active vendorList = " + str);
        int i = 0;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return 0;
        }
        JSONArray jSONArrayNames = new JSONObject(str).names();
        if (jSONArrayNames != null) {
            int i2 = 0;
            while (i < jSONArrayNames.length()) {
                int i3 = Integer.parseInt(jSONArrayNames.getString(i));
                if (i3 > i2) {
                    i2 = i3;
                }
                i++;
            }
            i = i2;
        }
        OTLogger.a(4, "IABHelper", "maximumVendorId = " + i);
        return i;
    }

    public static String b(String str) {
        try {
            return str.contains("_") ? str.split("_")[1] : "";
        } catch (Exception e) {
            OTLogger.a(6, "IABHelper", "error while getting the iab group id " + e.getMessage());
            return "";
        }
    }

    public String c(String str) {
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
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OT_IAB_PURPOSE_TYPES", ""));
            if (jSONObject.has(str)) {
                OTLogger.a(3, "IABHelper", "IAB type of " + str + ": " + jSONObject.getString(str));
                return jSONObject.getString(str);
            }
        } catch (JSONException e) {
            OTLogger.a(6, "IABHelper", "Error while getting IAB type of updated group : " + e.getMessage());
        }
        return "";
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayNames;
        String str;
        if (jSONObject.length() > 0) {
            OTLogger.a(3, "IABHelper", "domain id contains publisher restriction.");
            JSONArray jSONArrayNames2 = jSONObject.names();
            if (jSONArrayNames2 != null) {
                for (int i = 0; i < jSONArrayNames2.length(); i++) {
                    String string = jSONArrayNames2.getString(i);
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    if (jSONObject3.length() != 0 && (jSONArrayNames = jSONObject3.names()) != null) {
                        for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                            String string2 = jSONArrayNames.getString(i2);
                            int i3 = jSONObject3.getInt(string2);
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    if (jSONObject2.has(string2)) {
                                        str = "purposes";
                                        a(jSONObject2, string, string2, str);
                                    }
                                } else if (i3 == 2 && jSONObject2.has(string2)) {
                                    str = "legIntPurposes";
                                    a(jSONObject2, string, string2, str);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public JSONObject a(Context context) {
        String str;
        JSONObject jSONObject;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        try {
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
            int i2 = dVar.a().getInt("OT_IAB_TCFPOLICY_VERSION", 0);
            int i3 = dVar.a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            int i4 = dVar.a().getInt("OT_IAB_PURPOSEONETREATMENT", 1);
            Date dateA = a(dVar);
            jSONObject = null;
            try {
                Date dateA2 = a(dVar, dateA);
                JSONObject jSONObject2 = new JSONObject(dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", ""));
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
                JSONObject jSONObjectG = eVar.g();
                if (i3 == 0) {
                    a0.a(context, dVar, jSONObjectG);
                    i = dVar.a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
                } else {
                    i = i3;
                }
                JSONObject jSONObjectE = eVar.e();
                String strD = d(jSONObjectE);
                try {
                    JSONObject jSONObjectE2 = e(jSONObjectE);
                    boolean zU = eVar.u();
                    String strA = com.onetrust.otpublishers.headless.Internal.b.a(zU);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(ArmoredOutputStream.VERSION_HDR, 2);
                    jSONObject3.put("Created", dateA2);
                    jSONObject3.put("LastUpdated", dateA);
                    jSONObject3.put("CmpId", Integer.parseInt(jSONObjectG.getJSONObject(strA).getString("cmpId")));
                    jSONObject3.put("CmpVersion", Integer.parseInt(jSONObjectG.getJSONObject(strA).getString("cmpVersion")));
                    jSONObject3.put("ConsentScreen", Integer.parseInt(jSONObjectG.getJSONObject(strA).getString("consentScreen")));
                    jSONObject3.put("ConsentLanguage", strD);
                    jSONObject3.put("PublisherCC", jSONObjectE.optString("PublisherCC"));
                    jSONObject3.put("VendorListVersion", i);
                    jSONObject3.put("TcfPolicyVersion", i2);
                    jSONObject3.put("PurposesConsent", a(jSONObject2.getJSONObject("purposes")));
                    jSONObject3.put("PurposesLITransparency", b(jSONObject2.getJSONObject("purposeLegitimateInterests")));
                    jSONObject3.put("SpecialFeatureOptins", c(jSONObject2.getJSONObject("special_feature_opt_ins")));
                    jSONObject3.put("VendorConsents", a(""));
                    jSONObject3.put("VendorLegitimateInterest", a("legInt"));
                    jSONObject3.put("OOBVendorsAllowed", new JSONArray());
                    jSONObject3.put("DisclosedVendors", new JSONArray());
                    jSONObject3.put("AllowedVendors", new JSONArray());
                    jSONObject3.put("NumCustomPurposes", 0);
                    jSONObject3.put("CustomPurposesConsent", new JSONArray());
                    jSONObject3.put("CustomPurposesLITransparency", new JSONArray());
                    jSONObject3.put("PurposeOneTreatment", i4);
                    jSONObject3.put("IsServiceSpecific", 1);
                    jSONObject3.put("UseNonStandardStacks", jSONObjectE.optBoolean("UseNonStandardStacks") ? 1 : 0);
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
                    jSONObject3.put("gdprApplies", sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false) ? 1 : 0);
                    str = "IABHelper";
                    try {
                        OTLogger.a(4, str, "PublisherRestrictions = " + jSONObjectE2);
                        jSONObject3.put("PublisherRestrictions", jSONObjectE2);
                        int iD = d(a());
                        OTLogger.a(4, str, "maxVendorIDFromVendorList = " + iD);
                        jSONObject3.put("maxVendorIDFromVendorList", iD);
                        a("IAB Encoder Input : ", jSONObject3);
                        OTLogger.a(4, str, "IAB Encoded String : " + x.a(zU).a(jSONObject3, context));
                        a("IAB Encoded Output : ", x.a(zU).b(context));
                        return null;
                    } catch (Exception e) {
                        e = e;
                        OTLogger.a(6, str, "error while constructing IAB encoder input " + e.getMessage());
                        return jSONObject;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = "IABHelper";
                }
            } catch (Exception e3) {
                e = e3;
                str = "IABHelper";
            }
        } catch (Exception e4) {
            e = e4;
            str = "IABHelper";
            jSONObject = null;
        }
    }

    public String a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        String str;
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
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.a(3, "IABHelper", str);
        return string;
    }

    public JSONArray a(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                OTLogger.a(6, "IABHelper", "error in getting purpose ids : " + e.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "purposes consent " + JSONArrayInstrumentation.toString(jSONArray));
        return jSONArray;
    }

    public JSONArray a(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z;
        JSONObject jSONObject;
        int i;
        JSONArray jSONArray;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Context context = this.a;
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
        String string = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            boolean zA = new a0().a(jSONObject);
            JSONObject jSONObject2 = new JSONObject(a());
            for (int i2 = 0; i2 < jSONObject2.length(); i2++) {
                String string2 = jSONObject2.names().get(i2).toString();
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string2);
                if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                    if (jSONObject3.getInt(OTVendorUtils.CONSENT_TYPE) == 1) {
                        i = Integer.parseInt(string2);
                        jSONArray = jSONArray2;
                        jSONArray.put(i);
                    }
                } else if (jSONObject3.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1 || (jSONObject3.getJSONArray("purposes").length() == 0 && jSONObject3.getJSONArray("legIntPurposes").length() == 0 && jSONObject3.getJSONArray("specialPurposes").length() > 0 && zA)) {
                    i = Integer.parseInt(string2);
                    jSONArray = jSONArray3;
                    jSONArray.put(i);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(6, "IABHelper", "error in getting vendor ids : " + e2.getMessage());
        }
        OTLogger.a(3, "IABHelper", "vendor consent " + JSONArrayInstrumentation.toString(jSONArray2) + "vendor legInt " + JSONArrayInstrumentation.toString(jSONArray3));
        return com.onetrust.otpublishers.headless.Internal.b.c(str) ? jSONArray2 : jSONArray3;
    }

    public int a(String str, String str2, String str3, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, boolean z) {
        JSONObject jSONObject;
        boolean zA;
        String string = dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            zA = new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).a(jSONObject);
        } catch (JSONException e2) {
            OTLogger.a(3, "IABHelper", "error on checking reconsent for IAB status, " + e2.toString());
            zA = false;
        }
        boolean zEqualsIgnoreCase = "active".equalsIgnoreCase(str3);
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.getJSONObject(str2).has(str)) {
                return !zA ? jSONObject2.getJSONObject(str2).getInt(str) : zEqualsIgnoreCase ? 1 : 0;
            }
            if (z) {
                return zEqualsIgnoreCase ? 1 : 0;
            }
            return -1;
        } catch (JSONException e3) {
            OTLogger.a(3, "IABHelper", "unable to get iab consent status" + e3.toString());
            return zEqualsIgnoreCase ? 1 : 0;
        }
    }

    public Date a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, Date date) {
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_IAB_TCStr_Created", date.toString());
        editorEdit.putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", date.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string Created date timestamp = " + date.getTime());
        return date;
    }

    public Date a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        Date dateA = com.onetrust.otpublishers.headless.Internal.b.a((Date) null);
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_IAB_TCStr_LastUpdated", dateA.toString());
        editorEdit.putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateA.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string updating date timestamp = " + dateA.getTime());
        return dateA;
    }

    public String a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            if (!jSONObject.optString("Type").equalsIgnoreCase("IAB2_STACK") && !jSONObject.optString("Type").equalsIgnoreCase("IAB2V2_STACK") && jSONObject.getBoolean("IsIabPurpose")) {
                map.put(jSONObject.optString("CustomGroupId"), jSONObject.optString("Type", ""));
            }
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    if (jSONObject3.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                        map2.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                    }
                }
            }
            if (!map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    HashMap map3 = new HashMap();
                    map3.put((String) entry.getKey(), (String) entry.getValue());
                    jSONObject2.put((String) entry.getKey(), a(oTPublishersHeadlessSDK, map3));
                }
            }
            return a(oTPublishersHeadlessSDK, map);
        } catch (JSONException e) {
            OTLogger.a(6, "IABHelper", "error in parsing vendor list link on setCategoriesForVendorList, returning empty string." + e.getMessage());
            return "";
        }
    }

    public static void a(String str, JSONObject jSONObject) {
        OTLogger.a(4, "IABHelper", str);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                try {
                    String string = jSONArrayNames.getString(i);
                    OTLogger.a(4, "IABHelper", string + ": " + jSONObject.getString(string));
                } catch (JSONException e) {
                    OTLogger.a(5, "IABHelper", "error while logging IAB encoder details : " + e.getMessage());
                }
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, boolean z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str) {
        String str2;
        boolean z2;
        boolean z3;
        if (jSONObject3.length() > 0) {
            OTLogger.a(3, "IABHelper", "domain id contains overridden vendors");
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string = jSONArrayNames.getString(i);
                    if (jSONObject2.has(string)) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(string);
                        if (jSONObject4.getBoolean("active")) {
                            JSONObject jSONObject5 = jSONObject2.getJSONObject(string);
                            if (jSONObject4.has("disabledCP") && jSONObject5.has("purposes")) {
                                JSONArray jSONArray = jSONObject4.getJSONArray("disabledCP");
                                JSONArray jSONArray2 = jSONObject5.getJSONArray("purposes");
                                z2 = false;
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    int iA = com.onetrust.otpublishers.headless.Internal.b.a(jSONArray2, jSONArray.getInt(i2));
                                    if (iA > -1) {
                                        jSONArray2 = a(jSONArray2, iA);
                                        z2 = true;
                                    }
                                }
                                if (z2) {
                                    jSONObject5.put("purposes", jSONArray2);
                                }
                            } else {
                                z2 = false;
                            }
                            if (jSONObject4.has("disabledLIP") && jSONObject5.has("legIntPurposes")) {
                                JSONArray jSONArray3 = jSONObject4.getJSONArray("disabledLIP");
                                JSONArray jSONArray4 = jSONObject5.getJSONArray("legIntPurposes");
                                z3 = false;
                                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                                    int iA2 = com.onetrust.otpublishers.headless.Internal.b.a(jSONArray4, jSONArray3.getInt(i3));
                                    if (iA2 > -1) {
                                        jSONArray4 = a(jSONArray4, iA2);
                                        z3 = true;
                                    }
                                }
                                if (z3) {
                                    jSONObject5.put("legIntPurposes", jSONArray4);
                                }
                            } else {
                                z3 = false;
                            }
                            if (z2 || z3) {
                                jSONObject2.put(string, jSONObject5);
                            }
                        } else {
                            jSONObject2.remove(string);
                        }
                    }
                }
                a(jSONObject2, jSONObject, jSONObject3, str, z);
            }
            OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list, applied overridden  vendors rules : " + jSONObject2.length() + " " + jSONObject2);
            str2 = "IAB TCF Active Vendor list,  applied toggle state : " + jSONObject2.length() + " " + jSONObject2;
        } else {
            OTLogger.a(3, "IABHelper", "domain id using global vendor list");
            a(jSONObject2, jSONObject, jSONObject3, str, z);
            str2 = "IAB TCF Active Vendor list : " + jSONObject2.length() + " " + JSONObjectInstrumentation.toString(jSONObject2);
        }
        OTLogger.a(4, "IABHelper", str2);
        dVar.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        a(dVar, jSONObject2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b9 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0137 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x01da A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f6 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0200 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x020f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0211  */
    /* JADX WARN: Code duplicated, block: B:58:0x0219  */
    /* JADX WARN: Code duplicated, block: B:59:0x021b  */
    /* JADX WARN: Code duplicated, block: B:66:0x025b A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0019, B:7:0x005c, B:9:0x0071, B:18:0x00a4, B:19:0x00ae, B:25:0x00d7, B:26:0x00f6, B:23:0x00b9, B:27:0x00fb, B:29:0x010d, B:31:0x0113, B:33:0x011f, B:35:0x0125, B:37:0x0130, B:39:0x014a, B:41:0x01aa, B:43:0x01da, B:46:0x01ef, B:56:0x0212, B:60:0x021c, B:64:0x0226, B:66:0x025b, B:67:0x025e, B:49:0x01f6, B:51:0x0200, B:38:0x0137, B:17:0x009f, B:15:0x0081), top: B:71:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6 A[SYNTHETIC] */
    public void a(Context context, String str) {
        JSONObject jSONObject;
        boolean zOptBoolean;
        int i;
        JSONObject jSONObject2;
        String string;
        boolean z;
        JSONObject jSONObject3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        r rVar;
        boolean z2;
        boolean z3;
        String string2;
        boolean zHas;
        JSONObject jSONObject4;
        OTLogger.a(3, "IABHelper", "parsing vendor list");
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        try {
            JSONObject jSONObject5 = new JSONObject(str);
            int iOptInt = jSONObject5.optInt("tcfPolicyVersion", 1);
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
            a0.a(context, dVar, eVar2.g());
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = jSONObject5.getJSONObject("vendors");
            int i2 = dVar.a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            JSONObject jSONObject8 = new JSONObject();
            String str2 = eVar2.u() ? "iab2V2GVLVersion" : "iab2GVLVersion";
            String string3 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                try {
                    jSONObject = new JSONObject(string3);
                    dVar = dVar;
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                zOptBoolean = jSONObject.optBoolean("NewVendorsInactiveEnabled", true);
                i = 0;
                while (i < jSONObject7.length()) {
                    if (zOptBoolean) {
                        jSONObject4 = jSONObject6;
                        if (Integer.parseInt(jSONObject7.getJSONObject(jSONObject7.names().get(i).toString()).optString(str2, "0")) <= i2) {
                        }
                        i++;
                        jSONObject6 = jSONObject4;
                    } else {
                        jSONObject4 = jSONObject6;
                    }
                    jSONObject8.put(jSONObject7.names().get(i).toString(), jSONObject7.getJSONObject(jSONObject7.names().get(i).toString()));
                    i++;
                    jSONObject6 = jSONObject4;
                }
                jSONObject2 = jSONObject6;
                string = dVar.a().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                if (jSONObject.has("LegIntSettings") || jSONObject.isNull("LegIntSettings")) {
                    z = false;
                } else {
                    z = jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                }
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string) || new OTPublishersHeadlessSDK(context).shouldShowBanner()) {
                    dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                    jSONObject3 = jSONObject2;
                } else {
                    jSONObject3 = new JSONObject(string);
                }
                JSONObject jSONObject9 = jSONObject.getJSONObject("OverriddenVendors");
                String strOptString = jSONObject.optString("VendorConsentModel", "");
                JSONObject jSONObjectE = e(jSONObject);
                OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list : " + jSONObject8.length() + " " + jSONObject8);
                a(jSONObjectE, jSONObject8);
                OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject8.length() + " " + jSONObject8);
                com.onetrust.otpublishers.headless.Internal.Preferences.d dVar2 = dVar;
                a(dVar2, z, jSONObject3, jSONObject8, jSONObject9, strOptString);
                dVar2.a().edit().putString("OT_IAB_GLOBAL_VENDORLIST", JSONObjectInstrumentation.toString(jSONObject5)).apply();
                dVar2.a().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(dVar2);
                rVar = new r(context);
                if (rVar.a(eVar.o())) {
                    string2 = rVar.c.a.a().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                        string2 = "";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                        JSONObject jSONObjectB = rVar.b();
                        zHas = jSONObjectB.has(string2) ? jSONObjectB.getJSONObject(string2).has("tcStringV2Decoded") : false;
                        if (zHas) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (zHas) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (eVar.k() == 6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zC = eVar.c();
                if ((!z2 && !zC) || z3) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                    String string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                    String string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                    OTLogger.a(3, "IABHelper", "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                    rVar.a(string4, string5);
                    rVar.a();
                    if (z3) {
                        eVar.a(3);
                    }
                }
                a(eVar, eVar.m());
            }
            jSONObject = new JSONObject();
            zOptBoolean = jSONObject.optBoolean("NewVendorsInactiveEnabled", true);
            i = 0;
            while (i < jSONObject7.length()) {
                if (zOptBoolean) {
                    jSONObject4 = jSONObject6;
                } else {
                    jSONObject4 = jSONObject6;
                    if (Integer.parseInt(jSONObject7.getJSONObject(jSONObject7.names().get(i).toString()).optString(str2, "0")) <= i2) {
                    }
                    i++;
                    jSONObject6 = jSONObject4;
                }
                jSONObject8.put(jSONObject7.names().get(i).toString(), jSONObject7.getJSONObject(jSONObject7.names().get(i).toString()));
                i++;
                jSONObject6 = jSONObject4;
            }
            jSONObject2 = jSONObject6;
            string = dVar.a().getString("OT_IAB_ACTIVE_VENDORLIST", "");
            if (jSONObject.has("LegIntSettings")) {
                z = false;
            } else {
                z = false;
            }
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                jSONObject3 = jSONObject2;
            } else {
                dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                jSONObject3 = jSONObject2;
            }
            JSONObject jSONObject10 = jSONObject.getJSONObject("OverriddenVendors");
            String strOptString2 = jSONObject.optString("VendorConsentModel", "");
            JSONObject jSONObjectE2 = e(jSONObject);
            OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list : " + jSONObject8.length() + " " + jSONObject8);
            a(jSONObjectE2, jSONObject8);
            OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject8.length() + " " + jSONObject8);
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar3 = dVar;
            a(dVar3, z, jSONObject3, jSONObject8, jSONObject10, strOptString2);
            dVar3.a().edit().putString("OT_IAB_GLOBAL_VENDORLIST", JSONObjectInstrumentation.toString(jSONObject5)).apply();
            dVar3.a().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(dVar3);
            rVar = new r(context);
            if (rVar.a(eVar.o())) {
                string2 = rVar.c.a.a().getString("OT_SYNC_GROUP_ID", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    string2 = "";
                }
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    JSONObject jSONObjectB2 = rVar.b();
                    if (jSONObjectB2.has(string2)) {
                    }
                    if (zHas) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (zHas) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (eVar.k() == 6) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zC2 = eVar.c();
            if (!z2) {
                SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                String string6 = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                String string7 = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                OTLogger.a(3, "IABHelper", "Updating vendor array with status, vendorConsent = " + string6 + " , vendorLegitimateConsent = " + string7);
                rVar.a(string6, string7);
                rVar.a();
                if (z3) {
                    eVar.a(3);
                }
            } else {
                SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context);
                String string8 = defaultSharedPreferences3.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                String string9 = defaultSharedPreferences3.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                OTLogger.a(3, "IABHelper", "Updating vendor array with status, vendorConsent = " + string8 + " , vendorLegitimateConsent = " + string9);
                rVar.a(string8, string9);
                rVar.a();
                if (z3) {
                    eVar.a(3);
                }
            }
            a(eVar, eVar.m());
        } catch (Exception e2) {
            OTLogger.a(6, "IABHelper", "error while parsing Global vendor list : " + e2.getMessage());
        }
    }

    public void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONArray jSONArray) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(this.a);
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                jSONObject.put(jSONObject2.getString("CustomGroupId"), a(oTPublishersHeadlessSDK, jSONObject2, jSONObject));
            } catch (JSONException e) {
                OTLogger.a(6, "IAB2V2Flow", "Error on parsing vendor count for categories : " + e.getMessage());
            }
        }
        JSONObject vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            try {
                jSONObject.put("activeIabVendorsCount", String.valueOf(vendorListUI.length()));
            } catch (JSONException e2) {
                OTLogger.a(6, "IAB2V2Flow", "Error on setting active vendors count : " + e2.getMessage());
            }
        }
        OTLogger.a(3, "IAB2V2Flow", "Setting vendorCountForCategoryString = " + jSONObject);
        eVar.a.a().edit().putString("OT_VENDOR_COUNT_FOR_CATEGORIES", JSONObjectInstrumentation.toString(jSONObject)).apply();
    }
}
