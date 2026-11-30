package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.twilio.voice.EventKeys;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class r {
    public final SharedPreferences a;
    public final Context b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e c;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.d d;

    public r(Context context) {
        this.b = context;
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
        this.d = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static int a(String str, int i, int i2) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.b.c(str) || i <= 0 || i > i2) {
            return 0;
        }
        return Integer.parseInt(String.valueOf(str.charAt(i - 1)));
    }

    public static void a(String str, JSONObject jSONObject, int i, int i2, int i3) {
        while (i <= i3) {
            jSONObject.put(String.valueOf(i), a(str, i, i2));
            i++;
        }
    }

    public static void a(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2) {
        if (jSONObject.has(str)) {
            editor.putString(str2, jSONObject.getString(str));
        }
    }

    public static boolean a(String str, int i, JSONObject jSONObject, int i2, String str2) {
        int iA;
        int iOptInt = jSONObject.optInt(str2, -1);
        if (iOptInt < 0 || (iA = a(str, i2, i)) == iOptInt) {
            return false;
        }
        jSONObject.put(str2, iA);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x000d, B:5:0x001d, B:12:0x0044, B:14:0x004a, B:11:0x003f, B:10:0x0026), top: B:26:0x000d, inners: #0 }] */
    public void a() {
        JSONObject jSONObject;
        String string = "";
        try {
            String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.b, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject(string);
        if (new com.onetrust.otpublishers.headless.Internal.Models.d(this.b).a(jSONObject2)) {
            new b(this.b).a(jSONObject2.getJSONArray("Groups"), false, new JSONObject());
        }
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectN = this.c.n();
        if (jSONObjectN.has("fetch")) {
            JSONObject jSONObject2 = jSONObjectN.getJSONObject("fetch");
            if (jSONObject2.has("syncGroups")) {
                return jSONObject2.getJSONObject("syncGroups");
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void c() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String string;
        boolean z;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar2;
        boolean z3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar3;
        JSONObject jSONObject2;
        boolean zOptBoolean;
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
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String string2;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar4;
        String string3;
        String string4;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar5;
        ?? r9;
        String str32 = "";
        String string5 = this.c.a.a().getString("OT_SYNC_GROUP_ID", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
            string5 = "";
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
            return;
        }
        JSONObject jSONObjectB = b();
        if (jSONObjectB.has(string5)) {
            JSONObject jSONObject3 = jSONObjectB.getJSONObject(string5);
            if (jSONObject3.has("tcStringV2Decoded")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("tcStringV2Decoded");
                SharedPreferences.Editor editorEdit = this.a.edit();
                Context context = this.b;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    fVar3 = null;
                }
                if (z4) {
                    sharedPreferences = fVar3;
                }
                try {
                    String string6 = sharedPreferences.getString("OT_MOBILE_DATA", "");
                    jSONObject2 = !com.onetrust.otpublishers.headless.Internal.b.c(string6) ? new JSONObject(string6) : new JSONObject();
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("gppData");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    zOptBoolean = false;
                } else {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                        zOptBoolean = false;
                    } else {
                        zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                    }
                }
                if (zOptBoolean) {
                    str6 = OTGppKeys.IAB_GPP_CMPSDKID;
                    str7 = OTGppKeys.IAB_GPP_CMPSDKVERSION;
                    str8 = OTGppKeys.IAB_GPP_POLICYVERSION;
                    str9 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                    str10 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                    str11 = OTGppKeys.IAB_GPP_GDPRAPPLIES;
                    str12 = OTGppKeys.IAB_GPP_PURPOSEONETREATMENT;
                    str13 = OTGppKeys.IAB_GPP_PURPOSECONSENTS;
                    str14 = OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS;
                    str15 = OTGppKeys.IAB_GPP_PUBLISHERCC;
                    str16 = OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS;
                    str17 = OTGppKeys.IAB_GPP_VENDORCONSENTS;
                    str18 = OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS;
                    str19 = OTGppKeys.IAB_GPP_TCFEU2_STRING;
                } else {
                    str6 = OTIABTCFKeys.IABTCF_CMPSDKID;
                    str7 = OTIABTCFKeys.IABTCF_CMPSDKVERSION;
                    str8 = OTIABTCFKeys.IABTCF_POLICYVERSION;
                    str9 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                    str10 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                    str11 = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
                    str12 = OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT;
                    str13 = OTIABTCFKeys.IABTCF_PURPOSECONSENTS;
                    str14 = OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS;
                    str15 = OTIABTCFKeys.IABTCF_PUBLISHERCC;
                    str16 = OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS;
                    str17 = OTIABTCFKeys.IABTCF_VENDORCONSENTS;
                    str18 = OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS;
                    str19 = OTIABTCFKeys.IABTCF_TCSTRING;
                }
                String str33 = str10;
                boolean z7 = zOptBoolean;
                String str34 = str12;
                String str35 = str11;
                String str36 = str8;
                String str37 = str9;
                String str38 = str13;
                String str39 = str14;
                String str40 = str16;
                String str41 = str17;
                String str42 = str18;
                String str43 = str15;
                if (jSONObject4.has("cmpId")) {
                    editorEdit.putInt(str6, jSONObject4.getInt("cmpId"));
                }
                if (jSONObject4.has("cmpVersion")) {
                    editorEdit.putInt(str7, jSONObject4.getInt("cmpVersion"));
                }
                if (jSONObject4.has("tcfPolicyVersion")) {
                    editorEdit.putInt(str36, jSONObject4.getInt("tcfPolicyVersion"));
                }
                if (this.c.t()) {
                    if (jSONObject4.has("useNonStandardStacks")) {
                        editorEdit.putInt(str33, jSONObject4.getBoolean("useNonStandardStacks") ? 1 : 0);
                    }
                } else if (jSONObject4.has("useNonStandardStacks")) {
                    editorEdit.putInt(str37, jSONObject4.getBoolean("useNonStandardStacks") ? 1 : 0);
                }
                if (jSONObject4.has("gdprApplies")) {
                    editorEdit.putInt(str35, jSONObject4.getBoolean("gdprApplies") ? 1 : 0);
                }
                if (jSONObject4.has("purposeOneTreatment")) {
                    editorEdit.putInt(str34, jSONObject4.getBoolean("purposeOneTreatment") ? 1 : 0);
                }
                if (jSONObject4.has("publisherCC")) {
                    editorEdit.putString(str43, jSONObject4.getString("publisherCC"));
                }
                String string7 = this.a.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                if (!jSONObject4.has("tcString") || jSONObject4.optString("tcString", "").equals(string7)) {
                    str20 = "OT_ACTIVE_PROFILE_ID";
                    str21 = "OT_ENABLE_MULTI_PROFILE";
                } else {
                    OTLogger.a(3, "IABTCStringParser", "TC string in device and consent profile do not match, updated value");
                    Context context2 = this.b;
                    SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    Boolean bool = Boolean.FALSE;
                    str21 = "OT_ENABLE_MULTI_PROFILE";
                    if (u.a(sharedPreferences3.getString(str21, bool.toString()), false)) {
                        str20 = "OT_ACTIVE_PROFILE_ID";
                        fVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2, sharedPreferences2, sharedPreferences2.getString(str20, ""));
                        z6 = true;
                    } else {
                        str20 = "OT_ACTIVE_PROFILE_ID";
                        z6 = false;
                        fVar5 = null;
                    }
                    SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z8 = z6;
                    if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString(str21, bool.toString()), false)) {
                        r9 = 0;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.c(sharedPreferences4, context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context2).c(sharedPreferences4.getString(str20, "")), 0));
                    } else {
                        r9 = 0;
                    }
                    SharedPreferences sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r9);
                    if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r9).getString(str21, bool.toString()), (boolean) r9)) {
                        SharedPreferences sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context2).c(sharedPreferences5.getString(str20, "")), r9);
                        sharedPreferences5.edit();
                        sharedPreferences6.edit();
                    }
                    OTLogger.a(3, "ContentValues", "saveSyncNotificationShowFlag: true");
                    (z8 ? fVar5 : sharedPreferences2).edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 12).apply();
                }
                if (jSONObject4.has("tcString")) {
                    editorEdit.putString(str19, jSONObject4.getString("tcString"));
                }
                if (jSONObject4.has("specialFeatureOptins")) {
                    String string8 = jSONObject4.getString("specialFeatureOptins");
                    editorEdit.putString(str40, string8);
                    str22 = string8;
                } else {
                    str22 = null;
                }
                if (jSONObject4.has("purpose")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("purpose");
                    if (jSONObject5.has("consents")) {
                        string4 = jSONObject5.getString("consents");
                        editorEdit.putString(str38, string4);
                    } else {
                        string4 = null;
                    }
                    if (jSONObject5.has("legitimateInterests")) {
                        String string9 = jSONObject5.getString("legitimateInterests");
                        editorEdit.putString(str39, string9);
                        str24 = string4;
                        str23 = string9;
                    } else {
                        str24 = string4;
                        str23 = null;
                    }
                } else {
                    str23 = null;
                    str24 = null;
                }
                if (jSONObject4.has("vendor")) {
                    JSONObject jSONObject6 = jSONObject4.getJSONObject("vendor");
                    if (jSONObject6.has("consents")) {
                        string2 = jSONObject6.getString("consents");
                        editorEdit.putString(str41, string2);
                    } else {
                        string2 = null;
                    }
                    if (jSONObject6.has("legitimateInterests")) {
                        string3 = jSONObject6.getString("legitimateInterests");
                        editorEdit.putString(str42, jSONObject6.getString("legitimateInterests"));
                    } else {
                        str25 = null;
                    }
                } else {
                    str32 = "";
                    str25 = null;
                    string2 = null;
                }
                if (z7) {
                    str25 = string3;
                    str26 = OTGppKeys.IAB_GPP_PUBLISHERCONSENT;
                    str27 = OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS;
                    str28 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
                    str29 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                    str30 = OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS;
                } else {
                    str25 = string3;
                    str26 = OTIABTCFKeys.IABTCF_PUBLISHERCONSENT;
                    str27 = OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS;
                    str28 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
                    str29 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
                    str30 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS;
                }
                String str44 = str27;
                String str45 = str20;
                String str46 = str28;
                String str47 = str21;
                String str48 = str29;
                String str49 = str30;
                String str50 = str22;
                if (jSONObject4.has(EventKeys.PUBLISHER)) {
                    JSONObject jSONObject7 = jSONObject4.getJSONObject(EventKeys.PUBLISHER);
                    str31 = str23;
                    if (jSONObject7.has("restrictions")) {
                        JSONObject jSONObject8 = jSONObject7.getJSONObject("restrictions");
                        for (int i = 1; i <= 11; i++) {
                            String strValueOf = String.valueOf(i);
                            a(jSONObject8, editorEdit, strValueOf, str49 + strValueOf);
                        }
                    }
                    if (jSONObject7.has("consents")) {
                        editorEdit.putString(str26, jSONObject7.getString("consents"));
                    }
                    if (jSONObject7.has("legitimateInterests")) {
                        editorEdit.putString(str44, jSONObject7.getString("legitimateInterests"));
                    }
                    if (jSONObject7.has("customPurpose")) {
                        JSONObject jSONObject9 = jSONObject7.getJSONObject("customPurpose");
                        a(jSONObject9, editorEdit, "consents", str46);
                        if (jSONObject9.has("legitimateInterests")) {
                            editorEdit.putString(str48, jSONObject9.getString("legitimateInterests"));
                        }
                    }
                } else {
                    str25 = str25;
                    str31 = str23;
                    str24 = str24;
                }
                editorEdit.apply();
                try {
                    if (jSONObject4.has("created")) {
                        this.c.d(jSONObject4.getString("created"));
                    }
                    if (jSONObject4.has("lastUpdated")) {
                        this.c.e(jSONObject4.getString("lastUpdated"));
                    }
                } catch (JSONException e2) {
                    OTLogger.a(6, "IABTCStringParser", "Error on saving tcstring created and updated date. Error msg = " + e2.getMessage());
                }
                a(string2, str25);
                a(str24, str31, str50);
                if (jSONObject4.has("isServiceSpecific")) {
                    boolean z9 = jSONObject4.getBoolean("isServiceSpecific");
                    OTLogger.a(3, "IABTCStringParser", "saving IsServiceSpecific value: " + z9);
                    Context context3 = this.b;
                    StringBuilder sb = new StringBuilder();
                    str4 = "com.onetrust.otpublishers.headless.preference";
                    sb.append(str4);
                    str3 = "OTT_DEFAULT_USER";
                    sb.append(str3);
                    SharedPreferences sharedPreferences7 = context3.getSharedPreferences(sb.toString(), 0);
                    str2 = str47;
                    if (u.a(context3.getSharedPreferences(str4 + str3, 0).getString(str2, Boolean.FALSE.toString()), false)) {
                        str = str45;
                        str5 = str32;
                        fVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences7, sharedPreferences7.getString(str, str5));
                        z5 = true;
                    } else {
                        str = str45;
                        str5 = str32;
                        z5 = false;
                        fVar4 = null;
                    }
                    if (z5) {
                        sharedPreferences7 = fVar4;
                    }
                    sharedPreferences7.edit().putBoolean("isServiceSpecific", z9).apply();
                } else {
                    str = str45;
                    str5 = str32;
                    str2 = str47;
                    str3 = "OTT_DEFAULT_USER";
                    str4 = "com.onetrust.otpublishers.headless.preference";
                }
                a();
            } else {
                str = "OT_ACTIVE_PROFILE_ID";
                str2 = "OT_ENABLE_MULTI_PROFILE";
                str3 = "OTT_DEFAULT_USER";
                str4 = "com.onetrust.otpublishers.headless.preference";
                str5 = "";
            }
            if (!this.c.e().optBoolean("UseGoogleVendors", false) || !jSONObject3.has("gacString") || (string = jSONObject3.getString("gacString")) == null || com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                return;
            }
            PreferenceManager.getDefaultSharedPreferences(this.b).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string).apply();
            Context context4 = this.b;
            String[] strArrSplit = new String[0];
            String string10 = PreferenceManager.getDefaultSharedPreferences(context4).getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, str5);
            if (string10 == null || com.onetrust.otpublishers.headless.Internal.b.c(string10)) {
                z = true;
            } else {
                z = true;
                strArrSplit = string10.substring(string10.lastIndexOf("~") + 1).split("\\.");
            }
            String[] strArr = strArrSplit;
            if (strArr.length > 0) {
                SharedPreferences sharedPreferences8 = context4.getSharedPreferences(str4 + str3, 0);
                if (u.a(context4.getSharedPreferences(str4 + str3, 0).getString(str2, Boolean.FALSE.toString()), false)) {
                    fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences8, sharedPreferences8.getString(str, str5));
                    z2 = z;
                } else {
                    z2 = false;
                    fVar = null;
                }
                if (z2) {
                    sharedPreferences8 = fVar;
                }
                try {
                    String string11 = sharedPreferences8.getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                    jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string11) ? new JSONObject(string11) : null;
                } catch (JSONException e3) {
                    OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e3.getMessage());
                }
                if (jSONObject != null) {
                    for (int i2 = 0; i2 < jSONObject.length(); i2++) {
                        try {
                            String string12 = jSONObject.names().get(i2).toString();
                            JSONObject jSONObject10 = jSONObject.getJSONObject(string12);
                            if (jSONObject10.length() > 0 && jSONObject10.getInt(OTVendorUtils.CONSENT_TYPE) != -1) {
                                jSONObject10.put(OTVendorUtils.CONSENT_TYPE, Arrays.asList(strArr).contains(string12) ? 1 : 0);
                                jSONObject.put(string12, jSONObject10);
                                SharedPreferences sharedPreferences9 = context4.getSharedPreferences(str4 + str3, 0);
                                if (u.a(context4.getSharedPreferences(str4 + str3, 0).getString(str2, Boolean.FALSE.toString()), false)) {
                                    fVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context4, sharedPreferences9, sharedPreferences9.getString(str, str5));
                                    z3 = z;
                                } else {
                                    fVar2 = null;
                                    z3 = false;
                                }
                                if (z3) {
                                    sharedPreferences9 = fVar2;
                                }
                                sharedPreferences9.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", JSONObjectInstrumentation.toString(jSONObject)).apply();
                            }
                        } catch (JSONException e4) {
                            OTLogger.a(3, "IABHelper", "Saved active google vendor list not found." + e4.getMessage());
                            return;
                        }
                    }
                }
            }
        }
    }

    public boolean a(String str) {
        if (d.a(str) && this.c.a.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
            return com.onetrust.otpublishers.headless.Internal.b.a(this.c.a.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
        }
        return false;
    }

    public void a(String str, String str2) {
        int length = !com.onetrust.otpublishers.headless.Internal.b.c(str) ? str.length() : -1;
        int length2 = com.onetrust.otpublishers.headless.Internal.b.c(str2) ? -1 : str2.length();
        JSONObject jSONObjectP = this.c.p();
        if (jSONObjectP == null) {
            OTLogger.a(4, "IABTCStringParser", "Empty vendor array, not updating the vendor status. Vendor status will be updated once vendor details fetched.");
            return;
        }
        Iterator<String> itKeys = jSONObjectP.keys();
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject = jSONObjectP.getJSONObject(next);
            int i = jSONObject.getInt("id");
            boolean zA = a(str, length, jSONObject, i, OTVendorUtils.CONSENT_TYPE);
            boolean zA2 = a(str2, length2, jSONObject, i, OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (zA || zA2) {
                jSONObjectP.put(next, jSONObject);
                z = true;
            }
        }
        if (z) {
            this.d.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", JSONObjectInstrumentation.toString(jSONObjectP)).apply();
        }
    }

    public void a(String str, String str2, String str3) {
        int length = -1;
        int length2 = (str == null || com.onetrust.otpublishers.headless.Internal.b.c(str)) ? -1 : str.length();
        int length3 = (str2 == null || com.onetrust.otpublishers.headless.Internal.b.c(str2)) ? -1 : str2.length();
        if (str3 != null && !com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
            length = str3.length();
        }
        String string = this.c.a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string) ? new JSONObject(string) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        a(str, jSONObject2, 1, length2, 11);
        a(str2, jSONObject3, 2, length3, 11);
        a(str3, jSONObject4, 1, length, 2);
        jSONObject.put("purposes", jSONObject2);
        jSONObject.put("purposeLegitimateInterests", jSONObject3);
        jSONObject.put("special_feature_opt_ins", jSONObject4);
        this.d.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject)).apply();
    }
}
