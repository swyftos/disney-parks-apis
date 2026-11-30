package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.profile.d;
import com.onetrust.otpublishers.headless.cmp.g;
import com.onetrust.otpublishers.headless.gcm.consent.OTGCMConsentStatus;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static void a(Context context, boolean z) {
        OTLogger.a("OTGCM", "Saving Google consent mode enabled: " + z);
        new e(context, "OTT_DEFAULT_USER").b().edit().putBoolean("OTGCMEnabled", z).apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public static boolean b(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = g.a;
        boolean z2 = true;
        h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getBoolean("OTGCMEnabled", false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0296  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ec A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02f7 A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02fc A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0302 A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0307 A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x030d A[Catch: JSONException -> 0x0319, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0312 A[Catch: JSONException -> 0x0319, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0319, blocks: (B:126:0x02e8, B:128:0x02ec, B:130:0x02f7, B:131:0x02fc, B:133:0x0302, B:134:0x0307, B:136:0x030d, B:137:0x0312), top: B:151:0x02e8 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0327  */
    /* JADX WARN: Code duplicated, block: B:144:0x032b  */
    /* JADX WARN: Code duplicated, block: B:145:0x032e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0139  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0213  */
    /* JADX WARN: Code duplicated, block: B:76:0x0219  */
    /* JADX WARN: Code duplicated, block: B:79:0x022a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0246  */
    /* JADX WARN: Code duplicated, block: B:82:0x024a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0251  */
    /* JADX WARN: Code duplicated, block: B:86:0x0263  */
    /* JADX WARN: Code duplicated, block: B:88:0x0270  */
    /* JADX WARN: Code duplicated, block: B:93:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x027b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    public static OTGCMConsentStatus a(Context context, String str, String str2, JSONObject jSONObject) throws JSONException {
        String string;
        boolean zHas;
        e eVar;
        d dVar;
        String strD;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        e eVar3;
        SharedPreferences sharedPreferences;
        boolean z;
        h hVar;
        boolean z2;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string2;
        JSONObject jSONObject2;
        String string3;
        String string4;
        String string5;
        String string6;
        ?? A;
        e eVar5;
        e eVar6;
        e eVar7;
        e eVar8;
        if (!jSONObject.has(str)) {
            return OTGCMConsentStatus.UNDEFINED;
        }
        if (!StringsKt.contentEquals(jSONObject.getString(str), "DNAC", true) && (string = jSONObject.getString(str)) != null && string.length() != 0) {
            String string7 = jSONObject.getString(str);
            if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                zHas = false;
            } else {
                Locale locale = Locale.ENGLISH;
                zHas = new JSONObject(str2.toLowerCase(locale)).has(string7.toLowerCase(locale));
            }
            if (zHas) {
                JSONObject jSONObject3 = new JSONObject();
                new JSONObject();
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z3 = g.a;
                if (z3) {
                    if (z3) {
                        eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        d dVar2 = new d(context);
                        String strD2 = dVar2.d(string8);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD2, context, 0));
                    } else {
                        if (g.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new d(context);
                            strD = dVar.d(string9);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD, context, 0));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new d(context);
                        strD = dVar.d(string10);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb2, strD, context, 0));
                    }
                }
                boolean z4 = g.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
                new JSONObject();
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z5 = g.a;
                if (z5) {
                    if (z5) {
                        eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11);
                    } else {
                        if (g.a) {
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                boolean z6 = g.a;
                new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                new JSONObject();
                new JSONObject();
                new JSONObject();
                new JSONObject();
                new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                new JSONObject();
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z7 = g.a;
                try {
                    if (z7) {
                        if (z7) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string12 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            gVar = gVar2;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string12);
                        }
                        boolean z8 = g.a;
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        z = g.a;
                        hVar = null;
                        if (!z) {
                            if (z) {
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                            } else {
                                if (g.a) {
                                    z2 = false;
                                    eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z2 = false;
                                    eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar = null;
                                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar = null;
                                }
                            }
                            z2 = true;
                        } else {
                            if (g.a) {
                                z2 = false;
                                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z2 = false;
                                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar = null;
                                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z2 = true;
                            } else {
                                aVar = null;
                            }
                        }
                        if (!g.a && z2) {
                            sharedPreferences = aVar;
                        } else if (z2) {
                            sharedPreferences = hVar;
                        }
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                        string2 = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                        if (string2 != null || string2.length() == 0) {
                            jSONObject2 = jSONObject4;
                        } else {
                            jSONObject2 = new JSONObject(string2);
                        }
                        string3 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
                        if (string3 != null && string3.length() != 0) {
                            new JSONObject(string3);
                        }
                        string4 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
                        if (string4 != null && string4.length() != 0) {
                            new JSONObject(string4);
                        }
                        string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
                        if (string5 != null && string5.length() != 0) {
                            new JSONObject(string5);
                        }
                        string6 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
                        if (string6 != null && string6.length() != 0) {
                            new JSONObject(string6);
                        }
                        if (g.a) {
                            Intrinsics.checkNotNullParameter(string7, "groupId");
                            if (jSONObject5.has(string7)) {
                                A = jSONObject5.optBoolean(string7);
                            } else if (jSONObject2.has(string7)) {
                                A = jSONObject2.getInt(string7);
                            } else {
                                A = -1;
                            }
                        } else if (jSONObject3.has(string7)) {
                            A = jSONObject3.getInt(string7);
                        } else {
                            A = gVar.a(string7);
                        }
                        if (A == 1) {
                            return OTGCMConsentStatus.GRANTED;
                        }
                        return OTGCMConsentStatus.DENIED;
                    }
                    jSONObject4 = jSONObject4;
                    if (g.a) {
                        Intrinsics.checkNotNullParameter(string7, "groupId");
                        if (jSONObject5.has(string7)) {
                            A = jSONObject5.optBoolean(string7);
                        } else if (jSONObject2.has(string7)) {
                            A = jSONObject2.getInt(string7);
                        } else {
                            A = -1;
                        }
                    } else if (jSONObject3.has(string7)) {
                        A = jSONObject3.getInt(string7);
                    } else {
                        A = gVar.a(string7);
                    }
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
                }
                gVar = gVar2;
                if (g.a) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                boolean z9 = g.a;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z = g.a;
                hVar = null;
                if (!z) {
                    if (z) {
                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string14 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string14);
                    } else {
                        if (g.a) {
                            z2 = false;
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar = null;
                            hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            aVar = null;
                        }
                    }
                    z2 = true;
                } else {
                    if (g.a) {
                        z2 = false;
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                    } else {
                        aVar = null;
                    }
                }
                if (!g.a) {
                    if (z2) {
                        sharedPreferences = hVar;
                    }
                } else if (z2) {
                    sharedPreferences = hVar;
                }
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                string2 = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                if (string2 != null) {
                    jSONObject2 = jSONObject4;
                } else {
                    jSONObject2 = jSONObject4;
                }
                string3 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
                if (string3 != null) {
                    new JSONObject(string3);
                }
                string4 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
                if (string4 != null) {
                    new JSONObject(string4);
                }
                string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
                if (string5 != null) {
                    new JSONObject(string5);
                }
                string6 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
                if (string6 != null) {
                    new JSONObject(string6);
                }
                if (A == 1) {
                    return OTGCMConsentStatus.GRANTED;
                }
                return OTGCMConsentStatus.DENIED;
            }
            return OTGCMConsentStatus.UNDEFINED;
        }
        return OTGCMConsentStatus.UNASSIGNED;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0059  */
    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0063  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public static OTGoogleConsentModeData a(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        OTSDKStatus oTSDKStatus;
        e eVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        h hVar = null;
        OTGoogleConsentModeData oTGoogleConsentModeData = new OTGoogleConsentModeData(null, null, 3, null);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (z2) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        String string2 = sharedPreferences.getString("OT_CMP_GCM_DATA", "");
        if (string2 != null && string2.length() != 0) {
            JSONObject jSONObject = new JSONObject(string2);
            if (jSONObject.optBoolean("userConsented")) {
                oTSDKStatus = OTSDKStatus.CONSENT_GIVEN;
            } else {
                oTSDKStatus = OTSDKStatus.NOT_CONSENTED;
            }
            oTGoogleConsentModeData.setSdkStatus(oTSDKStatus);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gcmConsents");
            if (jSONObjectOptJSONObject != null) {
                oTGoogleConsentModeData.getConsentType().setAdStorage(a("adStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAdUserData(a("adUserData", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAdPersonalization(a("adPersonalization", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setFunctionalityStorage(a("functionalityStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setPersonalizationStorage(a("personalizationStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setSecurityStorage(a("securityStorage", jSONObjectOptJSONObject));
                oTGoogleConsentModeData.getConsentType().setAnalyticsStorage(a("analyticsStorage", jSONObjectOptJSONObject));
            }
        }
        return oTGoogleConsentModeData;
    }

    public static OTGCMConsentStatus a(String str, JSONObject jSONObject) {
        if (StringsKt.equals(jSONObject.optString(str), "GRANTED", true)) {
            return OTGCMConsentStatus.GRANTED;
        }
        return OTGCMConsentStatus.DENIED;
    }
}
