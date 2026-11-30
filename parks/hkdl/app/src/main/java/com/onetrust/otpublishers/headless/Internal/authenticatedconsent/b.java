package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.c0;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Helper.p0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.cmp.api.v;
import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b {
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    public static a a(e eVar) {
        String string = eVar.b().getString("OT_CMP_OT_CONSENT_STR", "");
        if (d.v(string)) {
            return null;
        }
        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0005a.a(eVar);
        if (jA == 0) {
            return null;
        }
        SharedPreferences sharedPreferencesB = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB, "sharedPreferences");
        String string2 = sharedPreferencesB.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (string2 == null || string2.length() == 0) {
            string2 = sharedPreferencesB.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        String str = d.v(string2) ? "" : string2;
        SharedPreferences sharedPreferencesB2 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB2, "sharedPreferences");
        String string3 = sharedPreferencesB2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        String str2 = d.v(string3) ? "" : string3;
        SharedPreferences sharedPreferencesB3 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB3, "sharedPreferences");
        String string4 = sharedPreferencesB3.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        return new a(string, str, str2, d.v(string4) ? "" : string4, jA);
    }

    public static boolean d(long j, JSONObject jSONObject) throws JSONException {
        long epochMilli;
        if (jSONObject.has("preferences")) {
            JSONArray jSONArray = jSONObject.getJSONArray("preferences");
            if (jSONArray.length() != 0) {
                long j2 = 0;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.has("consentDate")) {
                        String string = jSONObject2.getString("consentDate");
                        epochMilli = (SafeJsonPrimitive.NULL_STRING.equalsIgnoreCase(string) || d.v(string)) ? -1L : Instant.parse(string).toEpochMilli();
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

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    public static int f(e eVar) {
        int i;
        String string = eVar.b().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has("status")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("status");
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
                b0.a(e, new StringBuilder("Error on parsing OT formatted data. Error = "), 6, "authenticatedConsentFlow");
            }
        } else {
            i = 0;
        }
        OTLogger.a("authenticatedConsentFlow", 3, "Profile sync status = " + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0264  */
    /* JADX WARN: Code duplicated, block: B:105:0x0267  */
    /* JADX WARN: Code duplicated, block: B:108:0x0275 A[Catch: JSONException -> 0x027b, TRY_LEAVE, TryCatch #0 {JSONException -> 0x027b, blocks: (B:99:0x025a, B:106:0x0269, B:108:0x0275), top: B:137:0x025a }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0288  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x0295 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0155  */
    /* JADX WARN: Code duplicated, block: B:57:0x015e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0172  */
    /* JADX WARN: Code duplicated, block: B:63:0x0193  */
    /* JADX WARN: Code duplicated, block: B:66:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x0204  */
    /* JADX WARN: Code duplicated, block: B:84:0x0213  */
    /* JADX WARN: Code duplicated, block: B:85:0x0215  */
    /* JADX WARN: Code duplicated, block: B:88:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0222  */
    /* JADX WARN: Code duplicated, block: B:92:0x0233  */
    /* JADX WARN: Code duplicated, block: B:95:0x0249  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0172, please report this as an issue */
    public final void b() {
        g gVar;
        int i;
        e eVar;
        long j;
        Context context;
        SharedPreferences sharedPreferences;
        boolean z;
        boolean z2;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        SharedPreferences sharedPreferences2;
        boolean z3;
        int i2;
        e eVar3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        JSONObject jSONObject;
        boolean zD;
        SharedPreferences sharedPreferences3;
        String string;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        e eVar5;
        g gVar2 = new g(this.a);
        String str = "0";
        String string2 = gVar2.a.b().getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        w.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string2, "authenticatedConsentFlow");
        if (string2 == null || "0".equalsIgnoreCase(string2)) {
            return;
        }
        e eVar6 = new e(this.a, "OTT_DEFAULT_USER");
        boolean z5 = gVar2.a.b().getBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", false);
        x.a("isAuthenticatedConsentEnabled = ", z5, 3, "authenticatedConsentFlow");
        if (z5) {
            OTLogger.a("authenticatedConsentFlow", 3, "isAuthenticatedConsentEnabled =  true");
            if (200 != f(eVar6)) {
                return;
            }
            if (h()) {
                gVar = gVar2;
                string2 = string2;
                str = "0";
                i = 3;
                eVar = eVar6;
            } else {
                Context context2 = this.a;
                e eVar7 = com.onetrust.otpublishers.headless.cmp.h.a ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0);
                if ("1".equalsIgnoreCase(string2)) {
                    String string3 = eVar7.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (d.v(string3)) {
                        gVar = gVar2;
                    } else {
                        Context context3 = this.a;
                        StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        gVar = gVar2;
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
                        String strP3 = dVar3.p(string3);
                        if (strP3 == null) {
                            strP3 = dVar3.o();
                        }
                        String string4 = n0.a(sb, strP3, context3, 0).getString("OTT_LAST_GIVEN_CONSENT", "0");
                        j = d.v(string4) ? 0L : Long.parseLong(string4);
                        if (j <= 0) {
                            OTLogger.a("authenticatedConsentFlow", 3, "User is not consented in generic profile, so aborting authenticated consent flow.");
                        } else {
                            context = this.a;
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z = com.onetrust.otpublishers.headless.cmp.h.a;
                            z2 = true;
                            try {
                                if (z) {
                                    if (z) {
                                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        eVar = eVar6;
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                                    }
                                    hVar = null;
                                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                                    if (z3) {
                                        if (z3) {
                                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sbA = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strP2 = dVar2.p(string6);
                                            if (strP2 == null) {
                                                strP2 = dVar2.o();
                                            }
                                            z4 = false;
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP2, context, 0));
                                        } else {
                                            i2 = 0;
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                                            sharedPreferences3 = aVar;
                                        } else if (z2) {
                                            sharedPreferences3 = hVar;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                        string = sharedPreferences3.getString("OT_PROFILE_DATA", "");
                                        if (d.v(string)) {
                                            jSONObject = new JSONObject();
                                        } else {
                                            jSONObject = new JSONObject(string);
                                        }
                                        if (jSONObject.has("sync")) {
                                            try {
                                                zD = d(j, jSONObject.getJSONObject("sync"));
                                            } catch (JSONException unused) {
                                                OTLogger.a("authenticatedConsentFlow", 6, "Error on parsing profile data.");
                                                zD = z4;
                                            }
                                        } else {
                                            zD = z4;
                                        }
                                        i = 3;
                                        x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                                    } else {
                                        sharedPreferences = sharedPreferences;
                                        i2 = 0;
                                    }
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                                    } else {
                                        eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strP = dVar.p(string7);
                                        if (strP == null) {
                                            strP = dVar.o();
                                        }
                                        z4 = false;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb2, strP, context, 0));
                                    } else {
                                        z4 = false;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                    if (d.v(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (jSONObject.has("sync")) {
                                        zD = d(j, jSONObject.getJSONObject("sync"));
                                    } else {
                                        zD = z4;
                                    }
                                    i = 3;
                                    x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                                } else {
                                    string2 = string2;
                                }
                                if (z3) {
                                    if (z3) {
                                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA2 = u.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strP2 = dVar2.p(string8);
                                        if (strP2 == null) {
                                            strP2 = dVar2.o();
                                        }
                                        z4 = false;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA2, strP2, context, 0));
                                    } else {
                                        i2 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                    if (d.v(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (jSONObject.has("sync")) {
                                        zD = d(j, jSONObject.getJSONObject("sync"));
                                    } else {
                                        zD = z4;
                                    }
                                    i = 3;
                                    x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                                } else {
                                    sharedPreferences = sharedPreferences;
                                    i2 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                                if (d.v(string)) {
                                    jSONObject = new JSONObject(string);
                                } else {
                                    jSONObject = new JSONObject();
                                }
                            } catch (JSONException e) {
                                b0.a(e, new StringBuilder("error while getting profile data json, err: "), 6, "OneTrust");
                            }
                            eVar = eVar6;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                            } else {
                                aVar = null;
                                z2 = false;
                                hVar = null;
                            }
                            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                            z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                            } else {
                                eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strP = dVar.p(string9);
                                if (strP == null) {
                                    strP = dVar.o();
                                }
                                z4 = false;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb3, strP, context, 0));
                            } else {
                                z4 = false;
                            }
                            if (jSONObject.has("sync")) {
                                zD = d(j, jSONObject.getJSONObject("sync"));
                            } else {
                                zD = z4;
                            }
                            i = 3;
                            x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                        }
                    }
                    string2 = string2;
                    eVar = eVar6;
                    i = 3;
                    zD = false;
                } else {
                    gVar = gVar2;
                    if ("2".equalsIgnoreCase(string2)) {
                        String string10 = eVar7.b().getString("OT_ACTIVE_PROFILE_ID", "");
                        String string11 = eVar7.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                        if (string10 != null && !string10.equalsIgnoreCase(string11)) {
                            Context context4 = this.a;
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
                            String strP4 = dVar4.p(string10);
                            if (strP4 == null) {
                                strP4 = dVar4.o();
                            }
                            String string12 = n0.a(sb4, strP4, context4, 0).getString("OTT_LAST_GIVEN_CONSENT", "0");
                            j = d.v(string12) ? 0L : Long.parseLong(string12);
                            if (j <= 0) {
                                OTLogger.a("authenticatedConsentFlow", 3, "Existing user is not consented in device, so aborting authenticated consent flow.");
                            }
                        }
                        string2 = string2;
                        eVar = eVar6;
                        i = 3;
                        zD = false;
                    } else {
                        j = 0;
                    }
                    context = this.a;
                    sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z = com.onetrust.otpublishers.headless.cmp.h.a;
                    z2 = true;
                    if (z) {
                        if (z) {
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            eVar = eVar6;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                        }
                        hVar = null;
                        sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string14 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA3 = u.a("activeprofileId = ", string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strP2 = dVar2.p(string14);
                                if (strP2 == null) {
                                    strP2 = dVar2.o();
                                }
                                z4 = false;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA3, strP2, context, 0));
                            } else {
                                i2 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                            if (d.v(string)) {
                                jSONObject = new JSONObject(string);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            if (jSONObject.has("sync")) {
                                zD = d(j, jSONObject.getJSONObject("sync"));
                            } else {
                                zD = z4;
                            }
                            i = 3;
                            x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                        } else {
                            sharedPreferences = sharedPreferences;
                            i2 = 0;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                        } else {
                            eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strP = dVar.p(string15);
                            if (strP == null) {
                                strP = dVar.o();
                            }
                            z4 = false;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb5, strP, context, 0));
                        } else {
                            z4 = false;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (d.v(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (jSONObject.has("sync")) {
                            zD = d(j, jSONObject.getJSONObject("sync"));
                        } else {
                            zD = z4;
                        }
                        i = 3;
                        x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                    } else {
                        string2 = string2;
                    }
                    eVar = eVar6;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        z2 = false;
                        hVar = null;
                    }
                    sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (z3) {
                            eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA4 = u.a("activeprofileId = ", string16, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strP2 = dVar2.p(string16);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            z4 = false;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA4, strP2, context, 0));
                        } else {
                            i2 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (d.v(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (jSONObject.has("sync")) {
                            zD = d(j, jSONObject.getJSONObject("sync"));
                        } else {
                            zD = z4;
                        }
                        i = 3;
                        x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                    } else {
                        sharedPreferences = sharedPreferences;
                        i2 = 0;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP = dVar.p(string17);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        z4 = false;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb6, strP, context, 0));
                    } else {
                        z4 = false;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (d.v(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.has("sync")) {
                        zD = d(j, jSONObject.getJSONObject("sync"));
                    } else {
                        zD = z4;
                    }
                    i = 3;
                    x.a("existingUserWithOldProfileConsent flow = ", zD, 3, "authenticatedConsentFlow");
                }
                if (!zD) {
                    return;
                }
            }
            OTLogger.a("authenticatedConsentFlow", i, "Its new user or existing user with old consent flow.");
            if (e(eVar, string2)) {
                return;
            }
        } else {
            gVar = gVar2;
            str = "0";
            OTLogger.a("authenticatedConsentFlow", 3, "isAuthenticatedConsentEnabled =  false");
            if (200 != f(eVar6) || !h()) {
                return;
            }
            OTLogger.a("authenticatedConsentFlow", 3, "Its new user flow with isAuthenticatedConsentEnabled =  false");
            if (e(eVar6, string2)) {
                return;
            }
        }
        gVar.n(str);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    public final void c(a aVar) {
        g gVar = new g(this.a);
        String string = gVar.a.b().getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        w.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string, "authenticatedConsentFlow");
        if (string == null || "0".equalsIgnoreCase(string)) {
            return;
        }
        if (aVar == null && "1".equalsIgnoreCase(string)) {
            Context context = this.a;
            String string2 = (com.onetrust.otpublishers.headless.cmp.h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            aVar = d.v(string2) ? null : a(new e(this.a, string2, (Object) null));
        }
        if (aVar != null) {
            if ("1".equalsIgnoreCase(string)) {
                Context context2 = this.a;
                Intrinsics.checkNotNullParameter(context2, "context");
                boolean z = aVar.e > com.onetrust.otpublishers.headless.cmp.preference.a.C0005a.a(new e(context2, ".OT_CMP_DEFAULT_USER"));
                x.a("latestServerConsentTime is old? : ", z, 3, "authenticatedConsentFlow");
                if (z) {
                    new v(this.a).k(com.onetrust.otpublishers.headless.cmp.h.b, aVar);
                } else if ("2".equalsIgnoreCase(string)) {
                    new v(this.a).k(com.onetrust.otpublishers.headless.cmp.h.b, aVar);
                }
            } else if ("2".equalsIgnoreCase(string)) {
                new v(this.a).k(com.onetrust.otpublishers.headless.cmp.h.b, aVar);
            }
        }
        gVar.n("0");
        new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b();
    }

    public final boolean e(e eVar, String str) {
        if ("1".equalsIgnoreCase(str)) {
            Context context = this.a;
            e eVar2 = com.onetrust.otpublishers.headless.cmp.h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0);
            String string = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (d.v(string)) {
                return true;
            }
            Context context2 = this.a;
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
            String strP = dVar.p(string);
            if (strP == null) {
                strP = dVar.o();
            }
            SharedPreferences sharedPreferencesA = n0.a(sb, strP, context2, 0);
            String string2 = sharedPreferencesA.getString("OTT_LAST_GIVEN_CONSENT", "0");
            if ((d.v(string2) ? 0L : Long.parseLong(string2)) <= 0) {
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
            String strP2 = dVar2.p(string3);
            if (strP2 == null) {
                strP2 = dVar2.o();
            }
            SharedPreferences sharedPreferencesA2 = n0.a(sb2, strP2, context3, 0);
            String string4 = sharedPreferencesA2.getString("OTT_LAST_GIVEN_CONSENT", "0");
            if ((d.v(string4) ? 0L : Long.parseLong(string4)) > 0) {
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
                new com.onetrust.otpublishers.headless.Internal.profile.a(this.a).c(string, true, true, true);
            } catch (Exception e) {
                c0.a(e, new StringBuilder("Error on restoreDataWithExceptionHandling,Error = "), 6, "OTSDKExceptions");
            }
        }
        if (!"0".equalsIgnoreCase(str)) {
            eVar.b().edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
            JSONObject jSONObjectS = d.s(eVar.b().getString("OTT_CONSENT_STATUS", ""));
            if (jSONObjectS != null) {
                new p0(this.a).a(jSONObjectS, false);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0058  */
    /* JADX WARN: Code duplicated, block: B:12:0x005c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0062  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa  */
    public final a g() {
        e eVar;
        boolean z;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        a aVar2;
        e eVar2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (z3) {
                aVar2 = null;
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                aVar2 = null;
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
            w.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string3, "authenticatedConsentFlow");
            return (string3 == null && "2".equalsIgnoreCase(string3)) ? a(new e(this.a, ".OT_CMP_DEFAULT_USER")) : aVar2;
        }
        aVar2 = null;
        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z) {
                sharedPreferences = hVar;
            }
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        w.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string4, "authenticatedConsentFlow");
        if (string4 == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    public final boolean h() {
        JSONObject jSONObject;
        boolean z;
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        try {
            String string = eVar.b().getString("OT_PROFILE_DATA", "");
            jSONObject = !d.v(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while getting profile data json, err: "), 6, "OneTrust");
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
        x.a("New user profile flow = ", z, 3, "authenticatedConsentFlow");
        return z;
    }
}
