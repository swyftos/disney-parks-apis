package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Q {
    /* JADX WARN: Code duplicated, block: B:15:0x008f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00af  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d7 A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x010b A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0118 A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[Catch: Exception -> 0x014a, TryCatch #0 {Exception -> 0x014a, blocks: (B:26:0x00c8, B:28:0x00d7, B:29:0x00da, B:32:0x00e6, B:35:0x00f4, B:37:0x00fe, B:38:0x0101, B:40:0x010b, B:41:0x010e, B:43:0x0118, B:44:0x011b, B:46:0x0125, B:47:0x0128, B:34:0x00ec), top: B:64:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        JSONObject jSONObject4 = new JSONObject(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        String string3 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObjectE = gVar.e();
        if (jSONObjectE.isNull("LegIntSettings")) {
            str = " : ";
            str2 = string3;
        } else {
            str2 = string3;
            str = " : ";
            boolean z2 = jSONObjectE.getJSONObject("LegIntSettings").has("PAllowLI") ? jSONObjectE.getJSONObject("LegIntSettings").getBoolean("PAllowLI") : true;
            string = gVar.a.b().getString("OT_DATA_DECLARATION_CATEGORIES", "");
            z = z2;
            OTLogger.a("IAB2V2Flow", 3, "Getting getDataDeclarationCategories = " + string);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject3 = new JSONObject(string);
                if (jSONObject4.has("dataDeclaration") && jSONObject4.getJSONArray("dataDeclaration").length() > 0) {
                    a(jSONObject4, jSONObject3);
                }
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                a(gVar, jSONObjectE);
                string2 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
            } else {
                string2 = str2;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                OTLogger.a("VendorUtils", 5, "Empty Vendor List to fetch Details");
                return null;
            }
            try {
                jSONObject2 = new JSONObject(string2);
                if (jSONObject4.getJSONArray("purposes").length() > 0) {
                    a("purposes", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("legIntPurposes").length() <= 0 && z) {
                    a("legIntPurposes", jSONObject2, jSONObject4);
                } else if (!z) {
                    jSONObject4.put("legIntPurposes", new JSONArray());
                }
                if (jSONObject4.getJSONArray("specialFeatures").length() > 0) {
                    a("specialFeatures", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("specialPurposes").length() > 0) {
                    a("specialPurposes", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("features").length() > 0) {
                    a("features", jSONObject2, jSONObject4);
                }
                if (jSONObject4.getJSONArray("flexiblePurposes").length() > 0) {
                    a("flexiblePurposes", jSONObject2, jSONObject4);
                }
                i2 = i;
                try {
                    str3 = str;
                    try {
                        OTLogger.a("VendorUtils", 4, "Vendor details for ID " + i2 + str3 + jSONObject4);
                        return jSONObject4;
                    } catch (Exception e) {
                        e = e;
                        C0160j.a(e, new StringBuilder("Could not fetch Vendor details for ID ").append(i2).append(str3), 6, "VendorUtils");
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str3 = str;
                    C0160j.a(e, new StringBuilder("Could not fetch Vendor details for ID ").append(i2).append(str3), 6, "VendorUtils");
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
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            jSONObject3 = new JSONObject(string);
            if (jSONObject4.has("dataDeclaration")) {
                a(jSONObject4, jSONObject3);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            a(gVar, jSONObjectE);
            string2 = gVar.a.b().getString("OT_IAB_PURPOSES_TRANSLATED", "");
        } else {
            string2 = str2;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            OTLogger.a("VendorUtils", 5, "Empty Vendor List to fetch Details");
            return null;
        }
        jSONObject2 = new JSONObject(string2);
        if (jSONObject4.getJSONArray("purposes").length() > 0) {
            a("purposes", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("legIntPurposes").length() <= 0) {
            if (!z) {
                jSONObject4.put("legIntPurposes", new JSONArray());
            }
        } else if (!z) {
            jSONObject4.put("legIntPurposes", new JSONArray());
        }
        if (jSONObject4.getJSONArray("specialFeatures").length() > 0) {
            a("specialFeatures", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("specialPurposes").length() > 0) {
            a("specialPurposes", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("features").length() > 0) {
            a("features", jSONObject2, jSONObject4);
        }
        if (jSONObject4.getJSONArray("flexiblePurposes").length() > 0) {
            a("flexiblePurposes", jSONObject2, jSONObject4);
        }
        i2 = i;
        str3 = str;
        OTLogger.a("VendorUtils", 4, "Vendor details for ID " + i2 + str3 + jSONObject4);
        return jSONObject4;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str = com.onetrust.otpublishers.headless.cmp.g.a ? "name" : "Name";
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.getJSONArray("dataDeclaration").length(); i++) {
            JSONObject jSONObject3 = new JSONObject();
            int i2 = jSONObject.getJSONArray("dataDeclaration").getInt(i);
            jSONObject3.put("id", String.valueOf(i2));
            jSONObject3.put("name", jSONObject2.getJSONObject(String.valueOf(i2)).optString(str));
            jSONArray.put(jSONObject3);
        }
        jSONObject.put("dataDeclaration", jSONArray);
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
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

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONObject jSONObject) {
        if (jSONObject.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Groups");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                return;
            }
            a(gVar, jSONArray);
        } catch (JSONException e) {
            C0161k.a(e, new StringBuilder("error while constructing IAB purposes object, err:"), 6, "VendorUtils");
        }
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String strB = E.b(jSONObject6.optString("CustomGroupId", "-1"));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE") || string.equals("IAB2V2_PURPOSE")) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("id", strB);
                    jSONObject7.put("name", string2);
                    jSONObject4.put(strB, jSONObject7);
                }
                if (string.equals("IAB2_FEATURE") || string.equals("IAB2V2_FEATURE")) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("id", strB);
                    jSONObject8.put("name", string2);
                    jSONObject2.put(strB, jSONObject8);
                }
                if (string.equals("IAB2_SPL_PURPOSE") || string.equals("IAB2V2_SPL_PURPOSE")) {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("id", strB);
                    jSONObject9.put("name", string2);
                    jSONObject5.put(strB, jSONObject9);
                }
                if (string.equals("IAB2_SPL_FEATURE") || string.equals("IAB2V2_SPL_FEATURE")) {
                    JSONObject jSONObject10 = new JSONObject();
                    jSONObject10.put("id", strB);
                    jSONObject10.put("name", string2);
                    jSONObject3.put(strB, jSONObject10);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        C0153c.a(gVar.a, "OT_IAB_PURPOSES_TRANSLATED", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public static void a(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).n()) {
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
}
