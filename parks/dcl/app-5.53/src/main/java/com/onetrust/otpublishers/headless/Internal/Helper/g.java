package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashSet;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class g {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.f b;
    public String c;
    public final l d;
    public final com.onetrust.otpublishers.headless.cmp.consent.a e;

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    public g(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        this.a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z) {
            if (d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.c cVar = new com.onetrust.otpublishers.headless.Internal.profile.c(context);
                String strD = cVar.d(string);
                sb.append(strD == null ? cVar.d() : strD);
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, context.getSharedPreferences(sb.toString(), 0));
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context);
        this.d = new l(context);
        this.e = new com.onetrust.otpublishers.headless.cmp.consent.a(context);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020b A[Catch: Exception -> 0x0184, TryCatch #3 {Exception -> 0x0184, blocks: (B:71:0x0180, B:75:0x0187, B:77:0x0197, B:80:0x019f, B:81:0x01a3, B:83:0x01a9, B:86:0x01b6, B:89:0x01c1, B:96:0x01d3, B:97:0x01f8, B:99:0x01ff, B:101:0x020b, B:105:0x0214, B:107:0x021a, B:113:0x022d, B:110:0x0225, B:115:0x024e, B:114:0x0230, B:117:0x0269, B:119:0x0271), top: B:129:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c0 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0211 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2 A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    /* JADX WARN: Code duplicated, block: B:44:0x010d A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0114 A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x012e A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:58:0x014e A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167 A[Catch: Exception -> 0x0076, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0171 A[Catch: Exception -> 0x0076, TRY_LEAVE, TryCatch #2 {Exception -> 0x0076, blocks: (B:17:0x006a, B:33:0x00bb, B:36:0x00ca, B:38:0x00d9, B:40:0x00ed, B:49:0x0137, B:56:0x0145, B:58:0x014e, B:64:0x015a, B:67:0x0167, B:69:0x0171, B:42:0x0109, B:44:0x010d, B:46:0x011a, B:48:0x012e, B:45:0x0114, B:37:0x00d2, B:25:0x0085, B:27:0x0089, B:29:0x0096, B:31:0x00aa, B:28:0x0090), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0187 A[Catch: Exception -> 0x0184, TryCatch #3 {Exception -> 0x0184, blocks: (B:71:0x0180, B:75:0x0187, B:77:0x0197, B:80:0x019f, B:81:0x01a3, B:83:0x01a9, B:86:0x01b6, B:89:0x01c1, B:96:0x01d3, B:97:0x01f8, B:99:0x01ff, B:101:0x020b, B:105:0x0214, B:107:0x021a, B:113:0x022d, B:110:0x0225, B:115:0x024e, B:114:0x0230, B:117:0x0269, B:119:0x0271), top: B:129:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0197 A[Catch: Exception -> 0x0184, TryCatch #3 {Exception -> 0x0184, blocks: (B:71:0x0180, B:75:0x0187, B:77:0x0197, B:80:0x019f, B:81:0x01a3, B:83:0x01a9, B:86:0x01b6, B:89:0x01c1, B:96:0x01d3, B:97:0x01f8, B:99:0x01ff, B:101:0x020b, B:105:0x0214, B:107:0x021a, B:113:0x022d, B:110:0x0225, B:115:0x024e, B:114:0x0230, B:117:0x0269, B:119:0x0271), top: B:129:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9 A[Catch: Exception -> 0x0184, TryCatch #3 {Exception -> 0x0184, blocks: (B:71:0x0180, B:75:0x0187, B:77:0x0197, B:80:0x019f, B:81:0x01a3, B:83:0x01a9, B:86:0x01b6, B:89:0x01c1, B:96:0x01d3, B:97:0x01f8, B:99:0x01ff, B:101:0x020b, B:105:0x0214, B:107:0x021a, B:113:0x022d, B:110:0x0225, B:115:0x024e, B:114:0x0230, B:117:0x0269, B:119:0x0271), top: B:129:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff A[Catch: Exception -> 0x0184, TryCatch #3 {Exception -> 0x0184, blocks: (B:71:0x0180, B:75:0x0187, B:77:0x0197, B:80:0x019f, B:81:0x01a3, B:83:0x01a9, B:86:0x01b6, B:89:0x01c1, B:96:0x01d3, B:97:0x01f8, B:99:0x01ff, B:101:0x020b, B:105:0x0214, B:107:0x021a, B:113:0x022d, B:110:0x0225, B:115:0x024e, B:114:0x0230, B:117:0x0269, B:119:0x0271), top: B:129:0x014c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00ed, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0171, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, String str, boolean z) {
        String str2;
        String str3;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        SharedPreferences sharedPreferences;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        SharedPreferences sharedPreferences2;
        boolean z4;
        HashSet<String> hashSetA;
        String str4;
        String str5;
        JSONObject vendorListUI;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String str6 = OTVendorListMode.GENERAL;
        try {
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            try {
                try {
                    if (z5) {
                        if (z5) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            try {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            } catch (Exception e) {
                                e = e;
                                str3 = "CustomGroupDetails";
                                str2 = str3;
                            }
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "CustomGroupDetails";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                            z2 = true;
                        }
                        gVar = null;
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                                sharedPreferences2 = aVar;
                            } else if (z2) {
                                sharedPreferences2 = gVar;
                            } else {
                                sharedPreferences2 = sharedPreferences3;
                            }
                            z4 = sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
                            if (z4) {
                                if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                                    sharedPreferences3 = aVar;
                                } else if (z2) {
                                    sharedPreferences3 = gVar;
                                }
                                if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                                    hashSetA = a(str);
                                    if (hashSetA.isEmpty()) {
                                        OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: No general vendors linked to category " + str);
                                        return;
                                    }
                                    str4 = str6;
                                    str5 = str3;
                                    vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(str4);
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(vendorListUI) && vendorListUI.length() != 0) {
                                        for (String str7 : hashSetA) {
                                            if (!vendorListUI.has(str7)) {
                                                jSONObjectOptJSONObject = vendorListUI.optJSONObject(str7);
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) && jSONObjectOptJSONObject.optInt("toggleStatus", -1) != 2) {
                                                    if (!z) {
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("linkedGroupIds");
                                                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() != 0) {
                                                                int i = 0;
                                                                while (true) {
                                                                    if (i >= jSONArrayOptJSONArray.length()) {
                                                                        oTPublishersHeadlessSDK.updateVendorConsent(str4, str7, true);
                                                                        OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " set ON (all linked categories are ON)");
                                                                        break;
                                                                    }
                                                                    String strOptString = jSONArrayOptJSONArray.optString(i, "");
                                                                    if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString) && oTPublishersHeadlessSDK.getPurposeConsentLocal(strOptString) != 1) {
                                                                        OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " remains OFF (not all linked categories are ON)");
                                                                        break;
                                                                    }
                                                                    i++;
                                                                }
                                                            }
                                                        }
                                                        OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " remains OFF (not all linked categories are ON)");
                                                        break;
                                                        break;
                                                    }
                                                    oTPublishersHeadlessSDK.updateVendorConsent(str4, str7, false);
                                                    OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " set OFF (category " + str + " turned OFF)");
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: General vendor list is empty.");
                                    return;
                                    str2 = str3;
                                    e.a(e, new StringBuilder("updateCMPGeneralVendorConsentForCategory: Error updating general vendor status: "), 6, str2);
                                    return;
                                }
                            }
                            OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: General vendor toggle not enabled, skipping.");
                            return;
                        }
                        z2 = z2;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z2) {
                                sharedPreferences2 = gVar;
                            } else {
                                sharedPreferences2 = sharedPreferences3;
                            }
                        } else if (z2) {
                            sharedPreferences2 = gVar;
                        } else {
                            sharedPreferences2 = sharedPreferences3;
                        }
                        z4 = sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
                        if (z4) {
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z2) {
                                    sharedPreferences3 = gVar;
                                }
                            } else if (z2) {
                                sharedPreferences3 = gVar;
                            }
                            if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                                hashSetA = a(str);
                                if (hashSetA.isEmpty()) {
                                    OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: No general vendors linked to category " + str);
                                    return;
                                }
                                str4 = str6;
                                str5 = str3;
                                vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(str4);
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(vendorListUI)) {
                                    while (r0.hasNext()) {
                                        if (!vendorListUI.has(str7)) {
                                            jSONObjectOptJSONObject = vendorListUI.optJSONObject(str7);
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                if (!z) {
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("linkedGroupIds");
                                                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                                        }
                                                    }
                                                    OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " remains OFF (not all linked categories are ON)");
                                                    break;
                                                    break;
                                                }
                                                oTPublishersHeadlessSDK.updateVendorConsent(str4, str7, false);
                                                OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " set OFF (category " + str + " turned OFF)");
                                            }
                                        }
                                    }
                                    return;
                                }
                                OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: General vendor list is empty.");
                                return;
                                str2 = str3;
                                e.a(e, new StringBuilder("updateCMPGeneralVendorConsentForCategory: Error updating general vendor status: "), 6, str2);
                                return;
                            }
                        }
                        OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: General vendor toggle not enabled, skipping.");
                        return;
                    }
                    str6 = OTVendorListMode.GENERAL;
                    if (z3) {
                        if (z3) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z2) {
                                sharedPreferences2 = gVar;
                            } else {
                                sharedPreferences2 = sharedPreferences3;
                            }
                        } else if (z2) {
                            sharedPreferences2 = gVar;
                        } else {
                            sharedPreferences2 = sharedPreferences3;
                        }
                        z4 = sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
                        if (z4) {
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z2) {
                                    sharedPreferences3 = gVar;
                                }
                            } else if (z2) {
                                sharedPreferences3 = gVar;
                            }
                            if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                                hashSetA = a(str);
                                if (hashSetA.isEmpty()) {
                                    OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: No general vendors linked to category " + str);
                                    return;
                                }
                                str4 = str6;
                                str5 = str3;
                                vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(str4);
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(vendorListUI)) {
                                    while (r0.hasNext()) {
                                        if (!vendorListUI.has(str7)) {
                                            jSONObjectOptJSONObject = vendorListUI.optJSONObject(str7);
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                if (!z) {
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("linkedGroupIds");
                                                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                                        }
                                                    }
                                                    OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " remains OFF (not all linked categories are ON)");
                                                    break;
                                                    break;
                                                }
                                                oTPublishersHeadlessSDK.updateVendorConsent(str4, str7, false);
                                                OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " set OFF (category " + str + " turned OFF)");
                                            }
                                        }
                                    }
                                    return;
                                }
                                OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: General vendor list is empty.");
                                return;
                                str2 = str3;
                                e.a(e, new StringBuilder("updateCMPGeneralVendorConsentForCategory: Error updating general vendor status: "), 6, str2);
                                return;
                            }
                        }
                        OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: General vendor toggle not enabled, skipping.");
                        return;
                    }
                    z2 = z2;
                    if (z4) {
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z2) {
                                sharedPreferences3 = gVar;
                            }
                        } else if (z2) {
                            sharedPreferences3 = gVar;
                        }
                        if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                            hashSetA = a(str);
                            if (hashSetA.isEmpty()) {
                                OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: No general vendors linked to category " + str);
                                return;
                            }
                            str4 = str6;
                            str5 = str3;
                            vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(str4);
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(vendorListUI)) {
                                while (r0.hasNext()) {
                                    if (!vendorListUI.has(str7)) {
                                        jSONObjectOptJSONObject = vendorListUI.optJSONObject(str7);
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                            if (!z) {
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("linkedGroupIds");
                                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                                    }
                                                }
                                                OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " remains OFF (not all linked categories are ON)");
                                                break;
                                                break;
                                            }
                                            oTPublishersHeadlessSDK.updateVendorConsent(str4, str7, false);
                                            OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: Vendor " + str7 + " set OFF (category " + str + " turned OFF)");
                                        }
                                    }
                                }
                                return;
                            }
                            OTLogger.a(str5, 3, "updateCMPGeneralVendorConsentForCategory: General vendor list is empty.");
                            return;
                            str2 = str3;
                            e.a(e, new StringBuilder("updateCMPGeneralVendorConsentForCategory: Error updating general vendor status: "), 6, str2);
                            return;
                        }
                    }
                    OTLogger.a(str3, 3, "updateCMPGeneralVendorConsentForCategory: General vendor toggle not enabled, skipping.");
                    return;
                } catch (Exception e2) {
                    e = e2;
                    str2 = z4;
                }
                str3 = "CustomGroupDetails";
                if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences2 = gVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                } else if (z2) {
                    sharedPreferences2 = gVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                z4 = sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            str2 = "CustomGroupDetails";
        }
    }

    public final void b(String str) {
        JSONObject jSONObject = new JSONObject(this.b.a.b().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            jSONObject.getString(str);
        }
    }

    public final int c(String str) {
        try {
            com.onetrust.otpublishers.headless.cmp.consent.a aVar = this.e;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (aVar.c.has(str)) {
                return aVar.c.optBoolean(str) ? 1 : 0;
            }
            if (aVar.e.has(str)) {
                return aVar.e.getInt(str);
            }
            return -1;
        } catch (Exception e) {
            e.a(e, new StringBuilder("Error while getting updated value of Purpose Legit Interest "), 6, "CustomGroupDetails");
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007c A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:3:0x0005, B:7:0x003a, B:11:0x0048, B:13:0x005c, B:22:0x00ad, B:28:0x00b8, B:30:0x00cc, B:33:0x00d3, B:35:0x00da, B:38:0x00e1, B:39:0x00e6, B:41:0x00f3, B:44:0x00fa, B:45:0x00ff, B:47:0x0105, B:50:0x0110, B:10:0x0043, B:14:0x007c, B:16:0x0080, B:18:0x008b, B:20:0x009f, B:17:0x0086), top: B:55:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0080 A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:3:0x0005, B:7:0x003a, B:11:0x0048, B:13:0x005c, B:22:0x00ad, B:28:0x00b8, B:30:0x00cc, B:33:0x00d3, B:35:0x00da, B:38:0x00e1, B:39:0x00e6, B:41:0x00f3, B:44:0x00fa, B:45:0x00ff, B:47:0x0105, B:50:0x0110, B:10:0x0043, B:14:0x007c, B:16:0x0080, B:18:0x008b, B:20:0x009f, B:17:0x0086), top: B:55:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0086 A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:3:0x0005, B:7:0x003a, B:11:0x0048, B:13:0x005c, B:22:0x00ad, B:28:0x00b8, B:30:0x00cc, B:33:0x00d3, B:35:0x00da, B:38:0x00e1, B:39:0x00e6, B:41:0x00f3, B:44:0x00fa, B:45:0x00ff, B:47:0x0105, B:50:0x0110, B:10:0x0043, B:14:0x007c, B:16:0x0080, B:18:0x008b, B:20:0x009f, B:17:0x0086), top: B:55:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x009f A[Catch: Exception -> 0x0040, TryCatch #0 {Exception -> 0x0040, blocks: (B:3:0x0005, B:7:0x003a, B:11:0x0048, B:13:0x005c, B:22:0x00ad, B:28:0x00b8, B:30:0x00cc, B:33:0x00d3, B:35:0x00da, B:38:0x00e1, B:39:0x00e6, B:41:0x00f3, B:44:0x00fa, B:45:0x00ff, B:47:0x0105, B:50:0x0110, B:10:0x0043, B:14:0x007c, B:16:0x0080, B:18:0x008b, B:20:0x009f, B:17:0x0086), top: B:55:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    public final HashSet a(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        HashSet hashSet = new HashSet();
        try {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
            boolean z2 = true;
            if (z) {
                if (z) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    gVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        gVar = null;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", null);
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            JSONArray jSONArray = new JSONArray();
            String string4 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
            if (string4 != null && string4.length() != 0) {
                jSONArray = new JSONArray(string4);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    a(jSONObjectOptJSONObject, str, hashSet);
                }
            }
            return hashSet;
        } catch (Exception e) {
            e.a(e, new StringBuilder("getGeneralVendorIdsForCategory: Error reading PC groups: "), 6, "CustomGroupDetails");
            return hashSet;
        }
    }

    public static void a(JSONObject jSONObject, String str, HashSet hashSet) {
        try {
            if (str.equals(jSONObject.optString("groupId", ""))) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("generalVendorsIds");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i, "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                            hashSet.add(strOptString);
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("children");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray2)) {
                return;
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject) && str.equals(jSONObjectOptJSONObject.optString("groupId", ""))) {
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("generalVendorsIds");
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray3)) {
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                            String strOptString2 = jSONArrayOptJSONArray3.optString(i3, "");
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                                hashSet.add(strOptString2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.a(e, new StringBuilder("collectVendorIdsFromGroup: Error processing group: "), 6, "CustomGroupDetails");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void a(String str, JSONObject jSONObject) {
        ?? r2;
        int i;
        boolean zOptBoolean;
        JSONObject jSONObject2 = new JSONObject(new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).b());
        String string = jSONObject2.has(str) ? jSONObject2.getString(str) : null;
        if (string == null || com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(string);
        boolean z = false;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string2 = jSONArray.get(i2).toString();
            try {
                com.onetrust.otpublishers.headless.cmp.consent.a aVar = this.e;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(string2, "groupId");
                if (aVar.b.has(string2)) {
                    zOptBoolean = aVar.b.optBoolean(string2);
                } else if (aVar.d.has(string2)) {
                    i = aVar.d.getInt(string2);
                } else {
                    r2 = -1;
                }
            } catch (Exception e) {
                e.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
            }
            if (r2 != 1) {
                r2 = i;
                r2 = zOptBoolean;
                this.e.a(string, z);
            } else {
                r2 = i;
                r2 = zOptBoolean;
            }
        }
        z = true;
        this.e.a(string, z);
    }

    public final void a(JSONArray jSONArray, boolean z) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.get(i).toString();
            this.e.a(string, z);
            JSONArray jSONArrayB = new l(this.a).b(string);
            OTLogger.a("CustomGroupDetails", 4, "SDK Ids of  : " + string + " is " + jSONArrayB);
            for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
                try {
                    this.d.a(jSONArrayB.get(i2).toString(), z);
                } catch (JSONException e) {
                    f.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
                }
            }
        }
    }
}
