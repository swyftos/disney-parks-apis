package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.f0;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.cmp.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public d(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.b = sharedPreferences;
    }

    public final boolean a(JSONObject jSONObject) {
        long j;
        if (!jSONObject.has("LastReconsentDate")) {
            return false;
        }
        String string = !jSONObject.isNull("LastReconsentDate") ? jSONObject.get("LastReconsentDate").toString() : null;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string) && !jSONObject.isNull("LastReconsentDate")) {
            long j2 = Long.parseLong(string);
            String string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", "0");
            long j3 = com.onetrust.otpublishers.headless.Internal.d.v(string2) ? 0L : Long.parseLong(string2);
            String string3 = this.b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                OTLogger.a("ShowBanner", 4, "Last re-consent date not initialized, it will be set once OT SDK initialized.");
                j = -1;
            } else {
                j = Long.parseLong(string3);
            }
            if (j3 != 0 && j2 > j3) {
                OTLogger.a("ShowBanner", 4, "Reconsent Status: Show Banner is enabled for current geolocation rule and user consent is older than lastReconsentDateFromServer");
                return true;
            }
            if (j3 == 0 && j != -1 && j2 > j) {
                OTLogger.a("ShowBanner", 4, "Reconsent Status: Show Banner is enabled for current geolocation rule and previous lastReconsentDateFromServer is older than lastReconsentDateFromServer");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x025c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0263  */
    /* JADX WARN: Code duplicated, block: B:106:0x0266  */
    /* JADX WARN: Code duplicated, block: B:109:0x0276  */
    /* JADX WARN: Code duplicated, block: B:111:0x0297  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x030c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0314  */
    /* JADX WARN: Code duplicated, block: B:129:0x031b  */
    /* JADX WARN: Code duplicated, block: B:132:0x032d  */
    /* JADX WARN: Code duplicated, block: B:133:0x033a  */
    /* JADX WARN: Code duplicated, block: B:136:0x034e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0350  */
    /* JADX WARN: Code duplicated, block: B:138:0x0358  */
    /* JADX WARN: Code duplicated, block: B:141:0x036b  */
    /* JADX WARN: Code duplicated, block: B:143:0x038a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0391  */
    /* JADX WARN: Code duplicated, block: B:147:0x0398  */
    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    /* JADX WARN: Code duplicated, block: B:150:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x03bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x03be  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:160:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:162:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x040b  */
    /* JADX WARN: Code duplicated, block: B:165:0x040d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0419 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x041a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:171:0x042c  */
    /* JADX WARN: Code duplicated, block: B:172:0x042f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0437  */
    /* JADX WARN: Code duplicated, block: B:177:0x0446  */
    /* JADX WARN: Code duplicated, block: B:178:0x0448  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:180:0x044e  */
    /* JADX WARN: Code duplicated, block: B:182:0x045d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x045f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0465  */
    /* JADX WARN: Code duplicated, block: B:187:0x0476  */
    /* JADX WARN: Code duplicated, block: B:189:0x0491  */
    /* JADX WARN: Code duplicated, block: B:191:0x0495  */
    /* JADX WARN: Code duplicated, block: B:192:0x049c  */
    /* JADX WARN: Code duplicated, block: B:195:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:196:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:207:0x0501  */
    /* JADX WARN: Code duplicated, block: B:208:0x0508  */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:211:0x051a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0527 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x052b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x052d  */
    /* JADX WARN: Code duplicated, block: B:218:0x052f  */
    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0538  */
    /* JADX WARN: Code duplicated, block: B:223:0x053c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x0540 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x0542  */
    /* JADX WARN: Code duplicated, block: B:228:0x054b  */
    /* JADX WARN: Code duplicated, block: B:230:0x054e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:232:0x0551  */
    /* JADX WARN: Code duplicated, block: B:234:0x0557  */
    /* JADX WARN: Code duplicated, block: B:235:0x0559  */
    /* JADX WARN: Code duplicated, block: B:237:0x055f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:239:0x0562 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:241:0x0565  */
    /* JADX WARN: Code duplicated, block: B:243:0x056e  */
    /* JADX WARN: Code duplicated, block: B:249:0x058c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x058e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0594  */
    /* JADX WARN: Code duplicated, block: B:254:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:255:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:257:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:258:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:261:0x05df  */
    /* JADX WARN: Code duplicated, block: B:262:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:265:0x05f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:267:0x05f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:271:0x0601  */
    /* JADX WARN: Code duplicated, block: B:273:0x060a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:274:0x060b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0616  */
    /* JADX WARN: Code duplicated, block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0122  */
    /* JADX WARN: Code duplicated, block: B:48:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:58:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0210  */
    /* JADX WARN: Code duplicated, block: B:92:0x022f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d  */
    /* JADX WARN: Code duplicated, block: B:99:0x024f  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x02ea, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x036b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:160:0x03cc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x0476, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:204:0x04e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:254:0x05a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0191, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x0210, please report this as an issue */
    public final int b(JSONObject jSONObject) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        long j;
        String str;
        long j2;
        Context context;
        SharedPreferences sharedPreferences2;
        boolean z2;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4;
        SharedPreferences sharedPreferences3;
        boolean z4;
        boolean z5;
        e eVar3;
        SharedPreferences sharedPreferences4;
        String str2;
        Context context2;
        SharedPreferences sharedPreferences5;
        boolean z6;
        String str3;
        String str4;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar5;
        boolean z7;
        SharedPreferences sharedPreferences6;
        boolean z8;
        boolean z9;
        e eVar5;
        SharedPreferences sharedPreferences7;
        boolean z10;
        String string;
        boolean z11;
        String string2;
        long j3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        Context context3;
        SharedPreferences sharedPreferences8;
        boolean z12;
        e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar6;
        boolean z13;
        e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar7;
        String string3;
        boolean z14;
        Context context4;
        SharedPreferences sharedPreferences9;
        boolean z15;
        e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        boolean z16;
        SharedPreferences sharedPreferences10;
        boolean z17;
        e eVar9;
        SharedPreferences sharedPreferences11;
        boolean z18;
        boolean z19;
        e eVar10;
        e eVar11;
        e eVar12;
        e eVar13;
        e eVar14;
        e eVar15;
        SharedPreferences sharedPreferences12;
        String strX = new g(this.a).x();
        if (com.onetrust.otpublishers.headless.Internal.d.v(strX)) {
            return -1;
        }
        JSONObject jSONObject2 = new JSONObject(strX);
        Context context5 = this.a;
        SharedPreferences sharedPreferences13 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z20 = h.a;
        if (z20) {
            if (a0.a(Boolean.FALSE, (z20 ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences13, string4);
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context5, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context5, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences13, sharedPreferences13.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
        }
        SharedPreferences sharedPreferences14 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z21 = h.a;
        if (z21) {
            if (a0.a(Boolean.FALSE, (z21 ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", "");
                hVar2 = hVar;
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences14, string5);
            }
            if (!h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar2;
            } else {
                sharedPreferences = sharedPreferences13;
            }
            j = -1;
            if (sharedPreferences.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS")) {
                if (!h.a && z) {
                    sharedPreferences12 = aVar;
                } else if (z) {
                    sharedPreferences12 = hVar2;
                } else {
                    sharedPreferences12 = sharedPreferences13;
                }
                j = sharedPreferences12.getLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", -1L);
            }
            if (jSONObject2.has("ShowAlertNotice")) {
                str = "ShowBanner";
                if (jSONObject2.getBoolean("ShowAlertNotice")) {
                    j2 = j;
                    OTLogger.a("ShowBanner", 4, "Geolocation Status: Show Banner is enabled for current geolocation rule.");
                    if (a(jSONObject2)) {
                        return 102;
                    }
                    context = this.a;
                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z2 = h.a;
                    if (z2) {
                        if (z2) {
                            eVar15 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar15 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string6);
                            hVar3 = null;
                            z3 = true;
                        }
                        hVar4 = hVar3;
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z4 = h.a;
                        if (z4) {
                            if (z4) {
                                eVar14 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar14 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                z5 = z3;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string7);
                            }
                            if (!h.a && z5) {
                                sharedPreferences4 = aVar2;
                            } else if (z5) {
                                sharedPreferences4 = hVar4;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                                new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                                return 103;
                            }
                            str2 = str;
                            if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a) && com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                                OTLogger.a(str2, 4, "Enabled auto re-consent because the last given consent has been expired for IAB tcstring.");
                                return 104;
                            }
                            context2 = this.a;
                            sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z6 = h.a;
                            if (z6) {
                                if (z6) {
                                    eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string8 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    str4 = "activeprofileId = ";
                                    str3 = "0";
                                    OTLogger.a("OTCMP", 3, str4 + string8);
                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string8);
                                    hVar5 = null;
                                } else {
                                    str3 = "0";
                                    str4 = "activeprofileId = ";
                                    if (h.a) {
                                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar3 = null;
                                    } else {
                                        sharedPreferences5 = sharedPreferences5;
                                        aVar3 = null;
                                        hVar5 = null;
                                        z7 = false;
                                    }
                                }
                                z7 = true;
                            } else {
                                str3 = "0";
                                str4 = "activeprofileId = ";
                                if (h.a) {
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    z7 = true;
                                } else {
                                    sharedPreferences5 = sharedPreferences5;
                                    aVar3 = null;
                                    hVar5 = null;
                                    z7 = false;
                                }
                            }
                            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6 = aVar3;
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z8 = h.a;
                            if (z8) {
                                if (z8) {
                                    eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string9 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    z9 = z7;
                                    OTLogger.a("OTCMP", 3, str4 + string9);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string9);
                                }
                                if (!h.a && z9) {
                                    sharedPreferences7 = aVar6;
                                } else if (z9) {
                                    sharedPreferences7 = hVar5;
                                } else {
                                    sharedPreferences7 = sharedPreferences5;
                                }
                                z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                                if (!z10) {
                                    OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                                    new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                    OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                                }
                                string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                    z11 = false;
                                } else {
                                    z11 = Boolean.parseBoolean(string);
                                }
                                x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                                if (z11) {
                                    return -1;
                                }
                                string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    j3 = 0;
                                } else {
                                    j3 = Long.parseLong(string2);
                                }
                                if (j3 == 0) {
                                    aVar4 = null;
                                    if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a) && j.d(this.a)) {
                                        OTLogger.a(str2, 4, "IAB region: Showing UI as user has not given consent in IAB region previously");
                                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION;
                                    }
                                    context3 = this.a;
                                    sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    z12 = h.a;
                                    if (z12) {
                                        if (z12) {
                                            eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string10 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, str4 + string10);
                                            hVar6 = null;
                                            z13 = true;
                                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string10);
                                        } else {
                                            if (h.a) {
                                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                z13 = true;
                                            } else {
                                                hVar6 = null;
                                                z13 = false;
                                            }
                                        }
                                    } else {
                                        if (h.a) {
                                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            z13 = true;
                                        } else {
                                            hVar6 = null;
                                            z13 = false;
                                        }
                                    }
                                    if (!h.a && z13) {
                                        sharedPreferences8 = aVar4;
                                    } else if (z13) {
                                        sharedPreferences8 = hVar6;
                                    }
                                    if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                        return -1;
                                    }
                                    OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                                }
                                hVar7 = null;
                                string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                    z14 = false;
                                } else {
                                    z14 = Boolean.parseBoolean(string3);
                                }
                                if (z14) {
                                    return 101;
                                }
                                context4 = this.a;
                                sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                                z15 = h.a;
                                if (z15) {
                                    if (z15) {
                                        eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string11 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string11);
                                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string11);
                                    } else {
                                        if (h.a) {
                                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            aVar5 = null;
                                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        } else {
                                            aVar5 = null;
                                            z16 = false;
                                        }
                                    }
                                    z16 = true;
                                } else {
                                    if (h.a) {
                                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar5 = null;
                                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z16 = true;
                                    } else {
                                        aVar5 = null;
                                        z16 = false;
                                    }
                                }
                                sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                z17 = h.a;
                                if (z17) {
                                    if (z17) {
                                        eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string12 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string12);
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string12);
                                    } else {
                                        if (h.a) {
                                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        }
                                    }
                                } else {
                                    if (h.a) {
                                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                                if (!h.a && z16) {
                                    sharedPreferences11 = aVar5;
                                } else if (z16) {
                                    sharedPreferences11 = hVar7;
                                } else {
                                    sharedPreferences11 = sharedPreferences9;
                                }
                                if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    if (!h.a && z16) {
                                        sharedPreferences9 = aVar5;
                                    } else if (z16) {
                                        sharedPreferences9 = hVar7;
                                    }
                                    z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z18 = false;
                                }
                                if (z18) {
                                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                                }
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                    z19 = true;
                                } else {
                                    z19 = Boolean.parseBoolean(string);
                                }
                                if (z19) {
                                    return 101;
                                }
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                            }
                            hVar5 = hVar5;
                            z9 = z7;
                            if (h.a) {
                                eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                            if (!h.a) {
                                if (z9) {
                                    sharedPreferences7 = hVar5;
                                } else {
                                    sharedPreferences7 = sharedPreferences5;
                                }
                            } else if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                            z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                            if (!z10) {
                                OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                                new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                            }
                            string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z11 = false;
                            } else {
                                z11 = Boolean.parseBoolean(string);
                            }
                            x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                            if (z11) {
                                return -1;
                            }
                            string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                j3 = 0;
                            } else {
                                j3 = Long.parseLong(string2);
                            }
                            if (j3 == 0) {
                                aVar4 = null;
                                if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                                }
                                context3 = this.a;
                                sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z12 = h.a;
                                if (z12) {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                } else {
                                    if (z12) {
                                        eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string13 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string13);
                                        hVar6 = null;
                                        z13 = true;
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string13);
                                    } else {
                                        if (h.a) {
                                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            z13 = true;
                                        } else {
                                            hVar6 = null;
                                            z13 = false;
                                        }
                                    }
                                }
                                if (!h.a) {
                                    if (z13) {
                                        sharedPreferences8 = hVar6;
                                    }
                                } else if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                                if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                    return -1;
                                }
                                OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                            }
                            hVar7 = null;
                            string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                z14 = false;
                            } else {
                                z14 = Boolean.parseBoolean(string3);
                            }
                            if (z14) {
                                return 101;
                            }
                            context4 = this.a;
                            sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z15 = h.a;
                            if (z15) {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z16 = true;
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            } else {
                                if (z15) {
                                    eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string14 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string14);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string14);
                                } else {
                                    if (h.a) {
                                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar5 = null;
                                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    } else {
                                        aVar5 = null;
                                        z16 = false;
                                    }
                                }
                                z16 = true;
                            }
                            sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z17 = h.a;
                            if (z17) {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            } else {
                                if (z17) {
                                    eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string15);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string15);
                                } else {
                                    if (h.a) {
                                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences11 = hVar7;
                                } else {
                                    sharedPreferences11 = sharedPreferences9;
                                }
                            } else if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                            if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                if (!h.a) {
                                    if (z16) {
                                        sharedPreferences9 = hVar7;
                                    }
                                } else if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                                z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z19 = true;
                            } else {
                                z19 = Boolean.parseBoolean(string);
                            }
                            if (z19) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                            }
                            return 101;
                        }
                        sharedPreferences2 = sharedPreferences2;
                        z5 = z3;
                        if (h.a) {
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!h.a) {
                            if (z5) {
                                sharedPreferences4 = hVar4;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                        } else if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                            return 103;
                        }
                        str2 = str;
                        if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                        }
                        context2 = this.a;
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z6 = h.a;
                        if (z6) {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                z7 = true;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        } else {
                            if (z6) {
                                eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string16 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                str4 = "activeprofileId = ";
                                str3 = "0";
                                OTLogger.a("OTCMP", 3, str4 + string16);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string16);
                                hVar5 = null;
                            } else {
                                str3 = "0";
                                str4 = "activeprofileId = ";
                                if (h.a) {
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    sharedPreferences5 = sharedPreferences5;
                                    aVar3 = null;
                                    hVar5 = null;
                                    z7 = false;
                                }
                            }
                            z7 = true;
                        }
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar7 = aVar3;
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z8 = h.a;
                        if (z8) {
                            if (z8) {
                                eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                z9 = z7;
                                OTLogger.a("OTCMP", 3, str4 + string17);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string17);
                            }
                            if (!h.a) {
                                if (z9) {
                                    sharedPreferences7 = hVar5;
                                } else {
                                    sharedPreferences7 = sharedPreferences5;
                                }
                            } else if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                            z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                            if (!z10) {
                                OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                                new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                            }
                            string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z11 = false;
                            } else {
                                z11 = Boolean.parseBoolean(string);
                            }
                            x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                            if (z11) {
                                return -1;
                            }
                            string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                j3 = 0;
                            } else {
                                j3 = Long.parseLong(string2);
                            }
                            if (j3 == 0) {
                                aVar4 = null;
                                if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                                }
                                context3 = this.a;
                                sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z12 = h.a;
                                if (z12) {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                } else {
                                    if (z12) {
                                        eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string18 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string18);
                                        hVar6 = null;
                                        z13 = true;
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string18);
                                    } else {
                                        if (h.a) {
                                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            z13 = true;
                                        } else {
                                            hVar6 = null;
                                            z13 = false;
                                        }
                                    }
                                }
                                if (!h.a) {
                                    if (z13) {
                                        sharedPreferences8 = hVar6;
                                    }
                                } else if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                                if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                    return -1;
                                }
                                OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                            }
                            hVar7 = null;
                            string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                z14 = false;
                            } else {
                                z14 = Boolean.parseBoolean(string3);
                            }
                            if (z14) {
                                return 101;
                            }
                            context4 = this.a;
                            sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z15 = h.a;
                            if (z15) {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z16 = true;
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            } else {
                                if (z15) {
                                    eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string19 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string19);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string19);
                                } else {
                                    if (h.a) {
                                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar5 = null;
                                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    } else {
                                        aVar5 = null;
                                        z16 = false;
                                    }
                                }
                                z16 = true;
                            }
                            sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z17 = h.a;
                            if (z17) {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            } else {
                                if (z17) {
                                    eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string110 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string110);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string110);
                                } else {
                                    if (h.a) {
                                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences11 = hVar7;
                                } else {
                                    sharedPreferences11 = sharedPreferences9;
                                }
                            } else if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                            if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                if (!h.a) {
                                    if (z16) {
                                        sharedPreferences9 = hVar7;
                                    }
                                } else if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                                z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z19 = true;
                            } else {
                                z19 = Boolean.parseBoolean(string);
                            }
                            if (z19) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                            }
                            return 101;
                        }
                        hVar5 = hVar5;
                        z9 = z7;
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string111 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string111);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string111);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string112 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string112);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string112);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string113 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string113);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string113);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    str = "ShowBanner";
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        hVar3 = null;
                        z3 = false;
                    }
                    aVar2 = null;
                    hVar4 = hVar3;
                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z4 = h.a;
                    if (z4) {
                        if (z4) {
                            eVar14 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar14 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string20 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            z5 = z3;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string20);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string20);
                        }
                        if (!h.a) {
                            if (z5) {
                                sharedPreferences4 = hVar4;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                        } else if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                            return 103;
                        }
                        str2 = str;
                        if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                        }
                        context2 = this.a;
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z6 = h.a;
                        if (z6) {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                z7 = true;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        } else {
                            if (z6) {
                                eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string114 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                str4 = "activeprofileId = ";
                                str3 = "0";
                                OTLogger.a("OTCMP", 3, str4 + string114);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string114);
                                hVar5 = null;
                            } else {
                                str3 = "0";
                                str4 = "activeprofileId = ";
                                if (h.a) {
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    sharedPreferences5 = sharedPreferences5;
                                    aVar3 = null;
                                    hVar5 = null;
                                    z7 = false;
                                }
                            }
                            z7 = true;
                        }
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar8 = aVar3;
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z8 = h.a;
                        if (z8) {
                            if (z8) {
                                eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string115 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                z9 = z7;
                                OTLogger.a("OTCMP", 3, str4 + string115);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string115);
                            }
                            if (!h.a) {
                                if (z9) {
                                    sharedPreferences7 = hVar5;
                                } else {
                                    sharedPreferences7 = sharedPreferences5;
                                }
                            } else if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                            z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                            if (!z10) {
                                OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                                new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                            }
                            string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z11 = false;
                            } else {
                                z11 = Boolean.parseBoolean(string);
                            }
                            x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                            if (z11) {
                                return -1;
                            }
                            string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                j3 = 0;
                            } else {
                                j3 = Long.parseLong(string2);
                            }
                            if (j3 == 0) {
                                aVar4 = null;
                                if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                                }
                                context3 = this.a;
                                sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z12 = h.a;
                                if (z12) {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                } else {
                                    if (z12) {
                                        eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string116 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string116);
                                        hVar6 = null;
                                        z13 = true;
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string116);
                                    } else {
                                        if (h.a) {
                                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            z13 = true;
                                        } else {
                                            hVar6 = null;
                                            z13 = false;
                                        }
                                    }
                                }
                                if (!h.a) {
                                    if (z13) {
                                        sharedPreferences8 = hVar6;
                                    }
                                } else if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                                if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                    return -1;
                                }
                                OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                            }
                            hVar7 = null;
                            string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                z14 = false;
                            } else {
                                z14 = Boolean.parseBoolean(string3);
                            }
                            if (z14) {
                                return 101;
                            }
                            context4 = this.a;
                            sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z15 = h.a;
                            if (z15) {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z16 = true;
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            } else {
                                if (z15) {
                                    eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string117 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string117);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string117);
                                } else {
                                    if (h.a) {
                                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar5 = null;
                                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    } else {
                                        aVar5 = null;
                                        z16 = false;
                                    }
                                }
                                z16 = true;
                            }
                            sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z17 = h.a;
                            if (z17) {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            } else {
                                if (z17) {
                                    eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string118 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string118);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string118);
                                } else {
                                    if (h.a) {
                                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences11 = hVar7;
                                } else {
                                    sharedPreferences11 = sharedPreferences9;
                                }
                            } else if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                            if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                if (!h.a) {
                                    if (z16) {
                                        sharedPreferences9 = hVar7;
                                    }
                                } else if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                                z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z19 = true;
                            } else {
                                z19 = Boolean.parseBoolean(string);
                            }
                            if (z19) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                            }
                            return 101;
                        }
                        hVar5 = hVar5;
                        z9 = z7;
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string119 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string119);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string119);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1110);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string1110);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1111 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1111);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1111);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    sharedPreferences2 = sharedPreferences2;
                    z5 = z3;
                    if (h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!h.a) {
                        if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                    } else if (z5) {
                        sharedPreferences4 = hVar4;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                        return 103;
                    }
                    str2 = str;
                    if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                    }
                    context2 = this.a;
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z6 = h.a;
                    if (z6) {
                        str3 = "0";
                        str4 = "activeprofileId = ";
                        if (h.a) {
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            z7 = true;
                        } else {
                            sharedPreferences5 = sharedPreferences5;
                            aVar3 = null;
                            hVar5 = null;
                            z7 = false;
                        }
                    } else {
                        if (z6) {
                            eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1112 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str4 = "activeprofileId = ";
                            str3 = "0";
                            OTLogger.a("OTCMP", 3, str4 + string1112);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string1112);
                            hVar5 = null;
                        } else {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        }
                        z7 = true;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar9 = aVar3;
                    sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z8 = h.a;
                    if (z8) {
                        if (z8) {
                            eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1113 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                            z9 = z7;
                            OTLogger.a("OTCMP", 3, str4 + string1113);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1113);
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string1114 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string1114);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string1114);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1115 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1115);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string1115);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1116 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1116);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1116);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    hVar5 = hVar5;
                    z9 = z7;
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!h.a) {
                        if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    } else {
                        sharedPreferences7 = sharedPreferences5;
                    }
                    z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                    if (!z10) {
                        OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                    }
                    string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z11 = false;
                    } else {
                        z11 = Boolean.parseBoolean(string);
                    }
                    x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                    if (z11) {
                        return -1;
                    }
                    string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        j3 = 0;
                    } else {
                        j3 = Long.parseLong(string2);
                    }
                    if (j3 == 0) {
                        aVar4 = null;
                        if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                        }
                        context3 = this.a;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z12 = h.a;
                        if (z12) {
                            if (h.a) {
                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z13 = true;
                            } else {
                                hVar6 = null;
                                z13 = false;
                            }
                        } else {
                            if (z12) {
                                eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1117 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1117);
                                hVar6 = null;
                                z13 = true;
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string1117);
                            } else {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            }
                        }
                        if (!h.a) {
                            if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                        } else if (z13) {
                            sharedPreferences8 = hVar6;
                        }
                        if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                            return -1;
                        }
                        OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                    }
                    hVar7 = null;
                    string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        z14 = false;
                    } else {
                        z14 = Boolean.parseBoolean(string3);
                    }
                    if (z14) {
                        return 101;
                    }
                    context4 = this.a;
                    sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z15 = h.a;
                    if (z15) {
                        if (h.a) {
                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar5 = null;
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z16 = true;
                        } else {
                            aVar5 = null;
                            z16 = false;
                        }
                    } else {
                        if (z15) {
                            eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1118 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1118);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string1118);
                        } else {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        }
                        z16 = true;
                    }
                    sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z17 = h.a;
                    if (z17) {
                        if (h.a) {
                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z17) {
                            eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1119 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1119);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1119);
                        } else {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (!h.a) {
                        if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                    } else if (z16) {
                        sharedPreferences11 = hVar7;
                    } else {
                        sharedPreferences11 = sharedPreferences9;
                    }
                    if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                        } else if (z16) {
                            sharedPreferences9 = hVar7;
                        }
                        z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z19 = true;
                    } else {
                        z19 = Boolean.parseBoolean(string);
                    }
                    if (z19) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                    }
                    return 101;
                }
                OTLogger.a("ShowBanner", 4, "Geolocation Status: Show Banner is disabled for current geolocation rule.");
            }
            com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.optJSONArray("Groups"), jSONObject, j, this.a);
            return -1;
        }
        aVar = aVar;
        hVar2 = hVar;
        if (a0.a(Boolean.FALSE, (h.a ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences14, sharedPreferences14.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        if (!h.a) {
            if (z) {
                sharedPreferences = hVar2;
            } else {
                sharedPreferences = sharedPreferences13;
            }
        } else if (z) {
            sharedPreferences = hVar2;
        } else {
            sharedPreferences = sharedPreferences13;
        }
        j = -1;
        if (sharedPreferences.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS")) {
            if (!h.a) {
                if (z) {
                    sharedPreferences12 = hVar2;
                } else {
                    sharedPreferences12 = sharedPreferences13;
                }
            } else if (z) {
                sharedPreferences12 = hVar2;
            } else {
                sharedPreferences12 = sharedPreferences13;
            }
            j = sharedPreferences12.getLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", -1L);
        }
        if (jSONObject2.has("ShowAlertNotice")) {
            str = "ShowBanner";
            if (jSONObject2.getBoolean("ShowAlertNotice")) {
                j2 = j;
                OTLogger.a("ShowBanner", 4, "Geolocation Status: Show Banner is enabled for current geolocation rule.");
                if (a(jSONObject2)) {
                    return 102;
                }
                context = this.a;
                sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z2 = h.a;
                if (z2) {
                    if (z2) {
                        eVar15 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar15 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar15.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string21 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string21);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string21);
                        hVar3 = null;
                        z3 = true;
                    }
                    hVar4 = hVar3;
                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z4 = h.a;
                    if (z4) {
                        if (z4) {
                            eVar14 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar14 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string22 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            z5 = z3;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string22);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string22);
                        }
                        if (!h.a) {
                            if (z5) {
                                sharedPreferences4 = hVar4;
                            } else {
                                sharedPreferences4 = sharedPreferences2;
                            }
                        } else if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                            return 103;
                        }
                        str2 = str;
                        if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                        }
                        context2 = this.a;
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z6 = h.a;
                        if (z6) {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                z7 = true;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        } else {
                            if (z6) {
                                eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string11110 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                str4 = "activeprofileId = ";
                                str3 = "0";
                                OTLogger.a("OTCMP", 3, str4 + string11110);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string11110);
                                hVar5 = null;
                            } else {
                                str3 = "0";
                                str4 = "activeprofileId = ";
                                if (h.a) {
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    sharedPreferences5 = sharedPreferences5;
                                    aVar3 = null;
                                    hVar5 = null;
                                    z7 = false;
                                }
                            }
                            z7 = true;
                        }
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar10 = aVar3;
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z8 = h.a;
                        if (z8) {
                            if (z8) {
                                eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string11111 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                z9 = z7;
                                OTLogger.a("OTCMP", 3, str4 + string11111);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string11111);
                            }
                            if (!h.a) {
                                if (z9) {
                                    sharedPreferences7 = hVar5;
                                } else {
                                    sharedPreferences7 = sharedPreferences5;
                                }
                            } else if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                            z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                            if (!z10) {
                                OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                                new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                            }
                            string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z11 = false;
                            } else {
                                z11 = Boolean.parseBoolean(string);
                            }
                            x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                            if (z11) {
                                return -1;
                            }
                            string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                j3 = 0;
                            } else {
                                j3 = Long.parseLong(string2);
                            }
                            if (j3 == 0) {
                                aVar4 = null;
                                if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                                }
                                context3 = this.a;
                                sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z12 = h.a;
                                if (z12) {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                } else {
                                    if (z12) {
                                        eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string11112 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, str4 + string11112);
                                        hVar6 = null;
                                        z13 = true;
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string11112);
                                    } else {
                                        if (h.a) {
                                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            z13 = true;
                                        } else {
                                            hVar6 = null;
                                            z13 = false;
                                        }
                                    }
                                }
                                if (!h.a) {
                                    if (z13) {
                                        sharedPreferences8 = hVar6;
                                    }
                                } else if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                                if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                    return -1;
                                }
                                OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                            }
                            hVar7 = null;
                            string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                                z14 = false;
                            } else {
                                z14 = Boolean.parseBoolean(string3);
                            }
                            if (z14) {
                                return 101;
                            }
                            context4 = this.a;
                            sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                            z15 = h.a;
                            if (z15) {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z16 = true;
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            } else {
                                if (z15) {
                                    eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11113 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string11113);
                                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string11113);
                                } else {
                                    if (h.a) {
                                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar5 = null;
                                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    } else {
                                        aVar5 = null;
                                        z16 = false;
                                    }
                                }
                                z16 = true;
                            }
                            sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                            z17 = h.a;
                            if (z17) {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            } else {
                                if (z17) {
                                    eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11114 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string11114);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string11114);
                                } else {
                                    if (h.a) {
                                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences11 = hVar7;
                                } else {
                                    sharedPreferences11 = sharedPreferences9;
                                }
                            } else if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                            if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                if (!h.a) {
                                    if (z16) {
                                        sharedPreferences9 = hVar7;
                                    }
                                } else if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                                z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                z19 = true;
                            } else {
                                z19 = Boolean.parseBoolean(string);
                            }
                            if (z19) {
                                return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                            }
                            return 101;
                        }
                        hVar5 = hVar5;
                        z9 = z7;
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11115 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string11115);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string11115);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string11116 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string11116);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string11116);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string11117 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string11117);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string11117);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    sharedPreferences2 = sharedPreferences2;
                    z5 = z3;
                    if (h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!h.a) {
                        if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                    } else if (z5) {
                        sharedPreferences4 = hVar4;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                        return 103;
                    }
                    str2 = str;
                    if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                    }
                    context2 = this.a;
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z6 = h.a;
                    if (z6) {
                        str3 = "0";
                        str4 = "activeprofileId = ";
                        if (h.a) {
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            z7 = true;
                        } else {
                            sharedPreferences5 = sharedPreferences5;
                            aVar3 = null;
                            hVar5 = null;
                            z7 = false;
                        }
                    } else {
                        if (z6) {
                            eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11118 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str4 = "activeprofileId = ";
                            str3 = "0";
                            OTLogger.a("OTCMP", 3, str4 + string11118);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string11118);
                            hVar5 = null;
                        } else {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        }
                        z7 = true;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar11 = aVar3;
                    sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z8 = h.a;
                    if (z8) {
                        if (z8) {
                            eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11119 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                            z9 = z7;
                            OTLogger.a("OTCMP", 3, str4 + string11119);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string11119);
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string111110 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string111110);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string111110);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111111 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string111111);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string111111);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111112 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string111112);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string111112);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    hVar5 = hVar5;
                    z9 = z7;
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!h.a) {
                        if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    } else {
                        sharedPreferences7 = sharedPreferences5;
                    }
                    z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                    if (!z10) {
                        OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                    }
                    string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z11 = false;
                    } else {
                        z11 = Boolean.parseBoolean(string);
                    }
                    x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                    if (z11) {
                        return -1;
                    }
                    string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        j3 = 0;
                    } else {
                        j3 = Long.parseLong(string2);
                    }
                    if (j3 == 0) {
                        aVar4 = null;
                        if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                        }
                        context3 = this.a;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z12 = h.a;
                        if (z12) {
                            if (h.a) {
                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z13 = true;
                            } else {
                                hVar6 = null;
                                z13 = false;
                            }
                        } else {
                            if (z12) {
                                eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111113 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string111113);
                                hVar6 = null;
                                z13 = true;
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string111113);
                            } else {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            }
                        }
                        if (!h.a) {
                            if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                        } else if (z13) {
                            sharedPreferences8 = hVar6;
                        }
                        if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                            return -1;
                        }
                        OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                    }
                    hVar7 = null;
                    string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        z14 = false;
                    } else {
                        z14 = Boolean.parseBoolean(string3);
                    }
                    if (z14) {
                        return 101;
                    }
                    context4 = this.a;
                    sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z15 = h.a;
                    if (z15) {
                        if (h.a) {
                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar5 = null;
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z16 = true;
                        } else {
                            aVar5 = null;
                            z16 = false;
                        }
                    } else {
                        if (z15) {
                            eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111114 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string111114);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string111114);
                        } else {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        }
                        z16 = true;
                    }
                    sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z17 = h.a;
                    if (z17) {
                        if (h.a) {
                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z17) {
                            eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111115 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string111115);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string111115);
                        } else {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (!h.a) {
                        if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                    } else if (z16) {
                        sharedPreferences11 = hVar7;
                    } else {
                        sharedPreferences11 = sharedPreferences9;
                    }
                    if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                        } else if (z16) {
                            sharedPreferences9 = hVar7;
                        }
                        z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z19 = true;
                    } else {
                        z19 = Boolean.parseBoolean(string);
                    }
                    if (z19) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                    }
                    return 101;
                }
                str = "ShowBanner";
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    hVar3 = null;
                    z3 = false;
                }
                aVar2 = null;
                hVar4 = hVar3;
                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z4 = h.a;
                if (z4) {
                    if (z4) {
                        eVar14 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar14 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar14.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string23 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        z5 = z3;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string23);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string23);
                    }
                    if (!h.a) {
                        if (z5) {
                            sharedPreferences4 = hVar4;
                        } else {
                            sharedPreferences4 = sharedPreferences2;
                        }
                    } else if (z5) {
                        sharedPreferences4 = hVar4;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                        return 103;
                    }
                    str2 = str;
                    if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                    }
                    context2 = this.a;
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z6 = h.a;
                    if (z6) {
                        str3 = "0";
                        str4 = "activeprofileId = ";
                        if (h.a) {
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            z7 = true;
                        } else {
                            sharedPreferences5 = sharedPreferences5;
                            aVar3 = null;
                            hVar5 = null;
                            z7 = false;
                        }
                    } else {
                        if (z6) {
                            eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111116 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            str4 = "activeprofileId = ";
                            str3 = "0";
                            OTLogger.a("OTCMP", 3, str4 + string111116);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string111116);
                            hVar5 = null;
                        } else {
                            str3 = "0";
                            str4 = "activeprofileId = ";
                            if (h.a) {
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                sharedPreferences5 = sharedPreferences5;
                                aVar3 = null;
                                hVar5 = null;
                                z7 = false;
                            }
                        }
                        z7 = true;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar12 = aVar3;
                    sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z8 = h.a;
                    if (z8) {
                        if (z8) {
                            eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string111117 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                            z9 = z7;
                            OTLogger.a("OTCMP", 3, str4 + string111117);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string111117);
                        }
                        if (!h.a) {
                            if (z9) {
                                sharedPreferences7 = hVar5;
                            } else {
                                sharedPreferences7 = sharedPreferences5;
                            }
                        } else if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                        z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                        if (!z10) {
                            OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                            new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                            OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                        }
                        string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z11 = false;
                        } else {
                            z11 = Boolean.parseBoolean(string);
                        }
                        x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                        if (z11) {
                            return -1;
                        }
                        string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            j3 = 0;
                        } else {
                            j3 = Long.parseLong(string2);
                        }
                        if (j3 == 0) {
                            aVar4 = null;
                            if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                            }
                            context3 = this.a;
                            sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z12 = h.a;
                            if (z12) {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            } else {
                                if (z12) {
                                    eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string111118 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, str4 + string111118);
                                    hVar6 = null;
                                    z13 = true;
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string111118);
                                } else {
                                    if (h.a) {
                                        eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z13 = true;
                                    } else {
                                        hVar6 = null;
                                        z13 = false;
                                    }
                                }
                            }
                            if (!h.a) {
                                if (z13) {
                                    sharedPreferences8 = hVar6;
                                }
                            } else if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                            if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                                return -1;
                            }
                            OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                        }
                        hVar7 = null;
                        string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                            z14 = false;
                        } else {
                            z14 = Boolean.parseBoolean(string3);
                        }
                        if (z14) {
                            return 101;
                        }
                        context4 = this.a;
                        sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z15 = h.a;
                        if (z15) {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z16 = true;
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        } else {
                            if (z15) {
                                eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111119 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string111119);
                                aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string111119);
                            } else {
                                if (h.a) {
                                    eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar5 = null;
                                    hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                } else {
                                    aVar5 = null;
                                    z16 = false;
                                }
                            }
                            z16 = true;
                        }
                        sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z17 = h.a;
                        if (z17) {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        } else {
                            if (z17) {
                                eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1111110 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1111110);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1111110);
                            } else {
                                if (h.a) {
                                    eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        }
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences11 = hVar7;
                            } else {
                                sharedPreferences11 = sharedPreferences9;
                            }
                        } else if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                        if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            if (!h.a) {
                                if (z16) {
                                    sharedPreferences9 = hVar7;
                                }
                            } else if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                            z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            z19 = true;
                        } else {
                            z19 = Boolean.parseBoolean(string);
                        }
                        if (z19) {
                            return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                        }
                        return 101;
                    }
                    hVar5 = hVar5;
                    z9 = z7;
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!h.a) {
                        if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    } else {
                        sharedPreferences7 = sharedPreferences5;
                    }
                    z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                    if (!z10) {
                        OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                    }
                    string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z11 = false;
                    } else {
                        z11 = Boolean.parseBoolean(string);
                    }
                    x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                    if (z11) {
                        return -1;
                    }
                    string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        j3 = 0;
                    } else {
                        j3 = Long.parseLong(string2);
                    }
                    if (j3 == 0) {
                        aVar4 = null;
                        if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                        }
                        context3 = this.a;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z12 = h.a;
                        if (z12) {
                            if (h.a) {
                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z13 = true;
                            } else {
                                hVar6 = null;
                                z13 = false;
                            }
                        } else {
                            if (z12) {
                                eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1111111 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1111111);
                                hVar6 = null;
                                z13 = true;
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string1111111);
                            } else {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            }
                        }
                        if (!h.a) {
                            if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                        } else if (z13) {
                            sharedPreferences8 = hVar6;
                        }
                        if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                            return -1;
                        }
                        OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                    }
                    hVar7 = null;
                    string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        z14 = false;
                    } else {
                        z14 = Boolean.parseBoolean(string3);
                    }
                    if (z14) {
                        return 101;
                    }
                    context4 = this.a;
                    sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z15 = h.a;
                    if (z15) {
                        if (h.a) {
                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar5 = null;
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z16 = true;
                        } else {
                            aVar5 = null;
                            z16 = false;
                        }
                    } else {
                        if (z15) {
                            eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1111112 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1111112);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string1111112);
                        } else {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        }
                        z16 = true;
                    }
                    sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z17 = h.a;
                    if (z17) {
                        if (h.a) {
                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z17) {
                            eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1111113 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1111113);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1111113);
                        } else {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (!h.a) {
                        if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                    } else if (z16) {
                        sharedPreferences11 = hVar7;
                    } else {
                        sharedPreferences11 = sharedPreferences9;
                    }
                    if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                        } else if (z16) {
                            sharedPreferences9 = hVar7;
                        }
                        z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z19 = true;
                    } else {
                        z19 = Boolean.parseBoolean(string);
                    }
                    if (z19) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                    }
                    return 101;
                }
                sharedPreferences2 = sharedPreferences2;
                z5 = z3;
                if (h.a) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!h.a) {
                    if (z5) {
                        sharedPreferences4 = hVar4;
                    } else {
                        sharedPreferences4 = sharedPreferences2;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar4;
                } else {
                    sharedPreferences4 = sharedPreferences2;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.m(sharedPreferences4.getString("OTT_LAST_GIVEN_CONSENT", "0"), jSONObject)) {
                    new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                    OTLogger.a(str, 4, "Enabled auto re-consent because the last given consent has been expired.");
                    return 103;
                }
                str2 = str;
                if (!com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.getJSONArray("Groups"), jSONObject, j2, this.a)) {
                }
                context2 = this.a;
                sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z6 = h.a;
                if (z6) {
                    str3 = "0";
                    str4 = "activeprofileId = ";
                    if (h.a) {
                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar3 = null;
                        z7 = true;
                    } else {
                        sharedPreferences5 = sharedPreferences5;
                        aVar3 = null;
                        hVar5 = null;
                        z7 = false;
                    }
                } else {
                    if (z6) {
                        eVar13 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar13 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar13.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string1111114 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        str4 = "activeprofileId = ";
                        str3 = "0";
                        OTLogger.a("OTCMP", 3, str4 + string1111114);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string1111114);
                        hVar5 = null;
                    } else {
                        str3 = "0";
                        str4 = "activeprofileId = ";
                        if (h.a) {
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                        } else {
                            sharedPreferences5 = sharedPreferences5;
                            aVar3 = null;
                            hVar5 = null;
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar13 = aVar3;
                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z8 = h.a;
                if (z8) {
                    if (z8) {
                        eVar12 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar12 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string1111115 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                        z9 = z7;
                        OTLogger.a("OTCMP", 3, str4 + string1111115);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1111115);
                    }
                    if (!h.a) {
                        if (z9) {
                            sharedPreferences7 = hVar5;
                        } else {
                            sharedPreferences7 = sharedPreferences5;
                        }
                    } else if (z9) {
                        sharedPreferences7 = hVar5;
                    } else {
                        sharedPreferences7 = sharedPreferences5;
                    }
                    z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                    if (!z10) {
                        OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                        new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                        OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                    }
                    string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z11 = false;
                    } else {
                        z11 = Boolean.parseBoolean(string);
                    }
                    x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                    if (z11) {
                        return -1;
                    }
                    string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        j3 = 0;
                    } else {
                        j3 = Long.parseLong(string2);
                    }
                    if (j3 == 0) {
                        aVar4 = null;
                        if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                        }
                        context3 = this.a;
                        sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z12 = h.a;
                        if (z12) {
                            if (h.a) {
                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z13 = true;
                            } else {
                                hVar6 = null;
                                z13 = false;
                            }
                        } else {
                            if (z12) {
                                eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1111116 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str4 + string1111116);
                                hVar6 = null;
                                z13 = true;
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string1111116);
                            } else {
                                if (h.a) {
                                    eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z13 = true;
                                } else {
                                    hVar6 = null;
                                    z13 = false;
                                }
                            }
                        }
                        if (!h.a) {
                            if (z13) {
                                sharedPreferences8 = hVar6;
                            }
                        } else if (z13) {
                            sharedPreferences8 = hVar6;
                        }
                        if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                            return -1;
                        }
                        OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                    }
                    hVar7 = null;
                    string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                        z14 = false;
                    } else {
                        z14 = Boolean.parseBoolean(string3);
                    }
                    if (z14) {
                        return 101;
                    }
                    context4 = this.a;
                    sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z15 = h.a;
                    if (z15) {
                        if (h.a) {
                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar5 = null;
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z16 = true;
                        } else {
                            aVar5 = null;
                            z16 = false;
                        }
                    } else {
                        if (z15) {
                            eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1111117 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1111117);
                            aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string1111117);
                        } else {
                            if (h.a) {
                                eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar5 = null;
                                hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            } else {
                                aVar5 = null;
                                z16 = false;
                            }
                        }
                        z16 = true;
                    }
                    sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z17 = h.a;
                    if (z17) {
                        if (h.a) {
                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z17) {
                            eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1111118 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1111118);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string1111118);
                        } else {
                            if (h.a) {
                                eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    if (!h.a) {
                        if (z16) {
                            sharedPreferences11 = hVar7;
                        } else {
                            sharedPreferences11 = sharedPreferences9;
                        }
                    } else if (z16) {
                        sharedPreferences11 = hVar7;
                    } else {
                        sharedPreferences11 = sharedPreferences9;
                    }
                    if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        if (!h.a) {
                            if (z16) {
                                sharedPreferences9 = hVar7;
                            }
                        } else if (z16) {
                            sharedPreferences9 = hVar7;
                        }
                        z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        z19 = true;
                    } else {
                        z19 = Boolean.parseBoolean(string);
                    }
                    if (z19) {
                        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                    }
                    return 101;
                }
                hVar5 = hVar5;
                z9 = z7;
                if (h.a) {
                    eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!h.a) {
                    if (z9) {
                        sharedPreferences7 = hVar5;
                    } else {
                        sharedPreferences7 = sharedPreferences5;
                    }
                } else if (z9) {
                    sharedPreferences7 = hVar5;
                } else {
                    sharedPreferences7 = sharedPreferences5;
                }
                z10 = sharedPreferences7.getBoolean("isServiceSpecific", true);
                if (!z10) {
                    OTLogger.a(str2, 4, "Saved isServiceSpecific = " + z10);
                    new f0(this.a).l(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                    OTLogger.a(str2, 5, "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid");
                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
                }
                string = this.b.getString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    z11 = false;
                } else {
                    z11 = Boolean.parseBoolean(string);
                }
                x.a("Saved allPurposesUpdatedAfterSync = ", z11, 4, str2);
                if (z11) {
                    return -1;
                }
                string2 = this.b.getString("OTT_LAST_GIVEN_CONSENT", str3);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    j3 = 0;
                } else {
                    j3 = Long.parseLong(string2);
                }
                if (j3 == 0) {
                    aVar4 = null;
                    if (!com.onetrust.otpublishers.headless.Internal.d.C(this.a)) {
                    }
                    context3 = this.a;
                    sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z12 = h.a;
                    if (z12) {
                        if (h.a) {
                            eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z13 = true;
                        } else {
                            hVar6 = null;
                            z13 = false;
                        }
                    } else {
                        if (z12) {
                            eVar7 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1111119 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str4 + string1111119);
                            hVar6 = null;
                            z13 = true;
                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences8, string1111119);
                        } else {
                            if (h.a) {
                                eVar6 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z13 = true;
                            } else {
                                hVar6 = null;
                                z13 = false;
                            }
                        }
                    }
                    if (!h.a) {
                        if (z13) {
                            sharedPreferences8 = hVar6;
                        }
                    } else if (z13) {
                        sharedPreferences8 = hVar6;
                    }
                    if (sharedPreferences8.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                        return -1;
                    }
                    OTLogger.a(str2, 4, "Showing UI as change in group configuration detected");
                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                }
                hVar7 = null;
                string3 = this.b.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                    z14 = false;
                } else {
                    z14 = Boolean.parseBoolean(string3);
                }
                if (z14) {
                    return 101;
                }
                context4 = this.a;
                sharedPreferences9 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z15 = h.a;
                if (z15) {
                    if (h.a) {
                        eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar5 = null;
                        hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z16 = true;
                    } else {
                        aVar5 = null;
                        z16 = false;
                    }
                } else {
                    if (z15) {
                        eVar11 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar11 = new e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11111110 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string11111110);
                        aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences9, string11111110);
                    } else {
                        if (h.a) {
                            eVar8 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar5 = null;
                            hVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            aVar5 = null;
                            z16 = false;
                        }
                    }
                    z16 = true;
                }
                sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z17 = h.a;
                if (z17) {
                    if (h.a) {
                        eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                } else {
                    if (z17) {
                        eVar10 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar10 = new e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11111111 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str4 + string11111111);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string11111111);
                    } else {
                        if (h.a) {
                            eVar9 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                }
                if (!h.a) {
                    if (z16) {
                        sharedPreferences11 = hVar7;
                    } else {
                        sharedPreferences11 = sharedPreferences9;
                    }
                } else if (z16) {
                    sharedPreferences11 = hVar7;
                } else {
                    sharedPreferences11 = sharedPreferences9;
                }
                if (sharedPreferences11.contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                    if (!h.a) {
                        if (z16) {
                            sharedPreferences9 = hVar7;
                        }
                    } else if (z16) {
                        sharedPreferences9 = hVar7;
                    }
                    z18 = sharedPreferences9.getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                } else {
                    z18 = false;
                }
                if (z18) {
                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    z19 = true;
                } else {
                    z19 = Boolean.parseBoolean(string);
                }
                if (z19) {
                    return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED;
                }
                return 101;
            }
            OTLogger.a("ShowBanner", 4, "Geolocation Status: Show Banner is disabled for current geolocation rule.");
        }
        com.onetrust.otpublishers.headless.Internal.d.n(jSONObject2.optJSONArray("Groups"), jSONObject, j, this.a);
        return -1;
    }
}
