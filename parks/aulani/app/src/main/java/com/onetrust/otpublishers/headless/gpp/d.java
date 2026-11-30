package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0156f;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Helper.C0167q;
import com.onetrust.otpublishers.headless.Internal.Helper.L;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final Context b;
    public final c c;

    public d(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new c(context);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0309  */
    /* JADX WARN: Code duplicated, block: B:109:0x0315  */
    /* JADX WARN: Code duplicated, block: B:142:0x03df  */
    /* JADX WARN: Code duplicated, block: B:196:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0545  */
    /* JADX WARN: Code duplicated, block: B:198:0x054d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0560  */
    /* JADX WARN: Code duplicated, block: B:204:0x0577  */
    /* JADX WARN: Code duplicated, block: B:206:0x0586  */
    /* JADX WARN: Code duplicated, block: B:207:0x0588  */
    /* JADX WARN: Code duplicated, block: B:210:0x0590  */
    /* JADX WARN: Code duplicated, block: B:211:0x0596  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:217:0x05be  */
    /* JADX WARN: Code duplicated, block: B:221:0x05d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x05d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:225:0x05da  */
    /* JADX WARN: Code duplicated, block: B:263:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:265:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:266:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:268:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:270:0x0700  */
    /* JADX WARN: Code duplicated, block: B:272:0x070a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0716  */
    /* JADX WARN: Code duplicated, block: B:274:0x076d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0774  */
    /* JADX WARN: Code duplicated, block: B:291:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:293:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:294:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:297:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:298:0x0800  */
    /* JADX WARN: Code duplicated, block: B:329:0x089a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x089c  */
    /* JADX WARN: Code duplicated, block: B:331:0x089e  */
    /* JADX WARN: Code duplicated, block: B:333:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:335:0x08cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:343:0x08ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:346:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:347:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:354:0x092c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:365:0x0994 A[Catch: JSONException -> 0x09f5, TryCatch #0 {JSONException -> 0x09f5, blocks: (B:357:0x0939, B:360:0x0958, B:362:0x0963, B:364:0x0977, B:374:0x09c9, B:380:0x09d4, B:382:0x09de, B:384:0x09ea, B:383:0x09e3, B:361:0x095e, B:365:0x0994, B:367:0x0998, B:369:0x09a5, B:371:0x09b9, B:368:0x099f), top: B:389:0x0939 }] */
    /* JADX WARN: Code duplicated, block: B:367:0x0998 A[Catch: JSONException -> 0x09f5, TryCatch #0 {JSONException -> 0x09f5, blocks: (B:357:0x0939, B:360:0x0958, B:362:0x0963, B:364:0x0977, B:374:0x09c9, B:380:0x09d4, B:382:0x09de, B:384:0x09ea, B:383:0x09e3, B:361:0x095e, B:365:0x0994, B:367:0x0998, B:369:0x09a5, B:371:0x09b9, B:368:0x099f), top: B:389:0x0939 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x099f A[Catch: JSONException -> 0x09f5, TryCatch #0 {JSONException -> 0x09f5, blocks: (B:357:0x0939, B:360:0x0958, B:362:0x0963, B:364:0x0977, B:374:0x09c9, B:380:0x09d4, B:382:0x09de, B:384:0x09ea, B:383:0x09e3, B:361:0x095e, B:365:0x0994, B:367:0x0998, B:369:0x09a5, B:371:0x09b9, B:368:0x099f), top: B:389:0x0939 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x09b9 A[Catch: JSONException -> 0x09f5, TryCatch #0 {JSONException -> 0x09f5, blocks: (B:357:0x0939, B:360:0x0958, B:362:0x0963, B:364:0x0977, B:374:0x09c9, B:380:0x09d4, B:382:0x09de, B:384:0x09ea, B:383:0x09e3, B:361:0x095e, B:365:0x0994, B:367:0x0998, B:369:0x09a5, B:371:0x09b9, B:368:0x099f), top: B:389:0x0939 }] */
    /* JADX WARN: Code duplicated, block: B:372:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:38:0x010d  */
    /* JADX WARN: Code duplicated, block: B:403:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x0140  */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:57:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    public final void a(JSONObject jSONObject, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z3;
        String str5;
        SharedPreferences sharedPreferences;
        int i;
        String str6;
        d dVar;
        SharedPreferences sharedPreferences2;
        Context context;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        SharedPreferences sharedPreferences3;
        SharedPreferences sharedPreferences4;
        String string2;
        String str7;
        SharedPreferences defaultSharedPreferences;
        SharedPreferences defaultSharedPreferences2;
        int i4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        h hVar3;
        int i5;
        SharedPreferences sharedPreferences5;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD;
        SharedPreferences sharedPreferences6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strD2;
        String str8;
        String str9;
        Integer num;
        int i6;
        SharedPreferences defaultSharedPreferences3;
        JSONObject jSONObject2;
        int i7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        int i8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        h hVar4;
        SharedPreferences sharedPreferences7;
        boolean z7;
        h hVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strD3;
        SharedPreferences sharedPreferences8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar5;
        String strD4;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
            return;
        }
        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
        boolean z8 = this.a.b().getBoolean("OT_GPP_IS_ENABLED", false);
        JSONObject jSONObjectB = b();
        if (z8 && !zOptBoolean) {
            this.c.a(jSONObjectB);
        }
        String string3 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            string3 = "";
        }
        String str10 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
        String str11 = "com.onetrust.otpublishers.headless.preference.OTT_USER_";
        String str12 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        if (com.onetrust.otpublishers.headless.Internal.d.d(string3) || !zOptBoolean) {
            str12 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        } else {
            c cVar = this.c;
            Context context2 = cVar.a;
            SharedPreferences sharedPreferences9 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z9) {
                if (C0158h.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                    jSONObject2 = jSONObjectB;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences9, string4);
                    i7 = 0;
                    hVar4 = null;
                }
                i8 = 1;
                sharedPreferences7 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i7);
                z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z7) {
                    if (z7) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar5 = hVar4;
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string5, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strD4 = dVar5.d(string5);
                        if (strD4 == null) {
                            strD4 = dVar5.d();
                        }
                        C0156f.a(sbA, strD4, context2, 0, sharedPreferences7);
                    } else {
                        i7 = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && i8 != 0) {
                        sharedPreferences8 = aVar4;
                    } else if (i8 != 0) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences9;
                    }
                    boolean z10 = sharedPreferences8.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                    OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z10);
                    L lA = L.a(z10);
                    Context context3 = cVar.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = cVar.c;
                    lA.getClass();
                    L.a(context3, jSONObject2, bVar);
                } else {
                    aVar4 = aVar4;
                }
                hVar5 = hVar4;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                    strD3 = dVar4.d(string6);
                    if (strD3 == null) {
                        strD3 = dVar4.d();
                    }
                    C0156f.a(sb, strD3, context2, 0, sharedPreferences7);
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (i8 != 0) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences9;
                    }
                } else if (i8 != 0) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences9;
                }
                boolean z11 = sharedPreferences8.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z11);
                L lA2 = L.a(z11);
                Context context4 = cVar.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar2 = cVar.c;
                lA2.getClass();
                L.a(context4, jSONObject2, bVar2);
            } else {
                str12 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            }
            jSONObject2 = jSONObjectB;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                i7 = 0;
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i7 = 0;
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar4 = new h(context2, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar4 = null;
                i8 = 1;
            } else {
                sharedPreferences9 = sharedPreferences9;
                i8 = i7;
                aVar4 = null;
                hVar4 = null;
            }
            sharedPreferences7 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i7);
            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z7) {
                if (z7) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    hVar5 = hVar4;
                    StringBuilder sbA2 = C0152b.a("activeprofileId = ", string7, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                    strD4 = dVar5.d(string7);
                    if (strD4 == null) {
                        strD4 = dVar5.d();
                    }
                    C0156f.a(sbA2, strD4, context2, 0, sharedPreferences7);
                } else {
                    i7 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (i8 != 0) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences9;
                    }
                } else if (i8 != 0) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences9;
                }
                boolean z12 = sharedPreferences8.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z12);
                L lA3 = L.a(z12);
                Context context5 = cVar.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.b bVar3 = cVar.c;
                lA3.getClass();
                L.a(context5, jSONObject2, bVar3);
            } else {
                aVar4 = aVar4;
            }
            hVar5 = hVar4;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i7);
            } else {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i7);
            }
            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                strD3 = dVar4.d(string8);
                if (strD3 == null) {
                    strD3 = dVar4.d();
                }
                C0156f.a(sb2, strD3, context2, 0, sharedPreferences7);
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (i8 != 0) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences9;
                }
            } else if (i8 != 0) {
                sharedPreferences8 = hVar5;
            } else {
                sharedPreferences8 = sharedPreferences9;
            }
            boolean z13 = sharedPreferences8.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
            OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z13);
            L lA4 = L.a(z13);
            Context context6 = cVar.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.b bVar4 = cVar.c;
            lA4.getClass();
            L.a(context6, jSONObject2, bVar4);
        }
        if (zOptBoolean == 0 && PreferenceManager.getDefaultSharedPreferences(this.b).contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
            this.c.a();
        }
        C0155e.a("GPPStringHandler: Gpp enabled - ", zOptBoolean, 3, "OneTrust");
        this.a.b().edit().putBoolean("OT_GPP_IS_ENABLED", zOptBoolean).apply();
        OTLogger.a("OneTrust", 3, "GPPStringHandler: Gpp data - " + jSONObjectOptJSONObject);
        C0157g.a(jSONObjectOptJSONObject, this.a.b().edit(), "OT_GPP_SERVER_DATA");
        String string9 = this.a.b().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string9)) {
            string9 = "";
        }
        boolean zA = C0167q.a(string9);
        boolean z14 = this.a.b().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        boolean z15 = this.a.b().getBoolean("OT_GPP_IS_ENABLED", false);
        boolean zA2 = com.onetrust.otpublishers.headless.Internal.a.a(b());
        SharedPreferences defaultSharedPreferences4 = PreferenceManager.getDefaultSharedPreferences(this.b);
        String str13 = "1---";
        String str14 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
        String str15 = OTGppKeys.IAB_GPP_USP1_STRING;
        String str16 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
        if (!zA2 && z15) {
            str = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            if (!defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
                JSONObject jSONObjectB2 = b();
                if (zA) {
                    this.c.d(jSONObjectB2);
                } else {
                    c cVar2 = this.c;
                    Iterator it = cVar2.b.keySet().iterator();
                    while (it.hasNext()) {
                        it = it;
                        String str17 = (String) it.next();
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(str17)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.d(str17)) {
                                str8 = str11;
                            } else {
                                str8 = str11;
                                if (str17.startsWith("IABGPP_TCFEU2_")) {
                                }
                                str11 = str8;
                            }
                            if (str17.equals(str14)) {
                                str11 = str8;
                            } else {
                                Integer num2 = (Integer) cVar2.b.get(str17);
                                if (jSONObjectB2.has(str17)) {
                                    str9 = str14;
                                    Integer num3 = 10;
                                    if (num3.equals(num2)) {
                                        cVar2.c.a.edit().putInt(str17, jSONObjectB2.optInt(str17)).apply();
                                    }
                                    if (jSONObjectB2.has(str17)) {
                                        num = 30;
                                        if (num.equals(num2)) {
                                            C0165o.a(cVar2.c.a, str17, jSONObjectB2.optString(str17));
                                        }
                                    }
                                    str11 = str8;
                                    str10 = str10;
                                    str14 = str9;
                                } else {
                                    str9 = str14;
                                }
                                if (jSONObjectB2.has(str17)) {
                                    num = 30;
                                    if (num.equals(num2)) {
                                        C0165o.a(cVar2.c.a, str17, jSONObjectB2.optString(str17));
                                    }
                                }
                                str11 = str8;
                                str10 = str10;
                                str14 = str9;
                            }
                        }
                    }
                }
                str14 = str14;
                String str18 = str10;
                str2 = str11;
                c cVar3 = this.c;
                cVar3.getClass();
                if (jSONObjectB2.optString(OTGppKeys.IAB_GPP_USP1_STRING).equals("1---")) {
                    Context context7 = cVar3.a;
                    PreferenceManager.getDefaultSharedPreferences(context7);
                    str3 = str12;
                    SharedPreferences sharedPreferences10 = context7.getSharedPreferences(str3, 0);
                    boolean z16 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z16) {
                        if (C0158h.a(Boolean.FALSE, (z16 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string10 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = str3;
                            str4 = str18;
                            StringBuilder sbA3 = C0152b.a("activeprofileId = ", string10, 3, "OTCMP", str4);
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context7);
                            String strD5 = dVar6.d(string10);
                            if (strD5 == null) {
                                strD5 = dVar6.d();
                            }
                            C0156f.a(sbA3, strD5, context7, 0, sharedPreferences10);
                        } else {
                            i6 = 0;
                        }
                        defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context7);
                        str16 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                        if (defaultSharedPreferences3.contains(str16)) {
                            defaultSharedPreferences3.edit().remove(str16).apply();
                        }
                    } else {
                        str13 = "1---";
                        i6 = 0;
                    }
                    str4 = str18;
                    if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", i6) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", i6)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb3 = new StringBuilder(str2);
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar7 = new com.onetrust.otpublishers.headless.Internal.profile.d(context7);
                        String strD6 = dVar7.d(string11);
                        if (strD6 == null) {
                            strD6 = dVar7.d();
                        }
                        C0156f.a(sb3, strD6, context7, 0, sharedPreferences10);
                    }
                    defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(context7);
                    str16 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                    if (defaultSharedPreferences3.contains(str16)) {
                        defaultSharedPreferences3.edit().remove(str16).apply();
                    }
                } else {
                    str3 = str12;
                    str16 = str16;
                    str4 = str18;
                    str13 = "1---";
                    if (jSONObjectB2.has(OTGppKeys.IAB_GPP_USP1_STRING)) {
                        C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_USP1_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_USP1_STRING));
                    }
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_US_NAT_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_US_NAT_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_US_NAT_STRING));
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_CALIFORNIA_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_CALIFORNIA_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING));
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_USVA_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_USVA_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_USVA_STRING));
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_USCO_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_USCO_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_USCO_STRING));
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_USCT_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_USCT_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_USCT_STRING));
                }
                if (jSONObjectB2.has(OTGppKeys.IAB_GPP_USUT_STRING)) {
                    C0165o.a(cVar3.c.a, OTGppKeys.IAB_GPP_USUT_STRING, jSONObjectB2.optString(OTGppKeys.IAB_GPP_USUT_STRING));
                }
                if (zA) {
                    a();
                }
                z3 = true;
            }
            if (z15 || z3) {
                str5 = str;
                sharedPreferences = defaultSharedPreferences4;
                i = 1;
                str6 = OTIABTCFKeys.IABTCF_TCSTRING;
                z3 = z3;
            } else {
                if (zA) {
                    str6 = OTIABTCFKeys.IABTCF_TCSTRING;
                    sharedPreferences4 = defaultSharedPreferences4;
                    if (sharedPreferences4.contains(str6)) {
                        String str19 = str14;
                        if (sharedPreferences4.contains(str19)) {
                            str14 = str19;
                        } else {
                            this = this;
                            Context context8 = this.b;
                            z3 = z3;
                            str6 = str6;
                            str14 = str19;
                            str3 = str3;
                            SharedPreferences sharedPreferences11 = context8.getSharedPreferences(str3, 0);
                            boolean z17 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z17) {
                                if (C0158h.a(Boolean.FALSE, (z17 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string12 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                                    str15 = OTGppKeys.IAB_GPP_USP1_STRING;
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context8, sharedPreferences11, string12);
                                    i4 = 0;
                                    i5 = 1;
                                    hVar3 = null;
                                }
                                sharedPreferences5 = context8.getSharedPreferences(str, i4);
                                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z6) {
                                    if (z6) {
                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i4);
                                    } else {
                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i4);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string13 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                        str5 = str;
                                        StringBuilder sbA4 = C0152b.a("activeprofileId = ", string13, 3, "OTCMP", str4);
                                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                                        strD2 = dVar3.d(string13);
                                        if (strD2 == null) {
                                            strD2 = dVar3.d();
                                        }
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA4, strD2, context8, 0));
                                    } else {
                                        i4 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a && i5 != 0) {
                                        sharedPreferences6 = aVar3;
                                    } else if (i5 != 0) {
                                        sharedPreferences6 = hVar3;
                                    } else {
                                        sharedPreferences6 = sharedPreferences11;
                                    }
                                    boolean z18 = sharedPreferences6.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                                    OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z18);
                                    L lA5 = L.a(z18);
                                    Context context9 = this.b;
                                    lA5.getClass();
                                    L.c(context9);
                                } else {
                                    sharedPreferences11 = sharedPreferences11;
                                }
                                str5 = str;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i4);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i4);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb4 = new StringBuilder(str2);
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                                    strD = dVar2.d(string14);
                                    if (strD == null) {
                                        strD = dVar2.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb4, strD, context8, 0));
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i5 != 0) {
                                        sharedPreferences6 = hVar3;
                                    } else {
                                        sharedPreferences6 = sharedPreferences11;
                                    }
                                } else if (i5 != 0) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences11;
                                }
                                boolean z19 = sharedPreferences6.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                                OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z19);
                                L lA6 = L.a(z19);
                                Context context10 = this.b;
                                lA6.getClass();
                                L.c(context10);
                            } else {
                                str3 = str3;
                            }
                            str15 = OTGppKeys.IAB_GPP_USP1_STRING;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new h(context8, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i5 = 1;
                                aVar3 = null;
                            } else {
                                aVar3 = null;
                                hVar3 = null;
                                i5 = i4;
                            }
                            sharedPreferences5 = context8.getSharedPreferences(str, i4);
                            z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z6) {
                                if (z6) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i4);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i4);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    str5 = str;
                                    StringBuilder sbA5 = C0152b.a("activeprofileId = ", string15, 3, "OTCMP", str4);
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                                    strD2 = dVar3.d(string15);
                                    if (strD2 == null) {
                                        strD2 = dVar3.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA5, strD2, context8, 0));
                                } else {
                                    i4 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i5 != 0) {
                                        sharedPreferences6 = hVar3;
                                    } else {
                                        sharedPreferences6 = sharedPreferences11;
                                    }
                                } else if (i5 != 0) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences11;
                                }
                                boolean z110 = sharedPreferences6.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                                OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z110);
                                L lA7 = L.a(z110);
                                Context context11 = this.b;
                                lA7.getClass();
                                L.c(context11);
                            } else {
                                sharedPreferences11 = sharedPreferences11;
                            }
                            str5 = str;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context8, "OTT_DEFAULT_USER", i4);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string16 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb5 = new StringBuilder(str2);
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context8);
                                strD = dVar2.d(string16);
                                if (strD == null) {
                                    strD = dVar2.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb5, strD, context8, 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i5 != 0) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences11;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences11;
                            }
                            boolean z111 = sharedPreferences6.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                            OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z111);
                            L lA8 = L.a(z111);
                            Context context12 = this.b;
                            lA8.getClass();
                            L.c(context12);
                        }
                    }
                    str5 = str;
                } else {
                    this = this;
                    str15 = OTGppKeys.IAB_GPP_USP1_STRING;
                    str5 = str;
                    sharedPreferences4 = defaultSharedPreferences4;
                    str6 = OTIABTCFKeys.IABTCF_TCSTRING;
                    z3 = z3;
                }
                if (z14 && sharedPreferences4.contains(str16)) {
                    String str20 = str15;
                    if (sharedPreferences4.contains(str20)) {
                        sharedPreferences = sharedPreferences4;
                    } else {
                        Context context13 = this.b;
                        SharedPreferences defaultSharedPreferences5 = PreferenceManager.getDefaultSharedPreferences(context13);
                        str3 = str3;
                        int i9 = 0;
                        SharedPreferences sharedPreferences12 = context13.getSharedPreferences(str3, 0);
                        boolean z20 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z20) {
                            if (C0158h.a(Boolean.FALSE, (z20 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                                sharedPreferences = sharedPreferences4;
                                StringBuilder sbA6 = C0152b.a("activeprofileId = ", string17, 3, "OTCMP", str4);
                                com.onetrust.otpublishers.headless.Internal.profile.d dVar8 = new com.onetrust.otpublishers.headless.Internal.profile.d(context13);
                                String strD7 = dVar8.d(string17);
                                if (strD7 == null) {
                                    strD7 = dVar8.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences12, t.a(sbA6, strD7, context13, 0));
                            } else {
                                i9 = 0;
                            }
                            string2 = defaultSharedPreferences5.getString(str16, "");
                            str7 = str13;
                            if (string2.equals(str7)) {
                                defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context13);
                                if (defaultSharedPreferences2.contains(str16)) {
                                    defaultSharedPreferences2.edit().remove(str16).apply();
                                }
                            } else if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                if (string2.equals(str7)) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context13);
                                    if (defaultSharedPreferences.contains(str16)) {
                                        defaultSharedPreferences.edit().remove(str16).apply();
                                    }
                                } else {
                                    SharedPreferences defaultSharedPreferences6 = PreferenceManager.getDefaultSharedPreferences(context13);
                                    defaultSharedPreferences6.edit().putString(str20, string2).apply();
                                    i = 1;
                                    defaultSharedPreferences6.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
                                    defaultSharedPreferences6.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(string2.charAt(1))).apply();
                                    defaultSharedPreferences6.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(string2.charAt(2))).apply();
                                    C0165o.a(defaultSharedPreferences6, OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(string2.charAt(3)));
                                }
                            }
                        } else {
                            str3 = str3;
                        }
                        sharedPreferences = sharedPreferences4;
                        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, ".OT_CMP_DEFAULT_USER", i9) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context13, "OTT_DEFAULT_USER", i9)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string18 = sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb6 = new StringBuilder(str2);
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar9 = new com.onetrust.otpublishers.headless.Internal.profile.d(context13);
                            String strD8 = dVar9.d(string18);
                            if (strD8 == null) {
                                strD8 = dVar9.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences12, t.a(sb6, strD8, context13, 0));
                        }
                        string2 = defaultSharedPreferences5.getString(str16, "");
                        str7 = str13;
                        if (string2.equals(str7)) {
                            defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context13);
                            if (defaultSharedPreferences2.contains(str16)) {
                                defaultSharedPreferences2.edit().remove(str16).apply();
                            }
                        } else if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            if (string2.equals(str7)) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context13);
                                if (defaultSharedPreferences.contains(str16)) {
                                    defaultSharedPreferences.edit().remove(str16).apply();
                                }
                            } else {
                                SharedPreferences defaultSharedPreferences7 = PreferenceManager.getDefaultSharedPreferences(context13);
                                defaultSharedPreferences7.edit().putString(str20, string2).apply();
                                i = 1;
                                defaultSharedPreferences7.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
                                defaultSharedPreferences7.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(string2.charAt(1))).apply();
                                defaultSharedPreferences7.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(string2.charAt(2))).apply();
                                C0165o.a(defaultSharedPreferences7, OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(string2.charAt(3)));
                            }
                        }
                    }
                    i = 1;
                } else {
                    sharedPreferences = sharedPreferences4;
                    i = 1;
                }
                a();
            }
            if (!z15 && zA && !z) {
                sharedPreferences2 = sharedPreferences;
                dVar = this;
                if (sharedPreferences2.contains(str6)) {
                    Context context14 = dVar.b;
                    SharedPreferences sharedPreferences13 = context14.getSharedPreferences(str3, 0);
                    boolean z21 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z21) {
                        if (C0158h.a(Boolean.FALSE, (z21 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string19 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                            i3 = i;
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context14, sharedPreferences13, string19);
                            i2 = 0;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i2 = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i2 = 0;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new h(context14, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i3 = i;
                                str5 = str5;
                                aVar2 = null;
                            } else {
                                i3 = i2;
                                aVar2 = null;
                            }
                        }
                        hVar2 = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            i2 = 0;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i2 = 0;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new h(context14, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                            i3 = i;
                            str5 = str5;
                            aVar2 = null;
                        } else {
                            i3 = i2;
                            aVar2 = null;
                            hVar2 = null;
                        }
                    }
                    SharedPreferences sharedPreferences14 = context14.getSharedPreferences(str5, i2);
                    boolean z22 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z22) {
                        if (C0158h.a(Boolean.FALSE, (z22 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", i2) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", i2)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string20 = sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA7 = C0152b.a("activeprofileId = ", string20, 3, "OTCMP", str4);
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar10 = new com.onetrust.otpublishers.headless.Internal.profile.d(context14);
                            String strD9 = dVar10.d(string20);
                            if (strD9 == null) {
                                strD9 = dVar10.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences14, t.a(sbA7, strD9, context14, 0));
                        } else {
                            i2 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a && i3 != 0) {
                            sharedPreferences3 = aVar2;
                        } else if (i3 != 0) {
                            sharedPreferences3 = hVar2;
                        } else {
                            sharedPreferences3 = sharedPreferences13;
                        }
                        boolean z23 = sharedPreferences3.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                        OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z23);
                        L lA9 = L.a(z23);
                        Context context15 = dVar.b;
                        lA9.getClass();
                        L.c(context15);
                    } else {
                        sharedPreferences13 = sharedPreferences13;
                    }
                    if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, ".OT_CMP_DEFAULT_USER", i2) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context14, "OTT_DEFAULT_USER", i2)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string21 = sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb7 = new StringBuilder(str2);
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar11 = new com.onetrust.otpublishers.headless.Internal.profile.d(context14);
                        String strD10 = dVar11.d(string21);
                        if (strD10 == null) {
                            strD10 = dVar11.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences14, t.a(sb7, strD10, context14, 0));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (i3 != 0) {
                            sharedPreferences3 = hVar2;
                        } else {
                            sharedPreferences3 = sharedPreferences13;
                        }
                    } else if (i3 != 0) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences13;
                    }
                    boolean z24 = sharedPreferences3.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                    OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z24);
                    L lA10 = L.a(z24);
                    Context context16 = dVar.b;
                    lA10.getClass();
                    L.c(context16);
                }
                context = dVar.b;
                if (!z2 && z) {
                    com.onetrust.otpublishers.headless.Internal.profile.a aVar5 = new com.onetrust.otpublishers.headless.Internal.profile.a(context);
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    try {
                        aVar5.a(eVar2.b().getString("OT_ACTIVE_PROFILE_ID", ""), true, true, false, false, false, true);
                    } catch (Exception e) {
                        C0160j.a(e, new StringBuilder("Error on backupDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
                    }
                }
                if (zOptBoolean == 0 && !z2 && z) {
                    JSONObject jSONObjectB3 = dVar.b();
                    c cVar4 = dVar.c;
                    cVar4.getClass();
                    try {
                        cVar4.b(jSONObjectB3);
                        Context context17 = cVar4.a;
                        SharedPreferences sharedPreferences15 = context17.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        boolean z25 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z25) {
                            if (com.onetrust.otpublishers.headless.Internal.b.b((z25 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string22 = sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string22);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context17, sharedPreferences15, string22);
                                z5 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    z4 = false;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z4 = false;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar = new h(context17, sharedPreferences15, sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar = null;
                                    z5 = true;
                                } else {
                                    z5 = z4;
                                    aVar = null;
                                }
                            }
                            hVar = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                z4 = false;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z4 = false;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context17, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar = new h(context17, sharedPreferences15, sharedPreferences15.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                                z5 = true;
                            } else {
                                z5 = z4;
                                aVar = null;
                                hVar = null;
                            }
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                            sharedPreferences15 = aVar;
                        } else if (z5) {
                            sharedPreferences15 = hVar;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences15.edit();
                        if (jSONObjectB3 instanceof JSONObject) {
                            JSONObject jSONObject3 = jSONObjectB3;
                            string = JSONObjectInstrumentation.toString(jSONObjectB3);
                        } else {
                            string = jSONObjectB3.toString();
                        }
                        editorEdit.putString("OT_GPP_DATA_BACKUP", string).apply();
                        cVar4.b();
                        return;
                    } catch (JSONException e2) {
                        C0164n.a("GppDataStoragebackupAndClearDataFromGppKeys failed:", e2, 6, "OneTrust");
                        return;
                    }
                }
                return;
            }
            dVar = this;
            sharedPreferences2 = sharedPreferences;
            if (!z3 && z15 && zA && !z && sharedPreferences2.contains(str14)) {
                dVar.c.d(dVar.b());
            }
            context = dVar.b;
            if (!z2) {
                com.onetrust.otpublishers.headless.Internal.profile.a aVar6 = new com.onetrust.otpublishers.headless.Internal.profile.a(context);
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                aVar6.a(eVar2.b().getString("OT_ACTIVE_PROFILE_ID", ""), true, true, false, false, false, true);
            }
            if (zOptBoolean == 0) {
            }
        }
        str = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        str2 = "com.onetrust.otpublishers.headless.preference.OTT_USER_";
        defaultSharedPreferences4 = defaultSharedPreferences4;
        str3 = str12;
        str13 = "1---";
        str4 = "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.";
        z3 = false;
        if (z15) {
            str5 = str;
            sharedPreferences = defaultSharedPreferences4;
            i = 1;
            str6 = OTIABTCFKeys.IABTCF_TCSTRING;
            z3 = z3;
        } else {
            str5 = str;
            sharedPreferences = defaultSharedPreferences4;
            i = 1;
            str6 = OTIABTCFKeys.IABTCF_TCSTRING;
            z3 = z3;
        }
        if (!z15) {
            dVar = this;
            sharedPreferences2 = sharedPreferences;
            if (!z3) {
                dVar.c.d(dVar.b());
            }
        } else {
            dVar = this;
            sharedPreferences2 = sharedPreferences;
            if (!z3) {
                dVar.c.d(dVar.b());
            }
        }
        context = dVar.b;
        if (!z2) {
            com.onetrust.otpublishers.headless.Internal.profile.a aVar7 = new com.onetrust.otpublishers.headless.Internal.profile.a(context);
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            aVar7.a(eVar2.b().getString("OT_ACTIVE_PROFILE_ID", ""), true, true, false, false, false, true);
        }
        if (zOptBoolean == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0238  */
    /* JADX WARN: Code duplicated, block: B:104:0x0246  */
    /* JADX WARN: Code duplicated, block: B:109:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0254  */
    /* JADX WARN: Code duplicated, block: B:111:0x0256  */
    /* JADX WARN: Code duplicated, block: B:114:0x0261  */
    /* JADX WARN: Code duplicated, block: B:119:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x026c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0274  */
    /* JADX WARN: Code duplicated, block: B:127:0x027f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0281  */
    /* JADX WARN: Code duplicated, block: B:131:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x029d  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:140:0x02df  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:146:0x0306  */
    /* JADX WARN: Code duplicated, block: B:149:0x030e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0314  */
    /* JADX WARN: Code duplicated, block: B:153:0x0316  */
    /* JADX WARN: Code duplicated, block: B:156:0x0321  */
    /* JADX WARN: Code duplicated, block: B:159:0x0326 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x032a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x032c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0334  */
    /* JADX WARN: Code duplicated, block: B:168:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0353  */
    /* JADX WARN: Code duplicated, block: B:170:0x0359  */
    /* JADX WARN: Code duplicated, block: B:173:0x036a  */
    /* JADX WARN: Code duplicated, block: B:174:0x038c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0392  */
    /* JADX WARN: Code duplicated, block: B:177:0x0399  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x03c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x03dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x03df  */
    /* JADX WARN: Code duplicated, block: B:201:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:204:0x0404 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0406  */
    /* JADX WARN: Code duplicated, block: B:206:0x040c  */
    /* JADX WARN: Code duplicated, block: B:209:0x041d  */
    /* JADX WARN: Code duplicated, block: B:210:0x043f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0445  */
    /* JADX WARN: Code duplicated, block: B:213:0x044c  */
    /* JADX WARN: Code duplicated, block: B:216:0x045e  */
    /* JADX WARN: Code duplicated, block: B:218:0x046c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:221:0x0474 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0478 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x047a  */
    /* JADX WARN: Code duplicated, block: B:225:0x047c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0487  */
    /* JADX WARN: Code duplicated, block: B:231:0x048c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0492  */
    /* JADX WARN: Code duplicated, block: B:237:0x049a  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:242:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:245:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:246:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:248:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:249:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:252:0x050a  */
    /* JADX WARN: Code duplicated, block: B:253:0x051a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0522 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x0526 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x0528  */
    /* JADX WARN: Code duplicated, block: B:260:0x052b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0536  */
    /* JADX WARN: Code duplicated, block: B:266:0x053b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x053f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0541  */
    /* JADX WARN: Code duplicated, block: B:272:0x054a  */
    /* JADX WARN: Code duplicated, block: B:278:0x054c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x021b  */
    /* JADX WARN: Code duplicated, block: B:98:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0226  */
    public final String b(ArrayList<Integer> arrayList) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        SharedPreferences sharedPreferences;
        StringBuilder sb;
        String str2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        boolean z2;
        SharedPreferences sharedPreferences2;
        String string;
        boolean z3;
        Context context;
        SharedPreferences sharedPreferences3;
        boolean z4;
        String str4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        h hVar3;
        boolean z5;
        SharedPreferences sharedPreferences4;
        String string2;
        Context context2;
        String str5;
        SharedPreferences sharedPreferences5;
        boolean z6;
        String str6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        h hVar4;
        boolean z7;
        SharedPreferences sharedPreferences6;
        String string3;
        Context context3;
        String str7;
        SharedPreferences sharedPreferences7;
        boolean z8;
        String str8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        h hVar5;
        boolean z9;
        SharedPreferences sharedPreferences8;
        String string4;
        Context context4;
        SharedPreferences sharedPreferences9;
        boolean z10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6;
        SharedPreferences sharedPreferences10;
        String string5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        Context context5;
        SharedPreferences sharedPreferences11;
        boolean z11;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar7;
        h hVar6;
        boolean z12;
        SharedPreferences sharedPreferences12;
        String string6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        StringBuilder sb2 = new StringBuilder("");
        String string7 = this.a.b().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string7)) {
            string7 = "";
        }
        int i = 0;
        boolean z13 = this.a.b().getBoolean("OT_COMPUTE_CCPA_REGION", false);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            String string8 = arrayList.get(i2).toString();
            if (string8.equals(String.valueOf(2)) && C0167q.a(string7)) {
                sb2.append(string8);
            }
            a(string8, 6, z13, sb2);
            Context context6 = this.b;
            String str9 = "com.onetrust.otpublishers.headless.preference";
            SharedPreferences sharedPreferences13 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), i);
            boolean z14 = com.onetrust.otpublishers.headless.cmp.g.a;
            String str10 = string7;
            boolean z15 = z13;
            int i3 = i2;
            h hVar7 = null;
            boolean z16 = true;
            if (z14) {
                if (C0158h.a(Boolean.FALSE, (z14 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "activeprofileId = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context6, sharedPreferences13, string9);
                    hVar = null;
                } else {
                    str = "activeprofileId = ";
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context6, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                str = "activeprofileId = ";
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context6, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context6, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else {
                sharedPreferences = z ? hVar : sharedPreferences13;
            }
            String string10 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string10)) {
                string10 = "";
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences13 = aVar;
            } else if (z) {
                sharedPreferences13 = hVar;
            }
            boolean z17 = sharedPreferences13.getBoolean("OT_USE_GPP_USNATIONAL", false);
            String str11 = "USNATIONAL";
            if (z17) {
                string10 = "USNATIONAL";
            }
            a(string8, 7, "USNATIONAL".equalsIgnoreCase(string10), sb2);
            Context context7 = this.b;
            SharedPreferences sharedPreferences14 = context7.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z18 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z18) {
                if (C0158h.a(Boolean.FALSE, (z18 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string11 = sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", "");
                    sb = sb2;
                    str2 = str;
                    str3 = string8;
                    OTLogger.a("OTCMP", 3, str2 + string11);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context7, sharedPreferences14, string11);
                    hVar2 = null;
                }
                z2 = true;
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences2 = aVar2;
                } else if (z2) {
                    sharedPreferences2 = hVar2;
                } else {
                    sharedPreferences2 = sharedPreferences14;
                }
                string = sharedPreferences2.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    string = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences14 = aVar2;
                } else if (z2) {
                    sharedPreferences14 = hVar2;
                }
                if (sharedPreferences14.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string = str11;
                }
                if ("CPRA".equalsIgnoreCase(string)) {
                    z3 = true;
                } else {
                    context5 = this.b;
                    sharedPreferences11 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z11) {
                        if (z11) {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string12 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str2 + string12);
                            aVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences11, string12);
                            hVar6 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar7 = null;
                            } else {
                                aVar7 = null;
                                hVar6 = null;
                                z12 = false;
                            }
                        }
                        z12 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar6 = new h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar7 = null;
                            z12 = true;
                        } else {
                            aVar7 = null;
                            hVar6 = null;
                            z12 = false;
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z12) {
                        sharedPreferences12 = aVar7;
                    } else if (z12) {
                        sharedPreferences12 = hVar6;
                    } else {
                        sharedPreferences12 = sharedPreferences11;
                    }
                    string6 = sharedPreferences12.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                        string6 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z12) {
                        sharedPreferences11 = aVar7;
                    } else if (z12) {
                        sharedPreferences11 = hVar6;
                    }
                    if (sharedPreferences11.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string6 = str11;
                    }
                    if ("CCPA".equalsIgnoreCase(string6)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                String str12 = str3;
                StringBuilder sb3 = sb;
                a(str12, 8, z3, sb3);
                context = this.b;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z4) {
                    if (z4) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string13 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        str4 = str2;
                        OTLogger.a("OTCMP", 3, str2 + string13);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string13);
                        hVar3 = null;
                    }
                    z5 = true;
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                        sharedPreferences4 = aVar3;
                    } else if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                    string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                        sharedPreferences3 = aVar3;
                    } else if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                    if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string2 = str11;
                    }
                    a(str12, 9, "CDPA".equalsIgnoreCase(string2), sb3);
                    context2 = this.b;
                    str5 = str9;
                    sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                    z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z6) {
                        if (z6) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str6 = str5;
                            OTLogger.a("OTCMP", 3, str4 + string14);
                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string14);
                            hVar4 = null;
                        } else {
                            str6 = str5;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                            } else {
                                aVar4 = null;
                                hVar4 = null;
                                z7 = false;
                            }
                        }
                        z7 = true;
                    } else {
                        str6 = str5;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                            z7 = true;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z7) {
                        sharedPreferences6 = aVar4;
                    } else if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                    string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        string3 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z7) {
                        sharedPreferences5 = aVar4;
                    } else if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                    if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string3 = str11;
                    }
                    a(str12, 10, "COLORADO".equalsIgnoreCase(string3), sb3);
                    context3 = this.b;
                    str7 = str6;
                    sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z8) {
                        if (z8) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string15 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                            str8 = str7;
                            OTLogger.a("OTCMP", 3, str4 + string15);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string15);
                            hVar5 = null;
                        } else {
                            str8 = str7;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar5 = null;
                            } else {
                                aVar5 = null;
                                hVar5 = null;
                                z9 = false;
                            }
                        }
                        z9 = true;
                    } else {
                        str8 = str7;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                            z9 = true;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z9) {
                        sharedPreferences8 = aVar5;
                    } else if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                    string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                        string4 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z9) {
                        sharedPreferences7 = aVar5;
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                    if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string4 = str11;
                    }
                    a(str12, 11, "UCPA".equalsIgnoreCase(string4), sb3);
                    context4 = this.b;
                    sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                    z10 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z10) {
                        if (z10) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string16);
                            aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string16);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar6 = null;
                            } else {
                                aVar6 = null;
                                z16 = false;
                            }
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z16) {
                        sharedPreferences10 = aVar6;
                    } else if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                    string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                        string5 = "";
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z16) {
                        sharedPreferences9 = aVar6;
                    } else if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                    if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string5 = str11;
                    }
                    a(str12, 12, "CTDPA".equalsIgnoreCase(string5), sb3);
                    i2 = i3 + 1;
                    sb2 = sb3;
                    i = 0;
                    string7 = str10;
                    z13 = z15;
                } else {
                    str9 = "com.onetrust.otpublishers.headless.preference";
                }
                str4 = str2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    z5 = true;
                } else {
                    aVar3 = null;
                    hVar3 = null;
                    z5 = false;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
                string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    string2 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences3 = hVar3;
                }
                if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string2 = str11;
                }
                a(str12, 9, "CDPA".equalsIgnoreCase(string2), sb3);
                context2 = this.b;
                str5 = str9;
                sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z6) {
                    str6 = str5;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z7 = true;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                } else {
                    if (z6) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string17 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        str6 = str5;
                        OTLogger.a("OTCMP", 3, str4 + string17);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string17);
                        hVar4 = null;
                    } else {
                        str6 = str5;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                } else if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
                string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                    string3 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                } else if (z7) {
                    sharedPreferences5 = hVar4;
                }
                if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string3 = str11;
                }
                a(str12, 10, "COLORADO".equalsIgnoreCase(string3), sb3);
                context3 = this.b;
                str7 = str6;
                sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z8) {
                    str8 = str7;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                        z9 = true;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                } else {
                    if (z8) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        str8 = str7;
                        OTLogger.a("OTCMP", 3, str4 + string18);
                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string18);
                        hVar5 = null;
                    } else {
                        str8 = str7;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    z9 = true;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                } else if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
                string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                    string4 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                } else if (z9) {
                    sharedPreferences7 = hVar5;
                }
                if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string4 = str11;
                }
                a(str12, 11, "UCPA".equalsIgnoreCase(string4), sb3);
                context4 = this.b;
                sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                z10 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z10) {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                } else {
                    if (z10) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string19 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string19);
                        aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string19);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                } else if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
                string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                    string5 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                } else if (z16) {
                    sharedPreferences9 = hVar7;
                }
                if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string5 = str11;
                }
                a(str12, 12, "CTDPA".equalsIgnoreCase(string5), sb3);
                i2 = i3 + 1;
                sb2 = sb3;
                i = 0;
                string7 = str10;
                z13 = z15;
            } else {
                str11 = "USNATIONAL";
            }
            sb = sb2;
            str2 = str;
            str3 = string8;
            if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context7, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new h(context7, sharedPreferences14, sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
                hVar2 = null;
                z2 = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z2) {
                    sharedPreferences2 = hVar2;
                } else {
                    sharedPreferences2 = sharedPreferences14;
                }
            } else if (z2) {
                sharedPreferences2 = hVar2;
            } else {
                sharedPreferences2 = sharedPreferences14;
            }
            string = sharedPreferences2.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                string = "";
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z2) {
                    sharedPreferences14 = hVar2;
                }
            } else if (z2) {
                sharedPreferences14 = hVar2;
            }
            if (sharedPreferences14.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string = str11;
            }
            if ("CPRA".equalsIgnoreCase(string)) {
                context5 = this.b;
                sharedPreferences11 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z11) {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar6 = new h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar7 = null;
                        z12 = true;
                    } else {
                        aVar7 = null;
                        hVar6 = null;
                        z12 = false;
                    }
                } else {
                    if (z11) {
                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string110 = sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str2 + string110);
                        aVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences11, string110);
                        hVar6 = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar6 = new h(context5, sharedPreferences11, sharedPreferences11.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar7 = null;
                        } else {
                            aVar7 = null;
                            hVar6 = null;
                            z12 = false;
                        }
                    }
                    z12 = true;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z12) {
                        sharedPreferences12 = hVar6;
                    } else {
                        sharedPreferences12 = sharedPreferences11;
                    }
                } else if (z12) {
                    sharedPreferences12 = hVar6;
                } else {
                    sharedPreferences12 = sharedPreferences11;
                }
                string6 = sharedPreferences12.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                    string6 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z12) {
                        sharedPreferences11 = hVar6;
                    }
                } else if (z12) {
                    sharedPreferences11 = hVar6;
                }
                if (sharedPreferences11.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string6 = str11;
                }
                if ("CCPA".equalsIgnoreCase(string6)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = true;
            }
            String str13 = str3;
            StringBuilder sb4 = sb;
            a(str13, 8, z3, sb4);
            context = this.b;
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z4) {
                if (z4) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str4 = str2;
                    OTLogger.a("OTCMP", 3, str2 + string111);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111);
                    hVar3 = null;
                }
                z5 = true;
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    } else {
                        sharedPreferences4 = sharedPreferences3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
                string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    string2 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences3 = hVar3;
                }
                if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string2 = str11;
                }
                a(str13, 9, "CDPA".equalsIgnoreCase(string2), sb4);
                context2 = this.b;
                str5 = str9;
                sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z6) {
                    str6 = str5;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z7 = true;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                } else {
                    if (z6) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string112 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        str6 = str5;
                        OTLogger.a("OTCMP", 3, str4 + string112);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string112);
                        hVar4 = null;
                    } else {
                        str6 = str5;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            aVar4 = null;
                            hVar4 = null;
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z7) {
                        sharedPreferences6 = hVar4;
                    } else {
                        sharedPreferences6 = sharedPreferences5;
                    }
                } else if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
                string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                    string3 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z7) {
                        sharedPreferences5 = hVar4;
                    }
                } else if (z7) {
                    sharedPreferences5 = hVar4;
                }
                if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string3 = str11;
                }
                a(str13, 10, "COLORADO".equalsIgnoreCase(string3), sb4);
                context3 = this.b;
                str7 = str6;
                sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z8) {
                    str8 = str7;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                        z9 = true;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                } else {
                    if (z8) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string113 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        str8 = str7;
                        OTLogger.a("OTCMP", 3, str4 + string113);
                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string113);
                        hVar5 = null;
                    } else {
                        str8 = str7;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar5 = null;
                        } else {
                            aVar5 = null;
                            hVar5 = null;
                            z9 = false;
                        }
                    }
                    z9 = true;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z9) {
                        sharedPreferences8 = hVar5;
                    } else {
                        sharedPreferences8 = sharedPreferences7;
                    }
                } else if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
                string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                    string4 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z9) {
                        sharedPreferences7 = hVar5;
                    }
                } else if (z9) {
                    sharedPreferences7 = hVar5;
                }
                if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string4 = str11;
                }
                a(str13, 11, "UCPA".equalsIgnoreCase(string4), sb4);
                context4 = this.b;
                sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
                z10 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z10) {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                } else {
                    if (z10) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string114 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string114);
                        aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string114);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar6 = null;
                        } else {
                            aVar6 = null;
                            z16 = false;
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z16) {
                        sharedPreferences10 = hVar7;
                    } else {
                        sharedPreferences10 = sharedPreferences9;
                    }
                } else if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
                string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                    string5 = "";
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                } else if (z16) {
                    sharedPreferences9 = hVar7;
                }
                if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    string5 = str11;
                }
                a(str13, 12, "CTDPA".equalsIgnoreCase(string5), sb4);
                i2 = i3 + 1;
                sb2 = sb4;
                i = 0;
                string7 = str10;
                z13 = z15;
            } else {
                str9 = "com.onetrust.otpublishers.headless.preference";
            }
            str4 = str2;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z5 = true;
            } else {
                aVar3 = null;
                hVar3 = null;
                z5 = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z5) {
                    sharedPreferences4 = hVar3;
                } else {
                    sharedPreferences4 = sharedPreferences3;
                }
            } else if (z5) {
                sharedPreferences4 = hVar3;
            } else {
                sharedPreferences4 = sharedPreferences3;
            }
            string2 = sharedPreferences4.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                string2 = "";
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z5) {
                    sharedPreferences3 = hVar3;
                }
            } else if (z5) {
                sharedPreferences3 = hVar3;
            }
            if (sharedPreferences3.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string2 = str11;
            }
            a(str13, 9, "CDPA".equalsIgnoreCase(string2), sb4);
            context2 = this.b;
            str5 = str9;
            sharedPreferences5 = context2.getSharedPreferences(str5.concat("OTT_DEFAULT_USER"), 0);
            z6 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z6) {
                str6 = str5;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar4 = null;
                    z7 = true;
                } else {
                    aVar4 = null;
                    hVar4 = null;
                    z7 = false;
                }
            } else {
                if (z6) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                    str6 = str5;
                    OTLogger.a("OTCMP", 3, str4 + string115);
                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string115);
                    hVar4 = null;
                } else {
                    str6 = str5;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                    } else {
                        aVar4 = null;
                        hVar4 = null;
                        z7 = false;
                    }
                }
                z7 = true;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z7) {
                    sharedPreferences6 = hVar4;
                } else {
                    sharedPreferences6 = sharedPreferences5;
                }
            } else if (z7) {
                sharedPreferences6 = hVar4;
            } else {
                sharedPreferences6 = sharedPreferences5;
            }
            string3 = sharedPreferences6.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                string3 = "";
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z7) {
                    sharedPreferences5 = hVar4;
                }
            } else if (z7) {
                sharedPreferences5 = hVar4;
            }
            if (sharedPreferences5.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string3 = str11;
            }
            a(str13, 10, "COLORADO".equalsIgnoreCase(string3), sb4);
            context3 = this.b;
            str7 = str6;
            sharedPreferences7 = context3.getSharedPreferences(str7.concat("OTT_DEFAULT_USER"), 0);
            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z8) {
                str8 = str7;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar5 = null;
                    z9 = true;
                } else {
                    aVar5 = null;
                    hVar5 = null;
                    z9 = false;
                }
            } else {
                if (z8) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string116 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    str8 = str7;
                    OTLogger.a("OTCMP", 3, str4 + string116);
                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string116);
                    hVar5 = null;
                } else {
                    str8 = str7;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar5 = null;
                    } else {
                        aVar5 = null;
                        hVar5 = null;
                        z9 = false;
                    }
                }
                z9 = true;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z9) {
                    sharedPreferences8 = hVar5;
                } else {
                    sharedPreferences8 = sharedPreferences7;
                }
            } else if (z9) {
                sharedPreferences8 = hVar5;
            } else {
                sharedPreferences8 = sharedPreferences7;
            }
            string4 = sharedPreferences8.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                string4 = "";
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z9) {
                    sharedPreferences7 = hVar5;
                }
            } else if (z9) {
                sharedPreferences7 = hVar5;
            }
            if (sharedPreferences7.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string4 = str11;
            }
            a(str13, 11, "UCPA".equalsIgnoreCase(string4), sb4);
            context4 = this.b;
            sharedPreferences9 = context4.getSharedPreferences(str8.concat("OTT_DEFAULT_USER"), 0);
            z10 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z10) {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar6 = null;
                } else {
                    aVar6 = null;
                    z16 = false;
                }
            } else {
                if (z10) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string117 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, str4 + string117);
                    aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string117);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar7 = new h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar6 = null;
                    } else {
                        aVar6 = null;
                        z16 = false;
                    }
                }
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z16) {
                    sharedPreferences10 = hVar7;
                } else {
                    sharedPreferences10 = sharedPreferences9;
                }
            } else if (z16) {
                sharedPreferences10 = hVar7;
            } else {
                sharedPreferences10 = sharedPreferences9;
            }
            string5 = sharedPreferences10.getString("OT_TEMPLATE_TYPE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                string5 = "";
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z16) {
                    sharedPreferences9 = hVar7;
                }
            } else if (z16) {
                sharedPreferences9 = hVar7;
            }
            if (sharedPreferences9.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                string5 = str11;
            }
            a(str13, 12, "CTDPA".equalsIgnoreCase(string5), sb4);
            i2 = i3 + 1;
            sb2 = sb4;
            i = 0;
            string7 = str10;
            z13 = z15;
        }
        return sb2.toString();
    }

    public final boolean c() {
        Context context = this.b;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            string = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
        }
        String str = com.onetrust.otpublishers.headless.Internal.d.d(string) ? "" : string;
        return (com.onetrust.otpublishers.headless.Internal.d.d(str) || str.equals("1---")) ? false : true;
    }

    public final JSONObject b() {
        String string = this.a.b().getString("OT_GPP_DATA_BACKUP", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0164n.a("getGppBackUpData: ", e, 6, "GPPStringHandler");
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x02b6 A[EDGE_INSN: B:119:0x02b6->B:85:0x02b6 BREAK  A[LOOP:1: B:79:0x0287->B:83:0x02af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:42:0x011d A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x012d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0150 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0156 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x016f A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x018a A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x018e A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0195 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c5 A[Catch: Exception -> 0x041e, TryCatch #0 {Exception -> 0x041e, blocks: (B:20:0x008c, B:31:0x00ce, B:34:0x00e1, B:37:0x00f0, B:40:0x0116, B:42:0x011d, B:44:0x012e, B:46:0x0134, B:49:0x0150, B:51:0x015b, B:53:0x016f, B:61:0x01b9, B:63:0x01c5, B:64:0x01cb, B:67:0x01d2, B:50:0x0156, B:54:0x018a, B:56:0x018e, B:58:0x019c, B:60:0x01b0, B:57:0x0195, B:24:0x009e, B:26:0x00a4, B:28:0x00b1, B:30:0x00c5, B:27:0x00ab), top: B:109:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0243  */
    /* JADX WARN: Code duplicated, block: B:75:0x0254 A[Catch: Exception -> 0x041a, TryCatch #1 {Exception -> 0x041a, blocks: (B:71:0x0249, B:75:0x0254, B:76:0x0280, B:79:0x0287, B:81:0x0291, B:85:0x02b6, B:86:0x02c3, B:87:0x02d3, B:89:0x02d9), top: B:111:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0286  */
    /* JADX WARN: Code duplicated, block: B:81:0x0291 A[Catch: Exception -> 0x041a, TryCatch #1 {Exception -> 0x041a, blocks: (B:71:0x0249, B:75:0x0254, B:76:0x0280, B:79:0x0287, B:81:0x0291, B:85:0x02b6, B:86:0x02c3, B:87:0x02d3, B:89:0x02d9), top: B:111:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02af A[LOOP:1: B:79:0x0287->B:83:0x02af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x02d9 A[Catch: Exception -> 0x041a, TRY_LEAVE, TryCatch #1 {Exception -> 0x041a, blocks: (B:71:0x0249, B:75:0x0254, B:76:0x0280, B:79:0x0287, B:81:0x0291, B:85:0x02b6, B:86:0x02c3, B:87:0x02d3, B:89:0x02d9), top: B:111:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0331 A[Catch: Exception -> 0x0418, TryCatch #2 {Exception -> 0x0418, blocks: (B:92:0x02e9, B:94:0x03c0, B:93:0x0331, B:95:0x03c8, B:97:0x03ea), top: B:112:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x03ea A[Catch: Exception -> 0x0418, TRY_LEAVE, TryCatch #2 {Exception -> 0x0418, blocks: (B:92:0x02e9, B:94:0x03c0, B:93:0x0331, B:95:0x03c8, B:97:0x03ea), top: B:112:0x02e9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final void a() {
        ?? r23;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string;
        ArrayList<Integer> arrayList;
        String string2;
        String strC;
        String string3;
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        String strA6;
        ?? IsEmpty;
        ?? r12;
        String str2;
        ArrayList arrayList2;
        int i;
        int i2;
        String strA7;
        int i3;
        int iIntValue;
        String strA8;
        int i4;
        String str3;
        int i5;
        int iIntValue2;
        int i6;
        Context context;
        SharedPreferences defaultSharedPreferences;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String str4 = "Version";
        String str5 = "Id";
        try {
            if (this.a.b().getBoolean("OT_GPP_IS_ENABLED", false)) {
                StringBuilder sb = new StringBuilder("Gpp template applied: ");
                Context context2 = this.b;
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                try {
                    try {
                        if (z2) {
                            if (z2) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                try {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                } catch (Exception e) {
                                    e = e;
                                    str = "OneTrust";
                                    r23 = str;
                                    OTLogger.a((String) r23, 6, "createGppString failed: " + e);
                                    return;
                                }
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                str = "OneTrust";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string4);
                            }
                            eVar2 = this.a;
                            string = eVar2.b().getString("OT_TEMPLATE_TYPE", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                string = "";
                            }
                            if (eVar2.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                                string = "USNATIONAL";
                            }
                            OTLogger.a("GPPStringHandler", 3, sb.append(string).toString());
                            arrayList = new ArrayList<>();
                            string2 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                string2 = "";
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                strC = "";
                            } else {
                                arrayList.add(2);
                                strC = com.onetrust.otpublishers.headless.Internal.d.c(this.b);
                            }
                            if (c()) {
                                arrayList.add(6);
                                context = this.b;
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                                z = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (!z) {
                                    if (z) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        }
                                    }
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                                string3 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                    string3 = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                                }
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                    string3 = "";
                                }
                            } else {
                                string3 = "";
                            }
                            strA = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_US_NAT_STRING, ""), arrayList, 7);
                            strA2 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, ""), arrayList, 8);
                            strA3 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USVA_STRING, ""), arrayList, 9);
                            strA4 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCO_STRING, ""), arrayList, 10);
                            strA5 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCT_STRING, ""), arrayList, 12);
                            strA6 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USUT_STRING, ""), arrayList, 11);
                            IsEmpty = arrayList.isEmpty();
                            if (IsEmpty != 0) {
                                OTLogger.a(str, 6, "createGppString: Cannot create gpp string as no sections found");
                                return;
                            }
                            r12 = str;
                            HashMap map = new HashMap();
                            str2 = str5;
                            map.put(str2, g.a(3, 6));
                            String str6 = str4;
                            map.put(str6, g.a(1, 6));
                            Collections.sort(arrayList);
                            arrayList2 = new ArrayList();
                            i = 1;
                            i2 = 0;
                            while (i2 < arrayList.size()) {
                                i4 = i2;
                                while (true) {
                                    str3 = str2;
                                    if (i4 < arrayList.size() - 1) {
                                        i5 = i4;
                                        break;
                                    }
                                    iIntValue2 = arrayList.get(i4).intValue() + 1;
                                    i5 = i4;
                                    i6 = i5 + 1;
                                    if (iIntValue2 == arrayList.get(i6).intValue()) {
                                        break;
                                    }
                                    str2 = str3;
                                    i4 = i6;
                                }
                                int i7 = i5 + 1;
                                arrayList2.add(arrayList.subList(i2, i7));
                                i2 = i7;
                                str2 = str3;
                            }
                            String str7 = str2;
                            strA7 = g.a(arrayList2.size(), 12);
                            i3 = 0;
                            iIntValue = 0;
                            while (i3 < arrayList2.size()) {
                                r23 = r12;
                                if (((List) arrayList2.get(i3)).size() == i) {
                                    try {
                                        int iIntValue3 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - iIntValue;
                                        int iIntValue4 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                        strA7 = strA7 + EndpointInfo.UNPERSONALIZED_ENDPOINT_ID + b.a(iIntValue3);
                                        iIntValue = iIntValue4;
                                    } catch (Exception e2) {
                                        e = e2;
                                        OTLogger.a((String) r23, 6, "createGppString failed: " + e);
                                        return;
                                    }
                                } else {
                                    int iIntValue5 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - iIntValue;
                                    int iIntValue6 = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue() - ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                    iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue();
                                    strA7 = strA7 + AdobeNotificationTrackingHelper.ACTION_OPENED + b.a(iIntValue5) + b.a(iIntValue6);
                                }
                                i3++;
                                r12 = r23;
                                i = 1;
                            }
                            r23 = r12;
                            map.put("SectionIds", strA7);
                            strA8 = a.a(f.a(map, new String[]{str7, str6, "SectionIds"}));
                            if (com.onetrust.otpublishers.headless.Internal.d.d(strA8)) {
                                return;
                            }
                            this.c.a(a(strA5, a(strA6, a(strA4, a(strA3, a(strA2, a(strA, a(string3, a(strC, strA8)))))))), a(arrayList), b(arrayList));
                            return;
                        }
                        str4 = "Version";
                        str5 = "Id";
                        if (IsEmpty != 0) {
                            OTLogger.a(str, 6, "createGppString: Cannot create gpp string as no sections found");
                            return;
                        }
                        r12 = str;
                        HashMap map2 = new HashMap();
                        str2 = str5;
                        map2.put(str2, g.a(3, 6));
                        String str8 = str4;
                        map2.put(str8, g.a(1, 6));
                        Collections.sort(arrayList);
                        arrayList2 = new ArrayList();
                        i = 1;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            i4 = i2;
                            while (true) {
                                str3 = str2;
                                if (i4 < arrayList.size() - 1) {
                                    i5 = i4;
                                    break;
                                    break;
                                }
                                iIntValue2 = arrayList.get(i4).intValue() + 1;
                                i5 = i4;
                                i6 = i5 + 1;
                                if (iIntValue2 == arrayList.get(i6).intValue()) {
                                    break;
                                    break;
                                } else {
                                    str2 = str3;
                                    i4 = i6;
                                }
                            }
                            int i8 = i5 + 1;
                            arrayList2.add(arrayList.subList(i2, i8));
                            i2 = i8;
                            str2 = str3;
                        }
                        String str9 = str2;
                        strA7 = g.a(arrayList2.size(), 12);
                        i3 = 0;
                        iIntValue = 0;
                        while (i3 < arrayList2.size()) {
                            r23 = r12;
                            if (((List) arrayList2.get(i3)).size() == i) {
                                int iIntValue7 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - iIntValue;
                                int iIntValue8 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                strA7 = strA7 + EndpointInfo.UNPERSONALIZED_ENDPOINT_ID + b.a(iIntValue7);
                                iIntValue = iIntValue8;
                            } else {
                                int iIntValue9 = ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue() - iIntValue;
                                int iIntValue10 = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue() - ((Integer) ((List) arrayList2.get(i3)).get(0)).intValue();
                                iIntValue = ((Integer) ((List) arrayList2.get(i3)).get(((List) arrayList2.get(i3)).size() - 1)).intValue();
                                strA7 = strA7 + AdobeNotificationTrackingHelper.ACTION_OPENED + b.a(iIntValue9) + b.a(iIntValue10);
                            }
                            i3++;
                            r12 = r23;
                            i = 1;
                        }
                        r23 = r12;
                        map2.put("SectionIds", strA7);
                        strA8 = a.a(f.a(map2, new String[]{str9, str8, "SectionIds"}));
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strA8)) {
                            this.c.a(a(strA5, a(strA6, a(strA4, a(strA3, a(strA2, a(strA, a(string3, a(strC, strA8)))))))), a(arrayList), b(arrayList));
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        e = e3;
                        r23 = IsEmpty;
                    }
                    str = "OneTrust";
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    eVar2 = this.a;
                    string = eVar2.b().getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        string = "";
                    }
                    if (eVar2.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        string = "USNATIONAL";
                    }
                    OTLogger.a("GPPStringHandler", 3, sb.append(string).toString());
                    arrayList = new ArrayList<>();
                    string2 = PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        arrayList.add(2);
                        strC = com.onetrust.otpublishers.headless.Internal.d.c(this.b);
                    } else {
                        strC = "";
                    }
                    if (c()) {
                        arrayList.add(6);
                        context = this.b;
                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z) {
                            if (z) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string6);
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                        string3 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_USP1_STRING, "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            string3 = defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            string3 = "";
                        }
                    } else {
                        string3 = "";
                    }
                    strA = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_US_NAT_STRING, ""), arrayList, 7);
                    strA2 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, ""), arrayList, 8);
                    strA3 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USVA_STRING, ""), arrayList, 9);
                    strA4 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCO_STRING, ""), arrayList, 10);
                    strA5 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USCT_STRING, ""), arrayList, 12);
                    strA6 = a(PreferenceManager.getDefaultSharedPreferences(this.b).getString(OTGppKeys.IAB_GPP_USUT_STRING, ""), arrayList, 11);
                    IsEmpty = arrayList.isEmpty();
                } catch (Exception e4) {
                    e = e4;
                }
            } else {
                OTLogger.a("OneTrust", 5, "Gpp disabled for this region, not computing Gpp string.");
            }
        } catch (Exception e5) {
            e = e5;
            r23 = "OneTrust";
        }
    }

    public static String a(String str, ArrayList arrayList, int i) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return "";
        }
        arrayList.add(Integer.valueOf(i));
        return str;
    }

    public static String a(ArrayList<Integer> arrayList) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < arrayList.size(); i++) {
            String string = arrayList.get(i).toString();
            if (sb.toString().equals("")) {
                sb.append(string);
            } else {
                sb.append("_").append(string);
            }
        }
        return sb.toString();
    }

    public static void a(String str, int i, boolean z, StringBuilder sb) {
        if (str.equals(String.valueOf(i)) && z) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(sb.toString())) {
                sb.append(str);
            } else {
                sb.append("_").append(str);
            }
        }
    }

    public static String a(String str, String str2) {
        return !com.onetrust.otpublishers.headless.Internal.d.d(str) ? str2 + "~" + str : str2;
    }
}
