package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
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

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class s {
    public final Context a;

    public s(Context context) {
        this.a = context;
    }

    public static void d(JSONObject jSONObject, String str, Object obj, JSONObject jSONObject2) throws JSONException {
        if (str.equals(jSONObject2.optString("CustomGroupId", "")) && "COOKIE".equals(jSONObject2.getString(LSEventsConstantsKt.TYPE)) && !jSONObject2.getBoolean("IsIabPurpose")) {
            jSONObject.put(str, obj);
        }
    }

    public static String e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (!next.startsWith("ISF2V2") && !next.startsWith("ISP2V2") && !next.startsWith("IAB2V2_") && !next.startsWith("IFE2V2")) {
                jSONObject2.put(next, obj);
            }
        }
        return JSONObjectInstrumentation.toString(jSONObject2);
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
                        d(jSONObject2, next, obj, jSONObject3);
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            d(jSONObject2, next, obj, jSONArray2.getJSONObject(i2));
                        }
                    } else {
                        d(jSONObject2, next, obj, jSONObject3);
                    }
                }
                c(jSONObject2);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on parsing. Error msg = "), 6, "WebviewConsentHelper");
            }
        }
        return JSONObjectInstrumentation.toString(jSONObject2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c3 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ca A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01be A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e1 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0207  */
    /* JADX WARN: Code duplicated, block: B:72:0x0208 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x021e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0224 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x022b A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0245 A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x025b  */
    /* JADX WARN: Code duplicated, block: B:84:0x025c A[Catch: JSONException -> 0x00ba, TryCatch #0 {JSONException -> 0x00ba, blocks: (B:18:0x00ad, B:30:0x00f4, B:36:0x0105, B:38:0x010e, B:40:0x0116, B:43:0x0123, B:46:0x0130, B:48:0x013f, B:50:0x0153, B:62:0x01b1, B:65:0x01be, B:67:0x01cd, B:69:0x01e1, B:73:0x020c, B:86:0x0271, B:93:0x0280, B:72:0x0208, B:75:0x0220, B:77:0x0224, B:79:0x0231, B:81:0x0245, B:85:0x0260, B:84:0x025c, B:78:0x022b, B:66:0x01c6, B:54:0x0179, B:56:0x017d, B:58:0x018a, B:60:0x019e, B:57:0x0184, B:47:0x0138, B:94:0x02b7, B:21:0x00bd, B:23:0x00c3, B:25:0x00d0, B:27:0x00e4, B:24:0x00ca), top: B:99:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x027b  */
    /* JADX WARN: Code duplicated, block: B:92:0x027e  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01e1, please report this as an issue */
    public final String b(boolean z) {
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
        String strP;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        JSONObject jSONObject = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
        try {
            JSONObject legacyPreferenceCenterData = new OTPublishersHeadlessSDK(this.a).getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData == null) {
                OTLogger.a("WebviewConsentHelper", 5, "Consent for WebView: No app data found, returning empty JSON.");
                str = "WebviewConsentHelper";
            } else {
                jSONObject.put("groups", a(com.onetrust.otpublishers.headless.Internal.d.o(this.a), legacyPreferenceCenterData.getJSONArray("Groups")).replace("{", "").replace("}", "").replace("\"", ""));
                jSONObject.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                Context context = this.a;
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                try {
                    if (z5) {
                        if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                            hVar = null;
                            z2 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    }
                    jSONObject.put("gppString", sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false) ? defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "") : "");
                    String str3 = "tcString";
                    if (z) {
                        Context context2 = this.a;
                        SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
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
                            z4 = com.onetrust.otpublishers.headless.cmp.h.a;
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
                                    strP2 = dVar2.p(string3);
                                    if (strP2 != null) {
                                        strP2 = dVar2.o();
                                    }
                                    sb.append(strP2);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb.toString(), 0));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                    sharedPreferences2 = aVar2;
                                } else if (z3) {
                                    sharedPreferences2 = hVar2;
                                } else {
                                    sharedPreferences2 = sharedPreferences4;
                                }
                                jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.c(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", "0")).longValue(), false, TimeZone.getTimeZone("GMT")));
                                jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                                jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.r(this.a));
                            } else {
                                sharedPreferences4 = sharedPreferences4;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP = dVar.p(string4);
                                if (strP != null) {
                                    strP = dVar.o();
                                }
                                sb2.append(strP);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb2.toString(), 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.c(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", "0")).longValue(), false, TimeZone.getTimeZone("GMT")));
                            jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.r(this.a));
                        } else {
                            str3 = "tcString";
                        }
                        str2 = "addtlString";
                        if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            aVar2 = null;
                            z3 = false;
                            hVar2 = null;
                        }
                        sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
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
                                strP2 = dVar2.p(string5);
                                if (strP2 != null) {
                                    strP2 = dVar2.o();
                                }
                                sb3.append(strP2);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb3.toString(), 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.c(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", "0")).longValue(), false, TimeZone.getTimeZone("GMT")));
                            jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.r(this.a));
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP = dVar.p(string6);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb4.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context2.getSharedPreferences(sb4.toString(), 0));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        jSONObject.put("consentedDate", com.onetrust.otpublishers.headless.Internal.d.c(Long.valueOf(sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", "0")).longValue(), false, TimeZone.getTimeZone("GMT")));
                        jSONObject.put(str2, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                        jSONObject.put(str3, com.onetrust.otpublishers.headless.Internal.d.r(this.a));
                    } else {
                        jSONObject.put("consentedDate", "");
                        jSONObject.put("addtlString", "");
                        jSONObject.put("tcString", "");
                    }
                    str = "WebviewConsentHelper";
                } catch (JSONException e) {
                    e = e;
                    str = "WebviewConsentHelper";
                    b0.a(e, new StringBuilder("Error on constructing webviewConsentObject. Error msg = "), 6, str);
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        String str4 = "var OTExternalConsent = " + JSONObjectInstrumentation.toString(jSONObject);
        w.a("ConsentForWebView :", 3, str4, str);
        return str4;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    public final void c(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                i = 0;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                i = 0;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
            return;
        }
        JSONArray jSONArrayNames = new JSONObject(string3).names();
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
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
}
