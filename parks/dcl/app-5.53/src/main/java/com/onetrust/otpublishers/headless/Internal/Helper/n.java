package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class n {
    public final Context a;
    public final JSONObject b;
    public final JSONObject c;

    /* JADX WARN: Code duplicated, block: B:11:0x005d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    public n(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        this.a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (d.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        String string2 = ((com.onetrust.otpublishers.headless.cmp.h.a && z) ? aVar : z ? gVar : sharedPreferences).getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string3 = ((com.onetrust.otpublishers.headless.cmp.h.a && z) ? aVar : z ? gVar : sharedPreferences).getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string4 = sharedPreferences.getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z5) {
                if (d.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string5);
                    gVar2 = null;
                    z3 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z2 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        z3 = z2;
                        gVar2 = null;
                    }
                    aVar2 = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z2 = false;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = z2;
                    gVar2 = null;
                }
                aVar2 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                sharedPreferences2 = aVar2;
            } else if (z3) {
                sharedPreferences2 = gVar2;
            }
            string2 = sharedPreferences2.getString("OT_CMP_UCP_CONSENT_STATUS", "{}");
        }
        try {
            this.b = new JSONObject(string2);
            new JSONObject(string3);
            this.c = new JSONObject(string4);
        } catch (JSONException e) {
            f.a(e, new StringBuilder("Error in initializing user state object :"), 6, "UCPurposesDataHandler");
        }
    }

    public final void a(String str, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(str);
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                return;
            }
            jSONObjectOptJSONObject.put("userConsentStatus", z ? 1 : 0);
            if (z) {
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                return;
            }
            JSONArray jSONArrayNames = jSONObjectOptJSONObject2.names();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                jSONObjectOptJSONObject2.put(jSONArrayNames.getString(i), 0);
            }
        } catch (JSONException e) {
            f.a(e, new StringBuilder("Error in updating consent for purposes :"), 6, "UCPurposesDataHandler");
        }
    }

    public final int a(String str) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.b;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            iOptInt = -1;
        } else {
            if (jSONObjectOptJSONObject.has("userConsentStatus")) {
                iOptInt = jSONObjectOptJSONObject.optInt("userConsentStatus");
            } else {
                iOptInt = jSONObjectOptJSONObject.optInt("consentStatus");
            }
            OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str + " : " + iOptInt);
        }
        OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Purpose id " + str + " : " + iOptInt);
        return iOptInt;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public final int a(String str, String str2) {
        int iOptInt;
        JSONObject jSONObject = this.b;
        if (jSONObject.has(str2)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) && jSONObjectOptJSONObject.has("userConsentOptions")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) && jSONObjectOptJSONObject2.has(str)) {
                    iOptInt = jSONObjectOptJSONObject2.optInt(str);
                } else if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    iOptInt = -1;
                } else {
                    iOptInt = -1;
                }
            } else if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) || !jSONObjectOptJSONObject.has("options")) {
                iOptInt = -1;
            } else {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3) || !jSONObjectOptJSONObject3.has(str)) {
                    iOptInt = -1;
                } else {
                    iOptInt = jSONObjectOptJSONObject3.optInt(str);
                }
            }
        } else {
            iOptInt = -1;
        }
        OTLogger.a("OTCMP", 3, "UCP: Consent Status for Purpose option id " + str + " : " + iOptInt);
        return iOptInt;
    }

    public final void a(String str, String str2, boolean z) {
        if (this.b.has(str)) {
            try {
                JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(str);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str2, z ? 1 : 0);
                    jSONObjectOptJSONObject.put("userConsentOptions", jSONObject);
                    return;
                }
                jSONObjectOptJSONObject2.put(str2, z ? 1 : 0);
            } catch (JSONException e) {
                OTLogger.a("OTCMP", 3, "updateCMPCustomPrefOptions : " + e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0053  */
    /* JADX WARN: Code duplicated, block: B:125:0x0313  */
    /* JADX WARN: Code duplicated, block: B:126:0x0319  */
    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:155:0x045b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x045d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, org.json.JSONArray] */
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        String str;
        String str2;
        String str3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String str4;
        ?? r32;
        ?? r33;
        String str5;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        this = this;
        Context context = this.a;
        String str6 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        String str7 = "activeprofileId = ";
        String str8 = "OTCMP";
        String str9 = "OT_ACTIVE_PROFILE_ID";
        String str10 = "OT_ENABLE_MULTI_PROFILE";
        String str11 = "OTT_DEFAULT_USER";
        String str12 = ".OT_CMP_DEFAULT_USER";
        String str13 = "";
        if (z5) {
            if (z5) {
                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            gVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        JSONObject jSONObject7 = this.b;
        editorEdit.putString("OT_CMP_UCP_CONSENT_STATUS", jSONObject7 == null ? jSONObject7.toString() : JSONObjectInstrumentation.toString(jSONObject7)).apply();
        OTLogger.a("OTCMP", 3, "UCP: saved user selections as " + this.b);
        String string2 = sharedPreferences.getString("OT_CMP_UCP_HIERARCHY", "");
        Context context2 = this.a;
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z6) {
            if (z6) {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string3);
                z2 = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    z2 = false;
                    aVar2 = null;
                }
            }
            gVar2 = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                z2 = false;
                aVar2 = null;
                gVar2 = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
        }
        String str14 = "OT_UCP_USER_CONSENT_STATUS";
        int i = sharedPreferences2.getInt("OT_UCP_USER_CONSENT_STATUS", -1);
        JSONObject jSONObject8 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
            jSONObject8 = new JSONObject(string2);
        }
        JSONObject jSONObject9 = new JSONObject();
        ?? jSONObject10 = new JSONObject();
        ?? jSONArray = new JSONArray();
        JSONObject jSONObject11 = new JSONObject();
        Iterator<String> itKeys = this.b.keys();
        while (itKeys.hasNext()) {
            itKeys = itKeys;
            String next = itKeys.next();
            str14 = str14;
            JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                String str15 = str7;
                int iOptInt = jSONObjectOptJSONObject.optInt("consentStatus");
                String str16 = str9;
                int iOptInt2 = jSONObjectOptJSONObject.optInt("userConsentStatus");
                String str17 = str13;
                ?? jSONObject12 = new JSONObject();
                String str18 = str10;
                JSONObject jSONObject13 = new JSONObject();
                String str19 = str11;
                String str20 = str12;
                if (iOptInt != iOptInt2) {
                    jSONObject12.put(DistributedTracing.NR_ID_ATTRIBUTE, next);
                    jSONObject12.put("status", iOptInt2 == 1);
                    jSONObject13.put("status", iOptInt2);
                } else if (i == 0) {
                    jSONObject13.put("status", iOptInt2);
                }
                if (jSONObjectOptJSONObject.has("userConsentOptions") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject8)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("userConsentOptions");
                    str4 = str6;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("options");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject8.optJSONObject(next);
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject4)) {
                            jSONObject3 = jSONObject8;
                            JSONArray jSONArrayNames = jSONObjectOptJSONObject4.names();
                            if (jSONArrayNames == null) {
                                str7 = str15;
                                str9 = str16;
                                str13 = str17;
                                str10 = str18;
                                str11 = str19;
                                str12 = str20;
                                str6 = str4;
                                jSONObject8 = jSONObject3;
                            } else {
                                str5 = str8;
                                ?? jSONArray2 = new JSONArray();
                                jSONObject9 = jSONObject9;
                                JSONObject jSONObject14 = new JSONObject();
                                ?? r34 = jSONObject10;
                                ?? r35 = jSONArray;
                                int i2 = 0;
                                while (i2 < jSONObjectOptJSONObject4.length()) {
                                    String string4 = jSONArrayNames.getString(i2);
                                    int i3 = i2;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(string4);
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                        jSONObject5 = jSONObjectOptJSONObject3;
                                        jSONObject6 = jSONObjectOptJSONObject2;
                                    } else {
                                        ?? jSONObject15 = new JSONObject();
                                        JSONArray jSONArray3 = new JSONArray();
                                        JSONObject jSONObject16 = new JSONObject();
                                        int i4 = 0;
                                        while (i4 < jSONArrayOptJSONArray.length()) {
                                            String strOptString = jSONArrayOptJSONArray.optString(i4);
                                            JSONArray jSONArray4 = jSONArrayOptJSONArray;
                                            int iOptInt3 = jSONObjectOptJSONObject2.optInt(strOptString);
                                            JSONObject jSONObject17 = jSONObjectOptJSONObject2;
                                            if (iOptInt3 != jSONObjectOptJSONObject3.optInt(strOptString) && iOptInt3 > -1) {
                                                JSONObject jSONObject18 = new JSONObject();
                                                jSONObject18.put(DistributedTracing.NR_ID_ATTRIBUTE, strOptString);
                                                jSONObject18.put("status", iOptInt3 == 1);
                                                jSONArray3.put(jSONObject18);
                                            }
                                            jSONObject16.put(strOptString, iOptInt3);
                                            i4++;
                                            jSONArrayOptJSONArray = jSONArray4;
                                            jSONObjectOptJSONObject2 = jSONObject17;
                                            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject3;
                                        }
                                        jSONObject5 = jSONObjectOptJSONObject3;
                                        jSONObject6 = jSONObjectOptJSONObject2;
                                        if (jSONArray3.length() > 0) {
                                            jSONObject15.put(DistributedTracing.NR_ID_ATTRIBUTE, string4);
                                            jSONObject15.put("options", jSONArray3);
                                        }
                                        if (jSONObject15.length() > 0) {
                                            jSONArray2.put(jSONObject15);
                                        }
                                        jSONObject14.put(string4, jSONObject16);
                                    }
                                    i2 = i3 + 1;
                                    jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4;
                                    jSONArrayNames = jSONArrayNames;
                                    jSONObject11 = jSONObject11;
                                    jSONObject13 = jSONObject13;
                                    iOptInt2 = iOptInt2;
                                    jSONObjectOptJSONObject2 = jSONObject6;
                                    jSONObjectOptJSONObject3 = jSONObject5;
                                }
                                int i5 = iOptInt2;
                                JSONObject jSONObject19 = jSONObject13;
                                jSONObject2 = jSONObject11;
                                if (jSONArray2.length() > 0) {
                                    jSONObject12.put(DistributedTracing.NR_ID_ATTRIBUTE, next);
                                    jSONObject12.put("status", i5 == 1);
                                    jSONObject12.put("customPreferences", jSONArray2);
                                }
                                jSONObject = jSONObject19;
                                r32 = r34;
                                r33 = r35;
                                if (jSONObject.has("status")) {
                                    jSONObject.put("custom_preferences", jSONObject14);
                                    r32 = r34;
                                    r33 = r35;
                                }
                                if (jSONObject.length() > 0) {
                                    jSONObject4 = jSONObject2;
                                    jSONObject4.put(next, jSONObject);
                                } else {
                                    jSONObject4 = jSONObject2;
                                }
                                if (jSONObject12.length() > 0) {
                                    ?? r0 = r33;
                                    r0.put(jSONObject12);
                                    jSONArray = r0;
                                    jSONObject11 = jSONObject4;
                                    str7 = str15;
                                    str9 = str16;
                                    str13 = str17;
                                    str10 = str18;
                                    str11 = str19;
                                    str12 = str20;
                                    str6 = str4;
                                    jSONObject8 = jSONObject3;
                                    str8 = str5;
                                    jSONObject9 = jSONObject9;
                                    jSONObject10 = r32;
                                } else {
                                    jSONObject11 = jSONObject4;
                                    str7 = str15;
                                    str9 = str16;
                                    str13 = str17;
                                    str10 = str18;
                                    str11 = str19;
                                    str12 = str20;
                                    str6 = str4;
                                    jSONObject8 = jSONObject3;
                                    str8 = str5;
                                    jSONObject9 = jSONObject9;
                                    jSONObject10 = r32;
                                    jSONArray = r33;
                                }
                            }
                        }
                    }
                    r32 = jSONObject10;
                    r33 = jSONArray;
                    str5 = str8;
                    jSONObject = jSONObject13;
                    jSONObject2 = jSONObject11;
                    jSONObject3 = jSONObject8;
                    if (jSONObject.length() > 0) {
                        jSONObject4 = jSONObject2;
                        jSONObject4.put(next, jSONObject);
                    } else {
                        jSONObject4 = jSONObject2;
                    }
                    if (jSONObject12.length() > 0) {
                        ?? r1 = r33;
                        r1.put(jSONObject12);
                        jSONArray = r1;
                        jSONObject11 = jSONObject4;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject3;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = r32;
                    } else {
                        jSONObject11 = jSONObject4;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject3;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = r32;
                        jSONArray = r33;
                    }
                } else {
                    str4 = str6;
                    r32 = jSONObject10;
                    r33 = jSONArray;
                    str5 = str8;
                    jSONObject = jSONObject13;
                    jSONObject2 = jSONObject11;
                    jSONObject3 = jSONObject8;
                    if (jSONObject.length() > 0) {
                        jSONObject4 = jSONObject2;
                        jSONObject4.put(next, jSONObject);
                    } else {
                        jSONObject4 = jSONObject2;
                    }
                    if (jSONObject12.length() > 0) {
                        ?? r2 = r33;
                        r2.put(jSONObject12);
                        jSONArray = r2;
                        jSONObject11 = jSONObject4;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject3;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = r32;
                    } else {
                        jSONObject11 = jSONObject4;
                        str7 = str15;
                        str9 = str16;
                        str13 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str20;
                        str6 = str4;
                        jSONObject8 = jSONObject3;
                        str8 = str5;
                        jSONObject9 = jSONObject9;
                        jSONObject10 = r32;
                        jSONArray = r33;
                    }
                }
            }
        }
        ?? r31 = jSONObject9;
        String str21 = str14;
        String str22 = str7;
        String str23 = str8;
        String str24 = str9;
        String str25 = str10;
        String str26 = str11;
        String str27 = str12;
        String str28 = str13;
        jSONObject10.put("ucPurposesStatus", jSONArray);
        r31.put("interactionType", "UC_PREFERENCE_CENTER_CONFIRM");
        r31.put(OTVendorUtils.CONSENT_TYPE, jSONObject10);
        OTLogger.a(str23, 3, "UCP: Broadcast Obj : " + jSONObject11);
        OTLogger.a(str23, 3, "UCP: Constructed consent payload: " + r31);
        Context context3 = this.a;
        SharedPreferences sharedPreferences3 = context3.getSharedPreferences(str6, 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z7) {
            if (z7) {
                str3 = str27;
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0);
                str2 = str26;
            } else {
                str3 = str27;
                str2 = str26;
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0);
            }
            str = str25;
            if (d.a(Boolean.FALSE, eVar4.b(), str)) {
                String string5 = sharedPreferences3.getString(str24, str28);
                OTLogger.a(str23, 3, str22 + string5);
                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences3, string5);
                z4 = true;
                gVar3 = null;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                sharedPreferences3 = aVar3;
            } else if (z4) {
                sharedPreferences3 = gVar3;
            }
            sharedPreferences3.edit().putInt(str21, 1).apply();
            new com.onetrust.otpublishers.headless.cmp.api.p(this.a).a(JSONObjectInstrumentation.toString(r31), com.onetrust.otpublishers.headless.cmp.h.b);
        }
        str = str25;
        str2 = str26;
        str3 = str27;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            z3 = false;
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str3, 0);
        } else {
            z3 = false;
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str2, 0);
        }
        if (d.a(Boolean.FALSE, eVar3.b(), str)) {
            gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3, sharedPreferences3, sharedPreferences3.getString(str24, str28));
            z4 = true;
        } else {
            z4 = z3;
            gVar3 = null;
        }
        aVar3 = null;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z4) {
                sharedPreferences3 = gVar3;
            }
        } else if (z4) {
            sharedPreferences3 = gVar3;
        }
        sharedPreferences3.edit().putInt(str21, 1).apply();
        new com.onetrust.otpublishers.headless.cmp.api.p(this.a).a(JSONObjectInstrumentation.toString(r31), com.onetrust.otpublishers.headless.cmp.h.b);
    }
}
