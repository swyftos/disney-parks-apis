package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;

    public e(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
    }

    public static int a(boolean z) {
        return z ? 1 : 2;
    }

    public static StringBuilder a(HashMap map, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            Integer num = (Integer) map.get(str);
            if (num != null) {
                sb.append(g.a(num.intValue(), 2));
            }
        }
        return sb;
    }

    public final boolean b(String str) {
        boolean zHas;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            String string = this.b.b().getString("OT_UI_VALID_GROUP_IDS", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                zHas = false;
            } else {
                Locale locale = Locale.ENGLISH;
                zHas = new JSONObject(string.toLowerCase(locale)).has(str.toLowerCase(locale));
            }
            if (zHas) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02ad A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02b8 A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02bd A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02c3 A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02c8 A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce A[Catch: JSONException -> 0x02da, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02d3 A[Catch: JSONException -> 0x02da, TRY_LEAVE, TryCatch #0 {JSONException -> 0x02da, blocks: (B:113:0x02a9, B:115:0x02ad, B:117:0x02b8, B:118:0x02bd, B:120:0x02c3, B:121:0x02c8, B:123:0x02ce, B:124:0x02d3), top: B:132:0x02a9 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02eb A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01da  */
    /* JADX WARN: Code duplicated, block: B:66:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0207  */
    /* JADX WARN: Code duplicated, block: B:69:0x020b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0212  */
    /* JADX WARN: Code duplicated, block: B:73:0x0224  */
    /* JADX WARN: Code duplicated, block: B:75:0x0231  */
    /* JADX WARN: Code duplicated, block: B:80:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x023c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0257  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int a(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences;
        boolean z;
        h hVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        JSONObject jSONObject;
        String string2;
        String string3;
        String string4;
        String string5;
        ?? r0;
        int iA;
        int i;
        int i2;
        boolean zOptBoolean;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        if (!b(str)) {
            return 0;
        }
        Context context = this.a;
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (z3) {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD2 = dVar2.d(string6);
                if (strD2 == null) {
                    strD2 = dVar2.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD2, context, 0));
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD = dVar.d(string7);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD, context, 0));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD = dVar.d(string8);
                if (strD == null) {
                    strD = dVar.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb2, strD, context, 0));
            }
        }
        boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        new JSONObject();
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z5) {
            if (z5) {
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string9);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
        try {
            if (z7) {
                if (z7) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    gVar = gVar2;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string10);
                }
                boolean z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z = com.onetrust.otpublishers.headless.cmp.g.a;
                hVar = null;
                if (!z) {
                    if (z) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string11);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            z2 = false;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            h hVar2 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            hVar = hVar2;
                        } else {
                            aVar = null;
                        }
                    }
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        z2 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        h hVar3 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        hVar = hVar3;
                        z2 = true;
                    } else {
                        aVar = null;
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = hVar;
                }
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                if (string != null || string.length() == 0) {
                    jSONObject = jSONObject3;
                } else {
                    jSONObject = new JSONObject(string);
                }
                string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
                if (string2 != null && string2.length() != 0) {
                    new JSONObject(string2);
                }
                string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
                if (string3 != null && string3.length() != 0) {
                    new JSONObject(string3);
                }
                string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
                if (string4 != null && string4.length() != 0) {
                    new JSONObject(string4);
                }
                string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
                if (string5 != null && string5.length() != 0) {
                    new JSONObject(string5);
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    Intrinsics.checkNotNullParameter(str, "groupId");
                    if (jSONObject4.has(str)) {
                        zOptBoolean = jSONObject4.optBoolean(str);
                    } else if (jSONObject.has(str)) {
                        i2 = jSONObject.getInt(str);
                    } else {
                        r0 = -1;
                    }
                } else if (jSONObject2.has(str)) {
                    i = jSONObject2.getInt(str);
                } else {
                    iA = gVar.a(str);
                }
                if (r0 == 1) {
                    r0 = iA;
                    r0 = i;
                    r0 = i2;
                    r0 = zOptBoolean;
                    return 2;
                }
                r0 = iA;
                r0 = i;
                r0 = i2;
                r0 = zOptBoolean;
                return 1;
            }
            jSONObject3 = jSONObject3;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                Intrinsics.checkNotNullParameter(str, "groupId");
                if (jSONObject4.has(str)) {
                    zOptBoolean = jSONObject4.optBoolean(str);
                } else if (jSONObject.has(str)) {
                    i2 = jSONObject.getInt(str);
                } else {
                    r0 = -1;
                }
            } else if (jSONObject2.has(str)) {
                i = jSONObject2.getInt(str);
            } else {
                iA = gVar.a(str);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
        }
        gVar = gVar2;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
            new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        z = com.onetrust.otpublishers.headless.cmp.g.a;
        hVar = null;
        if (!z) {
            if (z) {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string12);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    z2 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    h hVar4 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    hVar = hVar4;
                } else {
                    aVar = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                z2 = false;
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                h hVar5 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                hVar = hVar5;
                z2 = true;
            } else {
                aVar = null;
            }
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            if (z2) {
                sharedPreferences = hVar;
            }
        } else if (z2) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
        if (string != null) {
            jSONObject = jSONObject3;
        } else {
            jSONObject = jSONObject3;
        }
        string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
        if (string2 != null) {
            new JSONObject(string2);
        }
        string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
        if (string3 != null) {
            new JSONObject(string3);
        }
        string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
        if (string4 != null) {
            new JSONObject(string4);
        }
        string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
        if (string5 != null) {
            new JSONObject(string5);
        }
        if (r0 == 1) {
            r0 = iA;
            r0 = i;
            r0 = i2;
            r0 = zOptBoolean;
            return 2;
        }
        r0 = iA;
        r0 = i;
        r0 = i2;
        r0 = zOptBoolean;
        return 1;
    }
}
