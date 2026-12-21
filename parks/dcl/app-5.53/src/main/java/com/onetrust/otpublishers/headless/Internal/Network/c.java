package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.h;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class c {
    public static boolean a(Context context) {
        return h.h(context);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    public static boolean b(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        g gVar = null;
        if (z) {
            if (d.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        return sharedPreferences.getBoolean("OT_CMP_OFFLINE_DATA_FLAG", false);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:125:0x023c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0243  */
    /* JADX WARN: Code duplicated, block: B:134:0x025a  */
    /* JADX WARN: Code duplicated, block: B:137:0x026b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0270  */
    /* JADX WARN: Code duplicated, block: B:140:0x0275  */
    /* JADX WARN: Code duplicated, block: B:144:0x0286  */
    /* JADX WARN: Code duplicated, block: B:146:0x028b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0290  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:163:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0307  */
    /* JADX WARN: Code duplicated, block: B:170:0x030e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0321  */
    /* JADX WARN: Code duplicated, block: B:174:0x0330  */
    /* JADX WARN: Code duplicated, block: B:177:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x033b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x033d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0142  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148  */
    /* JADX WARN: Code duplicated, block: B:78:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x015f  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187  */
    /* JADX WARN: Code duplicated, block: B:93:0x0196  */
    /* JADX WARN: Code duplicated, block: B:94:0x019d  */
    /* JADX WARN: Instruction removed from duplicated block: B:163:0x02dc, please report this as an issue */
    public static void a(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        boolean z;
        String string;
        String string2;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        SharedPreferences sharedPreferences;
        long j;
        SharedPreferences sharedPreferences2;
        boolean z5;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        SharedPreferences sharedPreferences3;
        boolean z6;
        String str3;
        String str4;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z7;
        e eVar2;
        String string3;
        String string4;
        String string5;
        SharedPreferences.Editor editorEdit;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        int i;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        com.onetrust.otpublishers.headless.cmp.b bVar = new com.onetrust.otpublishers.headless.cmp.b(context);
        int iC = h.c(context);
        if (iC >= 2 && iC < 5) {
            OTLogger.a("OfflineSupportUtils", 5, "Migration is in progress. Cannot use offline data during migration. A successful API call is required to migrate existing data.");
            return;
        }
        boolean z8 = jSONObject.has("bannerData") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONObject("bannerData"));
        boolean z9 = jSONObject.has("preferenceCenterData") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONObject("preferenceCenterData"));
        String str5 = "vendorListData";
        boolean z10 = jSONObject.has("vendorListData") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONObject("vendorListData"));
        if (!z8 || !z9 || !z10) {
            OTLogger.a("OfflineSupportUtils", 6, "Corrupted offline data detected. Data does not contain required keys (bannerData, preferenceCenterData, or vendorListData). Offline data will not be saved.");
            return;
        }
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z11 = h.a;
        g gVar2 = null;
        if (z11) {
            if (d.a(Boolean.FALSE, (z11 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string6 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                str = "activeprofileId = ";
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string6);
                gVar = null;
            }
            z = true;
            if (!h.a && z) {
                sharedPreferences5 = aVar;
            } else if (z) {
                sharedPreferences5 = gVar;
            }
            string = sharedPreferences4.getString("OT_CMP_LAST_CONSENTED_DATE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.a(string) || string.equals("0")) {
                string2 = sharedPreferences5.getString("OT_CMP_LAST_CONSENTED_DATE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.a(string2) || string2.equals("0")) {
                    if (sharedPreferences4.contains("OT_CMP_SHOW_BANNER")) {
                        z2 = false;
                        z3 = sharedPreferences4.getBoolean("OT_CMP_SHOW_BANNER", false) ? false : true;
                    } else {
                        z2 = false;
                    }
                    if (sharedPreferences5.contains("OT_CMP_SHOW_BANNER") || sharedPreferences5.getBoolean("OT_CMP_SHOW_BANNER", z2)) {
                    }
                }
            }
            if (z3) {
                OTLogger.a("OfflineSupportUtils", 3, "Consent given previously. Stripping appConfig and storageKeys from offline data to preserve consent state.");
                jSONObjectOptJSONObject4 = jSONObject.optJSONObject("bannerData");
                if (jSONObjectOptJSONObject4 != null) {
                    jSONObjectOptJSONObject4.remove("storageKeys");
                    jSONObjectOptJSONObject4.remove("appConfig");
                }
                jSONObjectOptJSONObject5 = jSONObject.optJSONObject("preferenceCenterData");
                if (jSONObjectOptJSONObject5 != null) {
                    jSONObjectOptJSONObject5.remove("storageKeys");
                    jSONObjectOptJSONObject5.remove("appConfig");
                }
                str2 = str5;
                jSONObjectOptJSONObject6 = jSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject6 != null) {
                    jSONObjectOptJSONObject6.remove("storageKeys");
                    jSONObjectOptJSONObject6.remove("appConfig");
                }
            } else {
                str2 = str5;
            }
            z4 = z3;
            sharedPreferences = bVar.b;
            if (sharedPreferences != null) {
                j = sharedPreferences.getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
            } else {
                j = 0;
            }
            if (com.onetrust.otpublishers.headless.Internal.a.a(bVar.e()) && j > 0) {
                OTLogger.a("OfflineSupportUtils", 4, "SDK already has data from previous fetches. Checking if fallback to offline PC/Vendor data is needed.");
                com.onetrust.otpublishers.headless.cmp.b bVar2 = new com.onetrust.otpublishers.headless.cmp.b(context);
                JSONObject jSONObjectE = bVar2.e();
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectE) || jSONObjectE.length() == 0) {
                    OTLogger.a("OfflineSupportUtils", 3, "No online banner data found. Skipping offline PC/Vendor data application.");
                    return;
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("preferenceCenterData");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject7)) {
                    oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK;
                } else {
                    JSONObject jSONObjectF = bVar2.f();
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectF) || jSONObjectF.length() == 0) {
                        OTLogger.a("OfflineSupportUtils", 3, "Applying offline PC data as fallback.");
                        a(jSONObjectOptJSONObject7);
                        jSONObjectOptJSONObject7.remove("storageKeys");
                        jSONObjectOptJSONObject7.remove("appConfig");
                        oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK;
                        bVar2.a(JSONObjectInstrumentation.toString(jSONObjectOptJSONObject7), oTPublishersHeadlessSDK2);
                    } else {
                        oTPublishersHeadlessSDK2 = oTPublishersHeadlessSDK;
                    }
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject(str2);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject8) || !bVar2.j().isEmpty()) {
                    i = 3;
                } else {
                    a(jSONObjectOptJSONObject8);
                    jSONObjectOptJSONObject8.remove("storageKeys");
                    jSONObjectOptJSONObject8.remove("appConfig");
                    i = 3;
                    OTLogger.a("OfflineSupportUtils", 3, "Applying offline Vendor data as fallback.");
                    bVar2.b(JSONObjectInstrumentation.toString(jSONObjectOptJSONObject8), oTPublishersHeadlessSDK2);
                }
                OTLogger.a("OfflineSupportUtils", i, "Offline PC/Vendor data applied for mixed online/offline scenario.");
                return;
            }
            if (z4) {
                OTLogger.a("OfflineSupportUtils", 4, "User has already made consent choices. Skipping offline data to preserve user interactions.");
                return;
            }
            sharedPreferences2 = bVar.b;
            if (sharedPreferences2 != null || (editorEdit = sharedPreferences2.edit()) == null) {
                z5 = true;
            } else {
                z5 = true;
                SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", true);
                if (editorPutBoolean != null) {
                    editorPutBoolean.apply();
                }
            }
            OTLogger.a("OTCMP", 3, "Data marked as from offline source");
            jSONObjectOptJSONObject = jSONObject.optJSONObject("bannerData");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                a(jSONObjectOptJSONObject);
                if (jSONObjectOptJSONObject == null) {
                    string5 = jSONObjectOptJSONObject.toString();
                } else {
                    string5 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
                }
                bVar.a(string5, oTPublishersHeadlessSDK, "");
            }
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("preferenceCenterData");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                a(jSONObjectOptJSONObject2);
                if (jSONObjectOptJSONObject2 == null) {
                    string4 = jSONObjectOptJSONObject2.toString();
                } else {
                    string4 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2);
                }
                bVar.a(string4, oTPublishersHeadlessSDK);
            }
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject(str2);
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                a(jSONObjectOptJSONObject3);
                if (jSONObjectOptJSONObject3 == null) {
                    string3 = jSONObjectOptJSONObject3.toString();
                } else {
                    string3 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3);
                }
                bVar.b(string3, oTPublishersHeadlessSDK);
            }
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            z6 = h.a;
            if (z6) {
                if (z6) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    str4 = "OTT_DEFAULT_USER";
                } else {
                    str4 = "OTT_DEFAULT_USER";
                    eVar2 = new e(context, str4, 0);
                }
                str3 = "OT_ENABLE_MULTI_PROFILE";
                if (d.a(Boolean.FALSE, eVar2.b(), str3)) {
                    String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, str + string7);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string7);
                }
                z7 = z5;
                if (!h.a && z7) {
                    sharedPreferences3 = aVar2;
                } else if (z7) {
                    sharedPreferences3 = gVar2;
                }
                sharedPreferences3.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            }
            str3 = "OT_ENABLE_MULTI_PROFILE";
            str4 = "OTT_DEFAULT_USER";
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, str4, 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), str3)) {
                gVar2 = new g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z7 = z5;
            } else {
                aVar2 = null;
                z7 = false;
            }
            if (!h.a) {
                if (z7) {
                    sharedPreferences3 = gVar2;
                }
            } else if (z7) {
                sharedPreferences3 = gVar2;
            }
            sharedPreferences3.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
        }
        str5 = "vendorListData";
        str = "activeprofileId = ";
        if (d.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            gVar = new g(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar = null;
            z = true;
        } else {
            aVar = null;
            gVar = null;
            z = false;
        }
        if (!h.a) {
            if (z) {
                sharedPreferences5 = gVar;
            }
        } else if (z) {
            sharedPreferences5 = gVar;
        }
        string = sharedPreferences4.getString("OT_CMP_LAST_CONSENTED_DATE", "");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            string2 = sharedPreferences5.getString("OT_CMP_LAST_CONSENTED_DATE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                if (sharedPreferences4.contains("OT_CMP_SHOW_BANNER")) {
                    z2 = false;
                    if (sharedPreferences4.getBoolean("OT_CMP_SHOW_BANNER", false)) {
                    }
                } else {
                    z2 = false;
                }
                if (sharedPreferences5.contains("OT_CMP_SHOW_BANNER")) {
                }
            } else {
                if (sharedPreferences4.contains("OT_CMP_SHOW_BANNER")) {
                    z2 = false;
                    if (sharedPreferences4.getBoolean("OT_CMP_SHOW_BANNER", false)) {
                    }
                } else {
                    z2 = false;
                }
                if (sharedPreferences5.contains("OT_CMP_SHOW_BANNER")) {
                }
            }
        } else {
            string2 = sharedPreferences5.getString("OT_CMP_LAST_CONSENTED_DATE", "");
            if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                if (sharedPreferences4.contains("OT_CMP_SHOW_BANNER")) {
                    z2 = false;
                    if (sharedPreferences4.getBoolean("OT_CMP_SHOW_BANNER", false)) {
                    }
                } else {
                    z2 = false;
                }
                if (sharedPreferences5.contains("OT_CMP_SHOW_BANNER")) {
                }
            } else {
                if (sharedPreferences4.contains("OT_CMP_SHOW_BANNER")) {
                    z2 = false;
                    if (sharedPreferences4.getBoolean("OT_CMP_SHOW_BANNER", false)) {
                    }
                } else {
                    z2 = false;
                }
                if (sharedPreferences5.contains("OT_CMP_SHOW_BANNER")) {
                }
            }
        }
        if (z3) {
            OTLogger.a("OfflineSupportUtils", 3, "Consent given previously. Stripping appConfig and storageKeys from offline data to preserve consent state.");
            jSONObjectOptJSONObject4 = jSONObject.optJSONObject("bannerData");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.remove("storageKeys");
                jSONObjectOptJSONObject4.remove("appConfig");
            }
            jSONObjectOptJSONObject5 = jSONObject.optJSONObject("preferenceCenterData");
            if (jSONObjectOptJSONObject5 != null) {
                jSONObjectOptJSONObject5.remove("storageKeys");
                jSONObjectOptJSONObject5.remove("appConfig");
            }
            str2 = str5;
            jSONObjectOptJSONObject6 = jSONObject.optJSONObject(str2);
            if (jSONObjectOptJSONObject6 != null) {
                jSONObjectOptJSONObject6.remove("storageKeys");
                jSONObjectOptJSONObject6.remove("appConfig");
            }
        } else {
            str2 = str5;
        }
        z4 = z3;
        sharedPreferences = bVar.b;
        if (sharedPreferences != null) {
            j = sharedPreferences.getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
        } else {
            j = 0;
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(bVar.e())) {
        }
        if (z4) {
            OTLogger.a("OfflineSupportUtils", 4, "User has already made consent choices. Skipping offline data to preserve user interactions.");
            return;
        }
        sharedPreferences2 = bVar.b;
        if (sharedPreferences2 != null) {
            z5 = true;
        } else {
            z5 = true;
        }
        OTLogger.a("OTCMP", 3, "Data marked as from offline source");
        jSONObjectOptJSONObject = jSONObject.optJSONObject("bannerData");
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            a(jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject == null) {
                string5 = jSONObjectOptJSONObject.toString();
            } else {
                string5 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
            }
            bVar.a(string5, oTPublishersHeadlessSDK, "");
        }
        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("preferenceCenterData");
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
            a(jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject2 == null) {
                string4 = jSONObjectOptJSONObject2.toString();
            } else {
                string4 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2);
            }
            bVar.a(string4, oTPublishersHeadlessSDK);
        }
        jSONObjectOptJSONObject3 = jSONObject.optJSONObject(str2);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
            a(jSONObjectOptJSONObject3);
            if (jSONObjectOptJSONObject3 == null) {
                string3 = jSONObjectOptJSONObject3.toString();
            } else {
                string3 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3);
            }
            bVar.b(string3, oTPublishersHeadlessSDK);
        }
        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        z6 = h.a;
        if (z6) {
            if (z6) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                str4 = "OTT_DEFAULT_USER";
            } else {
                str4 = "OTT_DEFAULT_USER";
                eVar2 = new e(context, str4, 0);
            }
            str3 = "OT_ENABLE_MULTI_PROFILE";
            if (d.a(Boolean.FALSE, eVar2.b(), str3)) {
                String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, str + string8);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string8);
            }
            z7 = z5;
            if (!h.a) {
                if (z7) {
                    sharedPreferences3 = gVar2;
                }
            } else if (z7) {
                sharedPreferences3 = gVar2;
            }
            sharedPreferences3.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
        }
        str3 = "OT_ENABLE_MULTI_PROFILE";
        str4 = "OTT_DEFAULT_USER";
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, str4, 0);
        }
        if (d.a(Boolean.FALSE, eVar.b(), str3)) {
            gVar2 = new g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar2 = null;
            z7 = z5;
        } else {
            aVar2 = null;
            z7 = false;
        }
        if (!h.a) {
            if (z7) {
                sharedPreferences3 = gVar2;
            }
        } else if (z7) {
            sharedPreferences3 = gVar2;
        }
        sharedPreferences3.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
    }

    public static void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("storageKeys");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.remove(OTGppKeys.IAB_GPP_HDR_GPP_STRING);
            jSONObjectOptJSONObject.remove(OTIABTCFKeys.IABTCF_TCSTRING);
            jSONObjectOptJSONObject.remove(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
        }
        if (jSONObject.has("otConsentString")) {
            jSONObject.remove("otConsentString");
        }
    }
}
