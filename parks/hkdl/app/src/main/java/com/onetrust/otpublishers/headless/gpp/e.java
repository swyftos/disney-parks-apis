package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;

    public e(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
    }

    public static int b(boolean z) {
        return z ? 1 : 2;
    }

    public static StringBuilder c(HashMap map, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            Integer num = (Integer) map.get(str);
            if (num != null) {
                sb.append(g.a(num.intValue(), 2));
            }
        }
        return sb;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02a6 A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02b1 A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02b8 A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02be A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c3 A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02c9 A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ce A[Catch: JSONException -> 0x02b6, TRY_LEAVE, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:114:0x02a2, B:116:0x02a6, B:118:0x02b1, B:121:0x02b8, B:123:0x02be, B:124:0x02c3, B:126:0x02c9, B:127:0x02ce), top: B:134:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0201  */
    /* JADX WARN: Code duplicated, block: B:71:0x0205  */
    /* JADX WARN: Code duplicated, block: B:72:0x020c  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:76:0x022a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0235  */
    /* JADX WARN: Code duplicated, block: B:89:0x0250  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01e5, please report this as an issue */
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
        String strP;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        int i;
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
        int iB;
        int i2;
        int i3;
        boolean zOptBoolean;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        if (!d(str)) {
            return 0;
        }
        Context context = this.a;
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP2 = dVar2.p(string6);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP2, context, 0));
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP = dVar.p(string7);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP, context, 0));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strP = dVar.p(string8);
                if (strP == null) {
                    strP = dVar.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb2, strP, context, 0));
            }
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        new JSONObject();
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string9);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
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
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        try {
            if (z5) {
                if (a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    gVar = gVar2;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string10);
                    i = 0;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
                z = com.onetrust.otpublishers.headless.cmp.h.a;
                hVar = null;
                if (z) {
                    if (z) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string11);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            z2 = false;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            h hVar2 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            hVar = hVar2;
                        } else {
                            aVar = null;
                        }
                    }
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z2 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        h hVar3 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        hVar = hVar3;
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
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    Intrinsics.checkNotNullParameter(str, "groupId");
                    if (jSONObject4.has(str)) {
                        zOptBoolean = jSONObject4.optBoolean(str);
                    } else if (jSONObject.has(str)) {
                        i3 = jSONObject.getInt(str);
                    } else {
                        r0 = -1;
                    }
                } else if (jSONObject2.has(str)) {
                    i2 = jSONObject2.getInt(str);
                } else {
                    iB = gVar.b(str);
                }
                if (r0 == 1) {
                    r0 = iB;
                    r0 = i2;
                    r0 = i3;
                    r0 = zOptBoolean;
                    return 2;
                }
                r0 = iB;
                r0 = i2;
                r0 = i3;
                r0 = zOptBoolean;
                return 1;
            }
            jSONObject3 = jSONObject3;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                Intrinsics.checkNotNullParameter(str, "groupId");
                if (jSONObject4.has(str)) {
                    zOptBoolean = jSONObject4.optBoolean(str);
                } else if (jSONObject.has(str)) {
                    i3 = jSONObject.getInt(str);
                } else {
                    r0 = -1;
                }
            } else if (jSONObject2.has(str)) {
                i2 = jSONObject2.getInt(str);
            } else {
                iB = gVar.b(str);
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
        }
        gVar = gVar2;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            i = 0;
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            i = 0;
            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                h hVar4 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                hVar = hVar4;
                z2 = true;
            } else {
                aVar = null;
            }
        } else {
            if (z) {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
            }
            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string12);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z2 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    h hVar5 = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    hVar = hVar5;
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
            r0 = iB;
            r0 = i2;
            r0 = i3;
            r0 = zOptBoolean;
            return 2;
        }
        r0 = iB;
        r0 = i2;
        r0 = i3;
        r0 = zOptBoolean;
        return 1;
    }

    public final boolean d(String str) {
        boolean zHas;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            String string = this.b.b().getString("OT_UI_VALID_GROUP_IDS", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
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
}
