package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Helper.f;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.cmp.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public final Context a;

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    public a(Context context) {
        e eVar;
        this.a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = h.a;
        if (z) {
            if (d.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.c cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                String strD = cVar.d(string);
                sb.append(strD == null ? cVar.d() : strD);
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context.getSharedPreferences(sb.toString(), 0));
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    com.onetrust.otpublishers.headless.Internal.profile.c cVar2 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                    String strD2 = cVar2.d(string2);
                    sb2.append(strD2 == null ? cVar2.d() : strD2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context.getSharedPreferences(sb2.toString(), 0));
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.c cVar3 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                String strD3 = cVar3.d(string3);
                sb3.append(strD3 == null ? cVar3.d() : strD3);
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context.getSharedPreferences(sb3.toString(), 0));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0237  */
    /* JADX WARN: Code duplicated, block: B:105:0x023e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0245  */
    /* JADX WARN: Code duplicated, block: B:108:0x0248  */
    /* JADX WARN: Code duplicated, block: B:110:0x0253 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0255  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:115:0x026c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0291  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ae A[PHI: r4
  0x02ae: PHI (r4v7 int) = (r4v6 int), (r4v12 int) binds: [B:109:0x0251, B:121:0x02ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02de  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:136:0x0301  */
    /* JADX WARN: Code duplicated, block: B:141:0x0313  */
    /* JADX WARN: Code duplicated, block: B:144:0x0317  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0212  */
    /* JADX WARN: Code duplicated, block: B:94:0x0215  */
    /* JADX WARN: Code duplicated, block: B:98:0x0223 A[Catch: JSONException -> 0x0229, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0229, blocks: (B:96:0x021d, B:98:0x0223), top: B:146:0x021d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x026c, please report this as an issue */
    public final boolean a(OTSdkParams oTSdkParams, SharedPreferences sharedPreferences) {
        boolean z;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        boolean z2;
        String str;
        SharedPreferences sharedPreferences2;
        String string;
        JSONObject jSONObject;
        boolean zOptBoolean;
        Context context;
        int i;
        SharedPreferences sharedPreferences3;
        boolean z3;
        e eVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.profile.c cVar;
        String strD;
        String string2;
        boolean z5;
        boolean z6;
        boolean z7;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.c cVar2;
        String strD2;
        e eVar4;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        g gVar2;
        boolean z9;
        OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
        String str2 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE";
        if (otProfileSyncParams == null || com.onetrust.otpublishers.headless.Internal.d.a(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile()) || com.onetrust.otpublishers.headless.Internal.d.a(otProfileSyncParams.getSyncProfileAuth())) {
            z = false;
        } else {
            Context context2 = this.a;
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z10 = h.a;
            if (z10) {
                if (d.a(Boolean.FALSE, (z10 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string3);
                    z8 = true;
                } else {
                    if (h.a) {
                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new g(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z8 = true;
                        aVar2 = null;
                    } else {
                        z8 = false;
                        aVar2 = null;
                    }
                }
                gVar2 = null;
            } else {
                if (h.a) {
                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z8 = true;
                    aVar2 = null;
                } else {
                    z8 = false;
                    aVar2 = null;
                    gVar2 = null;
                }
            }
            if (h.a && z8) {
                sharedPreferences4 = aVar2;
            } else if (z8) {
                sharedPreferences4 = gVar2;
            }
            String string4 = sharedPreferences4.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
            if (com.onetrust.otpublishers.headless.Internal.d.a(string4)) {
                z9 = false;
            } else {
                z9 = Boolean.parseBoolean(string4);
                int i2 = sharedPreferences4.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1);
                if (z9 && i2 == 1) {
                    z9 = false;
                }
            }
            if (z9) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return false;
        }
        Context context3 = this.a;
        SharedPreferences sharedPreferences5 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z11 = h.a;
        if (z11) {
            if (d.a(Boolean.FALSE, (z11 ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences5, string5);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context3, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    sharedPreferences5 = sharedPreferences5;
                    aVar = null;
                    gVar = null;
                    z2 = false;
                }
            }
            z2 = true;
        } else {
            if (h.a) {
                eVar = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context3, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context3, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = true;
            } else {
                sharedPreferences5 = sharedPreferences5;
                aVar = null;
                gVar = null;
                z2 = false;
            }
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
        SharedPreferences sharedPreferences6 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z12 = h.a;
        g gVar3 = gVar;
        try {
            if (z12) {
                if (d.a(Boolean.FALSE, (z12 ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "OTT_CREATE_CONSENT_PROFILE_STRING";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.c cVar3 = new com.onetrust.otpublishers.headless.Internal.profile.c(context3);
                    String strD3 = cVar3.d(string6);
                    if (strD3 == null) {
                        strD3 = cVar3.d();
                    }
                    sb.append(strD3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, context3.getSharedPreferences(sb.toString(), 0));
                }
                if (!h.a && z2) {
                    sharedPreferences2 = aVar3;
                } else if (z2) {
                    sharedPreferences2 = gVar3;
                } else {
                    sharedPreferences2 = sharedPreferences5;
                }
                string = sharedPreferences2.getString("OT_CONSENT_INTEGRATION_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject(string);
                }
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                    zOptBoolean = false;
                } else {
                    zOptBoolean = jSONObject.optBoolean("IdentifiedReceiptsAllowed");
                }
                if (zOptBoolean) {
                    return true;
                }
                context = this.a;
                i = 0;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z3 = h.a;
                if (z3) {
                    if (z3) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        cVar2 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                        strD2 = cVar2.d(string7);
                        if (strD2 == null) {
                            strD2 = cVar2.d();
                        }
                        sb2.append(strD2);
                        z4 = false;
                        SharedPreferences sharedPreferences7 = context.getSharedPreferences(sb2.toString(), 0);
                        sharedPreferences3.edit();
                        sharedPreferences7.edit();
                    } else {
                        i = 0;
                        if (h.a) {
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar2 = new e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                            strD = cVar.d(string8);
                            if (strD == null) {
                                strD = cVar.d();
                            }
                            sb3.append(strD);
                            z4 = false;
                            SharedPreferences sharedPreferences8 = context.getSharedPreferences(sb3.toString(), 0);
                            sharedPreferences3.edit();
                            sharedPreferences8.edit();
                        } else {
                            z4 = false;
                        }
                    }
                } else {
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                        strD = cVar.d(string9);
                        if (strD == null) {
                            strD = cVar.d();
                        }
                        sb4.append(strD);
                        z4 = false;
                        SharedPreferences sharedPreferences9 = context.getSharedPreferences(sb4.toString(), 0);
                        sharedPreferences3.edit();
                        sharedPreferences9.edit();
                    } else {
                        z4 = false;
                    }
                }
                string2 = sharedPreferences.getString(str, null);
                if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                    z7 = Boolean.parseBoolean(string2);
                    z5 = true;
                    int i3 = sharedPreferences.getInt(str2, 1);
                    if (z7 || i3 != 1) {
                        z6 = z7;
                    }
                    return z6 ^ z5;
                }
                z5 = true;
                z6 = z4;
                return z6 ^ z5;
            }
            str2 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE";
            z2 = z2;
            if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = null;
            }
        } catch (JSONException e) {
            f.a(e, new StringBuilder("error while returning consent integration data, err: "), 6, "OneTrust");
        }
        str = "OTT_CREATE_CONSENT_PROFILE_STRING";
        if (d.a(Boolean.FALSE, (h.a ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string10 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.c cVar4 = new com.onetrust.otpublishers.headless.Internal.profile.c(context3);
            String strD4 = cVar4.d(string10);
            if (strD4 == null) {
                strD4 = cVar4.d();
            }
            sb5.append(strD4);
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, context3.getSharedPreferences(sb5.toString(), 0));
        }
        if (!h.a) {
            if (z2) {
                sharedPreferences2 = gVar3;
            } else {
                sharedPreferences2 = sharedPreferences5;
            }
        } else if (z2) {
            sharedPreferences2 = gVar3;
        } else {
            sharedPreferences2 = sharedPreferences5;
        }
        string = sharedPreferences2.getString("OT_CONSENT_INTEGRATION_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            zOptBoolean = jSONObject.optBoolean("IdentifiedReceiptsAllowed");
        } else {
            zOptBoolean = false;
        }
        if (zOptBoolean) {
            return true;
        }
        context = this.a;
        i = 0;
        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        z3 = h.a;
        if (z3) {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", i);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                strD = cVar.d(string11);
                if (strD == null) {
                    strD = cVar.d();
                }
                sb6.append(strD);
                z4 = false;
                SharedPreferences sharedPreferences10 = context.getSharedPreferences(sb6.toString(), 0);
                sharedPreferences3.edit();
                sharedPreferences10.edit();
            } else {
                z4 = false;
            }
        } else {
            if (z3) {
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                cVar2 = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                strD2 = cVar2.d(string12);
                if (strD2 == null) {
                    strD2 = cVar2.d();
                }
                sb7.append(strD2);
                z4 = false;
                SharedPreferences sharedPreferences11 = context.getSharedPreferences(sb7.toString(), 0);
                sharedPreferences3.edit();
                sharedPreferences11.edit();
            } else {
                i = 0;
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", i);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string13 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                    strD = cVar.d(string13);
                    if (strD == null) {
                        strD = cVar.d();
                    }
                    sb8.append(strD);
                    z4 = false;
                    SharedPreferences sharedPreferences12 = context.getSharedPreferences(sb8.toString(), 0);
                    sharedPreferences3.edit();
                    sharedPreferences12.edit();
                } else {
                    z4 = false;
                }
            }
        }
        string2 = sharedPreferences.getString(str, null);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
            z7 = Boolean.parseBoolean(string2);
            z5 = true;
            int i4 = sharedPreferences.getInt(str2, 1);
            if (z7) {
            }
            z6 = z7;
            return z6 ^ z5;
        }
        z5 = true;
        z6 = z4;
        return z6 ^ z5;
    }
}
