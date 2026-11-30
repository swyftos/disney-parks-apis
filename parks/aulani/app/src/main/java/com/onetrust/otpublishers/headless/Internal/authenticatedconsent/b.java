package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Helper.v;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.cmp.api.o;
import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    public final void a(a aVar) {
        g gVar = new g(this.a);
        String string = gVar.a.b().getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        C0154d.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string, "authenticatedConsentFlow");
        if (string == null || EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equalsIgnoreCase(string)) {
            return;
        }
        if (aVar == null && AdobeNotificationTrackingHelper.ACTION_OPENED.equalsIgnoreCase(string)) {
            Context context = this.a;
            String string2 = (com.onetrust.otpublishers.headless.cmp.g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            aVar = d.d(string2) ? null : a(new e(this.a, string2, (Object) null));
        }
        if (aVar != null) {
            if (AdobeNotificationTrackingHelper.ACTION_OPENED.equalsIgnoreCase(string)) {
                Context context2 = this.a;
                Intrinsics.checkNotNullParameter(context2, "context");
                boolean z = aVar.e > com.onetrust.otpublishers.headless.cmp.preference.a.C0031a.a(new e(context2, ".OT_CMP_DEFAULT_USER"));
                C0155e.a("latestServerConsentTime is old? : ", z, 3, "authenticatedConsentFlow");
                if (z) {
                    new o(this.a).a(com.onetrust.otpublishers.headless.cmp.g.b, aVar);
                } else if (AdobeNotificationTrackingHelper.ACTION_CLICKED.equalsIgnoreCase(string)) {
                    new o(this.a).a(com.onetrust.otpublishers.headless.cmp.g.b, aVar);
                }
            } else if (AdobeNotificationTrackingHelper.ACTION_CLICKED.equalsIgnoreCase(string)) {
                new o(this.a).a(com.onetrust.otpublishers.headless.cmp.g.b, aVar);
            }
        }
        gVar.c(EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0059  */
    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0063  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:17:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    public final a b() {
        e eVar;
        boolean z;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        a aVar2;
        e eVar2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (z3) {
                aVar2 = null;
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                aVar2 = null;
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            C0154d.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string3, "authenticatedConsentFlow");
            return (string3 == null && AdobeNotificationTrackingHelper.ACTION_CLICKED.equalsIgnoreCase(string3)) ? a(new e(this.a, ".OT_CMP_DEFAULT_USER")) : aVar2;
        }
        aVar2 = null;
        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            if (z) {
                sharedPreferences = hVar;
            }
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        C0154d.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string4, "authenticatedConsentFlow");
        if (string4 == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    public final boolean c() {
        JSONObject jSONObject;
        boolean z;
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_PROFILE_DATA", "");
            jSONObject = !d.d(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting profile data json, err: "), 6, "OneTrust");
        }
        if (jSONObject.has("fetch")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("fetch");
                if (jSONObject2.has("preferences") && jSONObject2.getJSONArray("preferences").length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (JSONException unused) {
                OTLogger.a("authenticatedConsentFlow", 6, "Error on parsing profile data.");
            }
        } else {
            z = false;
        }
        C0155e.a("New user profile flow = ", z, 3, "authenticatedConsentFlow");
        return z;
    }

    public static a a(e eVar) {
        String string = eVar.b().getString("OT_CMP_OT_CONSENT_STR", "");
        if (d.d(string)) {
            return null;
        }
        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0031a.a(eVar);
        if (jA == 0) {
            return null;
        }
        SharedPreferences sharedPreferencesB = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB, "sharedPreferences");
        String string2 = sharedPreferencesB.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (string2 == null || string2.length() == 0) {
            string2 = sharedPreferencesB.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        String str = d.d(string2) ? "" : string2;
        SharedPreferences sharedPreferencesB2 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB2, "sharedPreferences");
        String string3 = sharedPreferencesB2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        String str2 = d.d(string3) ? "" : string3;
        SharedPreferences sharedPreferencesB3 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB3, "sharedPreferences");
        String string4 = sharedPreferencesB3.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        return new a(string, str, str2, d.d(string4) ? "" : string4, jA);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    public static int b(e eVar) {
        int i;
        String string = eVar.b().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                    if (jSONObject2.has("profile")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("profile");
                        if (jSONObject3.has("code")) {
                            i = jSONObject3.getInt("code");
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing OT formatted data. Error = "), 6, "authenticatedConsentFlow");
            }
        } else {
            i = 0;
        }
        OTLogger.a("authenticatedConsentFlow", 3, "Profile sync status = " + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x025e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0261  */
    /* JADX WARN: Code duplicated, block: B:107:0x026f A[Catch: JSONException -> 0x0275, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0275, blocks: (B:98:0x0254, B:105:0x0263, B:107:0x026f), top: B:135:0x0254 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0282  */
    /* JADX WARN: Code duplicated, block: B:117:0x029d  */
    /* JADX WARN: Code duplicated, block: B:137:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0170  */
    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0195  */
    /* JADX WARN: Code duplicated, block: B:65:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x020e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x0217  */
    /* JADX WARN: Code duplicated, block: B:88:0x021d  */
    /* JADX WARN: Code duplicated, block: B:91:0x022e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:96:0x0252  */
    public final void a() {
        g gVar;
        int i;
        e eVar;
        e eVar2;
        long j;
        Context context;
        SharedPreferences sharedPreferences;
        boolean z;
        boolean z2;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        SharedPreferences sharedPreferences2;
        boolean z3;
        int i2;
        e eVar4;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        JSONObject jSONObject;
        boolean zA;
        SharedPreferences sharedPreferences3;
        String string;
        e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        e eVar6;
        g gVar2 = new g(this.a);
        SharedPreferences sharedPreferencesB = gVar2.a.b();
        String str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
        String string2 = sharedPreferencesB.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        C0154d.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string2, "authenticatedConsentFlow");
        if (string2 == null || EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equalsIgnoreCase(string2)) {
            return;
        }
        e eVar7 = new e(this.a, "OTT_DEFAULT_USER");
        boolean z5 = gVar2.a.b().getBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", false);
        C0155e.a("isAuthenticatedConsentEnabled = ", z5, 3, "authenticatedConsentFlow");
        if (z5) {
            OTLogger.a("authenticatedConsentFlow", 3, "isAuthenticatedConsentEnabled =  true");
            if (200 != b(eVar7)) {
                return;
            }
            if (c()) {
                gVar = gVar2;
                string2 = string2;
                str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                i = 3;
                eVar = eVar7;
            } else {
                Context context2 = this.a;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (AdobeNotificationTrackingHelper.ACTION_OPENED.equalsIgnoreCase(string2)) {
                    String string3 = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (d.d(string3)) {
                        gVar = gVar2;
                    } else {
                        Context context3 = this.a;
                        StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        gVar = gVar2;
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
                        String strD3 = dVar3.d(string3);
                        if (strD3 == null) {
                            strD3 = dVar3.d();
                        }
                        String string4 = t.a(sb, strD3, context3, 0).getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                        j = d.d(string4) ? 0L : Long.parseLong(string4);
                        if (j <= 0) {
                            OTLogger.a("authenticatedConsentFlow", 3, "User is not consented in generic profile, so aborting authenticated consent flow.");
                        } else {
                            context = this.a;
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z = com.onetrust.otpublishers.headless.cmp.g.a;
                            z2 = true;
                            try {
                                if (z) {
                                    if (z) {
                                        eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        eVar = eVar7;
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                                    }
                                    hVar = null;
                                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z3) {
                                        if (z3) {
                                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strD2 = dVar2.d(string6);
                                            if (strD2 == null) {
                                                strD2 = dVar2.d();
                                            }
                                            z4 = false;
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD2, context, 0));
                                        } else {
                                            i2 = 0;
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                                            sharedPreferences3 = aVar;
                                        } else if (z2) {
                                            sharedPreferences3 = hVar;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                        string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                                        if (!d.d(string)) {
                                            jSONObject = new JSONObject(string);
                                        } else {
                                            jSONObject = new JSONObject();
                                        }
                                        if (jSONObject.has("sync")) {
                                            try {
                                                zA = a(j, jSONObject.getJSONObject("sync"));
                                            } catch (JSONException unused) {
                                                OTLogger.a("authenticatedConsentFlow", 6, "Error on parsing profile data.");
                                                zA = z4;
                                            }
                                        } else {
                                            zA = z4;
                                        }
                                        i = 3;
                                        C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                                    } else {
                                        sharedPreferences = sharedPreferences;
                                        i2 = 0;
                                    }
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                                    } else {
                                        eVar4 = new e(context, "OTT_DEFAULT_USER", i2);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD = dVar.d(string7);
                                        if (strD == null) {
                                            strD = dVar.d();
                                        }
                                        z4 = false;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb2, strD, context, 0));
                                    } else {
                                        z4 = false;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z2) {
                                            sharedPreferences3 = hVar;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                    } else if (z2) {
                                        sharedPreferences3 = hVar;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                    string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                                    if (!d.d(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (jSONObject.has("sync")) {
                                        zA = a(j, jSONObject.getJSONObject("sync"));
                                    } else {
                                        zA = z4;
                                    }
                                    i = 3;
                                    C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                                } else {
                                    string2 = string2;
                                }
                                if (z3) {
                                    if (z3) {
                                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA2 = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD2 = dVar2.d(string8);
                                        if (strD2 == null) {
                                            strD2 = dVar2.d();
                                        }
                                        z4 = false;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA2, strD2, context, 0));
                                    } else {
                                        i2 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z2) {
                                            sharedPreferences3 = hVar;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                    } else if (z2) {
                                        sharedPreferences3 = hVar;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                    string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                                    if (!d.d(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (jSONObject.has("sync")) {
                                        zA = a(j, jSONObject.getJSONObject("sync"));
                                    } else {
                                        zA = z4;
                                    }
                                    i = 3;
                                    C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                                } else {
                                    sharedPreferences = sharedPreferences;
                                    i2 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z2) {
                                        sharedPreferences3 = hVar;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                } else if (z2) {
                                    sharedPreferences3 = hVar;
                                } else {
                                    sharedPreferences3 = sharedPreferences;
                                }
                                string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                                if (!d.d(string)) {
                                    jSONObject = new JSONObject(string);
                                } else {
                                    jSONObject = new JSONObject();
                                }
                            } catch (JSONException e) {
                                C0159i.a(e, new StringBuilder("error while getting profile data json, err: "), 6, "OneTrust");
                            }
                            eVar = eVar7;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                            } else {
                                aVar = null;
                                z2 = false;
                                hVar = null;
                            }
                            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                            z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                            } else {
                                eVar4 = new e(context, "OTT_DEFAULT_USER", i2);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD = dVar.d(string9);
                                if (strD == null) {
                                    strD = dVar.d();
                                }
                                z4 = false;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb3, strD, context, 0));
                            } else {
                                z4 = false;
                            }
                            if (jSONObject.has("sync")) {
                                zA = a(j, jSONObject.getJSONObject("sync"));
                            } else {
                                zA = z4;
                            }
                            i = 3;
                            C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                        }
                    }
                    string2 = string2;
                    eVar = eVar7;
                    i = 3;
                    zA = false;
                } else {
                    gVar = gVar2;
                    if (AdobeNotificationTrackingHelper.ACTION_CLICKED.equalsIgnoreCase(string2)) {
                        String string10 = eVar2.b().getString("OT_ACTIVE_PROFILE_ID", "");
                        String string11 = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (string10 != null && !string10.equalsIgnoreCase(string11)) {
                            Context context4 = this.a;
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
                            String strD4 = dVar4.d(string10);
                            if (strD4 == null) {
                                strD4 = dVar4.d();
                            }
                            String string12 = t.a(sb4, strD4, context4, 0).getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                            j = d.d(string12) ? 0L : Long.parseLong(string12);
                            if (j <= 0) {
                                OTLogger.a("authenticatedConsentFlow", 3, "Existing user is not consented in device, so aborting authenticated consent flow.");
                            }
                        }
                        string2 = string2;
                        eVar = eVar7;
                        i = 3;
                        zA = false;
                    } else {
                        j = 0;
                    }
                    context = this.a;
                    sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z = com.onetrust.otpublishers.headless.cmp.g.a;
                    z2 = true;
                    if (z) {
                        if (z) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            eVar = eVar7;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                        }
                        hVar = null;
                        sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z3) {
                            if (z3) {
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string14 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA3 = C0152b.a("activeprofileId = ", string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD2 = dVar2.d(string14);
                                if (strD2 == null) {
                                    strD2 = dVar2.d();
                                }
                                z4 = false;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA3, strD2, context, 0));
                            } else {
                                i2 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z2) {
                                    sharedPreferences3 = hVar;
                                } else {
                                    sharedPreferences3 = sharedPreferences;
                                }
                            } else if (z2) {
                                sharedPreferences3 = hVar;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                            string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                            if (!d.d(string)) {
                                jSONObject = new JSONObject(string);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            if (jSONObject.has("sync")) {
                                zA = a(j, jSONObject.getJSONObject("sync"));
                            } else {
                                zA = z4;
                            }
                            i = 3;
                            C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                        } else {
                            sharedPreferences = sharedPreferences;
                            i2 = 0;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                        } else {
                            eVar4 = new e(context, "OTT_DEFAULT_USER", i2);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD = dVar.d(string15);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            z4 = false;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb5, strD, context, 0));
                        } else {
                            z4 = false;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z2) {
                                sharedPreferences3 = hVar;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                        } else if (z2) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                        string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                        if (!d.d(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (jSONObject.has("sync")) {
                            zA = a(j, jSONObject.getJSONObject("sync"));
                        } else {
                            zA = z4;
                        }
                        i = 3;
                        C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                    } else {
                        string2 = string2;
                    }
                    eVar = eVar7;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        z2 = false;
                        hVar = null;
                    }
                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z3) {
                        if (z3) {
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA4 = C0152b.a("activeprofileId = ", string16, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD2 = dVar2.d(string16);
                            if (strD2 == null) {
                                strD2 = dVar2.d();
                            }
                            z4 = false;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA4, strD2, context, 0));
                        } else {
                            i2 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z2) {
                                sharedPreferences3 = hVar;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                        } else if (z2) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                        string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                        if (!d.d(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (jSONObject.has("sync")) {
                            zA = a(j, jSONObject.getJSONObject("sync"));
                        } else {
                            zA = z4;
                        }
                        i = 3;
                        C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                    } else {
                        sharedPreferences = sharedPreferences;
                        i2 = 0;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar4 = new e(context, "OTT_DEFAULT_USER", i2);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD = dVar.d(string17);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        z4 = false;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb6, strD, context, 0));
                    } else {
                        z4 = false;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z2) {
                            sharedPreferences3 = hVar;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                    string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                    if (!d.d(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.has("sync")) {
                        zA = a(j, jSONObject.getJSONObject("sync"));
                    } else {
                        zA = z4;
                    }
                    i = 3;
                    C0155e.a("existingUserWithOldProfileConsent flow = ", zA, 3, "authenticatedConsentFlow");
                }
                if (!zA) {
                    return;
                }
            }
            OTLogger.a("authenticatedConsentFlow", i, "Its new user or existing user with old consent flow.");
            if (a(eVar, string2)) {
                return;
            }
        } else {
            gVar = gVar2;
            str = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
            OTLogger.a("authenticatedConsentFlow", 3, "isAuthenticatedConsentEnabled =  false");
            if (200 != b(eVar7) || !c()) {
                return;
            }
            OTLogger.a("authenticatedConsentFlow", 3, "Its new user flow with isAuthenticatedConsentEnabled =  false");
            if (a(eVar7, string2)) {
                return;
            }
        }
        gVar.c(str);
    }

    public final boolean a(e eVar, String str) {
        e eVar2;
        if (AdobeNotificationTrackingHelper.ACTION_OPENED.equalsIgnoreCase(str)) {
            Context context = this.a;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            String string = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (d.d(string)) {
                return true;
            }
            Context context2 = this.a;
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
            String strD = dVar.d(string);
            if (strD == null) {
                strD = dVar.d();
            }
            SharedPreferences sharedPreferencesA = t.a(sb, strD, context2, 0);
            String string2 = sharedPreferencesA.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            if ((d.d(string2) ? 0L : Long.parseLong(string2)) <= 0) {
                OTLogger.a("authenticatedConsentFlow", 3, "User is not consented in generic profile, so aborting authenticated consent flow.");
                return true;
            }
            String string3 = eVar2.b().getString("OT_ACTIVE_PROFILE_ID", "");
            if (string3 == null || string.equalsIgnoreCase(string3)) {
                return true;
            }
            Context context3 = this.a;
            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
            String strD2 = dVar2.d(string3);
            if (strD2 == null) {
                strD2 = dVar2.d();
            }
            SharedPreferences sharedPreferencesA2 = t.a(sb2, strD2, context3, 0);
            String string4 = sharedPreferencesA2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            if ((d.d(string4) ? 0L : Long.parseLong(string4)) > 0) {
                OTLogger.a("authenticatedConsentFlow", 3, "User is already consented in active profile, so aborting authenticated consent flow.");
                return true;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesA2.edit();
            OTLogger.a("authenticatedConsentFlow", 3, "Updating activeProfile " + string3 + " with generic profile data.");
            for (String str2 : com.onetrust.otpublishers.headless.Internal.Constants.a.b) {
                if (str2.endsWith(".string")) {
                    String strReplace = str2.replace(".string", "");
                    if (sharedPreferencesA.contains(strReplace)) {
                        editorEdit.putString(strReplace, sharedPreferencesA.getString(strReplace, ""));
                    }
                } else if (str2.endsWith(".int")) {
                    String strReplace2 = str2.replace(".int", "");
                    if (sharedPreferencesA.contains(strReplace2)) {
                        editorEdit.putInt(strReplace2, sharedPreferencesA.getInt(strReplace2, -1));
                    }
                } else if (str2.endsWith(".long")) {
                    String strReplace3 = str2.replace(".long", "");
                    if (sharedPreferencesA.contains(strReplace3)) {
                        editorEdit.putLong(strReplace3, sharedPreferencesA.getLong(strReplace3, -1L));
                    }
                } else if (str2.endsWith(".bool")) {
                    String strReplace4 = str2.replace(".bool", "");
                    if (sharedPreferencesA.contains(strReplace4)) {
                        editorEdit.putBoolean(strReplace4, sharedPreferencesA.getBoolean(strReplace4, false));
                    }
                }
            }
            editorEdit.apply();
            try {
                new com.onetrust.otpublishers.headless.Internal.profile.a(this.a).a(string, true, true, true);
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("Error on restoreDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
            }
        }
        if (!EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equalsIgnoreCase(str)) {
            eVar.b().edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
            JSONObject jSONObjectC = d.c(eVar.b().getString("OTT_CONSENT_STATUS", ""));
            if (jSONObjectC != null) {
                new v(this.a).a(jSONObjectC, false);
            }
        }
        return false;
    }

    public static boolean a(long j, JSONObject jSONObject) throws JSONException {
        long epochMilli;
        if (jSONObject.has("preferences")) {
            JSONArray jSONArray = jSONObject.getJSONArray("preferences");
            if (jSONArray.length() != 0) {
                long j2 = 0;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.has("consentDate")) {
                        String string = jSONObject2.getString("consentDate");
                        epochMilli = (NewRelicUtils.NULL_STRING.equalsIgnoreCase(string) || d.d(string)) ? -1L : Instant.parse(string).toEpochMilli();
                    } else {
                        epochMilli = 0;
                    }
                    if (epochMilli > j2) {
                        j2 = epochMilli;
                    }
                }
                OTLogger.a("authenticatedConsentFlow", 3, "recent consented time stamp = " + j2);
                if (j > j2) {
                    return true;
                }
            }
        }
        return false;
    }
}
