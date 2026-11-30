package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class e {
    public final Context a;

    public e(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    public static String a(ContextWrapper contextWrapper) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences = contextWrapper.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextWrapper, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = contextWrapper.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextWrapper, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        try {
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.d.v(string3) ? new JSONObject(string3) : new JSONObject();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        if (jSONObject.has("preferenceCenterData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
            if (jSONObject2.has("googleVendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    return jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                }
            }
        }
        return "";
    }

    public static StringBuilder b(JSONObject jSONObject, String str, JSONArray jSONArray) throws JSONException {
        StringBuilder sb = new StringBuilder(str);
        boolean z = true;
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            JSONObject jSONObject2 = jSONObject.getJSONObject(string);
            String str2 = OTVendorUtils.CONSENT_TYPE;
            Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                str2 = "consentStatus";
            }
            if ("1".equalsIgnoreCase(jSONObject2.getString(str2))) {
                if (!z) {
                    sb.append(".");
                }
                sb.append(string);
                z = false;
            }
        }
        return sb;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x01c9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081 A[Catch: JSONException -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[Catch: JSONException -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[Catch: JSONException -> 0x0078, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[Catch: JSONException -> 0x0078, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104 A[Catch: JSONException -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125 A[Catch: JSONException -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0132 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0139  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165 A[Catch: JSONException -> 0x01ce, TRY_ENTER, TryCatch #5 {JSONException -> 0x01ce, blocks: (B:35:0x00b1, B:55:0x012e, B:61:0x013a, B:68:0x016a, B:73:0x017f, B:76:0x0189, B:81:0x0196, B:84:0x01a3, B:86:0x01a9, B:67:0x0165, B:46:0x0100, B:52:0x0111, B:51:0x010c, B:24:0x007d, B:30:0x008e, B:29:0x0089), top: B:120:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0175 A[Catch: JSONException -> 0x0078, TRY_ENTER, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0185 A[Catch: JSONException -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0078, blocks: (B:18:0x006c, B:39:0x00c2, B:41:0x00cf, B:43:0x00e3, B:70:0x0175, B:72:0x017b, B:75:0x0185, B:66:0x014d, B:48:0x0104, B:54:0x0125, B:40:0x00c8, B:26:0x0081, B:32:0x00a2, B:63:0x0146), top: B:112:0x0031, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:80:0x0194  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a9 A[Catch: JSONException -> 0x01ce, TRY_LEAVE, TryCatch #5 {JSONException -> 0x01ce, blocks: (B:35:0x00b1, B:55:0x012e, B:61:0x013a, B:68:0x016a, B:73:0x017f, B:76:0x0189, B:81:0x0196, B:84:0x01a3, B:86:0x01a9, B:67:0x0165, B:46:0x0100, B:52:0x0111, B:51:0x010c, B:24:0x007d, B:30:0x008e, B:29:0x0089), top: B:120:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b5 A[Catch: JSONException -> 0x01c5, TryCatch #0 {JSONException -> 0x01c5, blocks: (B:88:0x01af, B:90:0x01b5, B:92:0x01c1, B:95:0x01c9, B:98:0x01d2), top: B:110:0x01af }] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00e3, please report this as an issue */
    public static void c(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string;
        JSONObject jSONObject5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        SharedPreferences sharedPreferences;
        boolean z2;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String string2;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String str;
        JSONArray jSONArrayNames;
        int i2;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        try {
            if (jSONObject2.has("vendors")) {
                JSONObject jSONObject8 = jSONObject2.getJSONObject("vendors");
                try {
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    try {
                        if (z3) {
                            if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                jSONObject3 = jSONObject8;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string4);
                                hVar = null;
                            } else {
                                jSONObject3 = jSONObject8;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar = null;
                                } else {
                                    aVar = null;
                                    hVar = null;
                                    z = false;
                                }
                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z2) {
                                    if (z2) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                                        i = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                        if (z) {
                                            sharedPreferences2 = hVar;
                                        }
                                    } else if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                    string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                        jSONObject6 = new JSONObject();
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = "1";
                                        } else {
                                            str = "0";
                                        }
                                        OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                        jSONArrayNames = jSONObject7.names();
                                        if (jSONArrayNames != null) {
                                            i2 = i;
                                            while (i2 < jSONArrayNames.length()) {
                                                string3 = jSONArrayNames.getString(i2);
                                                jSONObject5 = jSONObject3;
                                                if (!jSONObject5.has(string3)) {
                                                }
                                                i2++;
                                                jSONObject3 = jSONObject5;
                                            }
                                        }
                                        jSONObject5 = jSONObject3;
                                        f(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    } else {
                                        jSONObject6 = new JSONObject(string2);
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = "1";
                                        } else {
                                            str = "0";
                                        }
                                        OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                        jSONArrayNames = jSONObject7.names();
                                        if (jSONArrayNames != null) {
                                            i2 = i;
                                            while (i2 < jSONArrayNames.length()) {
                                                string3 = jSONArrayNames.getString(i2);
                                                jSONObject5 = jSONObject3;
                                                if (!jSONObject5.has(string3)) {
                                                }
                                                i2++;
                                                jSONObject3 = jSONObject5;
                                            }
                                        }
                                        jSONObject5 = jSONObject3;
                                        f(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    }
                                } else {
                                    aVar = aVar;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            }
                            z = true;
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z2) {
                                if (z2) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string6);
                                    i = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            } else {
                                aVar = aVar;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z) {
                                    sharedPreferences2 = hVar;
                                }
                            } else if (z) {
                                sharedPreferences2 = hVar;
                            }
                            string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                jSONObject6 = new JSONObject(string2);
                                jSONObject7 = new JSONObject();
                                if (jSONObject6.has("OverridenGoogleVendors")) {
                                    jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                }
                                if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                    str = "1";
                                } else {
                                    str = "0";
                                }
                                OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                jSONArrayNames = jSONObject7.names();
                                if (jSONArrayNames != null) {
                                    i2 = i;
                                    while (i2 < jSONArrayNames.length()) {
                                        string3 = jSONArrayNames.getString(i2);
                                        jSONObject5 = jSONObject3;
                                        if (!jSONObject5.has(string3)) {
                                        }
                                        i2++;
                                        jSONObject3 = jSONObject5;
                                    }
                                }
                                jSONObject5 = jSONObject3;
                                f(str, jSONObject, jSONObject5);
                                jSONObject4 = jSONObject5;
                            } else {
                                jSONObject6 = new JSONObject();
                                jSONObject7 = new JSONObject();
                                if (jSONObject6.has("OverridenGoogleVendors")) {
                                    jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                }
                                if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                    str = "1";
                                } else {
                                    str = "0";
                                }
                                OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                jSONArrayNames = jSONObject7.names();
                                if (jSONArrayNames != null) {
                                    i2 = i;
                                    while (i2 < jSONArrayNames.length()) {
                                        string3 = jSONArrayNames.getString(i2);
                                        jSONObject5 = jSONObject3;
                                        if (!jSONObject5.has(string3)) {
                                        }
                                        i2++;
                                        jSONObject3 = jSONObject5;
                                    }
                                }
                                jSONObject5 = jSONObject3;
                                f(str, jSONObject, jSONObject5);
                                jSONObject4 = jSONObject5;
                            }
                        } else {
                            jSONObject3 = jSONObject8;
                            try {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar = null;
                                    z = true;
                                } else {
                                    aVar = null;
                                    hVar = null;
                                    z = false;
                                }
                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z2) {
                                    if (z2) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                                        i = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                                        sharedPreferences2 = aVar;
                                    } else if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                    string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                        try {
                                            jSONObject6 = new JSONObject(string2);
                                        } catch (JSONException e) {
                                            OTLogger.a("OneTrust", 6, "error while returning culture domain data, err: " + e.getMessage());
                                            jSONObject6 = new JSONObject();
                                        }
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors") && !jSONObject6.isNull("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = "1";
                                        } else {
                                            str = "0";
                                        }
                                        OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                        jSONArrayNames = jSONObject7.names();
                                        if (jSONArrayNames != null) {
                                            i2 = i;
                                            while (i2 < jSONArrayNames.length()) {
                                                string3 = jSONArrayNames.getString(i2);
                                                jSONObject5 = jSONObject3;
                                                try {
                                                    if (!jSONObject5.has(string3) && !jSONObject7.getJSONObject(string3).getBoolean("active")) {
                                                        jSONObject5.remove(string3);
                                                    }
                                                    i2++;
                                                    jSONObject3 = jSONObject5;
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    jSONObject3 = jSONObject5;
                                                    b0.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
                                                    jSONObject4 = jSONObject3;
                                                    SharedPreferences sharedPreferencesB = eVar.b();
                                                    if (jSONObject4 == null) {
                                                        string = jSONObject4.toString();
                                                    } else {
                                                        string = JSONObjectInstrumentation.toString(jSONObject4);
                                                    }
                                                    h0.a(sharedPreferencesB, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
                                                }
                                            }
                                        }
                                        jSONObject5 = jSONObject3;
                                        f(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    } else {
                                        jSONObject6 = new JSONObject();
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = "1";
                                        } else {
                                            str = "0";
                                        }
                                        OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                        jSONArrayNames = jSONObject7.names();
                                        if (jSONArrayNames != null) {
                                            i2 = i;
                                            while (i2 < jSONArrayNames.length()) {
                                                string3 = jSONArrayNames.getString(i2);
                                                jSONObject5 = jSONObject3;
                                                if (!jSONObject5.has(string3)) {
                                                }
                                                i2++;
                                                jSONObject3 = jSONObject5;
                                            }
                                        }
                                        jSONObject5 = jSONObject3;
                                        f(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    }
                                } else {
                                    aVar = aVar;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = "1";
                                    } else {
                                        str = "0";
                                    }
                                    OTLogger.a("GoogleVendorHelper", 3, "domain id contains overridden vendors");
                                    jSONArrayNames = jSONObject7.names();
                                    if (jSONArrayNames != null) {
                                        i2 = i;
                                        while (i2 < jSONArrayNames.length()) {
                                            string3 = jSONArrayNames.getString(i2);
                                            jSONObject5 = jSONObject3;
                                            if (!jSONObject5.has(string3)) {
                                            }
                                            i2++;
                                            jSONObject3 = jSONObject5;
                                        }
                                    }
                                    jSONObject5 = jSONObject3;
                                    f(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                b0.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
                                jSONObject4 = jSONObject3;
                            }
                        }
                    } catch (JSONException e4) {
                        e = e4;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    jSONObject5 = jSONObject8;
                }
                SharedPreferences sharedPreferencesB2 = eVar.b();
                if (jSONObject4 == null) {
                    string = jSONObject4.toString();
                } else {
                    string = JSONObjectInstrumentation.toString(jSONObject4);
                }
                h0.a(sharedPreferencesB2, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
            }
            return;
        } catch (JSONException e6) {
            e = e6;
            jSONObject3 = jSONObject2;
        }
        b0.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
        jSONObject4 = jSONObject3;
        SharedPreferences sharedPreferencesB3 = eVar.b();
        if (jSONObject4 == null) {
            string = jSONObject4.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject4);
        }
        h0.a(sharedPreferencesB3, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0259 A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0271 A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0283  */
    /* JADX WARN: Code duplicated, block: B:111:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x028b A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x029c A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02a8 A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02b5 A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c3 A[Catch: JSONException -> 0x02ad, TryCatch #1 {JSONException -> 0x02ad, blocks: (B:98:0x0252, B:106:0x0271, B:109:0x0284, B:124:0x02c3, B:126:0x02cf, B:128:0x02d5, B:112:0x028b, B:114:0x029c, B:116:0x02a8, B:119:0x02af, B:121:0x02b5, B:101:0x0259, B:104:0x026b), top: B:134:0x0252 }] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:52:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0176  */
    /* JADX WARN: Code duplicated, block: B:56:0x017a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:60:0x0193  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0210  */
    /* JADX WARN: Code duplicated, block: B:85:0x0226  */
    /* JADX WARN: Code duplicated, block: B:87:0x0235  */
    /* JADX WARN: Code duplicated, block: B:90:0x023a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:97:0x0251  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0159, please report this as an issue */
    public static void d(Context context, String str) {
        JSONObject jSONObject;
        String str2;
        int i;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        SharedPreferences sharedPreferences3;
        String string;
        String string2;
        JSONObject jSONObject2;
        JSONObject jSONObjectA;
        String str3;
        boolean zHas;
        JSONObject jSONObject3;
        String str4;
        String str5;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String str6 = OTIABTCFKeys.IABTCF_ADD_TL_CONSENT;
        String str7 = "syncGroups";
        OTLogger.a("GoogleVendorHelper", 3, "Parsing Google vendor list.");
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string4 = eVar5.b().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
            try {
                jSONObject4 = new JSONObject(string4);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on parsing google vendors on savedGoogleActiveVendorList, error = "), 6, "GoogleVendorHelper");
            }
        }
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
            try {
                eVar5.b().edit().putString("OT_GOOGLE_GVL_COMPLETE_OBJECT", JSONObjectInstrumentation.toString(jSONObject)).apply();
            } catch (JSONException e2) {
                e = e2;
                jSONObject5 = jSONObject;
                b0.a(e, new StringBuilder("Error on parsing google vendors on newGoogleActiveVendorList, error = "), 6, "GoogleVendorHelper");
                jSONObject = jSONObject5;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        c(context, eVar5, jSONObject4, jSONObject);
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        try {
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    str2 = "fetch";
                    StringBuilder sbA = u.a("activeprofileId = ", string5, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP3 = dVar3.p(string5);
                    if (strP3 == null) {
                        strP3 = dVar3.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, n0.a(sbA, strP3, context, 0));
                    i = 0;
                }
                PreferenceManager.getDefaultSharedPreferences(context);
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", i);
                z = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z) {
                    if (z) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string6);
                        z2 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z2 = true;
                            aVar = null;
                        } else {
                            z2 = false;
                            aVar = null;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                i2 = 0;
                sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (z3) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA2 = u.a("activeprofileId = ", string7, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP2 = dVar2.p(string7);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        z4 = false;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA2, strP2, context, 0));
                    } else {
                        i2 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                    string = sharedPreferences3.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        string = "";
                    }
                    if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectA = gVar.A();
                            str3 = str2;
                            if (jSONObjectA.has(str3)) {
                                jSONObject3 = jSONObjectA.getJSONObject(str3);
                                str4 = str7;
                                if (jSONObject3.has(str4)) {
                                    jSONObject2 = jSONObject3.getJSONObject(str4);
                                }
                            }
                            if (jSONObject2.has(string2)) {
                                zHas = jSONObject2.getJSONObject(string2).has("gacString");
                            }
                            if (zHas || (string3 = PreferenceManager.getDefaultSharedPreferences(context).getString((str5 = str6), "")) == null || com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                return;
                            }
                            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str5, string3).apply();
                            new f(context).t();
                            return;
                        }
                        zHas = z4;
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                sharedPreferences = sharedPreferences;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP = dVar.p(string8);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    z4 = false;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP, context, 0));
                } else {
                    z4 = false;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                } else if (z2) {
                    sharedPreferences3 = hVar;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
                string = sharedPreferences3.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    string = "";
                }
                if (k0.h(string)) {
                    if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectA = gVar.A();
                            str3 = str2;
                            if (jSONObjectA.has(str3)) {
                                jSONObject3 = jSONObjectA.getJSONObject(str3);
                                str4 = str7;
                                if (jSONObject3.has(str4)) {
                                    jSONObject2 = jSONObject3.getJSONObject(str4);
                                }
                            }
                            if (jSONObject2.has(string2)) {
                                zHas = jSONObject2.getJSONObject(string2).has("gacString");
                            }
                            if (zHas) {
                                return;
                            } else {
                                return;
                            }
                        }
                        zHas = z4;
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectA = gVar.A();
                        str3 = str2;
                        if (jSONObjectA.has(str3)) {
                            jSONObject3 = jSONObjectA.getJSONObject(str3);
                            str4 = str7;
                            if (jSONObject3.has(str4)) {
                                jSONObject2 = jSONObject3.getJSONObject(str4);
                            }
                        }
                        if (jSONObject2.has(string2)) {
                            zHas = jSONObject2.getJSONObject(string2).has("gacString");
                        }
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    zHas = z4;
                    if (zHas) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            str6 = OTIABTCFKeys.IABTCF_ADD_TL_CONSENT;
            str7 = "syncGroups";
            if (z3) {
                if (z3) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA3 = u.a("activeprofileId = ", string9, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP2 = dVar2.p(string9);
                    if (strP2 == null) {
                        strP2 = dVar2.o();
                    }
                    z4 = false;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA3, strP2, context, 0));
                } else {
                    i2 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                } else if (z2) {
                    sharedPreferences3 = hVar;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
                string = sharedPreferences3.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    string = "";
                }
                if (k0.h(string)) {
                    if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectA = gVar.A();
                            str3 = str2;
                            if (jSONObjectA.has(str3)) {
                                jSONObject3 = jSONObjectA.getJSONObject(str3);
                                str4 = str7;
                                if (jSONObject3.has(str4)) {
                                    jSONObject2 = jSONObject3.getJSONObject(str4);
                                }
                            }
                            if (jSONObject2.has(string2)) {
                                zHas = jSONObject2.getJSONObject(string2).has("gacString");
                            }
                            if (zHas) {
                                return;
                            } else {
                                return;
                            }
                        }
                        zHas = z4;
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectA = gVar.A();
                        str3 = str2;
                        if (jSONObjectA.has(str3)) {
                            jSONObject3 = jSONObjectA.getJSONObject(str3);
                            str4 = str7;
                            if (jSONObject3.has(str4)) {
                                jSONObject2 = jSONObject3.getJSONObject(str4);
                            }
                        }
                        if (jSONObject2.has(string2)) {
                            zHas = jSONObject2.getJSONObject(string2).has("gacString");
                        }
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    zHas = z4;
                    if (zHas) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            sharedPreferences = sharedPreferences;
            if (k0.h(string)) {
                if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectA = gVar.A();
                        str3 = str2;
                        if (jSONObjectA.has(str3)) {
                            jSONObject3 = jSONObjectA.getJSONObject(str3);
                            str4 = str7;
                            if (jSONObject3.has(str4)) {
                                jSONObject2 = jSONObject3.getJSONObject(str4);
                            }
                        }
                        if (jSONObject2.has(string2)) {
                            zHas = jSONObject2.getJSONObject(string2).has("gacString");
                        }
                        if (zHas) {
                            return;
                        } else {
                            return;
                        }
                    }
                    zHas = z4;
                    if (zHas) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if ((k0.h(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.E() : z4) {
                string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    string2 = "";
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    jSONObject2 = new JSONObject();
                    jSONObjectA = gVar.A();
                    str3 = str2;
                    if (jSONObjectA.has(str3)) {
                        jSONObject3 = jSONObjectA.getJSONObject(str3);
                        str4 = str7;
                        if (jSONObject3.has(str4)) {
                            jSONObject2 = jSONObject3.getJSONObject(str4);
                        }
                    }
                    if (jSONObject2.has(string2)) {
                        zHas = jSONObject2.getJSONObject(string2).has("gacString");
                    }
                    if (zHas) {
                        return;
                    } else {
                        return;
                    }
                }
                zHas = z4;
                if (zHas) {
                    return;
                } else {
                    return;
                }
            }
            return;
        } catch (JSONException e4) {
            g0.a("error on syncing google vendor data ", e4, 6, "GoogleVendorHelper");
            return;
        }
        str2 = "fetch";
        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strP4 = dVar4.p(string10);
            if (strP4 == null) {
                strP4 = dVar4.o();
            }
            i = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, n0.a(sb2, strP4, context, 0));
        } else {
            i = 0;
        }
        PreferenceManager.getDefaultSharedPreferences(context);
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", i);
        z = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
                hVar = null;
            }
        } else {
            if (z) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
            }
            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string11 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string11);
                z2 = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
            hVar = null;
        }
        i2 = 0;
        sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
        } else {
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
        }
        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            strP = dVar.p(string12);
            if (strP == null) {
                strP = dVar.o();
            }
            z4 = false;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb3, strP, context, 0));
        } else {
            z4 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z2) {
                sharedPreferences3 = hVar;
            } else {
                sharedPreferences3 = sharedPreferences;
            }
        } else if (z2) {
            sharedPreferences3 = hVar;
        } else {
            sharedPreferences3 = sharedPreferences;
        }
        string = sharedPreferences3.getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            string = "";
        }
    }

    public static void e(SharedPreferences sharedPreferences, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, boolean z) {
        JSONObject jSONObjectC = gVar.c();
        if (jSONObjectC != null) {
            try {
                f(z ? "1" : "0", new JSONObject(), jSONObjectC);
                sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", JSONObjectInstrumentation.toString(jSONObjectC)).apply();
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error in updating google vendor status. Error message : "), 6, "GoogleVendorHelper");
            }
        }
    }

    public static void f(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject(string);
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    int i2 = jSONObject4.getInt(com.onetrust.otpublishers.headless.cmp.h.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE);
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    jSONObject3.put(com.onetrust.otpublishers.headless.cmp.h.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, i2);
                } else {
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    jSONObject3.put(com.onetrust.otpublishers.headless.cmp.h.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }
}
