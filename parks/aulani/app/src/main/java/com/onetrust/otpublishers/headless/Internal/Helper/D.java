package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class D {
    public final Context a;

    public D(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00de  */
    public static String a(ContextWrapper contextWrapper) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences = contextWrapper.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextWrapper, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = contextWrapper.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextWrapper, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextWrapper, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextWrapper, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        try {
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.d.d(string3) ? new JSONObject(string3) : new JSONObject();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        if (jSONObject.has("preferenceCenterData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
            if (jSONObject2.has("googleVendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    return jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString(MessagingConstants.ContentCard.UIKeys.TEXT);
                }
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:103:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x025e A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0276 A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0288  */
    /* JADX WARN: Code duplicated, block: B:114:0x028f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0290 A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02a1 A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ad A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7 A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02c5 A[Catch: JSONException -> 0x02ef, TryCatch #3 {JSONException -> 0x02ef, blocks: (B:101:0x0257, B:109:0x0276, B:112:0x0289, B:125:0x02c5, B:127:0x02d1, B:129:0x02d7, B:115:0x0290, B:117:0x02a1, B:119:0x02ad, B:120:0x02b1, B:122:0x02b7, B:104:0x025e, B:107:0x0270), top: B:140:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x017c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0180  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0205  */
    /* JADX WARN: Code duplicated, block: B:85:0x0216  */
    /* JADX WARN: Code duplicated, block: B:88:0x022b  */
    /* JADX WARN: Code duplicated, block: B:90:0x023a  */
    /* JADX WARN: Code duplicated, block: B:93:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0243 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0245  */
    /* JADX WARN: Code duplicated, block: B:97:0x0248  */
    public static void a(Context context, String str) {
        JSONObject jSONObject;
        String str2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences3;
        String string;
        String string2;
        JSONObject jSONObject2;
        JSONObject jSONObjectK;
        String str3;
        boolean zHas;
        JSONObject jSONObject3;
        String str4;
        String str5;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        String string4;
        String str6 = "syncGroups";
        String str7 = OTIABTCFKeys.IABTCF_ADD_TL_CONSENT;
        OTLogger.a("GoogleVendorHelper", 3, "Parsing Google vendor list.");
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string5 = eVar7.b().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
            try {
                jSONObject4 = new JSONObject(string5);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing google vendors on savedGoogleActiveVendorList, error = "), 6, "GoogleVendorHelper");
            }
        }
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
            try {
                SharedPreferences sharedPreferencesB = eVar7.b();
                if (jSONObject instanceof JSONObject) {
                    string4 = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string4 = jSONObject.toString();
                }
                sharedPreferencesB.edit().putString("OT_GOOGLE_GVL_COMPLETE_OBJECT", string4).apply();
            } catch (JSONException e2) {
                e = e2;
                jSONObject5 = jSONObject;
                C0159i.a(e, new StringBuilder("Error on parsing google vendors on newGoogleActiveVendorList, error = "), 6, "GoogleVendorHelper");
                jSONObject = jSONObject5;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        a(context, eVar7, jSONObject4, jSONObject);
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
        try {
            if (z5) {
                if (z5) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    str2 = "fetch";
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD3 = dVar3.d(string6);
                    if (strD3 == null) {
                        strD3 = dVar3.d();
                    }
                    i = 0;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sbA, strD3, context, 0));
                }
                PreferenceManager.getDefaultSharedPreferences(context);
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", i);
                z = com.onetrust.otpublishers.headless.cmp.g.a;
                if (!z) {
                    if (z) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                        z2 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (z3) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA2 = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD2 = dVar2.d(string8);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        z4 = false;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA2, strD2, context, 0));
                    } else {
                        i2 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                    string = sharedPreferences3.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        string = "";
                    }
                    if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectK = gVar.k();
                            str3 = str2;
                            if (jSONObjectK.has(str3)) {
                                jSONObject3 = jSONObjectK.getJSONObject(str3);
                                str4 = str6;
                                if (jSONObject3.has(str4)) {
                                    jSONObject2 = jSONObject3.getJSONObject(str4);
                                }
                            }
                            if (jSONObject2.has(string2)) {
                                zHas = jSONObject2.getJSONObject(string2).has("gacString");
                            }
                            if (zHas || (string3 = PreferenceManager.getDefaultSharedPreferences(context).getString((str5 = str7), "")) == null || com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                return;
                            }
                            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str5, string3).apply();
                            new E(context).b();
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD = dVar.d(string9);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    z4 = false;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD, context, 0));
                } else {
                    z4 = false;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    string = "";
                }
                if (C0167q.a(string)) {
                    if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectK = gVar.k();
                            str3 = str2;
                            if (jSONObjectK.has(str3)) {
                                jSONObject3 = jSONObjectK.getJSONObject(str3);
                                str4 = str6;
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
                if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectK = gVar.k();
                        str3 = str2;
                        if (jSONObjectK.has(str3)) {
                            jSONObject3 = jSONObjectK.getJSONObject(str3);
                            str4 = str6;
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
            str6 = "syncGroups";
            str7 = OTIABTCFKeys.IABTCF_ADD_TL_CONSENT;
            if (z3) {
                if (z3) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA3 = C0152b.a("activeprofileId = ", string10, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD2 = dVar2.d(string10);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    z4 = false;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA3, strD2, context, 0));
                } else {
                    i2 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    string = "";
                }
                if (C0167q.a(string)) {
                    if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                        string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            string2 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject();
                            jSONObjectK = gVar.k();
                            str3 = str2;
                            if (jSONObjectK.has(str3)) {
                                jSONObject3 = jSONObjectK.getJSONObject(str3);
                                str4 = str6;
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
                if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectK = gVar.k();
                        str3 = str2;
                        if (jSONObjectK.has(str3)) {
                            jSONObject3 = jSONObjectK.getJSONObject(str3);
                            str4 = str6;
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
            if (C0167q.a(string)) {
                if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                    string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject();
                        jSONObjectK = gVar.k();
                        str3 = str2;
                        if (jSONObjectK.has(str3)) {
                            jSONObject3 = jSONObjectK.getJSONObject(str3);
                            str4 = str6;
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
            if ((C0167q.a(string) && gVar.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? gVar.o() : z4) {
                string2 = gVar.a.b().getString("OT_SYNC_GROUP_ID", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    string2 = "";
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    jSONObject2 = new JSONObject();
                    jSONObjectK = gVar.k();
                    str3 = str2;
                    if (jSONObjectK.has(str3)) {
                        jSONObject3 = jSONObjectK.getJSONObject(str3);
                        str4 = str6;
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
            C0164n.a("error on syncing google vendor data ", e4, 6, "GoogleVendorHelper");
            return;
        }
        str2 = "fetch";
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string11 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strD4 = dVar4.d(string11);
            if (strD4 == null) {
                strD4 = dVar4.d();
            }
            i = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sb2, strD4, context, 0));
        } else {
            i = 0;
        }
        PreferenceManager.getDefaultSharedPreferences(context);
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", i);
        z = com.onetrust.otpublishers.headless.cmp.g.a;
        if (!z) {
            if (z) {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
            }
            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string12);
                z2 = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
        } else {
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
        }
        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string13 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            strD = dVar.d(string13);
            if (strD == null) {
                strD = dVar.d();
            }
            z4 = false;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb3, strD, context, 0));
        } else {
            z4 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            string = "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01c3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[Catch: JSONException -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[Catch: JSONException -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 A[Catch: JSONException -> 0x0080, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0 A[Catch: JSONException -> 0x0080, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102 A[Catch: JSONException -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123 A[Catch: JSONException -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0130 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164 A[Catch: JSONException -> 0x01d3, TRY_ENTER, TryCatch #1 {JSONException -> 0x01d3, blocks: (B:33:0x00ae, B:53:0x012c, B:59:0x0138, B:66:0x0169, B:71:0x017e, B:74:0x0188, B:79:0x0195, B:82:0x01a2, B:84:0x01a8, B:65:0x0164, B:44:0x00fe, B:50:0x010f, B:49:0x010a, B:19:0x0075, B:27:0x0089, B:26:0x0084), top: B:113:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0174 A[Catch: JSONException -> 0x0080, TRY_ENTER, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0184 A[Catch: JSONException -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0080, blocks: (B:16:0x0069, B:37:0x00bf, B:39:0x00cc, B:41:0x00e0, B:68:0x0174, B:70:0x017a, B:73:0x0184, B:64:0x014b, B:46:0x0102, B:52:0x0123, B:38:0x00c5, B:21:0x0079, B:29:0x009d, B:61:0x0144), top: B:121:0x0032, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8 A[Catch: JSONException -> 0x01d3, TRY_LEAVE, TryCatch #1 {JSONException -> 0x01d3, blocks: (B:33:0x00ae, B:53:0x012c, B:59:0x0138, B:66:0x0169, B:71:0x017e, B:74:0x0188, B:79:0x0195, B:82:0x01a2, B:84:0x01a8, B:65:0x0164, B:44:0x00fe, B:50:0x010f, B:49:0x010a, B:19:0x0075, B:27:0x0089, B:26:0x0084), top: B:113:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b4 A[Catch: JSONException -> 0x01d1, TryCatch #0 {JSONException -> 0x01d1, blocks: (B:86:0x01ae, B:88:0x01b4, B:90:0x01c0, B:91:0x01c3, B:92:0x01c8), top: B:111:0x01ae }] */
    public static void a(Context context, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject, JSONObject jSONObject2) {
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
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        try {
            if (jSONObject2.has("vendors")) {
                JSONObject jSONObject8 = jSONObject2.getJSONObject("vendors");
                try {
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    try {
                        if (z3) {
                            if (z3) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                jSONObject3 = jSONObject8;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string4);
                                hVar = null;
                            } else {
                                jSONObject3 = jSONObject8;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z) {
                                            sharedPreferences2 = hVar;
                                        }
                                    } else if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                    string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                        jSONObject6 = new JSONObject(string2);
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                        } else {
                                            str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                        a(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    } else {
                                        jSONObject6 = new JSONObject();
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                        } else {
                                            str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                        a(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    }
                                } else {
                                    aVar = aVar;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            }
                            z = true;
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            } else {
                                aVar = aVar;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z) {
                                    sharedPreferences2 = hVar;
                                }
                            } else if (z) {
                                sharedPreferences2 = hVar;
                            }
                            string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                jSONObject6 = new JSONObject(string2);
                                jSONObject7 = new JSONObject();
                                if (jSONObject6.has("OverridenGoogleVendors")) {
                                    jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                }
                                if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                    str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                } else {
                                    str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                a(str, jSONObject, jSONObject5);
                                jSONObject4 = jSONObject5;
                            } else {
                                jSONObject6 = new JSONObject();
                                jSONObject7 = new JSONObject();
                                if (jSONObject6.has("OverridenGoogleVendors")) {
                                    jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                }
                                if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                    str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                } else {
                                    str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                a(str, jSONObject, jSONObject5);
                                jSONObject4 = jSONObject5;
                            }
                        } else {
                            jSONObject3 = jSONObject8;
                            try {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                                        sharedPreferences2 = aVar;
                                    } else if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                    string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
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
                                            str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                        } else {
                                            str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                                    C0159i.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
                                                    jSONObject4 = jSONObject3;
                                                    SharedPreferences sharedPreferencesB = eVar.b();
                                                    if (jSONObject4 instanceof JSONObject) {
                                                        string = JSONObjectInstrumentation.toString(jSONObject4);
                                                    } else {
                                                        string = jSONObject4.toString();
                                                    }
                                                    C0165o.a(sharedPreferencesB, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
                                                }
                                            }
                                        }
                                        jSONObject5 = jSONObject3;
                                        a(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    } else {
                                        jSONObject6 = new JSONObject();
                                        jSONObject7 = new JSONObject();
                                        if (jSONObject6.has("OverridenGoogleVendors")) {
                                            jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                        }
                                        if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                            str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                        } else {
                                            str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                        a(str, jSONObject, jSONObject5);
                                        jSONObject4 = jSONObject5;
                                    }
                                } else {
                                    aVar = aVar;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z) {
                                        sharedPreferences2 = hVar;
                                    }
                                } else if (z) {
                                    sharedPreferences2 = hVar;
                                }
                                string2 = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                    jSONObject6 = new JSONObject(string2);
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                } else {
                                    jSONObject6 = new JSONObject();
                                    jSONObject7 = new JSONObject();
                                    if (jSONObject6.has("OverridenGoogleVendors")) {
                                        jSONObject7 = jSONObject6.getJSONObject("OverridenGoogleVendors");
                                    }
                                    if ("opt-out".equals(jSONObject6.has("VendorConsentModel") ? jSONObject6.getString("VendorConsentModel") : "")) {
                                        str = AdobeNotificationTrackingHelper.ACTION_OPENED;
                                    } else {
                                        str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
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
                                    a(str, jSONObject, jSONObject5);
                                    jSONObject4 = jSONObject5;
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                C0159i.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
                                jSONObject4 = jSONObject3;
                            }
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        C0159i.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
                        jSONObject4 = jSONObject3;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    jSONObject5 = jSONObject8;
                }
                SharedPreferences sharedPreferencesB2 = eVar.b();
                if (jSONObject4 instanceof JSONObject) {
                    string = jSONObject4.toString();
                } else {
                    string = JSONObjectInstrumentation.toString(jSONObject4);
                }
                C0165o.a(sharedPreferencesB2, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
            }
            return;
        } catch (JSONException e6) {
            e = e6;
            jSONObject3 = jSONObject2;
        }
        C0159i.a(e, new StringBuilder("error on parsing google vendors, error = "), 6, "GoogleVendorHelper");
        jSONObject4 = jSONObject3;
        SharedPreferences sharedPreferencesB3 = eVar.b();
        if (jSONObject4 instanceof JSONObject) {
            string = jSONObject4.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject4);
        }
        C0165o.a(sharedPreferencesB3, "OT_GOOGLE_ACTIVE_VENDOR_LIST", string);
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject(string);
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    int i2 = jSONObject4.getInt(com.onetrust.otpublishers.headless.cmp.g.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE);
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    jSONObject3.put(com.onetrust.otpublishers.headless.cmp.g.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, i2);
                } else {
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
                    jSONObject3.put(com.onetrust.otpublishers.headless.cmp.g.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }

    public static StringBuilder a(JSONObject jSONObject, String str, JSONArray jSONArray) throws JSONException {
        StringBuilder sb = new StringBuilder(str);
        boolean z = true;
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            JSONObject jSONObject2 = jSONObject.getJSONObject(string);
            String str2 = OTVendorUtils.CONSENT_TYPE;
            Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("consentStatus", "cmpKeyName");
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                str2 = "consentStatus";
            }
            if (AdobeNotificationTrackingHelper.ACTION_OPENED.equalsIgnoreCase(jSONObject2.getString(str2))) {
                if (!z) {
                    sb.append(".");
                }
                sb.append(string);
                z = false;
            }
        }
        return sb;
    }

    public static void a(SharedPreferences sharedPreferences, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, boolean z) {
        String string;
        JSONObject jSONObjectA = gVar.a();
        if (jSONObjectA != null) {
            try {
                a(z ? AdobeNotificationTrackingHelper.ACTION_OPENED : EndpointInfo.UNPERSONALIZED_ENDPOINT_ID, new JSONObject(), jSONObjectA);
                if (jSONObjectA instanceof JSONObject) {
                    JSONObject jSONObject = jSONObjectA;
                    string = JSONObjectInstrumentation.toString(jSONObjectA);
                } else {
                    string = jSONObjectA.toString();
                }
                sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", string).apply();
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error in updating google vendor status. Error message : "), 6, "GoogleVendorHelper");
            }
        }
    }
}
