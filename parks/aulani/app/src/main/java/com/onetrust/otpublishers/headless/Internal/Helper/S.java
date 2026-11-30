package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class S {
    public final Context a;

    public S(Context context) {
        this.a = context;
    }

    public static String b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (!next.startsWith("ISF2V2") && !next.startsWith("ISP2V2") && !next.startsWith("IAB2V2_") && !next.startsWith("IFE2V2")) {
                jSONObject2.put(next, obj);
            }
        }
        return !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b8 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00be A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00c5 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00df A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b6 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01be A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d9 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0200  */
    /* JADX WARN: Code duplicated, block: B:67:0x0201 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0218  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0225 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x023f A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0255  */
    /* JADX WARN: Code duplicated, block: B:79:0x0256 A[Catch: JSONException -> 0x02c0, TryCatch #1 {JSONException -> 0x02c0, blocks: (B:16:0x00ab, B:26:0x00ee, B:32:0x00ff, B:34:0x0108, B:36:0x0110, B:39:0x011d, B:42:0x012a, B:44:0x0139, B:46:0x014d, B:57:0x01a9, B:60:0x01b6, B:62:0x01c5, B:64:0x01d9, B:68:0x0205, B:81:0x026c, B:88:0x027b, B:67:0x0201, B:70:0x021a, B:72:0x021e, B:74:0x022b, B:76:0x023f, B:80:0x025a, B:79:0x0256, B:73:0x0225, B:61:0x01be, B:48:0x016e, B:50:0x0174, B:52:0x0181, B:54:0x0195, B:51:0x017b, B:43:0x0132, B:89:0x02b2, B:17:0x00b8, B:19:0x00be, B:21:0x00cb, B:23:0x00df, B:20:0x00c5), top: B:103:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0270 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0274 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0276  */
    /* JADX WARN: Code duplicated, block: B:87:0x0279  */
    public final String a(boolean z) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String str2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        JSONObject jSONObject = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
        try {
            JSONObject legacyPreferenceCenterData = new OTPublishersHeadlessSDK(this.a).getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData == null) {
                OTLogger.a("WebviewConsentHelper", 5, "Consent for WebView: No app data found, returning empty JSON.");
                str = "WebviewConsentHelper";
            } else {
                jSONObject.put("groups", a(com.onetrust.otpublishers.headless.Internal.d.b(this.a), legacyPreferenceCenterData.getJSONArray("Groups")).replace("{", "").replace("}", "").replace("\"", ""));
                jSONObject.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                Context context = this.a;
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                try {
                    if (z5) {
                        if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                            hVar = null;
                            z2 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z2 = true;
                            } else {
                                hVar = null;
                                z2 = false;
                            }
                            aVar = null;
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z2 = true;
                        } else {
                            hVar = null;
                            z2 = false;
                        }
                        aVar = null;
                    }
                    new com.onetrust.otpublishers.headless.gpp.c(context);
                    if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    }
                    jSONObject.put("gppString", sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false) ? defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "") : "");
                    String str3 = "tcString";
                    if (z) {
                        Context context2 = this.a;
                        SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z6) {
                            if (com.onetrust.otpublishers.headless.Internal.b.b((z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string2 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                str2 = "addtlString";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string2);
                                z3 = true;
                            }
                            hVar2 = null;
                            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z4) {
                                if (z4) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strD2 = dVar2.d(string3);
                                    if (strD2 != null) {
                                        strD2 = dVar2.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb.append(strD2).toString(), 0));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                                    sharedPreferences2 = aVar2;
                                } else if (z3) {
                                    sharedPreferences2 = hVar2;
                                } else {
                                    sharedPreferences2 = sharedPreferences4;
                                }
                                jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.a(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)).longValue(), false, TimeZone.getTimeZone("GMT")));
                                jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                                jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.c(this.a));
                            } else {
                                sharedPreferences4 = sharedPreferences4;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD = dVar.d(string4);
                                if (strD != null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb2.append(strD).toString(), 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z3) {
                                    sharedPreferences2 = hVar2;
                                } else {
                                    sharedPreferences2 = sharedPreferences4;
                                }
                            } else if (z3) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                            jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.a(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)).longValue(), false, TimeZone.getTimeZone("GMT")));
                            jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.c(this.a));
                        } else {
                            str3 = "tcString";
                        }
                        str2 = "addtlString";
                        if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            aVar2 = null;
                            z3 = false;
                            hVar2 = null;
                        }
                        sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z4) {
                            if (z4) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD2 = dVar2.d(string5);
                                if (strD2 != null) {
                                    strD2 = dVar2.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb3.append(strD2).toString(), 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z3) {
                                    sharedPreferences2 = hVar2;
                                } else {
                                    sharedPreferences2 = sharedPreferences4;
                                }
                            } else if (z3) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                            jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.a(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)).longValue(), false, TimeZone.getTimeZone("GMT")));
                            jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.c(this.a));
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strD = dVar.d(string6);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb4.append(strD).toString(), 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z3) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                        } else if (z3) {
                            sharedPreferences2 = hVar2;
                        } else {
                            sharedPreferences2 = sharedPreferences4;
                        }
                        jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.a(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)).longValue(), false, TimeZone.getTimeZone("GMT")));
                        jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                        jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.c(this.a));
                    } else {
                        jSONObject.put("consentedDate", "");
                        jSONObject.put("addtlString", "");
                        jSONObject.put("tcString", "");
                    }
                    str = "WebviewConsentHelper";
                } catch (JSONException e) {
                    e = e;
                    str = "WebviewConsentHelper";
                    C0159i.a(e, new StringBuilder("Error on constructing webviewConsentObject. Error msg = "), 6, str);
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        String str4 = "var OTExternalConsent = " + (!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        C0154d.a("ConsentForWebView :", 3, str4, str);
        return str4;
    }

    public final String a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject(str);
        OTLogger.a("WebviewConsentHelper", 3, "OTSDK consented group and status = " + str);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    if (jSONObject3.has("SubGroups")) {
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("SubGroups");
                        a(jSONObject2, next, obj, jSONObject3);
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            a(jSONObject2, next, obj, jSONArray2.getJSONObject(i2));
                        }
                    } else {
                        a(jSONObject2, next, obj, jSONObject3);
                    }
                }
                a(jSONObject2);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing. Error msg = "), 6, "WebviewConsentHelper");
            }
        }
        return !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    public final void a(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (z2) {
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
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (z3) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                i = 0;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                i = 0;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            return;
        }
        JSONArray jSONArrayNames = new JSONObject(string3).names();
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
            return;
        }
        while (i < jSONArrayNames.length()) {
            String string4 = jSONArrayNames.getString(i);
            if (!string4.startsWith("ISPV2") && !string4.startsWith("ISP2V2") && !string4.startsWith("IFEV2") && !string4.startsWith("IFE2V2")) {
                jSONObject.put(string4, 1);
            }
            i++;
        }
    }

    public static void a(JSONObject jSONObject, String str, Object obj, JSONObject jSONObject2) throws JSONException {
        if (str.equals(jSONObject2.optString("CustomGroupId", "")) && "COOKIE".equals(jSONObject2.getString("Type")) && !jSONObject2.getBoolean("IsIabPurpose")) {
            jSONObject.put(str, obj);
        }
    }
}
