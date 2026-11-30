package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class o0 {
    public static int a(JSONObject jSONObject, int i, JSONObject jSONObject2, boolean z, f fVar, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject3) throws JSONException {
        JSONArray jSONArray = jSONObject2.getJSONArray("SubGroups");
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i4);
            if (jSONObject4.optString("Status", "").startsWith("always")) {
                i3++;
                i2++;
            } else {
                String strOptString = jSONObject4.optString("CustomGroupId", "-1");
                int i5 = (!z || fVar == null || eVar == null) ? jSONObject.has(strOptString) ? jSONObject.getInt(strOptString) : -1 : fVar.a(f.r(strOptString), "purposeLegitimateInterests", "active", eVar, false, jSONObject3);
                if (i5 == 0) {
                    return 0;
                }
                if (i5 < 0) {
                    i3++;
                }
            }
        }
        if (i2 > 0) {
            if (i2 != jSONArray.length()) {
                return 1;
            }
        } else if (i3 != jSONArray.length()) {
            return 1;
        }
        return i;
    }

    public static void b(int i, int i2, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("purposeLegitimateInterests")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("purposeLegitimateInterests");
            if (i < 0 || i == i2) {
                return;
            }
            jSONObject2.put(f.r(str), i2);
            jSONObject.put("purposeLegitimateInterests", jSONObject2);
            OTLogger.a("OneTrust", 3, "setting LI status of " + str + " to " + i2 + "as per status configured for its subgroups");
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0104 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0124 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012b A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0145 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0186 A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x018d A[Catch: JSONException -> 0x0033, TryCatch #0 {JSONException -> 0x0033, blocks: (B:3:0x0016, B:5:0x002b, B:9:0x0037, B:13:0x0053, B:15:0x0064, B:17:0x0078, B:29:0x00d2, B:32:0x00e1, B:34:0x00f0, B:36:0x0104, B:45:0x014e, B:52:0x015d, B:60:0x018d, B:62:0x0193, B:65:0x019a, B:67:0x01a7, B:58:0x0186, B:57:0x0170, B:38:0x0120, B:40:0x0124, B:42:0x0131, B:44:0x0145, B:41:0x012b, B:33:0x00e9, B:21:0x009c, B:23:0x00a0, B:25:0x00ad, B:27:0x00c1, B:24:0x00a7, B:14:0x005c, B:54:0x0169), top: B:71:0x0016, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0104, please report this as an issue */
    public static void c(String str, boolean z, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, Context context) {
        String str2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        SharedPreferences sharedPreferences;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences2;
        String string;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        try {
            JSONObject jSONObject3 = new JSONObject(eVar.b().getString("OTT_CONSENT_STATUS", "{}"));
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Groups");
            boolean z4 = jSONObject != null ? jSONObject.getBoolean("PAllowLI") : false;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z5) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str2 = "OTT_CONSENT_STATUS";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
                }
                aVar = aVar2;
                z2 = true;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (z3) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                        sharedPreferences2 = aVar;
                    } else if (z2) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject2 = new JSONObject();
                    } else {
                        try {
                            jSONObject2 = new JSONObject(string);
                        } catch (JSONException e) {
                            OTLogger.a("OneTrust", 6, "error while returning culture domain data, err: " + e.getMessage());
                            jSONObject2 = new JSONObject();
                        }
                    }
                    if (jSONArray != null || jSONArray.length() <= 0) {
                        eVar3 = eVar;
                    } else {
                        e(jSONArray, jSONObject3, context, jSONObject2);
                        if (z && z4) {
                            eVar3 = eVar;
                            d(jSONArray, new f(context), eVar3, jSONObject2);
                        } else {
                            eVar3 = eVar;
                        }
                    }
                    eVar3.b().edit().putString(str2, JSONObjectInstrumentation.toString(jSONObject3)).apply();
                }
                sharedPreferences3 = sharedPreferences3;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                if (jSONArray != null) {
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                }
                eVar3.b().edit().putString(str2, JSONObjectInstrumentation.toString(jSONObject3)).apply();
            }
            z4 = z4;
            str2 = "OTT_CONSENT_STATUS";
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                aVar2 = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = aVar2;
                z2 = true;
            } else {
                aVar = null;
                z2 = false;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (z3) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                if (jSONArray != null) {
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                }
                eVar3.b().edit().putString(str2, JSONObjectInstrumentation.toString(jSONObject3)).apply();
            }
            sharedPreferences3 = sharedPreferences3;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
            } else if (z2) {
                sharedPreferences2 = hVar;
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject2 = new JSONObject(string);
            } else {
                jSONObject2 = new JSONObject();
            }
            if (jSONArray != null) {
                eVar3 = eVar;
            } else {
                eVar3 = eVar;
            }
            eVar3.b().edit().putString(str2, JSONObjectInstrumentation.toString(jSONObject3)).apply();
        } catch (JSONException e2) {
            d0.a(e2, new StringBuilder("error while setting default status of parent category,err: "), 6, "OneTrust");
        }
    }

    public static void d(JSONArray jSONArray, f fVar, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject) {
        try {
            String string = eVar.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject2 = new JSONObject(string);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (jSONObject3.has("SubGroups")) {
                    String strOptString = jSONObject3.optString("CustomGroupId", "-1");
                    int iA = fVar.a(f.r(strOptString), "purposeLegitimateInterests", "active", eVar, false, jSONObject);
                    b(iA, a(new JSONObject(), iA, jSONObject3, true, fVar, eVar, jSONObject), strOptString, jSONObject2);
                }
            }
            eVar.b().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("error while setting default LI status of parent category,err: "), 6, "OneTrust");
        }
    }

    public static void e(JSONArray jSONArray, JSONObject jSONObject, Context context, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        int i = 0;
        while (i < jSONArray.length()) {
            try {
                JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                if (jSONObject5.has("SubGroups") && jSONObject5.has("CustomGroupId") && !jSONObject5.getString("Status").contains("always")) {
                    String string = jSONObject5.getString("CustomGroupId");
                    int i2 = jSONObject.getInt(string);
                    jSONObject3 = jSONObject;
                    jSONObject4 = jSONObject2;
                    f(jSONObject3, string, a(jSONObject3, i2, jSONObject5, false, null, null, jSONObject4), i2, context);
                } else {
                    jSONObject3 = jSONObject;
                    jSONObject4 = jSONObject2;
                }
                i++;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } catch (JSONException e) {
                d0.a(e, new StringBuilder("error while setting default consent status of parent category,err: "), 6, "OneTrust");
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x017e  */
    public static void f(JSONObject jSONObject, String str, int i, int i2, Context context) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i3;
        if (i2 < 0 || i2 == i) {
            return;
        }
        jSONObject.put(str, i);
        OTLogger.a("OneTrust", 3, "setting consent status of " + str + " to " + i + "as per status configured for its subgroups");
        OTLogger.a("OTT_CONSENT_STATUS", 3, "Updating SDK status of the parent category.");
        l lVar = new l(context);
        boolean z = true;
        boolean z2 = i == 1;
        JSONArray jSONArrayH = lVar.h(str);
        boolean z3 = false;
        for (int i4 = 0; i4 < jSONArrayH.length(); i4++) {
            try {
                lVar.i(jSONArrayH.get(i4).toString(), z2);
                z3 = true;
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error while Updating consent of SDK "), 6, "SdkListHelper");
            }
        }
        if (z3) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (!z4) {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            } else if (a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = u.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP = dVar.p(string2);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP, context, 0));
                } else {
                    i3 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                lVar.j(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            }
            i3 = 0;
            if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP2 = dVar2.p(string3);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP2, context, 0));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z) {
                    sharedPreferences = hVar;
                }
            } else if (z) {
                sharedPreferences = hVar;
            }
            lVar.j(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
        }
    }
}
