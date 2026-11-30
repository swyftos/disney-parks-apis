package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class F {
    public final SharedPreferences a;
    public final Context b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g c;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e d;

    public F(Context context) {
        this.b = context;
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        this.d = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:109:0x0301  */
    /* JADX WARN: Code duplicated, block: B:112:0x0316  */
    /* JADX WARN: Code duplicated, block: B:134:0x03c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:136:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0407  */
    /* JADX WARN: Code duplicated, block: B:144:0x040e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0420  */
    /* JADX WARN: Code duplicated, block: B:150:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x043a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0440  */
    /* JADX WARN: Code duplicated, block: B:155:0x0451  */
    /* JADX WARN: Code duplicated, block: B:156:0x046d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0471  */
    /* JADX WARN: Code duplicated, block: B:159:0x0478  */
    /* JADX WARN: Code duplicated, block: B:162:0x048a  */
    /* JADX WARN: Code duplicated, block: B:165:0x049b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x049d  */
    /* JADX WARN: Code duplicated, block: B:167:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:173:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:175:0x04da  */
    /* JADX WARN: Code duplicated, block: B:176:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:180:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:183:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:186:0x050f  */
    /* JADX WARN: Code duplicated, block: B:190:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x0530 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0532  */
    /* JADX WARN: Code duplicated, block: B:194:0x0535  */
    /* JADX WARN: Code duplicated, block: B:196:0x0547  */
    /* JADX WARN: Code duplicated, block: B:199:0x055b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0582  */
    /* JADX WARN: Code duplicated, block: B:203:0x058f  */
    /* JADX WARN: Code duplicated, block: B:206:0x059d  */
    /* JADX WARN: Code duplicated, block: B:208:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:209:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:212:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:213:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:214:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:217:0x05db  */
    /* JADX WARN: Code duplicated, block: B:219:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:220:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:223:0x0602  */
    /* JADX WARN: Code duplicated, block: B:224:0x0614  */
    /* JADX WARN: Code duplicated, block: B:225:0x0617  */
    /* JADX WARN: Code duplicated, block: B:227:0x0620  */
    /* JADX WARN: Code duplicated, block: B:228:0x062b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0657  */
    /* JADX WARN: Code duplicated, block: B:233:0x0667  */
    /* JADX WARN: Code duplicated, block: B:236:0x0676  */
    /* JADX WARN: Code duplicated, block: B:238:0x0693  */
    /* JADX WARN: Code duplicated, block: B:240:0x069d  */
    /* JADX WARN: Code duplicated, block: B:243:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:246:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:249:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:251:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:254:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:255:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:259:0x06f5 A[Catch: JSONException -> 0x0716, TryCatch #0 {JSONException -> 0x0716, blocks: (B:257:0x06ed, B:259:0x06f5, B:260:0x0700, B:262:0x0708), top: B:311:0x06ed }] */
    /* JADX WARN: Code duplicated, block: B:262:0x0708 A[Catch: JSONException -> 0x0716, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0716, blocks: (B:257:0x06ed, B:259:0x06f5, B:260:0x0700, B:262:0x0708), top: B:311:0x06ed }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0738  */
    /* JADX WARN: Code duplicated, block: B:270:0x074f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x0751  */
    /* JADX WARN: Code duplicated, block: B:272:0x075b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0774  */
    /* JADX WARN: Code duplicated, block: B:276:0x0795  */
    /* JADX WARN: Code duplicated, block: B:279:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:280:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:283:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:285:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:288:0x07d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:290:0x07d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:296:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:298:0x080a  */
    /* JADX WARN: Code duplicated, block: B:299:0x0821  */
    /* JADX WARN: Code duplicated, block: B:317:0x069a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x012c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0134  */
    /* JADX WARN: Code duplicated, block: B:42:0x0147  */
    /* JADX WARN: Code duplicated, block: B:45:0x0160  */
    /* JADX WARN: Code duplicated, block: B:47:0x016f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173  */
    /* JADX WARN: Code duplicated, block: B:51:0x017c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0182  */
    /* JADX WARN: Code duplicated, block: B:55:0x0193  */
    /* JADX WARN: Code duplicated, block: B:58:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d4 A[Catch: JSONException -> 0x01da, TRY_LEAVE, TryCatch #1 {JSONException -> 0x01da, blocks: (B:60:0x01b8, B:67:0x01c8, B:69:0x01d4), top: B:313:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x0205  */
    /* JADX WARN: Code duplicated, block: B:79:0x020c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0211  */
    /* JADX WARN: Code duplicated, block: B:83:0x0230  */
    /* JADX WARN: Code duplicated, block: B:86:0x027c  */
    /* JADX WARN: Code duplicated, block: B:89:0x028b  */
    /* JADX WARN: Code duplicated, block: B:92:0x029a  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02cb  */
    public final void a() {
        boolean z;
        String string;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        boolean z3;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        boolean zOptBoolean;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean z4;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z5;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String string2;
        String str35;
        String string3;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String strH;
        JSONObject jSONObject2;
        Context context;
        SharedPreferences sharedPreferences2;
        boolean z6;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        int i2;
        String strValueOf;
        String str55;
        JSONObject jSONObject6;
        String string4;
        JSONObject jSONObject7;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        boolean z8;
        SharedPreferences sharedPreferences3;
        boolean z9;
        boolean z10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        SharedPreferences sharedPreferences4;
        boolean z11;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        SharedPreferences sharedPreferences5;
        boolean z12;
        int i4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        SharedPreferences sharedPreferences6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strD3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        JSONObject jSONObjectOptJSONObject2;
        SharedPreferences sharedPreferences7;
        String string5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strD4;
        F f = this;
        String str56 = "";
        String string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
            string6 = "";
        }
        String str57 = "gac value: ";
        String str58 = "IABTCStringParser";
        OTLogger.a("IABTCStringParser", 3, "gac value: " + string6);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
            return;
        }
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObjectK = f.c.k();
        if (jSONObjectK.has("fetch")) {
            JSONObject jSONObject9 = jSONObjectK.getJSONObject("fetch");
            if (jSONObject9.has("syncGroups")) {
                jSONObject8 = jSONObject9.getJSONObject("syncGroups");
            }
        }
        OTLogger.a("IABTCStringParser", 3, "gac value:1 " + jSONObject8);
        if (jSONObject8.has(string6)) {
            JSONObject jSONObject10 = jSONObject8.getJSONObject(string6);
            if (jSONObject10.has("tcStringV2Decoded")) {
                JSONObject jSONObject11 = jSONObject10.getJSONObject("tcStringV2Decoded");
                SharedPreferences.Editor editorEdit = f.a.edit();
                Context context2 = f.b;
                SharedPreferences sharedPreferences8 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z13 = com.onetrust.otpublishers.headless.cmp.g.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4 = null;
                try {
                    try {
                        if (z13) {
                            if (C0158h.a(Boolean.FALSE, (z13 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences8, string7);
                                hVar = null;
                            }
                            z2 = true;
                            hVar2 = hVar;
                            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                            z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z3) {
                                if (z3) {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    sharedPreferences8 = sharedPreferences8;
                                    StringBuilder sbA = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strD4 = dVar4.d(string8);
                                    if (strD4 == null) {
                                        strD4 = dVar4.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, t.a(sbA, strD4, context2, 0));
                                } else {
                                    i = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                                    sharedPreferences7 = aVar;
                                } else if (z2) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences8;
                                }
                                string5 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                    jSONObject = new JSONObject();
                                } else {
                                    jSONObject = new JSONObject(string5);
                                }
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                    zOptBoolean = false;
                                } else {
                                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                        zOptBoolean = false;
                                    } else {
                                        zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                                    }
                                }
                                if (zOptBoolean) {
                                    str2 = OTGppKeys.IAB_GPP_CMPSDKID;
                                    str3 = OTGppKeys.IAB_GPP_CMPSDKVERSION;
                                    str4 = OTGppKeys.IAB_GPP_POLICYVERSION;
                                    str5 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                    str6 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                    str7 = OTGppKeys.IAB_GPP_GDPRAPPLIES;
                                    str8 = OTGppKeys.IAB_GPP_PURPOSEONETREATMENT;
                                    str9 = OTGppKeys.IAB_GPP_PURPOSECONSENTS;
                                    str10 = OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS;
                                    str11 = OTGppKeys.IAB_GPP_PUBLISHERCC;
                                    str12 = OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS;
                                    str13 = OTGppKeys.IAB_GPP_VENDORCONSENTS;
                                    str14 = OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS;
                                    str15 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
                                } else {
                                    str2 = OTIABTCFKeys.IABTCF_CMPSDKID;
                                    str3 = OTIABTCFKeys.IABTCF_CMPSDKVERSION;
                                    str4 = OTIABTCFKeys.IABTCF_POLICYVERSION;
                                    str5 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                                    str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                                    str7 = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
                                    str8 = OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT;
                                    str9 = OTIABTCFKeys.IABTCF_PURPOSECONSENTS;
                                    str10 = OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS;
                                    str11 = OTIABTCFKeys.IABTCF_PUBLISHERCC;
                                    str12 = OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS;
                                    str13 = OTIABTCFKeys.IABTCF_VENDORCONSENTS;
                                    str14 = OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS;
                                    str15 = OTIABTCFKeys.IABTCF_TCSTRING;
                                }
                                str16 = str5;
                                z4 = zOptBoolean;
                                str17 = str7;
                                str18 = str6;
                                str19 = str8;
                                str20 = str9;
                                str21 = str10;
                                str22 = str12;
                                str23 = str13;
                                str24 = str14;
                                str25 = str11;
                                if (jSONObject11.has("cmpId")) {
                                    editorEdit.putInt(str2, jSONObject11.getInt("cmpId"));
                                }
                                if (jSONObject11.has("cmpVersion")) {
                                    editorEdit.putInt(str3, jSONObject11.getInt("cmpVersion"));
                                }
                                if (jSONObject11.has("tcfPolicyVersion")) {
                                    editorEdit.putInt(str4, jSONObject11.getInt("tcfPolicyVersion"));
                                }
                                z5 = f.c.a.b().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                                C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
                                if (z5) {
                                    if (jSONObject11.has("useNonStandardStacks")) {
                                        editorEdit.putInt(str18, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                                    }
                                } else if (jSONObject11.has("useNonStandardStacks")) {
                                    editorEdit.putInt(str16, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                                }
                                if (jSONObject11.has("gdprApplies")) {
                                    editorEdit.putInt(str17, jSONObject11.getBoolean("gdprApplies") ? 1 : 0);
                                }
                                if (jSONObject11.has("purposeOneTreatment")) {
                                    editorEdit.putInt(str19, jSONObject11.getBoolean("purposeOneTreatment") ? 1 : 0);
                                }
                                if (jSONObject11.has("publisherCC")) {
                                    editorEdit.putString(str25, jSONObject11.getString("publisherCC"));
                                }
                                String string9 = f.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                                if (jSONObject11.has("tcString") || jSONObject11.optString("tcString", "").equals(string9)) {
                                    str26 = str;
                                    str27 = "activeprofileId = ";
                                    str28 = "OT_ACTIVE_PROFILE_ID";
                                    str29 = "OT_ENABLE_MULTI_PROFILE";
                                    str30 = "OTT_DEFAULT_USER";
                                    str31 = "IABTCStringParser";
                                    str32 = "OTCMP";
                                } else {
                                    OTLogger.a("IABTCStringParser", 3, "TC string in device and consent profile do not match, updated value");
                                    Context context3 = f.b;
                                    str26 = str;
                                    SharedPreferences sharedPreferences9 = context3.getSharedPreferences(str26, 0);
                                    boolean z14 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z14) {
                                        if (z14) {
                                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            str30 = "OTT_DEFAULT_USER";
                                        } else {
                                            str30 = "OTT_DEFAULT_USER";
                                            eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                        }
                                        str29 = "OT_ENABLE_MULTI_PROFILE";
                                        if (C0158h.a(Boolean.FALSE, eVar10.b(), str29)) {
                                            str28 = "OT_ACTIVE_PROFILE_ID";
                                            String string10 = sharedPreferences9.getString(str28, "");
                                            str27 = "activeprofileId = ";
                                            str31 = "IABTCStringParser";
                                            str32 = "OTCMP";
                                            OTLogger.a(str32, 3, str27 + string10);
                                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences9, string10);
                                            hVar3 = null;
                                        }
                                        z8 = true;
                                        sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str30), 0);
                                        z9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z9) {
                                            if (z9) {
                                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar9.b(), str29)) {
                                                String string11 = sharedPreferences3.getString(str28, "");
                                                z10 = z8;
                                                OTLogger.a(str32, 3, str27 + string11);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences3, string11);
                                            }
                                            sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                            z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z11) {
                                                if (z11) {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar8.b(), str29)) {
                                                    String string12 = sharedPreferences4.getString(str28, "");
                                                    OTLogger.a(str32, 3, str27 + string12);
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string12);
                                                    i3 = 0;
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        i3 = 0;
                                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        i3 = 0;
                                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                                    }
                                                }
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                                }
                                            }
                                            sharedPreferences5 = context3.getSharedPreferences(str26, i3);
                                            z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z12) {
                                                if (z12) {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i3);
                                                } else {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i3);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str29)) {
                                                    String string13 = sharedPreferences5.getString(str28, "");
                                                    StringBuilder sbA2 = C0152b.a(str27, string13, 3, str32, "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                                    strD3 = dVar3.d(string13);
                                                    if (strD3 == null) {
                                                        strD3 = dVar3.d();
                                                    }
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA2, strD3, context3, 0));
                                                } else {
                                                    i4 = 0;
                                                }
                                                boolean z15 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                                if (!com.onetrust.otpublishers.headless.cmp.g.a && z10) {
                                                    sharedPreferences6 = aVar3;
                                                } else if (z10) {
                                                    sharedPreferences6 = hVar3;
                                                } else {
                                                    sharedPreferences6 = sharedPreferences9;
                                                }
                                                sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                            } else {
                                                i4 = i3;
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i4);
                                            } else {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i4);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar6.b(), str29)) {
                                                String string14 = sharedPreferences5.getString(str28, "");
                                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                                strD2 = dVar2.d(string14);
                                                if (strD2 == null) {
                                                    strD2 = dVar2.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb, strD2, context3, 0));
                                            }
                                            boolean z16 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z10) {
                                                    sharedPreferences6 = hVar3;
                                                } else {
                                                    sharedPreferences6 = sharedPreferences9;
                                                }
                                            } else if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                            sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                        } else {
                                            hVar3 = hVar3;
                                        }
                                        z10 = z8;
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar4.b(), str29)) {
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences3, sharedPreferences3.getString(str28, ""));
                                        }
                                        sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                        z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z11) {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                            }
                                        } else {
                                            if (z11) {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str29)) {
                                                String string15 = sharedPreferences4.getString(str28, "");
                                                OTLogger.a(str32, 3, str27 + string15);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string15);
                                                i3 = 0;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                                }
                                            }
                                        }
                                        sharedPreferences5 = context3.getSharedPreferences(str26, i3);
                                        z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z12) {
                                            if (z12) {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i3);
                                            } else {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i3);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str29)) {
                                                String string16 = sharedPreferences5.getString(str28, "");
                                                StringBuilder sbA3 = C0152b.a(str27, string16, 3, str32, "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                                strD3 = dVar3.d(string16);
                                                if (strD3 == null) {
                                                    strD3 = dVar3.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA3, strD3, context3, 0));
                                            } else {
                                                i4 = 0;
                                            }
                                            boolean z17 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z10) {
                                                    sharedPreferences6 = hVar3;
                                                } else {
                                                    sharedPreferences6 = sharedPreferences9;
                                                }
                                            } else if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                            sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                        } else {
                                            i4 = i3;
                                        }
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i4);
                                        } else {
                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i4);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar6.b(), str29)) {
                                            String string17 = sharedPreferences5.getString(str28, "");
                                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                            strD2 = dVar2.d(string17);
                                            if (strD2 == null) {
                                                strD2 = dVar2.d();
                                            }
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb2, strD2, context3, 0));
                                        }
                                        boolean z18 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                        } else if (z10) {
                                            sharedPreferences6 = hVar3;
                                        } else {
                                            sharedPreferences6 = sharedPreferences9;
                                        }
                                        sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                    } else {
                                        str29 = "OT_ENABLE_MULTI_PROFILE";
                                        str30 = "OTT_DEFAULT_USER";
                                    }
                                    str31 = "IABTCStringParser";
                                    str32 = "OTCMP";
                                    str27 = "activeprofileId = ";
                                    str28 = "OT_ACTIVE_PROFILE_ID";
                                    if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0)).b(), str29)) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences9, sharedPreferences9.getString(str28, ""));
                                        aVar3 = null;
                                        z8 = true;
                                    } else {
                                        hVar3 = null;
                                        aVar3 = null;
                                        z8 = false;
                                    }
                                    sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str30), 0);
                                    z9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z9) {
                                        if (z9) {
                                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar9.b(), str29)) {
                                            String string18 = sharedPreferences3.getString(str28, "");
                                            z10 = z8;
                                            OTLogger.a(str32, 3, str27 + string18);
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences3, string18);
                                        }
                                        sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                        z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z11) {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                            }
                                        } else {
                                            if (z11) {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str29)) {
                                                String string19 = sharedPreferences4.getString(str28, "");
                                                OTLogger.a(str32, 3, str27 + string19);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string19);
                                                i3 = 0;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                                }
                                            }
                                        }
                                        sharedPreferences5 = context3.getSharedPreferences(str26, i3);
                                        z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z12) {
                                            if (z12) {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i3);
                                            } else {
                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i3);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str29)) {
                                                String string110 = sharedPreferences5.getString(str28, "");
                                                StringBuilder sbA4 = C0152b.a(str27, string110, 3, str32, "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                                strD3 = dVar3.d(string110);
                                                if (strD3 == null) {
                                                    strD3 = dVar3.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA4, strD3, context3, 0));
                                            } else {
                                                i4 = 0;
                                            }
                                            boolean z19 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z10) {
                                                    sharedPreferences6 = hVar3;
                                                } else {
                                                    sharedPreferences6 = sharedPreferences9;
                                                }
                                            } else if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                            sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                        } else {
                                            i4 = i3;
                                        }
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i4);
                                        } else {
                                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i4);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar6.b(), str29)) {
                                            String string111 = sharedPreferences5.getString(str28, "");
                                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                            strD2 = dVar2.d(string111);
                                            if (strD2 == null) {
                                                strD2 = dVar2.d();
                                            }
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb3, strD2, context3, 0));
                                        }
                                        boolean z110 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                        } else if (z10) {
                                            sharedPreferences6 = hVar3;
                                        } else {
                                            sharedPreferences6 = sharedPreferences9;
                                        }
                                        sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                    } else {
                                        hVar3 = hVar3;
                                    }
                                    z10 = z8;
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), str29)) {
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences3, sharedPreferences3.getString(str28, ""));
                                    }
                                    sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                                    z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z11) {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            i3 = 0;
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            i3 = 0;
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                        }
                                    } else {
                                        if (z11) {
                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar8.b(), str29)) {
                                            String string112 = sharedPreferences4.getString(str28, "");
                                            OTLogger.a(str32, 3, str27 + string112);
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string112);
                                            i3 = 0;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                i3 = 0;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar5.b(), str29)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString(str28, ""));
                                            }
                                        }
                                    }
                                    sharedPreferences5 = context3.getSharedPreferences(str26, i3);
                                    z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z12) {
                                        if (z12) {
                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i3);
                                        } else {
                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i3);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar7.b(), str29)) {
                                            String string113 = sharedPreferences5.getString(str28, "");
                                            StringBuilder sbA5 = C0152b.a(str27, string113, 3, str32, "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                            strD3 = dVar3.d(string113);
                                            if (strD3 == null) {
                                                strD3 = dVar3.d();
                                            }
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sbA5, strD3, context3, 0));
                                        } else {
                                            i4 = 0;
                                        }
                                        boolean z111 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z10) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences9;
                                            }
                                        } else if (z10) {
                                            sharedPreferences6 = hVar3;
                                        } else {
                                            sharedPreferences6 = sharedPreferences9;
                                        }
                                        sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                    } else {
                                        i4 = i3;
                                    }
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i4);
                                    } else {
                                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, str30, i4);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar6.b(), str29)) {
                                        String string114 = sharedPreferences5.getString(str28, "");
                                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                                        strD2 = dVar2.d(string114);
                                        if (strD2 == null) {
                                            strD2 = dVar2.d();
                                        }
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, t.a(sb4, strD2, context3, 0));
                                    }
                                    boolean z112 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    OTLogger.a("ContentValues", 3, "saveSyncNotificationShowFlag: true");
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z10) {
                                            sharedPreferences6 = hVar3;
                                        } else {
                                            sharedPreferences6 = sharedPreferences9;
                                        }
                                    } else if (z10) {
                                        sharedPreferences6 = hVar3;
                                    } else {
                                        sharedPreferences6 = sharedPreferences9;
                                    }
                                    sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                                }
                                if (jSONObject11.has("tcString")) {
                                    editorEdit.putString(str15, jSONObject11.getString("tcString"));
                                }
                                f = this;
                                f.d.b().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", false).apply();
                                if (jSONObject11.has("specialFeatureOptins")) {
                                    String string20 = jSONObject11.getString("specialFeatureOptins");
                                    editorEdit.putString(str22, string20);
                                    str33 = string20;
                                } else {
                                    str33 = null;
                                }
                                if (jSONObject11.has("purpose")) {
                                    jSONObject7 = jSONObject11.getJSONObject("purpose");
                                    if (jSONObject7.has("consents")) {
                                        string2 = jSONObject7.getString("consents");
                                        editorEdit.putString(str20, string2);
                                    } else {
                                        string2 = null;
                                    }
                                    if (jSONObject7.has("legitimateInterests")) {
                                        String string21 = jSONObject7.getString("legitimateInterests");
                                        editorEdit.putString(str21, string21);
                                        str34 = string21;
                                    } else {
                                        str34 = null;
                                    }
                                } else {
                                    str32 = str32;
                                    str34 = null;
                                    string2 = null;
                                }
                                if (jSONObject11.has("vendor")) {
                                    jSONObject6 = jSONObject11.getJSONObject("vendor");
                                    if (jSONObject6.has("consents")) {
                                        string3 = jSONObject6.getString("consents");
                                        editorEdit.putString(str23, string3);
                                    } else {
                                        string3 = null;
                                    }
                                    if (jSONObject6.has("legitimateInterests")) {
                                        string4 = jSONObject6.getString("legitimateInterests");
                                        editorEdit.putString(str24, jSONObject6.getString("legitimateInterests"));
                                    } else {
                                        str35 = null;
                                    }
                                } else {
                                    str56 = "";
                                    str27 = str27;
                                    str35 = null;
                                    string3 = null;
                                }
                                if (z4) {
                                    str35 = string4;
                                    str36 = OTGppKeys.IAB_GPP_PUBLISHERCONSENT;
                                    str37 = OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS;
                                    str38 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                    str39 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                    str40 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                                } else {
                                    str35 = string4;
                                    str36 = OTIABTCFKeys.IABTCF_PUBLISHERCONSENT;
                                    str37 = OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS;
                                    str38 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                    str39 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                    str40 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                                }
                                str41 = str40;
                                str42 = str37;
                                str43 = str28;
                                str44 = str39;
                                str45 = str30;
                                str46 = str38;
                                str47 = str29;
                                str48 = str26;
                                if (jSONObject11.has("publisher")) {
                                    jSONObject3 = jSONObject11.getJSONObject("publisher");
                                    str49 = str33;
                                    if (jSONObject3.has("restrictions")) {
                                        jSONObject5 = jSONObject3.getJSONObject("restrictions");
                                        i2 = 1;
                                        while (i2 <= 11) {
                                            strValueOf = String.valueOf(i2);
                                            int i5 = i2;
                                            str55 = str41 + strValueOf;
                                            if (jSONObject5.has(strValueOf)) {
                                                editorEdit.putString(str55, jSONObject5.getString(strValueOf));
                                            }
                                            i2 = i5 + 1;
                                        }
                                    }
                                    if (jSONObject3.has("consents")) {
                                        editorEdit.putString(str36, jSONObject3.getString("consents"));
                                    }
                                    if (jSONObject3.has("legitimateInterests")) {
                                        editorEdit.putString(str42, jSONObject3.getString("legitimateInterests"));
                                    }
                                    if (jSONObject3.has("customPurpose")) {
                                        jSONObject4 = jSONObject3.getJSONObject("customPurpose");
                                        if (jSONObject4.has("consents")) {
                                            editorEdit.putString(str46, jSONObject4.getString("consents"));
                                        }
                                        if (jSONObject4.has("legitimateInterests")) {
                                            editorEdit.putString(str44, jSONObject4.getString("legitimateInterests"));
                                        }
                                    }
                                } else {
                                    str49 = str33;
                                    str34 = str34;
                                    string2 = string2;
                                }
                                editorEdit.apply();
                                if (jSONObject11.has("created")) {
                                    f.c.d(jSONObject11.getString("created"));
                                }
                                if (jSONObject11.has("lastUpdated")) {
                                    f.c.e(jSONObject11.getString("lastUpdated"));
                                }
                                str58 = str31;
                                f.a(string3, str35);
                                f.a(string2, str34, str49);
                                if (jSONObject11.has("isServiceSpecific")) {
                                    boolean z20 = jSONObject11.getBoolean("isServiceSpecific");
                                    C0155e.a("saving IsServiceSpecific value: ", z20, 3, str58);
                                    context = f.b;
                                    sharedPreferences2 = context.getSharedPreferences(str48, 0);
                                    z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z6) {
                                        if (z6) {
                                            str52 = ".OT_CMP_DEFAULT_USER";
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                            str51 = str45;
                                        } else {
                                            str52 = ".OT_CMP_DEFAULT_USER";
                                            str51 = str45;
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                        }
                                        str50 = str47;
                                        str53 = str43;
                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str50)) {
                                            String string22 = sharedPreferences2.getString(str53, str56);
                                            OTLogger.a(str32, 3, str27 + string22);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string22);
                                        }
                                        z7 = true;
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z7) {
                                            sharedPreferences2 = aVar2;
                                        } else if (z7) {
                                            sharedPreferences2 = hVar4;
                                        }
                                        sharedPreferences2.edit().putBoolean("isServiceSpecific", z20).apply();
                                    } else {
                                        str50 = str47;
                                        str51 = str45;
                                        str52 = ".OT_CMP_DEFAULT_USER";
                                        str53 = str43;
                                    }
                                    str54 = str56;
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                    } else {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar2.b(), str50)) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString(str53, str54));
                                        aVar2 = null;
                                        z7 = true;
                                    } else {
                                        aVar2 = null;
                                        z7 = false;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z7) {
                                            sharedPreferences2 = hVar4;
                                        }
                                    } else if (z7) {
                                        sharedPreferences2 = hVar4;
                                    }
                                    sharedPreferences2.edit().putBoolean("isServiceSpecific", z20).apply();
                                }
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(f.b).h();
                                if (com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    z = false;
                                } else {
                                    jSONObject2 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(f.b).a(jSONObject2)) {
                                        z = false;
                                        new C0163m(f.b).a(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                    } else {
                                        z = false;
                                    }
                                }
                            } else {
                                z2 = z2;
                                i = 0;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string23 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD = dVar.d(string23);
                                if (strD == null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, t.a(sb5, strD, context2, 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z2) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences8;
                                }
                            } else if (z2) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences8;
                            }
                            string5 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                jSONObject = new JSONObject(string5);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                    zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                                } else {
                                    zOptBoolean = false;
                                }
                            } else {
                                zOptBoolean = false;
                            }
                            if (zOptBoolean) {
                                str2 = OTGppKeys.IAB_GPP_CMPSDKID;
                                str3 = OTGppKeys.IAB_GPP_CMPSDKVERSION;
                                str4 = OTGppKeys.IAB_GPP_POLICYVERSION;
                                str5 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                str6 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                str7 = OTGppKeys.IAB_GPP_GDPRAPPLIES;
                                str8 = OTGppKeys.IAB_GPP_PURPOSEONETREATMENT;
                                str9 = OTGppKeys.IAB_GPP_PURPOSECONSENTS;
                                str10 = OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS;
                                str11 = OTGppKeys.IAB_GPP_PUBLISHERCC;
                                str12 = OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS;
                                str13 = OTGppKeys.IAB_GPP_VENDORCONSENTS;
                                str14 = OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS;
                                str15 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
                            } else {
                                str2 = OTIABTCFKeys.IABTCF_CMPSDKID;
                                str3 = OTIABTCFKeys.IABTCF_CMPSDKVERSION;
                                str4 = OTIABTCFKeys.IABTCF_POLICYVERSION;
                                str5 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                                str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                                str7 = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
                                str8 = OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT;
                                str9 = OTIABTCFKeys.IABTCF_PURPOSECONSENTS;
                                str10 = OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS;
                                str11 = OTIABTCFKeys.IABTCF_PUBLISHERCC;
                                str12 = OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS;
                                str13 = OTIABTCFKeys.IABTCF_VENDORCONSENTS;
                                str14 = OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS;
                                str15 = OTIABTCFKeys.IABTCF_TCSTRING;
                            }
                            str16 = str5;
                            z4 = zOptBoolean;
                            str17 = str7;
                            str18 = str6;
                            str19 = str8;
                            str20 = str9;
                            str21 = str10;
                            str22 = str12;
                            str23 = str13;
                            str24 = str14;
                            str25 = str11;
                            if (jSONObject11.has("cmpId")) {
                                editorEdit.putInt(str2, jSONObject11.getInt("cmpId"));
                            }
                            if (jSONObject11.has("cmpVersion")) {
                                editorEdit.putInt(str3, jSONObject11.getInt("cmpVersion"));
                            }
                            if (jSONObject11.has("tcfPolicyVersion")) {
                                editorEdit.putInt(str4, jSONObject11.getInt("tcfPolicyVersion"));
                            }
                            z5 = f.c.a.b().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                            C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
                            if (z5) {
                                if (jSONObject11.has("useNonStandardStacks")) {
                                    editorEdit.putInt(str18, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                                }
                            } else if (jSONObject11.has("useNonStandardStacks")) {
                                editorEdit.putInt(str16, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                            }
                            if (jSONObject11.has("gdprApplies")) {
                                editorEdit.putInt(str17, jSONObject11.getBoolean("gdprApplies") ? 1 : 0);
                            }
                            if (jSONObject11.has("purposeOneTreatment")) {
                                editorEdit.putInt(str19, jSONObject11.getBoolean("purposeOneTreatment") ? 1 : 0);
                            }
                            if (jSONObject11.has("publisherCC")) {
                                editorEdit.putString(str25, jSONObject11.getString("publisherCC"));
                            }
                            String string24 = f.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                            if (jSONObject11.has("tcString")) {
                                str26 = str;
                                str27 = "activeprofileId = ";
                                str28 = "OT_ACTIVE_PROFILE_ID";
                                str29 = "OT_ENABLE_MULTI_PROFILE";
                                str30 = "OTT_DEFAULT_USER";
                                str31 = "IABTCStringParser";
                                str32 = "OTCMP";
                            } else {
                                str26 = str;
                                str27 = "activeprofileId = ";
                                str28 = "OT_ACTIVE_PROFILE_ID";
                                str29 = "OT_ENABLE_MULTI_PROFILE";
                                str30 = "OTT_DEFAULT_USER";
                                str31 = "IABTCStringParser";
                                str32 = "OTCMP";
                            }
                            if (jSONObject11.has("tcString")) {
                                editorEdit.putString(str15, jSONObject11.getString("tcString"));
                            }
                            f = this;
                            f.d.b().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", false).apply();
                            if (jSONObject11.has("specialFeatureOptins")) {
                                String string25 = jSONObject11.getString("specialFeatureOptins");
                                editorEdit.putString(str22, string25);
                                str33 = string25;
                            } else {
                                str33 = null;
                            }
                            if (jSONObject11.has("purpose")) {
                                jSONObject7 = jSONObject11.getJSONObject("purpose");
                                if (jSONObject7.has("consents")) {
                                    string2 = jSONObject7.getString("consents");
                                    editorEdit.putString(str20, string2);
                                } else {
                                    string2 = null;
                                }
                                if (jSONObject7.has("legitimateInterests")) {
                                    String string26 = jSONObject7.getString("legitimateInterests");
                                    editorEdit.putString(str21, string26);
                                    str34 = string26;
                                } else {
                                    str34 = null;
                                }
                            } else {
                                str32 = str32;
                                str34 = null;
                                string2 = null;
                            }
                            if (jSONObject11.has("vendor")) {
                                jSONObject6 = jSONObject11.getJSONObject("vendor");
                                if (jSONObject6.has("consents")) {
                                    string3 = jSONObject6.getString("consents");
                                    editorEdit.putString(str23, string3);
                                } else {
                                    string3 = null;
                                }
                                if (jSONObject6.has("legitimateInterests")) {
                                    string4 = jSONObject6.getString("legitimateInterests");
                                    editorEdit.putString(str24, jSONObject6.getString("legitimateInterests"));
                                } else {
                                    str35 = null;
                                }
                            } else {
                                str56 = "";
                                str27 = str27;
                                str35 = null;
                                string3 = null;
                            }
                            if (z4) {
                                str35 = string4;
                                str36 = OTGppKeys.IAB_GPP_PUBLISHERCONSENT;
                                str37 = OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS;
                                str38 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                str39 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                str40 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                            } else {
                                str35 = string4;
                                str36 = OTIABTCFKeys.IABTCF_PUBLISHERCONSENT;
                                str37 = OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS;
                                str38 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                str39 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                str40 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                            }
                            str41 = str40;
                            str42 = str37;
                            str43 = str28;
                            str44 = str39;
                            str45 = str30;
                            str46 = str38;
                            str47 = str29;
                            str48 = str26;
                            if (jSONObject11.has("publisher")) {
                                jSONObject3 = jSONObject11.getJSONObject("publisher");
                                str49 = str33;
                                if (jSONObject3.has("restrictions")) {
                                    jSONObject5 = jSONObject3.getJSONObject("restrictions");
                                    i2 = 1;
                                    while (i2 <= 11) {
                                        strValueOf = String.valueOf(i2);
                                        int i6 = i2;
                                        str55 = str41 + strValueOf;
                                        if (jSONObject5.has(strValueOf)) {
                                            editorEdit.putString(str55, jSONObject5.getString(strValueOf));
                                        }
                                        i2 = i6 + 1;
                                    }
                                }
                                if (jSONObject3.has("consents")) {
                                    editorEdit.putString(str36, jSONObject3.getString("consents"));
                                }
                                if (jSONObject3.has("legitimateInterests")) {
                                    editorEdit.putString(str42, jSONObject3.getString("legitimateInterests"));
                                }
                                if (jSONObject3.has("customPurpose")) {
                                    jSONObject4 = jSONObject3.getJSONObject("customPurpose");
                                    if (jSONObject4.has("consents")) {
                                        editorEdit.putString(str46, jSONObject4.getString("consents"));
                                    }
                                    if (jSONObject4.has("legitimateInterests")) {
                                        editorEdit.putString(str44, jSONObject4.getString("legitimateInterests"));
                                    }
                                }
                            } else {
                                str49 = str33;
                                str34 = str34;
                                string2 = string2;
                            }
                            editorEdit.apply();
                            if (jSONObject11.has("created")) {
                                f.c.d(jSONObject11.getString("created"));
                            }
                            if (jSONObject11.has("lastUpdated")) {
                                f.c.e(jSONObject11.getString("lastUpdated"));
                            }
                            str58 = str31;
                            f.a(string3, str35);
                            f.a(string2, str34, str49);
                            if (jSONObject11.has("isServiceSpecific")) {
                                boolean z21 = jSONObject11.getBoolean("isServiceSpecific");
                                C0155e.a("saving IsServiceSpecific value: ", z21, 3, str58);
                                context = f.b;
                                sharedPreferences2 = context.getSharedPreferences(str48, 0);
                                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z6) {
                                    if (z6) {
                                        str52 = ".OT_CMP_DEFAULT_USER";
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                        str51 = str45;
                                    } else {
                                        str52 = ".OT_CMP_DEFAULT_USER";
                                        str51 = str45;
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                    }
                                    str50 = str47;
                                    str53 = str43;
                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str50)) {
                                        String string27 = sharedPreferences2.getString(str53, str56);
                                        OTLogger.a(str32, 3, str27 + string27);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string27);
                                    }
                                    z7 = true;
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z7) {
                                            sharedPreferences2 = hVar4;
                                        }
                                    } else if (z7) {
                                        sharedPreferences2 = hVar4;
                                    }
                                    sharedPreferences2.edit().putBoolean("isServiceSpecific", z21).apply();
                                } else {
                                    str50 = str47;
                                    str51 = str45;
                                    str52 = ".OT_CMP_DEFAULT_USER";
                                    str53 = str43;
                                }
                                str54 = str56;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar2.b(), str50)) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString(str53, str54));
                                    aVar2 = null;
                                    z7 = true;
                                } else {
                                    aVar2 = null;
                                    z7 = false;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z7) {
                                        sharedPreferences2 = hVar4;
                                    }
                                } else if (z7) {
                                    sharedPreferences2 = hVar4;
                                }
                                sharedPreferences2.edit().putBoolean("isServiceSpecific", z21).apply();
                            }
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(f.b).h();
                            if (com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                z = false;
                            } else {
                                jSONObject2 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(f.b).a(jSONObject2)) {
                                    z = false;
                                    new C0163m(f.b).a(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            jSONObject10 = jSONObject10;
                            str57 = "gac value: ";
                        }
                        if (z3) {
                            if (z3) {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string28 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                sharedPreferences8 = sharedPreferences8;
                                StringBuilder sbA6 = C0152b.a("activeprofileId = ", string28, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strD4 = dVar4.d(string28);
                                if (strD4 == null) {
                                    strD4 = dVar4.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, t.a(sbA6, strD4, context2, 0));
                            } else {
                                i = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z2) {
                                    sharedPreferences7 = hVar2;
                                } else {
                                    sharedPreferences7 = sharedPreferences8;
                                }
                            } else if (z2) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences8;
                            }
                            string5 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                jSONObject = new JSONObject(string5);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                    zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                                } else {
                                    zOptBoolean = false;
                                }
                            } else {
                                zOptBoolean = false;
                            }
                            if (zOptBoolean) {
                                str2 = OTGppKeys.IAB_GPP_CMPSDKID;
                                str3 = OTGppKeys.IAB_GPP_CMPSDKVERSION;
                                str4 = OTGppKeys.IAB_GPP_POLICYVERSION;
                                str5 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                str6 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                str7 = OTGppKeys.IAB_GPP_GDPRAPPLIES;
                                str8 = OTGppKeys.IAB_GPP_PURPOSEONETREATMENT;
                                str9 = OTGppKeys.IAB_GPP_PURPOSECONSENTS;
                                str10 = OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS;
                                str11 = OTGppKeys.IAB_GPP_PUBLISHERCC;
                                str12 = OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS;
                                str13 = OTGppKeys.IAB_GPP_VENDORCONSENTS;
                                str14 = OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS;
                                str15 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
                            } else {
                                str2 = OTIABTCFKeys.IABTCF_CMPSDKID;
                                str3 = OTIABTCFKeys.IABTCF_CMPSDKVERSION;
                                str4 = OTIABTCFKeys.IABTCF_POLICYVERSION;
                                str5 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                                str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                                str7 = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
                                str8 = OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT;
                                str9 = OTIABTCFKeys.IABTCF_PURPOSECONSENTS;
                                str10 = OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS;
                                str11 = OTIABTCFKeys.IABTCF_PUBLISHERCC;
                                str12 = OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS;
                                str13 = OTIABTCFKeys.IABTCF_VENDORCONSENTS;
                                str14 = OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS;
                                str15 = OTIABTCFKeys.IABTCF_TCSTRING;
                            }
                            str16 = str5;
                            z4 = zOptBoolean;
                            str17 = str7;
                            str18 = str6;
                            str19 = str8;
                            str20 = str9;
                            str21 = str10;
                            str22 = str12;
                            str23 = str13;
                            str24 = str14;
                            str25 = str11;
                            if (jSONObject11.has("cmpId")) {
                                editorEdit.putInt(str2, jSONObject11.getInt("cmpId"));
                            }
                            if (jSONObject11.has("cmpVersion")) {
                                editorEdit.putInt(str3, jSONObject11.getInt("cmpVersion"));
                            }
                            if (jSONObject11.has("tcfPolicyVersion")) {
                                editorEdit.putInt(str4, jSONObject11.getInt("tcfPolicyVersion"));
                            }
                            z5 = f.c.a.b().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                            C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
                            if (z5) {
                                if (jSONObject11.has("useNonStandardStacks")) {
                                    editorEdit.putInt(str18, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                                }
                            } else if (jSONObject11.has("useNonStandardStacks")) {
                                editorEdit.putInt(str16, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                            }
                            if (jSONObject11.has("gdprApplies")) {
                                editorEdit.putInt(str17, jSONObject11.getBoolean("gdprApplies") ? 1 : 0);
                            }
                            if (jSONObject11.has("purposeOneTreatment")) {
                                editorEdit.putInt(str19, jSONObject11.getBoolean("purposeOneTreatment") ? 1 : 0);
                            }
                            if (jSONObject11.has("publisherCC")) {
                                editorEdit.putString(str25, jSONObject11.getString("publisherCC"));
                            }
                            String string29 = f.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                            if (jSONObject11.has("tcString")) {
                                str26 = str;
                                str27 = "activeprofileId = ";
                                str28 = "OT_ACTIVE_PROFILE_ID";
                                str29 = "OT_ENABLE_MULTI_PROFILE";
                                str30 = "OTT_DEFAULT_USER";
                                str31 = "IABTCStringParser";
                                str32 = "OTCMP";
                            } else {
                                str26 = str;
                                str27 = "activeprofileId = ";
                                str28 = "OT_ACTIVE_PROFILE_ID";
                                str29 = "OT_ENABLE_MULTI_PROFILE";
                                str30 = "OTT_DEFAULT_USER";
                                str31 = "IABTCStringParser";
                                str32 = "OTCMP";
                            }
                            if (jSONObject11.has("tcString")) {
                                editorEdit.putString(str15, jSONObject11.getString("tcString"));
                            }
                            f = this;
                            f.d.b().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", false).apply();
                            if (jSONObject11.has("specialFeatureOptins")) {
                                String string210 = jSONObject11.getString("specialFeatureOptins");
                                editorEdit.putString(str22, string210);
                                str33 = string210;
                            } else {
                                str33 = null;
                            }
                            if (jSONObject11.has("purpose")) {
                                jSONObject7 = jSONObject11.getJSONObject("purpose");
                                if (jSONObject7.has("consents")) {
                                    string2 = jSONObject7.getString("consents");
                                    editorEdit.putString(str20, string2);
                                } else {
                                    string2 = null;
                                }
                                if (jSONObject7.has("legitimateInterests")) {
                                    String string211 = jSONObject7.getString("legitimateInterests");
                                    editorEdit.putString(str21, string211);
                                    str34 = string211;
                                } else {
                                    str34 = null;
                                }
                            } else {
                                str32 = str32;
                                str34 = null;
                                string2 = null;
                            }
                            if (jSONObject11.has("vendor")) {
                                jSONObject6 = jSONObject11.getJSONObject("vendor");
                                if (jSONObject6.has("consents")) {
                                    string3 = jSONObject6.getString("consents");
                                    editorEdit.putString(str23, string3);
                                } else {
                                    string3 = null;
                                }
                                if (jSONObject6.has("legitimateInterests")) {
                                    string4 = jSONObject6.getString("legitimateInterests");
                                    editorEdit.putString(str24, jSONObject6.getString("legitimateInterests"));
                                } else {
                                    str35 = null;
                                }
                            } else {
                                str56 = "";
                                str27 = str27;
                                str35 = null;
                                string3 = null;
                            }
                            if (z4) {
                                str35 = string4;
                                str36 = OTGppKeys.IAB_GPP_PUBLISHERCONSENT;
                                str37 = OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS;
                                str38 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                str39 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                str40 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                            } else {
                                str35 = string4;
                                str36 = OTIABTCFKeys.IABTCF_PUBLISHERCONSENT;
                                str37 = OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS;
                                str38 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
                                str39 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                                str40 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                            }
                            str41 = str40;
                            str42 = str37;
                            str43 = str28;
                            str44 = str39;
                            str45 = str30;
                            str46 = str38;
                            str47 = str29;
                            str48 = str26;
                            if (jSONObject11.has("publisher")) {
                                jSONObject3 = jSONObject11.getJSONObject("publisher");
                                str49 = str33;
                                if (jSONObject3.has("restrictions")) {
                                    jSONObject5 = jSONObject3.getJSONObject("restrictions");
                                    i2 = 1;
                                    while (i2 <= 11) {
                                        strValueOf = String.valueOf(i2);
                                        int i7 = i2;
                                        str55 = str41 + strValueOf;
                                        if (jSONObject5.has(strValueOf)) {
                                            editorEdit.putString(str55, jSONObject5.getString(strValueOf));
                                        }
                                        i2 = i7 + 1;
                                    }
                                }
                                if (jSONObject3.has("consents")) {
                                    editorEdit.putString(str36, jSONObject3.getString("consents"));
                                }
                                if (jSONObject3.has("legitimateInterests")) {
                                    editorEdit.putString(str42, jSONObject3.getString("legitimateInterests"));
                                }
                                if (jSONObject3.has("customPurpose")) {
                                    jSONObject4 = jSONObject3.getJSONObject("customPurpose");
                                    if (jSONObject4.has("consents")) {
                                        editorEdit.putString(str46, jSONObject4.getString("consents"));
                                    }
                                    if (jSONObject4.has("legitimateInterests")) {
                                        editorEdit.putString(str44, jSONObject4.getString("legitimateInterests"));
                                    }
                                }
                            } else {
                                str49 = str33;
                                str34 = str34;
                                string2 = string2;
                            }
                            editorEdit.apply();
                            if (jSONObject11.has("created")) {
                                f.c.d(jSONObject11.getString("created"));
                            }
                            if (jSONObject11.has("lastUpdated")) {
                                f.c.e(jSONObject11.getString("lastUpdated"));
                            }
                            str58 = str31;
                            f.a(string3, str35);
                            f.a(string2, str34, str49);
                            if (jSONObject11.has("isServiceSpecific")) {
                                boolean z22 = jSONObject11.getBoolean("isServiceSpecific");
                                C0155e.a("saving IsServiceSpecific value: ", z22, 3, str58);
                                context = f.b;
                                sharedPreferences2 = context.getSharedPreferences(str48, 0);
                                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z6) {
                                    if (z6) {
                                        str52 = ".OT_CMP_DEFAULT_USER";
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                        str51 = str45;
                                    } else {
                                        str52 = ".OT_CMP_DEFAULT_USER";
                                        str51 = str45;
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                    }
                                    str50 = str47;
                                    str53 = str43;
                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str50)) {
                                        String string212 = sharedPreferences2.getString(str53, str56);
                                        OTLogger.a(str32, 3, str27 + string212);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string212);
                                    }
                                    z7 = true;
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z7) {
                                            sharedPreferences2 = hVar4;
                                        }
                                    } else if (z7) {
                                        sharedPreferences2 = hVar4;
                                    }
                                    sharedPreferences2.edit().putBoolean("isServiceSpecific", z22).apply();
                                } else {
                                    str50 = str47;
                                    str51 = str45;
                                    str52 = ".OT_CMP_DEFAULT_USER";
                                    str53 = str43;
                                }
                                str54 = str56;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar2.b(), str50)) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString(str53, str54));
                                    aVar2 = null;
                                    z7 = true;
                                } else {
                                    aVar2 = null;
                                    z7 = false;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z7) {
                                        sharedPreferences2 = hVar4;
                                    }
                                } else if (z7) {
                                    sharedPreferences2 = hVar4;
                                }
                                sharedPreferences2.edit().putBoolean("isServiceSpecific", z22).apply();
                            }
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(f.b).h();
                            if (com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                z = false;
                            } else {
                                jSONObject2 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(f.b).a(jSONObject2)) {
                                    z = false;
                                    new C0163m(f.b).a(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z2 = z2;
                            i = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z2) {
                                sharedPreferences7 = hVar2;
                            } else {
                                sharedPreferences7 = sharedPreferences8;
                            }
                        } else if (z2) {
                            sharedPreferences7 = hVar2;
                        } else {
                            sharedPreferences7 = sharedPreferences8;
                        }
                        string5 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                            jSONObject = new JSONObject(string5);
                        } else {
                            jSONObject = new JSONObject();
                        }
                    } catch (JSONException e) {
                        C0159i.a(e, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
                    }
                    if (jSONObject11.has("created")) {
                        f.c.d(jSONObject11.getString("created"));
                    }
                    if (jSONObject11.has("lastUpdated")) {
                        f.c.e(jSONObject11.getString("lastUpdated"));
                    }
                    str58 = str31;
                } catch (JSONException e2) {
                    str58 = str31;
                    C0159i.a(e2, new StringBuilder("Error on saving tcstring created and updated date. Error msg = "), 6, str58);
                }
                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z2 = true;
                } else {
                    hVar = null;
                    aVar = null;
                    z2 = false;
                }
                hVar2 = hVar;
                sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", i);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", i);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string213 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                    strD = dVar.d(string213);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, t.a(sb6, strD, context2, 0));
                }
                jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                    } else {
                        zOptBoolean = false;
                    }
                } else {
                    zOptBoolean = false;
                }
                if (zOptBoolean) {
                    str2 = OTGppKeys.IAB_GPP_CMPSDKID;
                    str3 = OTGppKeys.IAB_GPP_CMPSDKVERSION;
                    str4 = OTGppKeys.IAB_GPP_POLICYVERSION;
                    str5 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                    str6 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                    str7 = OTGppKeys.IAB_GPP_GDPRAPPLIES;
                    str8 = OTGppKeys.IAB_GPP_PURPOSEONETREATMENT;
                    str9 = OTGppKeys.IAB_GPP_PURPOSECONSENTS;
                    str10 = OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS;
                    str11 = OTGppKeys.IAB_GPP_PUBLISHERCC;
                    str12 = OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS;
                    str13 = OTGppKeys.IAB_GPP_VENDORCONSENTS;
                    str14 = OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS;
                    str15 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
                } else {
                    str2 = OTIABTCFKeys.IABTCF_CMPSDKID;
                    str3 = OTIABTCFKeys.IABTCF_CMPSDKVERSION;
                    str4 = OTIABTCFKeys.IABTCF_POLICYVERSION;
                    str5 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                    str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                    str7 = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
                    str8 = OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT;
                    str9 = OTIABTCFKeys.IABTCF_PURPOSECONSENTS;
                    str10 = OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS;
                    str11 = OTIABTCFKeys.IABTCF_PUBLISHERCC;
                    str12 = OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS;
                    str13 = OTIABTCFKeys.IABTCF_VENDORCONSENTS;
                    str14 = OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS;
                    str15 = OTIABTCFKeys.IABTCF_TCSTRING;
                }
                str16 = str5;
                z4 = zOptBoolean;
                str17 = str7;
                str18 = str6;
                str19 = str8;
                str20 = str9;
                str21 = str10;
                str22 = str12;
                str23 = str13;
                str24 = str14;
                str25 = str11;
                if (jSONObject11.has("cmpId")) {
                    editorEdit.putInt(str2, jSONObject11.getInt("cmpId"));
                }
                if (jSONObject11.has("cmpVersion")) {
                    editorEdit.putInt(str3, jSONObject11.getInt("cmpVersion"));
                }
                if (jSONObject11.has("tcfPolicyVersion")) {
                    editorEdit.putInt(str4, jSONObject11.getInt("tcfPolicyVersion"));
                }
                z5 = f.c.a.b().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
                C0155e.a("Is iab2V2TypeFlag = ", z5, 3, "IAB2V2Flow");
                if (z5) {
                    if (jSONObject11.has("useNonStandardStacks")) {
                        editorEdit.putInt(str18, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                    }
                } else if (jSONObject11.has("useNonStandardStacks")) {
                    editorEdit.putInt(str16, jSONObject11.getBoolean("useNonStandardStacks") ? 1 : 0);
                }
                if (jSONObject11.has("gdprApplies")) {
                    editorEdit.putInt(str17, jSONObject11.getBoolean("gdprApplies") ? 1 : 0);
                }
                if (jSONObject11.has("purposeOneTreatment")) {
                    editorEdit.putInt(str19, jSONObject11.getBoolean("purposeOneTreatment") ? 1 : 0);
                }
                if (jSONObject11.has("publisherCC")) {
                    editorEdit.putString(str25, jSONObject11.getString("publisherCC"));
                }
                String string214 = f.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                if (jSONObject11.has("tcString")) {
                    str26 = str;
                    str27 = "activeprofileId = ";
                    str28 = "OT_ACTIVE_PROFILE_ID";
                    str29 = "OT_ENABLE_MULTI_PROFILE";
                    str30 = "OTT_DEFAULT_USER";
                    str31 = "IABTCStringParser";
                    str32 = "OTCMP";
                } else {
                    str26 = str;
                    str27 = "activeprofileId = ";
                    str28 = "OT_ACTIVE_PROFILE_ID";
                    str29 = "OT_ENABLE_MULTI_PROFILE";
                    str30 = "OTT_DEFAULT_USER";
                    str31 = "IABTCStringParser";
                    str32 = "OTCMP";
                }
                if (jSONObject11.has("tcString")) {
                    editorEdit.putString(str15, jSONObject11.getString("tcString"));
                }
                f = this;
                f.d.b().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", false).apply();
                if (jSONObject11.has("specialFeatureOptins")) {
                    String string215 = jSONObject11.getString("specialFeatureOptins");
                    editorEdit.putString(str22, string215);
                    str33 = string215;
                } else {
                    str33 = null;
                }
                if (jSONObject11.has("purpose")) {
                    jSONObject7 = jSONObject11.getJSONObject("purpose");
                    if (jSONObject7.has("consents")) {
                        string2 = jSONObject7.getString("consents");
                        editorEdit.putString(str20, string2);
                    } else {
                        string2 = null;
                    }
                    if (jSONObject7.has("legitimateInterests")) {
                        String string216 = jSONObject7.getString("legitimateInterests");
                        editorEdit.putString(str21, string216);
                        str34 = string216;
                    } else {
                        str34 = null;
                    }
                } else {
                    str32 = str32;
                    str34 = null;
                    string2 = null;
                }
                if (jSONObject11.has("vendor")) {
                    jSONObject6 = jSONObject11.getJSONObject("vendor");
                    if (jSONObject6.has("consents")) {
                        string3 = jSONObject6.getString("consents");
                        editorEdit.putString(str23, string3);
                    } else {
                        string3 = null;
                    }
                    if (jSONObject6.has("legitimateInterests")) {
                        string4 = jSONObject6.getString("legitimateInterests");
                        editorEdit.putString(str24, jSONObject6.getString("legitimateInterests"));
                    } else {
                        str35 = null;
                    }
                } else {
                    str56 = "";
                    str27 = str27;
                    str35 = null;
                    string3 = null;
                }
                if (z4) {
                    str35 = string4;
                    str36 = OTGppKeys.IAB_GPP_PUBLISHERCONSENT;
                    str37 = OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS;
                    str38 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
                    str39 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                    str40 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                } else {
                    str35 = string4;
                    str36 = OTIABTCFKeys.IABTCF_PUBLISHERCONSENT;
                    str37 = OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS;
                    str38 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
                    str39 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                    str40 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                }
                str41 = str40;
                str42 = str37;
                str43 = str28;
                str44 = str39;
                str45 = str30;
                str46 = str38;
                str47 = str29;
                str48 = str26;
                if (jSONObject11.has("publisher")) {
                    jSONObject3 = jSONObject11.getJSONObject("publisher");
                    str49 = str33;
                    if (jSONObject3.has("restrictions")) {
                        jSONObject5 = jSONObject3.getJSONObject("restrictions");
                        i2 = 1;
                        while (i2 <= 11) {
                            strValueOf = String.valueOf(i2);
                            int i8 = i2;
                            str55 = str41 + strValueOf;
                            if (jSONObject5.has(strValueOf)) {
                                editorEdit.putString(str55, jSONObject5.getString(strValueOf));
                            }
                            i2 = i8 + 1;
                        }
                    }
                    if (jSONObject3.has("consents")) {
                        editorEdit.putString(str36, jSONObject3.getString("consents"));
                    }
                    if (jSONObject3.has("legitimateInterests")) {
                        editorEdit.putString(str42, jSONObject3.getString("legitimateInterests"));
                    }
                    if (jSONObject3.has("customPurpose")) {
                        jSONObject4 = jSONObject3.getJSONObject("customPurpose");
                        if (jSONObject4.has("consents")) {
                            editorEdit.putString(str46, jSONObject4.getString("consents"));
                        }
                        if (jSONObject4.has("legitimateInterests")) {
                            editorEdit.putString(str44, jSONObject4.getString("legitimateInterests"));
                        }
                    }
                } else {
                    str49 = str33;
                    str34 = str34;
                    string2 = string2;
                }
                editorEdit.apply();
                f.a(string3, str35);
                f.a(string2, str34, str49);
                if (jSONObject11.has("isServiceSpecific")) {
                    boolean z23 = jSONObject11.getBoolean("isServiceSpecific");
                    C0155e.a("saving IsServiceSpecific value: ", z23, 3, str58);
                    context = f.b;
                    sharedPreferences2 = context.getSharedPreferences(str48, 0);
                    z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z6) {
                        if (z6) {
                            str52 = ".OT_CMP_DEFAULT_USER";
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                            str51 = str45;
                        } else {
                            str52 = ".OT_CMP_DEFAULT_USER";
                            str51 = str45;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                        }
                        str50 = str47;
                        str53 = str43;
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str50)) {
                            String string217 = sharedPreferences2.getString(str53, str56);
                            OTLogger.a(str32, 3, str27 + string217);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string217);
                        }
                        z7 = true;
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z7) {
                                sharedPreferences2 = hVar4;
                            }
                        } else if (z7) {
                            sharedPreferences2 = hVar4;
                        }
                        sharedPreferences2.edit().putBoolean("isServiceSpecific", z23).apply();
                    } else {
                        str50 = str47;
                        str51 = str45;
                        str52 = ".OT_CMP_DEFAULT_USER";
                        str53 = str43;
                    }
                    str54 = str56;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str52, 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str51, 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), str50)) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString(str53, str54));
                        aVar2 = null;
                        z7 = true;
                    } else {
                        aVar2 = null;
                        z7 = false;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z7) {
                            sharedPreferences2 = hVar4;
                        }
                    } else if (z7) {
                        sharedPreferences2 = hVar4;
                    }
                    sharedPreferences2.edit().putBoolean("isServiceSpecific", z23).apply();
                }
                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(f.b).h();
                if (com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                    z = false;
                } else {
                    jSONObject2 = new JSONObject(strH);
                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(f.b).a(jSONObject2)) {
                        z = false;
                        new C0163m(f.b).a(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
                    } else {
                        z = false;
                    }
                }
            } else {
                jSONObject10 = jSONObject10;
                str57 = "gac value: ";
                z = false;
            }
            boolean zOptBoolean2 = f.c.e().optBoolean("UseGoogleVendors", z);
            JSONObject jSONObject12 = jSONObject10;
            OTLogger.a(str58, 3, str57 + zOptBoolean2 + jSONObject12);
            if (!zOptBoolean2 || !jSONObject12.has("gacString") || (string = jSONObject12.getString("gacString")) == null || com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return;
            }
            PreferenceManager.getDefaultSharedPreferences(f.b).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string).apply();
            new E(f.b).b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    public final void a(String str, String str2) throws JSONException {
        boolean z;
        boolean z2;
        int length = !com.onetrust.otpublishers.headless.Internal.d.d(str) ? str.length() : -1;
        int length2 = !com.onetrust.otpublishers.headless.Internal.d.d(str2) ? str2.length() : -1;
        String string = this.c.a.b().getString("OT_IAB_ACTIVE_VENDORLIST", null);
        JSONObject jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string) ? null : new JSONObject(string);
        if (jSONObject == null) {
            OTLogger.a("IABTCStringParser", 4, "Empty vendor array, not updating the vendor status. Vendor status will be updated once vendor details fetched.");
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        boolean z3 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            int i = jSONObject2.getInt("id");
            int iOptInt = jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE, -1);
            if (iOptInt < 0) {
                z = false;
            } else {
                int i2 = (str == null || com.onetrust.otpublishers.headless.Internal.d.d(str) || i <= 0 || i > length) ? 0 : Integer.parseInt(String.valueOf(str.charAt(i - 1)));
                if (i2 != iOptInt) {
                    jSONObject2.put(OTVendorUtils.CONSENT_TYPE, i2);
                    z = true;
                } else {
                    z = false;
                }
            }
            int iOptInt2 = jSONObject2.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1);
            if (iOptInt2 < 0) {
                z2 = false;
            } else {
                int i3 = (str2 == null || com.onetrust.otpublishers.headless.Internal.d.d(str2) || i <= 0 || i > length2) ? 0 : Integer.parseInt(String.valueOf(str2.charAt(i - 1)));
                if (i3 != iOptInt2) {
                    jSONObject2.put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, i3);
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z || z2) {
                jSONObject.put(next, jSONObject2);
                z3 = true;
            }
        }
        if (z3) {
            C0157g.a(jSONObject, this.d.b().edit(), "OT_IAB_ACTIVE_VENDORLIST");
        }
    }

    public final void a(String str, String str2, String str3) throws JSONException {
        int i;
        int length = -1;
        int length2 = (str == null || com.onetrust.otpublishers.headless.Internal.d.d(str)) ? -1 : str.length();
        int length3 = (str2 == null || com.onetrust.otpublishers.headless.Internal.d.d(str2)) ? -1 : str2.length();
        if (str3 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            length = str3.length();
        }
        String string = this.c.a.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = !com.onetrust.otpublishers.headless.Internal.d.d(string) ? new JSONObject(string) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("purposes");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("purposeLegitimateInterests");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("special_feature_opt_ins");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        int i2 = 1;
        while (true) {
            int i3 = 0;
            if (i2 > 11) {
                break;
            }
            if (jSONObjectOptJSONObject.has(String.valueOf(i2))) {
                String strValueOf = String.valueOf(i2);
                if (str != null && !com.onetrust.otpublishers.headless.Internal.d.d(str) && i2 > 0 && i2 <= length2) {
                    i3 = Integer.parseInt(String.valueOf(str.charAt(i2 - 1)));
                }
                jSONObjectOptJSONObject.put(strValueOf, i3);
            } else {
                length2 = length2;
            }
            i2++;
            length2 = length2;
        }
        int i4 = 2;
        for (i = 11; i4 <= i; i = 11) {
            if (jSONObjectOptJSONObject2.has(String.valueOf(i4))) {
                jSONObjectOptJSONObject2.put(String.valueOf(i4), (str2 == null || com.onetrust.otpublishers.headless.Internal.d.d(str2) || i4 <= 0 || i4 > length3) ? 0 : Integer.parseInt(String.valueOf(str2.charAt(i4 - 1))));
            }
            i4++;
        }
        int i5 = 1;
        while (i5 <= 2) {
            if (jSONObjectOptJSONObject3.has(String.valueOf(i5))) {
                jSONObjectOptJSONObject3.put(String.valueOf(i5), (str3 == null || com.onetrust.otpublishers.headless.Internal.d.d(str3) || i5 <= 0 || i5 > length) ? 0 : Integer.parseInt(String.valueOf(str3.charAt(i5 - 1))));
            }
            i5++;
        }
        jSONObject.put("purposes", jSONObjectOptJSONObject);
        jSONObject.put("purposeLegitimateInterests", jSONObjectOptJSONObject2);
        jSONObject.put("special_feature_opt_ins", jSONObjectOptJSONObject3);
        C0157g.a(jSONObject, this.d.b().edit(), "OTT_IAB_CONSENTABLE_PURPOSES");
    }
}
