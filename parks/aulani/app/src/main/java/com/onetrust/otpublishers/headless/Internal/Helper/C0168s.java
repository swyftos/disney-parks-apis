package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0168s {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public final SharedPreferences c;

    public C0168s(Context context) {
        this.a = context;
        this.c = PreferenceManager.getDefaultSharedPreferences(context);
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0383  */
    /* JADX WARN: Code duplicated, block: B:128:0x0387  */
    /* JADX WARN: Code duplicated, block: B:129:0x038e  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:153:0x0428 A[Catch: JSONException -> 0x044e, TryCatch #1 {JSONException -> 0x044e, blocks: (B:143:0x03c8, B:144:0x03d3, B:146:0x03d9, B:148:0x03fd, B:150:0x0411, B:154:0x0433, B:153:0x0428, B:155:0x0436), top: B:179:0x03c8 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x045f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:85:0x023c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0242  */
    /* JADX WARN: Code duplicated, block: B:88:0x0249  */
    /* JADX WARN: Code duplicated, block: B:91:0x025b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0268  */
    public final boolean a(boolean z, boolean z2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        String str;
        String str2;
        StringBuilder sb;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        boolean z5;
        JSONArray jSONArray;
        boolean zHas;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z6) {
            if (C0158h.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z3 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z3 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z3 = true;
            } else {
                z3 = false;
                aVar = null;
                hVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.g.a && z3) {
            sharedPreferences = aVar;
        } else if (z3) {
            sharedPreferences = hVar;
        }
        if (!this.c.contains(sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            OTLogger.a("IABCCPA_Consent", 5, "Update called without initializing CCPA");
            return false;
        }
        Context context2 = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER");
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5 = eVar4;
        OTGeolocationModel oTGeolocationModelA = A.a(eVar4.b().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", ""));
        if (oTGeolocationModelA == null) {
            oTGeolocationModelA = A.a(eVar5.b().getString("OTT_USER_CONSENT_LOCATION", ""));
        }
        String string2 = this.b.b().getString("OTT_CCPA_GEOLOCATIONS", OTCCPAGeolocationConstants.ALL);
        if (OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(string2)) {
            str = "OT_GPP_IS_ENABLED";
            str2 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
        } else if (oTGeolocationModelA != null) {
            String str3 = oTGeolocationModelA.country;
            String str4 = oTGeolocationModelA.state;
            str2 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
            str = "OT_GPP_IS_ENABLED";
            OTLogger.a("IABCCPA_Consent", 3, "bannerLoaded country = " + str3 + " state = " + str4);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                C0154d.a("Initialized location for CCPA = ", 4, string2, "IABCCPA_Consent");
                if ((OTCCPAGeolocationConstants.CA.equalsIgnoreCase(string2) && (!"US".equalsIgnoreCase(str3) || !"CA".equalsIgnoreCase(str4))) || (OTCCPAGeolocationConstants.US.equalsIgnoreCase(string2) && !"US".equalsIgnoreCase(str3))) {
                    OTLogger.a("IABCCPA_Consent", 4, "CCPA not updated for the location = " + string2 + " . Banner loaded location = " + oTGeolocationModelA);
                    return false;
                }
            }
        } else {
            str = "OT_GPP_IS_ENABLED";
            str2 = OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
            OTLogger.a("IABCCPA_Consent", 6, "Geolocation data is not available");
        }
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            OTLogger.a("IABCCPA_Consent", 5, "CCPA Parent ID not found. Please configure CCPA Parent and its subgroups in OneTrust UI");
            return false;
        }
        StringBuilder sb2 = new StringBuilder("1---");
        sb2.setCharAt(1, this.b.b().getBoolean("OTT_EXPLICIT_NOTICE", false) ? 'Y' : 'N');
        sb2.setCharAt(3, this.b.b().getBoolean("OTT_AGREEMENT_TERMS_APPLIES", false) ? 'Y' : 'N');
        sb2.setCharAt(2, (new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).b(b()) || z) ? 'N' : 'Y');
        Context context3 = this.a;
        SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z7) {
            if (C0158h.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                sb = sb2;
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string3);
                hVar2 = null;
            } else {
                sb = sb2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    hVar2 = null;
                    aVar2 = null;
                    z4 = false;
                }
            }
            z4 = true;
        } else {
            sb = sb2;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z4 = true;
            } else {
                hVar2 = null;
                aVar2 = null;
                z4 = false;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context3);
        if (com.onetrust.otpublishers.headless.cmp.g.a && z4) {
            sharedPreferences2 = aVar2;
        } else if (z4) {
            sharedPreferences2 = hVar2;
        }
        boolean z8 = sharedPreferences2.getBoolean(str, false);
        String string4 = sb.toString();
        if (string4.equals("1---")) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
            String str5 = str2;
            if (defaultSharedPreferences.contains(str5)) {
                defaultSharedPreferences.edit().remove(str5).apply();
            }
        } else {
            String str6 = str2;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                C0165o.a(this.c, str6, string4);
                if (z8) {
                    if (string4.equals("1---")) {
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(this.a);
                        if (defaultSharedPreferences2.contains(str6)) {
                            defaultSharedPreferences2.edit().remove(str6).apply();
                        }
                    } else {
                        SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(this.a);
                        defaultSharedPreferences3.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, string4).apply();
                        defaultSharedPreferences3.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
                        defaultSharedPreferences3.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(string4.charAt(1))).apply();
                        defaultSharedPreferences3.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(string4.charAt(2))).apply();
                        C0165o.a(defaultSharedPreferences3, OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(string4.charAt(3)));
                    }
                }
            }
        }
        OTLogger.a("IABCCPA_Consent", 4, "IAB CCPA string set with value = ".concat(string4));
        if (!z2) {
            return true;
        }
        Context context4 = this.a;
        SharedPreferences sharedPreferences3 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z9) {
            if (C0158h.a(Boolean.FALSE, (z9 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences3, string5);
                hVar3 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                } else {
                    aVar3 = null;
                    hVar3 = null;
                    z5 = false;
                }
            }
            z5 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z5 = true;
            } else {
                aVar3 = null;
                hVar3 = null;
                z5 = false;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z5) {
            sharedPreferences3 = aVar3;
        } else if (z5) {
            sharedPreferences3 = hVar3;
        }
        String string6 = sharedPreferences3.getString("OTT_CCPA_CUSTOM_GROUP_IDS", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
            jSONArray = null;
        } else {
            try {
                JSONArray jSONArray2 = new JSONArray(string6);
                jSONArray = new JSONArray();
                for (int i = 0; i < jSONArray2.length(); i++) {
                    Context context5 = this.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, "OTT_DEFAULT_USER");
                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context5, ".OT_CMP_DEFAULT_USER");
                    if (com.onetrust.otpublishers.headless.Internal.Preferences.g.a(jSONArray2.get(i).toString(), eVar6.b().getString("OTT_CONSENT_STATUS", ""))) {
                        jSONArray.put(jSONArray2.get(i).toString());
                    } else {
                        String string7 = jSONArray2.get(i).toString();
                        String string8 = sharedPreferences3.getString("OT_UI_VALID_GROUP_IDS", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string8)) {
                            zHas = false;
                        } else {
                            Locale locale = Locale.ENGLISH;
                            zHas = new JSONObject(string8.toLowerCase(locale)).has(string7.toLowerCase(locale));
                        }
                        if (zHas) {
                            jSONArray.put(jSONArray2.get(i).toString());
                        }
                    }
                }
                OTLogger.a("IABCCPA_Consent", 3, "Groups belong to CCPA category : " + jSONArray);
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("Error while fetching CCPA groups, err : "), 6, "IABCCPA_Consent");
                jSONArray = null;
            }
            if (jSONArray == null) {
                jSONArray = null;
            }
        }
        if (jSONArray == null || jSONArray.length() == 0) {
            OTLogger.a("IABCCPA_Consent", 6, "Subgroups belong to CCPA category not found");
            return true;
        }
        try {
            x xVar = new x(this.a);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                xVar.b(jSONArray.get(i2).toString(), z);
            }
            xVar.b(strB, z);
            xVar.a(false, false);
            return true;
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Could not update the consent for CCPA groups, err : "), 6, "IABCCPA_Consent");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    public final String b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        return sharedPreferences.getString("OT_CCPA_CATEGORY_ID", "");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    public final void c() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        if (!sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
            this.c.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    public final void a() {
        if (this.c.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            this.c.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            OTLogger.a("IABCCPA_Consent", 4, "CCPA String deleted");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    public final void a(JSONObject jSONObject) {
        String string;
        boolean zHas;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String strOptString = jSONObject.optString("parentCCPACategory", "");
        String strOptString2 = jSONObject.optString("ccpaGeo", "");
        boolean zOptBoolean = jSONObject.optBoolean("ccpaLspa", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("ccpaExpNotice", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("computeCCPA", false);
        this.b.b().edit().putBoolean("OT_COMPUTE_CCPA_REGION", zOptBoolean3).apply();
        if (zOptBoolean3) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                String string2 = this.b.b().getString("OT_UI_VALID_GROUP_IDS", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    zHas = false;
                } else {
                    Locale locale = Locale.ENGLISH;
                    zHas = new JSONObject(string2.toLowerCase(locale)).has(strOptString.toLowerCase(locale));
                }
                if (zHas) {
                    Context context = this.a;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z2) {
                        if (z2) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                            z = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z = true;
                                aVar = null;
                            } else {
                                z = false;
                                aVar = null;
                            }
                        }
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                    new com.onetrust.otpublishers.headless.gpp.c(context);
                    if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    String str = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                    if (!this.c.contains(str)) {
                        this.c.edit().putString(str, "1---").apply();
                        OTLogger.a("IABCCPA_Consent", 4, "CCPA initialized? = " + this.c.contains(str));
                    }
                    SharedPreferences.Editor editorEdit = this.b.b().edit();
                    editorEdit.putString("OT_CCPA_CATEGORY_ID", strOptString);
                    editorEdit.putString("OTT_CCPA_GEOLOCATIONS", strOptString2);
                    editorEdit.putBoolean("OTT_EXPLICIT_NOTICE", zOptBoolean2);
                    editorEdit.putBoolean("OTT_AGREEMENT_TERMS_APPLIES", zOptBoolean);
                    editorEdit.apply();
                    a(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).a(strOptString) == 1, false);
                } else {
                    OTLogger.a("OneTrust", 5, "Invalid CCPA configuration. Please assign SDKs to the CCPA category or its subgroups.");
                }
            }
        } else {
            c();
            String string4 = this.b.b().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                OTLogger.a("OneTrust", 5, "Compute CCPA disabled for this template from OneTrust UI");
            } else {
                Context context2 = this.a;
                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER");
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER");
                }
                OTGeolocationModel oTGeolocationModelA = A.a(string4);
                if (!OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(strOptString2) && (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2) || oTGeolocationModelA == null || !oTGeolocationModelA.compareLocation(strOptString2))) {
                    OTLogger.a("OneTrust", 5, "CCPA string not updated for location " + strOptString2 + " as user's location " + string4 + " is out of ccpa configured region");
                }
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(b())) {
            return;
        }
        new JSONArray();
        String strB = b();
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.b().getString("OTT_PARENT_GROUPS", ""));
            if (jSONObject2.has(strB)) {
                JSONArray jSONArray = jSONObject2.getJSONArray(strB);
                SharedPreferences.Editor editorEdit2 = this.b.b().edit();
                if (jSONArray instanceof JSONArray) {
                    string = JSONArrayInstrumentation.toString(jSONArray);
                } else {
                    string = jSONArray.toString();
                }
                editorEdit2.putString("OTT_CCPA_CUSTOM_GROUP_IDS", string).apply();
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error when CCPA subgroups are fetched, err : "), 6, "IABCCPA_Consent");
        }
    }
}
