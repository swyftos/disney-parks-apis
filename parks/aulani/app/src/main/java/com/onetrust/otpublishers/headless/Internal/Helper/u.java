package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class u {
    /* JADX WARN: Code duplicated, block: B:28:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00de A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e6 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0101 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x011c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0122 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0129 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0143 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0156  */
    /* JADX WARN: Code duplicated, block: B:48:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x018c A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7 A[Catch: JSONException -> 0x01c8, TryCatch #0 {JSONException -> 0x01c8, blocks: (B:3:0x0017, B:5:0x002c, B:7:0x0035, B:11:0x0051, B:13:0x0062, B:15:0x0076, B:26:0x00cf, B:29:0x00de, B:31:0x00ed, B:33:0x0101, B:42:0x014c, B:49:0x015b, B:57:0x018c, B:59:0x0192, B:62:0x0199, B:64:0x01a6, B:66:0x01b2, B:68:0x01be, B:67:0x01b7, B:55:0x0185, B:54:0x016e, B:35:0x011e, B:37:0x0122, B:39:0x012f, B:41:0x0143, B:38:0x0129, B:30:0x00e6, B:17:0x0095, B:19:0x009b, B:21:0x00a8, B:23:0x00bc, B:20:0x00a2, B:12:0x005a, B:51:0x0167), top: B:73:0x0017, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(String str, boolean z, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, Context context) {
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
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        try {
            JSONObject jSONObject3 = new JSONObject(eVar.b().getString("OTT_CONSENT_STATUS", "{}"));
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Groups");
            boolean z4 = jSONObject != null ? jSONObject.getBoolean("PAllowLI") : false;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z5) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string3 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str2 = "OTT_CONSENT_STATUS";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string3);
                }
                aVar = aVar2;
                z2 = true;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                        sharedPreferences2 = aVar;
                    } else if (z2) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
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
                        a(jSONArray, jSONObject3, context, jSONObject2);
                        if (z && z4) {
                            eVar3 = eVar;
                            a(jSONArray, new E(context), eVar3, jSONObject2);
                        } else {
                            eVar3 = eVar;
                        }
                    }
                    SharedPreferences.Editor editorEdit = eVar3.b().edit();
                    if (jSONObject3 instanceof JSONObject) {
                        string2 = JSONObjectInstrumentation.toString(jSONObject3);
                    } else {
                        string2 = jSONObject3.toString();
                    }
                    editorEdit.putString(str2, string2).apply();
                }
                sharedPreferences3 = sharedPreferences3;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                if (jSONArray != null) {
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                }
                SharedPreferences.Editor editorEdit2 = eVar3.b().edit();
                if (jSONObject3 instanceof JSONObject) {
                    string2 = jSONObject3.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject3);
                }
                editorEdit2.putString(str2, string2).apply();
            }
            z4 = z4;
            str2 = "OTT_CONSENT_STATUS";
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                aVar2 = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = aVar2;
                z2 = true;
            } else {
                aVar = null;
                z2 = false;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (z3) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject2 = new JSONObject(string);
                } else {
                    jSONObject2 = new JSONObject();
                }
                if (jSONArray != null) {
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                }
                SharedPreferences.Editor editorEdit3 = eVar3.b().edit();
                if (jSONObject3 instanceof JSONObject) {
                    string2 = jSONObject3.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject3);
                }
                editorEdit3.putString(str2, string2).apply();
            }
            sharedPreferences3 = sharedPreferences3;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject2 = new JSONObject(string);
            } else {
                jSONObject2 = new JSONObject();
            }
            if (jSONArray != null) {
                eVar3 = eVar;
            } else {
                eVar3 = eVar;
            }
            SharedPreferences.Editor editorEdit4 = eVar3.b().edit();
            if (jSONObject3 instanceof JSONObject) {
                string2 = jSONObject3.toString();
            } else {
                string2 = JSONObjectInstrumentation.toString(jSONObject3);
            }
            editorEdit4.putString(str2, string2).apply();
        } catch (JSONException e2) {
            C0161k.a(e2, new StringBuilder("error while setting default status of parent category,err: "), 6, "OneTrust");
        }
    }

    public static void a(JSONArray jSONArray, JSONObject jSONObject, Context context, JSONObject jSONObject2) {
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
                    a(jSONObject3, string, a(jSONObject3, i2, jSONObject5, false, null, null, jSONObject4), i2, context);
                } else {
                    jSONObject3 = jSONObject;
                    jSONObject4 = jSONObject2;
                }
                i++;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("error while setting default consent status of parent category,err: "), 6, "OneTrust");
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0181  */
    public static void a(JSONObject jSONObject, String str, int i, int i2, Context context) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        if (i2 < 0 || i2 == i) {
            return;
        }
        jSONObject.put(str, i);
        OTLogger.a("OneTrust", 3, "setting consent status of " + str + " to " + i + "as per status configured for its subgroups");
        OTLogger.a("OTT_CONSENT_STATUS", 3, "Updating SDK status of the parent category.");
        K k = new K(context);
        boolean z = true;
        boolean z2 = i == 1;
        JSONArray jSONArrayB = k.b(str);
        boolean z3 = false;
        for (int i4 = 0; i4 < jSONArrayB.length(); i4++) {
            try {
                k.b(jSONArrayB.get(i4).toString(), z2);
                z3 = true;
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error while Updating consent of SDK "), 6, "SdkListHelper");
            }
        }
        if (z3) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z4) {
                if (z4) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        z = false;
                        aVar = null;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z5) {
                if (z5) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD = dVar.d(string2);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD, context, 0));
                } else {
                    i3 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                k.c(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            }
            i3 = 0;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD2 = dVar2.d(string3);
                if (strD2 == null) {
                    strD2 = dVar2.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD2, context, 0));
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z) {
                    sharedPreferences = hVar;
                }
            } else if (z) {
                sharedPreferences = hVar;
            }
            k.c(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
        }
    }

    public static int a(JSONObject jSONObject, int i, JSONObject jSONObject2, boolean z, E e, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject3) throws JSONException {
        int iA;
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
                if (z && e != null && eVar != null) {
                    iA = e.a(E.b(strOptString), "purposeLegitimateInterests", "active", eVar, false, jSONObject3);
                } else {
                    iA = jSONObject.has(strOptString) ? jSONObject.getInt(strOptString) : -1;
                }
                if (iA == 0) {
                    return 0;
                }
                if (iA < 0) {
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

    public static void a(JSONArray jSONArray, E e, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject) {
        String string;
        try {
            String string2 = eVar.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                jSONObject2 = new JSONObject(string2);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (jSONObject3.has("SubGroups")) {
                    String strOptString = jSONObject3.optString("CustomGroupId", "-1");
                    int iA = e.a(E.b(strOptString), "purposeLegitimateInterests", "active", eVar, false, jSONObject);
                    a(iA, a(new JSONObject(), iA, jSONObject3, true, e, eVar, jSONObject), strOptString, jSONObject2);
                }
            }
            SharedPreferences.Editor editorEdit = eVar.b().edit();
            if (jSONObject2 instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject2);
            } else {
                string = jSONObject2.toString();
            }
            editorEdit.putString("OTT_IAB_CONSENTABLE_PURPOSES", string).apply();
        } catch (JSONException e2) {
            C0161k.a(e2, new StringBuilder("error while setting default LI status of parent category,err: "), 6, "OneTrust");
        }
    }

    public static void a(int i, int i2, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("purposeLegitimateInterests")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("purposeLegitimateInterests");
            if (i < 0 || i == i2) {
                return;
            }
            jSONObject2.put(E.b(str), i2);
            jSONObject.put("purposeLegitimateInterests", jSONObject2);
            OTLogger.a("OneTrust", 3, "setting LI status of " + str + " to " + i2 + "as per status configured for its subgroups");
        }
    }
}
