package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class a0 {
    public JSONObject a(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", str);
        jSONObject2.put("name", str2);
        jSONObject.put(str, jSONObject2);
        return jSONObject;
    }

    public void a(JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        if (jSONObject.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Groups");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                return;
            }
            a(eVar, jSONArray);
        } catch (JSONException e) {
            OTLogger.a(6, "VendorUtils", "error while constructing IAB purposes object, err:" + e.toString());
        }
    }

    public boolean a(JSONObject jSONObject) {
        if (jSONObject.isNull("LegIntSettings") || !jSONObject.getJSONObject("LegIntSettings").has("PAllowLI")) {
            return true;
        }
        return jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String str2;
        OTLogger.a(2, "VendorUtils", "getting details of " + str + "from GVL");
        JSONArray jSONArray = new JSONArray();
        if (str.equals("legIntPurposes") || str.equals("flexiblePurposes")) {
            OTLogger.a(2, "VendorUtils", "contains legIntPurposes/flexiblePurposes details");
            str2 = "purposes";
        } else {
            str2 = str;
        }
        for (int i = 0; i < jSONObject2.getJSONArray(str).length(); i++) {
            jSONArray.put(jSONObject.getJSONObject(str2).get(jSONObject2.getJSONArray(str).get(i).toString()));
        }
        jSONObject2.put(str, jSONArray);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00cc  */
    public JSONObject a(Context context, int i, JSONObject jSONObject) {
        String str;
        boolean z;
        String strI;
        String str2;
        String str3 = " : ";
        JSONObject jSONObject2 = new JSONObject(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
        String strI2 = eVar.i();
        boolean zA = a(eVar.e());
        String string = eVar.a.a().getString("OT_DATA_DECLARATION_CATEGORIES", "");
        OTLogger.a(3, "IAB2V2Flow", "Getting getDataDeclarationCategories = " + string);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            str = " : ";
            z = zA;
        } else {
            JSONObject jSONObject3 = new JSONObject(string);
            if (!jSONObject2.has("dataDeclaration") || jSONObject2.getJSONArray("dataDeclaration").length() <= 0) {
                str = " : ";
                z = zA;
            } else {
                JSONArray jSONArray = new JSONArray();
                int i2 = 0;
                while (true) {
                    z = zA;
                    if (i2 >= jSONObject2.getJSONArray("dataDeclaration").length()) {
                        break;
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    String str4 = str3;
                    int i3 = jSONObject2.getJSONArray("dataDeclaration").getInt(i2);
                    jSONObject4.put("id", String.valueOf(i3));
                    jSONObject4.put("name", jSONObject3.getJSONObject(String.valueOf(i3)).optString("Name"));
                    jSONArray.put(jSONObject4);
                    i2++;
                    zA = z;
                    str3 = str4;
                }
                str = str3;
                jSONObject2.put("dataDeclaration", jSONArray);
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(strI2)) {
            a(eVar.e(), eVar);
            strI = eVar.i();
        } else {
            strI = strI2;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(strI)) {
            try {
                JSONObject jSONObject5 = new JSONObject(strI);
                if (jSONObject2.getJSONArray("purposes").length() > 0) {
                    a(jSONObject5, jSONObject2, "purposes");
                }
                if (jSONObject2.getJSONArray("legIntPurposes").length() > 0 && z) {
                    a(jSONObject5, jSONObject2, "legIntPurposes");
                } else if (!z) {
                    jSONObject2.put("legIntPurposes", new JSONArray());
                }
                if (jSONObject2.getJSONArray("specialFeatures").length() > 0) {
                    a(jSONObject5, jSONObject2, "specialFeatures");
                }
                if (jSONObject2.getJSONArray("specialPurposes").length() > 0) {
                    a(jSONObject5, jSONObject2, "specialPurposes");
                }
                if (jSONObject2.getJSONArray("features").length() > 0) {
                    a(jSONObject5, jSONObject2, "features");
                }
                if (jSONObject2.getJSONArray("flexiblePurposes").length() > 0) {
                    a(jSONObject5, jSONObject2, "flexiblePurposes");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Vendor details for ID ");
                sb.append(i);
                str2 = str;
                try {
                    sb.append(str2);
                    sb.append(jSONObject2);
                    OTLogger.a(4, "VendorUtils", sb.toString());
                    return jSONObject2;
                } catch (Exception e) {
                    e = e;
                    OTLogger.a(6, "VendorUtils", "Could not fetch Vendor details for ID " + i + str2 + e.getMessage());
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                str2 = str;
            }
        } else {
            OTLogger.a(5, "VendorUtils", "Empty Vendor List to fetch Details");
            return null;
        }
    }

    public void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String strB = q.b(jSONObject6.optString("CustomGroupId", AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE") || string.equals("IAB2V2_PURPOSE")) {
                    jSONObject4 = a(jSONObject4, strB, string2);
                }
                if (string.equals("IAB2_FEATURE") || string.equals("IAB2V2_FEATURE")) {
                    jSONObject2 = a(jSONObject2, strB, string2);
                }
                if (string.equals("IAB2_SPL_PURPOSE") || string.equals("IAB2V2_SPL_PURPOSE")) {
                    jSONObject5 = a(jSONObject5, strB, string2);
                }
                if (string.equals("IAB2_SPL_FEATURE") || string.equals("IAB2V2_SPL_FEATURE")) {
                    jSONObject3 = a(jSONObject3, strB, string2);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        eVar.a.a().edit().putString("OT_IAB_PURPOSES_TRANSLATED", JSONObjectInstrumentation.toString(jSONObject)).apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:6:0x0013 A[PHI: r1
  0x0013: PHI (r1v8 java.lang.String) = (r1v2 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x001e, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    public static void a(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar, JSONObject jSONObject) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.e(context).u()) {
            str = "Iab2V2Data";
            if (jSONObject.has("Iab2V2Data")) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            } else {
                jSONObjectOptJSONObject = null;
            }
        } else {
            str = "IabV2Data";
            if (jSONObject.has("IabV2Data")) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            } else {
                jSONObjectOptJSONObject = null;
            }
        }
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("vendorListVersion")) {
            return;
        }
        dVar.a().edit().putInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", Integer.parseInt(jSONObjectOptJSONObject.optString("vendorListVersion"))).apply();
    }
}
