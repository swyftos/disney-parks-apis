package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class r {
    /* JADX WARN: Code duplicated, block: B:15:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x010a A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0117 A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0124 A[Catch: Exception -> 0x00d3, TryCatch #1 {Exception -> 0x00d3, blocks: (B:26:0x00c0, B:28:0x00cf, B:32:0x00d9, B:35:0x00e5, B:38:0x00f3, B:40:0x00fd, B:41:0x0100, B:43:0x010a, B:44:0x010d, B:46:0x0117, B:47:0x011a, B:49:0x0124, B:50:0x0127, B:37:0x00eb), top: B:66:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0158  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static JSONObject a(int i, Context context, JSONObject jSONObject) {
        String str;
        String str2;
        String string;
        boolean z;
        String string2;
        int i2;
        String str3;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4 = new JSONObject(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        String string3 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObjectR = gVar.r();
        if (jSONObjectR.isNull("LegIntSettings")) {
            str = " : ";
            str2 = string3;
        } else {
            str2 = string3;
            str = " : ";
            boolean z2 = jSONObjectR.getJSONObject("LegIntSettings").has("PAllowLI") ? jSONObjectR.getJSONObject("LegIntSettings").getBoolean("PAllowLI") : true;
            string = gVar.a.b().getString("OT_DATA_DECLARATION_CATEGORIES", "");
            z = z2;
            OTLogger.a("IAB2V2Flow", 3, "Getting getDataDeclarationCategories = " + string);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject3 = new JSONObject(string);
                if (jSONObject4.has("dataDeclaration") && jSONObject4.getJSONArray("dataDeclaration").length() > 0) {
                    f(jSONObject4, jSONObject3);
                }
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                d(gVar, jSONObjectR);
                string2 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
            } else {
                string2 = str2;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                OTLogger.a("VendorUtils", 5, "Empty Vendor List to fetch Details");
                return null;
            }
            try {
                jSONObject2 = new JSONObject(string2);
                if (jSONObject4.getJSONArray("purposes").length() > 0) {
                    e("purposes", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("legIntPurposes").length() <= 0 && z) {
                    e("legIntPurposes", jSONObject2, jSONObject4);
                } else if (!z) {
                    jSONObject4.put("legIntPurposes", new JSONArray());
                }
                if (jSONObject4.getJSONArray("specialFeatures").length() > 0) {
                    e("specialFeatures", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("specialPurposes").length() > 0) {
                    e("specialPurposes", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("features").length() > 0) {
                    e("features", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("flexiblePurposes").length() > 0) {
                    e("flexiblePurposes", jSONObject2, jSONObject4);
                }
                StringBuilder sb = new StringBuilder("Vendor details for ID ");
                i2 = i;
                try {
                    sb.append(i2);
                    str3 = str;
                    try {
                        sb.append(str3);
                        sb.append(jSONObject4);
                        OTLogger.a("VendorUtils", 4, sb.toString());
                        return jSONObject4;
                    } catch (Exception e) {
                        e = e;
                        StringBuilder sb2 = new StringBuilder("Could not fetch Vendor details for ID ");
                        sb2.append(i2);
                        sb2.append(str3);
                        c0.a(e, sb2, 6, "VendorUtils");
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str3 = str;
                    StringBuilder sb3 = new StringBuilder("Could not fetch Vendor details for ID ");
                    sb3.append(i2);
                    sb3.append(str3);
                    c0.a(e, sb3, 6, "VendorUtils");
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
                i2 = i;
            }
        }
        string = gVar.a.b().getString("OT_DATA_DECLARATION_CATEGORIES", "");
        z = z2;
        OTLogger.a("IAB2V2Flow", 3, "Getting getDataDeclarationCategories = " + string);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            jSONObject3 = new JSONObject(string);
            if (jSONObject4.has("dataDeclaration")) {
                f(jSONObject4, jSONObject3);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            d(gVar, jSONObjectR);
            string2 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
        } else {
            string2 = str2;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            OTLogger.a("VendorUtils", 5, "Empty Vendor List to fetch Details");
            return null;
        }
        jSONObject2 = new JSONObject(string2);
        if (jSONObject4.getJSONArray("purposes").length() > 0) {
            e("purposes", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("legIntPurposes").length() <= 0) {
            if (!z) {
                jSONObject4.put("legIntPurposes", new JSONArray());
            }
        } else if (!z) {
            jSONObject4.put("legIntPurposes", new JSONArray());
        }
        if (jSONObject4.getJSONArray("specialFeatures").length() > 0) {
            e("specialFeatures", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("specialPurposes").length() > 0) {
            e("specialPurposes", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("features").length() > 0) {
            e("features", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("flexiblePurposes").length() > 0) {
            e("flexiblePurposes", jSONObject2, jSONObject4);
        }
        StringBuilder sb4 = new StringBuilder("Vendor details for ID ");
        i2 = i;
        sb4.append(i2);
        str3 = str;
        sb4.append(str3);
        sb4.append(jSONObject4);
        OTLogger.a("VendorUtils", 4, sb4.toString());
        return jSONObject4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public static void b(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).D()) {
            if (jSONObject.has("Iab2V2Data")) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("Iab2V2Data");
            } else {
                jSONObjectOptJSONObject = null;
            }
        } else if (jSONObject.has("IabV2Data")) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("IabV2Data");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("vendorListVersion")) {
            return;
        }
        eVar.b().edit().putInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", Integer.parseInt(jSONObjectOptJSONObject.optString("vendorListVersion"))).apply();
    }

    public static void c(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String strR = f.r(jSONObject6.optString("CustomGroupId", "-1"));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE") || string.equals("IAB2V2_PURPOSE")) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put(DistributedTracing.NR_ID_ATTRIBUTE, strR);
                    jSONObject7.put("name", string2);
                    jSONObject4.put(strR, jSONObject7);
                }
                if (string.equals("IAB2_FEATURE") || string.equals("IAB2V2_FEATURE")) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put(DistributedTracing.NR_ID_ATTRIBUTE, strR);
                    jSONObject8.put("name", string2);
                    jSONObject2.put(strR, jSONObject8);
                }
                if (string.equals("IAB2_SPL_PURPOSE") || string.equals("IAB2V2_SPL_PURPOSE")) {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put(DistributedTracing.NR_ID_ATTRIBUTE, strR);
                    jSONObject9.put("name", string2);
                    jSONObject5.put(strR, jSONObject9);
                }
                if (string.equals("IAB2_SPL_FEATURE") || string.equals("IAB2V2_SPL_FEATURE")) {
                    JSONObject jSONObject10 = new JSONObject();
                    jSONObject10.put(DistributedTracing.NR_ID_ATTRIBUTE, strR);
                    jSONObject10.put("name", string2);
                    jSONObject3.put(strR, jSONObject10);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        v.a(gVar.a, "OT_IAB_PURPOSES_TRANSLATED", JSONObjectInstrumentation.toString(jSONObject));
    }

    public static void d(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONObject jSONObject) {
        if (jSONObject.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Groups");
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                return;
            }
            c(gVar, jSONArray);
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("error while constructing IAB purposes object, err:"), 6, "VendorUtils");
        }
    }

    public static void e(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String str2;
        OTLogger.a("VendorUtils", 2, "getting details of " + str + "from GVL");
        JSONArray jSONArray = new JSONArray();
        if (str.equals("legIntPurposes") || str.equals("flexiblePurposes")) {
            OTLogger.a("VendorUtils", 2, "contains legIntPurposes/flexiblePurposes details");
            str2 = "purposes";
        } else {
            str2 = str;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has(str2)) {
            jSONObject3 = jSONObject.getJSONObject(str2);
        }
        JSONArray jSONArray2 = new JSONArray();
        if (jSONObject2.has(str)) {
            jSONArray2 = jSONObject2.getJSONArray(str);
        }
        for (int i = 0; i < jSONArray2.length(); i++) {
            String string = jSONArray2.get(i).toString();
            if (jSONObject3.has(string)) {
                jSONArray.put(jSONObject3.get(string));
            }
        }
        jSONObject2.put(str, jSONArray);
    }

    public static void f(JSONObject jSONObject, JSONObject jSONObject2) {
        String str = com.onetrust.otpublishers.headless.cmp.h.a ? "name" : "Name";
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.getJSONArray("dataDeclaration").length(); i++) {
            JSONObject jSONObject3 = new JSONObject();
            int i2 = jSONObject.getJSONArray("dataDeclaration").getInt(i);
            jSONObject3.put(DistributedTracing.NR_ID_ATTRIBUTE, String.valueOf(i2));
            jSONObject3.put("name", jSONObject2.getJSONObject(String.valueOf(i2)).optString(str));
            jSONArray.put(jSONObject3);
        }
        jSONObject.put("dataDeclaration", jSONArray);
    }
}
