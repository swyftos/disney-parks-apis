package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.profile.d;
import com.onetrust.otpublishers.headless.gcm.consent.OTGCMConsentStatus;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:102:0x028f  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e5 A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f0 A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02f7 A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02fd A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0302 A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0308 A[Catch: JSONException -> 0x02f5, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x030d A[Catch: JSONException -> 0x02f5, TRY_LEAVE, TryCatch #0 {JSONException -> 0x02f5, blocks: (B:127:0x02e1, B:129:0x02e5, B:131:0x02f0, B:134:0x02f7, B:136:0x02fd, B:137:0x0302, B:139:0x0308, B:140:0x030d), top: B:152:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0322  */
    /* JADX WARN: Code duplicated, block: B:145:0x0326  */
    /* JADX WARN: Code duplicated, block: B:146:0x0329  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x0136  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x014d  */
    /* JADX WARN: Code duplicated, block: B:75:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x020d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0213  */
    /* JADX WARN: Code duplicated, block: B:80:0x0224  */
    /* JADX WARN: Code duplicated, block: B:82:0x0240  */
    /* JADX WARN: Code duplicated, block: B:84:0x0244  */
    /* JADX WARN: Code duplicated, block: B:85:0x024b  */
    /* JADX WARN: Code duplicated, block: B:88:0x025d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0269  */
    /* JADX WARN: Code duplicated, block: B:94:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0274  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0224, please report this as an issue */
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
        String strP;
        e eVar2;
        g gVar;
        int i;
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
        ?? B;
        e eVar5;
        if (!jSONObject.has(str)) {
            return OTGCMConsentStatus.UNDEFINED;
        }
        if (StringsKt.contentEquals(jSONObject.getString(str), "DNAC", true) || (string = jSONObject.getString(str)) == null || string.length() == 0) {
            return OTGCMConsentStatus.UNASSIGNED;
        }
        String string7 = jSONObject.getString(str);
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            zHas = false;
        } else {
            Locale locale = Locale.ENGLISH;
            zHas = new JSONObject(str2.toLowerCase(locale)).has(string7.toLowerCase(locale));
        }
        if (!zHas) {
            return OTGCMConsentStatus.UNDEFINED;
        }
        JSONObject jSONObject3 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = u.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                d dVar2 = new d(context);
                String strP2 = dVar2.p(string8);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP2, context, 0));
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new d(context);
                    strP = dVar.p(string9);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP, context, 0));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new d(context);
                strP = dVar.p(string10);
                if (strP == null) {
                    strP = dVar.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb2, strP, context, 0));
            }
        }
        g gVar2 = new g(context);
        new JSONObject();
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        new g(context);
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
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        try {
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string12 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    gVar = gVar2;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string12);
                    i = 0;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
                z = com.onetrust.otpublishers.headless.cmp.h.a;
                hVar = null;
                if (z) {
                    if (z) {
                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            z2 = false;
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar = null;
                            hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            aVar = null;
                        }
                    }
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z2 = false;
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                    } else {
                        aVar = null;
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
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
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    Intrinsics.checkNotNullParameter(string7, "groupId");
                    if (jSONObject5.has(string7)) {
                        B = jSONObject5.optBoolean(string7);
                    } else if (jSONObject2.has(string7)) {
                        B = jSONObject2.getInt(string7);
                    } else {
                        B = -1;
                    }
                } else if (jSONObject3.has(string7)) {
                    B = jSONObject3.getInt(string7);
                } else {
                    B = gVar.b(string7);
                }
                return B == 1 ? OTGCMConsentStatus.GRANTED : OTGCMConsentStatus.DENIED;
            }
            jSONObject4 = jSONObject4;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                Intrinsics.checkNotNullParameter(string7, "groupId");
                if (jSONObject5.has(string7)) {
                    B = jSONObject5.optBoolean(string7);
                } else if (jSONObject2.has(string7)) {
                    B = jSONObject2.getInt(string7);
                } else {
                    B = -1;
                }
            } else if (jSONObject3.has(string7)) {
                B = jSONObject3.getInt(string7);
            } else {
                B = gVar.b(string7);
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
        }
        gVar = gVar2;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            i = 0;
            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            i = 0;
            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
            new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
        z = com.onetrust.otpublishers.headless.cmp.h.a;
        hVar = null;
        if (z) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                z2 = false;
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                aVar = null;
            }
        } else {
            if (z) {
                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar5 = new e(context, "OTT_DEFAULT_USER", i);
            }
            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string14 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string14);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z2 = false;
                    eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                }
            }
            z2 = true;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
        if (B == 1) {
        }
    }

    public static OTGCMConsentStatus b(String str, JSONObject jSONObject) {
        return StringsKt.equals(jSONObject.optString(str), "GRANTED", true) ? OTGCMConsentStatus.GRANTED : OTGCMConsentStatus.DENIED;
    }

    public static void c(Context context, boolean z) {
        OTLogger.c("OTGCM", "Saving Google consent mode enabled: " + z);
        new e(context, "OTT_DEFAULT_USER").b().edit().putBoolean("OTGCMEnabled", z).apply();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    public static boolean d(@NotNull Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getBoolean("OTGCMEnabled", false);
    }
}
