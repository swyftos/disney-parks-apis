package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.profile.c;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.cmp.api.p;
import com.onetrust.otpublishers.headless.cmp.h;
import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b {
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x026b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x0270 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0272  */
    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:121:0x0298  */
    /* JADX WARN: Code duplicated, block: B:123:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x029f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:147:0x030a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0310  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    /* JADX WARN: Code duplicated, block: B:151:0x0314  */
    /* JADX WARN: Code duplicated, block: B:152:0x031b  */
    /* JADX WARN: Code duplicated, block: B:155:0x032e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0335  */
    /* JADX WARN: Code duplicated, block: B:168:0x0372  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x01bc, please report this as an issue */
    public final void a(OTSdkParams oTSdkParams) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        e eVar2;
        SharedPreferences sharedPreferences;
        String str;
        SharedPreferences sharedPreferences2;
        OTProfileSyncParams otProfileSyncParams;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        g gVar2;
        SharedPreferences sharedPreferences3;
        SharedPreferences sharedPreferences4;
        String string;
        long j;
        long jA;
        boolean z3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        g gVar3;
        e eVar3;
        g gVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        boolean z5;
        String string2;
        Context context = this.a;
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z6 = h.a;
        if (z6) {
            if (d.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string3);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        SharedPreferences sharedPreferences6 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z7 = h.a;
        if (z7) {
            if (d.a(Boolean.FALSE, (z7 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences6, string4);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new g(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new g(context, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (oTSdkParams == null || !com.onetrust.otpublishers.headless.Internal.b.b(oTSdkParams.getCreateProfile()) || (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) == null || !com.onetrust.otpublishers.headless.Internal.b.b(otProfileSyncParams.getSyncProfile()) || com.onetrust.otpublishers.headless.Internal.d.a(otProfileSyncParams.getSyncProfileAuth())) {
            sharedPreferences = sharedPreferences5;
            aVar = aVar;
            str = "0";
        } else {
            String identifier = otProfileSyncParams.getIdentifier();
            if (com.onetrust.otpublishers.headless.Internal.d.a(identifier)) {
                sharedPreferences = sharedPreferences5;
                aVar = aVar;
            } else {
                Context context2 = this.a;
                sharedPreferences = sharedPreferences5;
                SharedPreferences sharedPreferences7 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z8 = h.a;
                if (z8) {
                    if (d.a(Boolean.FALSE, (z8 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences7, string5);
                        z2 = true;
                    }
                    gVar2 = null;
                    if (!h.a && z2) {
                        sharedPreferences3 = aVar2;
                    } else if (z2) {
                        sharedPreferences3 = gVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences7;
                    }
                    sharedPreferences3.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (!h.a && z2) {
                        sharedPreferences4 = aVar2;
                    } else if (z2) {
                        sharedPreferences4 = gVar2;
                    } else {
                        sharedPreferences4 = sharedPreferences7;
                    }
                    string = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                        j = 0;
                        jA = 0;
                    } else {
                        j = 0;
                        jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0065a.a(new e(this.a, string, (Object) null));
                        OTLogger.a("authenticatedConsentFlow", 3, "Active profile consent time: " + jA + " for profile: " + string);
                    }
                    if (jA <= j && !com.onetrust.otpublishers.headless.Internal.d.a(string) && string != null && !identifier.equalsIgnoreCase(string)) {
                        Context context3 = this.a;
                        SharedPreferences sharedPreferences8 = aVar2;
                        SharedPreferences sharedPreferences9 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        if (!h.a || com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                            z2 = z2;
                        } else {
                            if (d.a(Boolean.FALSE, (h.a ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences9, string);
                                gVar4 = null;
                            }
                            z5 = true;
                            if (!h.a && z5) {
                                sharedPreferences9 = aVar4;
                            } else if (z5) {
                                sharedPreferences9 = gVar4;
                            }
                            string2 = sharedPreferences9.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                            OTLogger.a("authenticatedConsentFlow", 3, "Checking previous profile: " + string + ", syncProfileAuth: " + string2);
                            if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                                if (h.a || !z2) {
                                    if (z2) {
                                        sharedPreferences8 = gVar2;
                                    } else {
                                        sharedPreferences8 = sharedPreferences7;
                                    }
                                }
                                sharedPreferences8.edit().putString("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC", string).apply();
                                OTLogger.a("authenticatedConsentFlow", 3, "Storing previous profile ID for consent sync: ".concat(string));
                                str = "1";
                            } else {
                                OTLogger.a("authenticatedConsentFlow", 3, "Previous profile has sync auth, skipping transfer");
                                if (jA <= j) {
                                }
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                            if (d.a(Boolean.FALSE, (h.a ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                gVar4 = new g(context3, sharedPreferences9, string);
                                aVar4 = null;
                                z5 = true;
                            }
                            if (!h.a) {
                                if (z5) {
                                    sharedPreferences9 = gVar4;
                                }
                            } else if (z5) {
                                sharedPreferences9 = gVar4;
                            }
                            string2 = sharedPreferences9.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                            OTLogger.a("authenticatedConsentFlow", 3, "Checking previous profile: " + string + ", syncProfileAuth: " + string2);
                            if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                                if (h.a) {
                                    if (z2) {
                                        sharedPreferences8 = gVar2;
                                    } else {
                                        sharedPreferences8 = sharedPreferences7;
                                    }
                                } else if (z2) {
                                    sharedPreferences8 = gVar2;
                                } else {
                                    sharedPreferences8 = sharedPreferences7;
                                }
                                sharedPreferences8.edit().putString("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC", string).apply();
                                OTLogger.a("authenticatedConsentFlow", 3, "Storing previous profile ID for consent sync: ".concat(string));
                                str = "1";
                            } else {
                                OTLogger.a("authenticatedConsentFlow", 3, "Previous profile has sync auth, skipping transfer");
                                if (jA <= j) {
                                }
                            }
                        }
                        gVar4 = null;
                        aVar4 = null;
                        z5 = false;
                        if (!h.a) {
                            if (z5) {
                                sharedPreferences9 = gVar4;
                            }
                        } else if (z5) {
                            sharedPreferences9 = gVar4;
                        }
                        string2 = sharedPreferences9.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                        OTLogger.a("authenticatedConsentFlow", 3, "Checking previous profile: " + string + ", syncProfileAuth: " + string2);
                        if (com.onetrust.otpublishers.headless.Internal.d.a(string2)) {
                            if (h.a) {
                                if (z2) {
                                    sharedPreferences8 = gVar2;
                                } else {
                                    sharedPreferences8 = sharedPreferences7;
                                }
                            } else if (z2) {
                                sharedPreferences8 = gVar2;
                            } else {
                                sharedPreferences8 = sharedPreferences7;
                            }
                            sharedPreferences8.edit().putString("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC", string).apply();
                            OTLogger.a("authenticatedConsentFlow", 3, "Storing previous profile ID for consent sync: ".concat(string));
                            str = "1";
                        } else {
                            OTLogger.a("authenticatedConsentFlow", 3, "Previous profile has sync auth, skipping transfer");
                            if (jA <= j) {
                            }
                        }
                    } else if (jA <= j && !com.onetrust.otpublishers.headless.Internal.d.a(string) && identifier.equalsIgnoreCase(string)) {
                        Context context4 = this.a;
                        SharedPreferences sharedPreferences10 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        if (!h.a || com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                                z3 = false;
                            } else {
                                if (h.a) {
                                    z3 = false;
                                    eVar3 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z3 = false;
                                    eVar3 = new e(context4, "OTT_DEFAULT_USER", 0);
                                }
                                if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    gVar3 = new g(context4, sharedPreferences10, string);
                                    aVar3 = null;
                                    z4 = true;
                                }
                            }
                            z4 = z3;
                            aVar3 = null;
                            gVar3 = null;
                        } else {
                            if (d.a(Boolean.FALSE, (h.a ? new e(context4, ".OT_CMP_DEFAULT_USER", 0) : new e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences10, string);
                                gVar3 = null;
                            } else {
                                if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                                    if (h.a) {
                                        z3 = false;
                                        eVar3 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z3 = false;
                                        eVar3 = new e(context4, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        gVar3 = new g(context4, sharedPreferences10, string);
                                        aVar3 = null;
                                    }
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                                aVar3 = null;
                                gVar3 = null;
                            }
                            z4 = true;
                        }
                        if (h.a && z4) {
                            sharedPreferences10 = aVar3;
                        } else if (z4) {
                            sharedPreferences10 = gVar3;
                        }
                        String string6 = sharedPreferences10.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                        OTLogger.a("authenticatedConsentFlow", 3, "Checking same DSID scenario: " + string + ", previous syncProfileAuth: " + string6);
                        if (com.onetrust.otpublishers.headless.Internal.d.a(string6)) {
                            OTLogger.a("authenticatedConsentFlow", 3, "Same DSID now with sync auth - AUTHENTICATED_USER_PROFILE_UPDATE");
                            str = "2";
                        }
                    }
                } else {
                    aVar = aVar;
                }
                if (d.a(Boolean.FALSE, (h.a ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context2, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    z2 = false;
                    gVar2 = null;
                }
                if (!h.a) {
                    if (z2) {
                        sharedPreferences3 = gVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences7;
                    }
                } else if (z2) {
                    sharedPreferences3 = gVar2;
                } else {
                    sharedPreferences3 = sharedPreferences7;
                }
                sharedPreferences3.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                if (!h.a) {
                    if (z2) {
                        sharedPreferences4 = gVar2;
                    } else {
                        sharedPreferences4 = sharedPreferences7;
                    }
                } else if (z2) {
                    sharedPreferences4 = gVar2;
                } else {
                    sharedPreferences4 = sharedPreferences7;
                }
                string = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    j = 0;
                    jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0065a.a(new e(this.a, string, (Object) null));
                    OTLogger.a("authenticatedConsentFlow", 3, "Active profile consent time: " + jA + " for profile: " + string);
                } else {
                    j = 0;
                    jA = 0;
                }
                if (jA <= j) {
                    if (jA <= j) {
                    }
                } else if (jA <= j) {
                }
            }
            str = "0";
        }
        OTLogger.a("authenticatedConsentFlow", 3, "saveOTSDKAuthenticatedConsentConfiguration = ".concat(str));
        if (h.a && z) {
            sharedPreferences2 = aVar;
        } else {
            sharedPreferences2 = z ? gVar : sharedPreferences;
        }
        sharedPreferences2.edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str).apply();
    }

    public final boolean b(a aVar, String str) {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string, "authenticatedConsentFlow");
        if (string != null && !"0".equalsIgnoreCase(string) && aVar != null && ("1".equalsIgnoreCase(string) || "2".equalsIgnoreCase(string))) {
            long epochMilli = !com.onetrust.otpublishers.headless.Internal.d.a(str) ? Instant.parse(str).toEpochMilli() : 0L;
            boolean z = aVar.e > epochMilli;
            OTLogger.a("authenticatedConsentFlow", 3, "Date comparison - Previous consent timestamp: " + aVar.e + ", Current server consent timestamp: " + epochMilli + ", Trigger sync: " + z);
            if (z) {
                return true;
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
    public final a a() {
        e eVar;
        boolean z;
        g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        a aVar2;
        e eVar2;
        e eVar3;
        e eVar4;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        if (z2) {
            if (z2) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    gVar = null;
                }
                aVar = null;
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                gVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        if (z3) {
            if (z3) {
                aVar2 = null;
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                aVar2 = null;
                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            }
            if (!h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            String string3 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string3, "authenticatedConsentFlow");
            return (string3 == null && "2".equalsIgnoreCase(string3)) ? a(new e(this.a, ".OT_CMP_DEFAULT_USER")) : aVar2;
        }
        aVar2 = null;
        if (h.a) {
            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
            new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        if (!h.a) {
            if (z) {
                sharedPreferences = gVar;
            }
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string4 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string4, "authenticatedConsentFlow");
        if (string4 == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    public final a a(a aVar) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        g gVar;
        e eVar2;
        boolean z2;
        e eVar3;
        boolean z3;
        g gVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        e eVar4;
        e eVar5;
        e eVar6;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z4 = h.a;
        if (z4) {
            if (z4) {
                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    z = false;
                    aVar2 = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z = true;
            } else {
                z = false;
                aVar2 = null;
                gVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z5 = h.a;
        if (z5) {
            if (z5) {
                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar2;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string3 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string3, "authenticatedConsentFlow");
        if (aVar != null || !"1".equalsIgnoreCase(string3)) {
            return aVar;
        }
        OTLogger.a("authenticatedConsentFlow", 3, "GENERIC_USER_PROFILE_UPDATE detected, fetching previous profile consent data");
        Context context2 = this.a;
        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = h.a;
        if (z6) {
            if (z6) {
                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string4);
                gVar2 = null;
            } else {
                if (h.a) {
                    z2 = false;
                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                } else {
                    z3 = z2;
                    gVar2 = null;
                    aVar3 = null;
                }
            }
            z3 = true;
        } else {
            if (h.a) {
                z2 = false;
                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new g(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z3 = true;
            } else {
                z3 = z2;
                gVar2 = null;
                aVar3 = null;
            }
        }
        if (h.a && z3) {
            sharedPreferences3 = aVar3;
        } else if (z3) {
            sharedPreferences3 = gVar2;
        }
        String string5 = sharedPreferences3.getString("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC", null);
        if (com.onetrust.otpublishers.headless.Internal.d.a(string5)) {
            OTLogger.a("authenticatedConsentFlow", 3, "No previous profile ID stored for consent sync");
            return null;
        }
        OTLogger.a("authenticatedConsentFlow", 3, "Fetching consent data from previous profile: " + string5);
        a aVarA = a(new e(this.a, string5, (Object) null));
        if (aVarA != null) {
            OTLogger.a("authenticatedConsentFlow", 3, "Retrieved consent data from previous profile - timestamp: " + aVarA.e);
            return aVarA;
        }
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("No consent data found in previous profile: ", 3, string5, "authenticatedConsentFlow");
        return aVarA;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d4  */
    public final void a(a aVar, String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        g gVar;
        e eVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        int i;
        e eVar3;
        boolean z3;
        e eVar4;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        g gVar2;
        SharedPreferences sharedPreferences2;
        e eVar5;
        e eVar6;
        e eVar7;
        Context context = this.a;
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z5 = h.a;
        if (z5) {
            if (z5) {
                eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    z = false;
                    aVar2 = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z = true;
            } else {
                z = false;
                aVar2 = null;
                gVar = null;
            }
        }
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z6 = h.a;
        if (z6) {
            if (z6) {
                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string2);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new g(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new g(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar2;
        } else {
            sharedPreferences = z ? gVar : sharedPreferences3;
        }
        String string3 = sharedPreferences.getString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0");
        SharedPreferences sharedPreferences5 = sharedPreferences3;
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("getOTSDKAuthenticatedConsentConfiguration = ", 3, string3, "authenticatedConsentFlow");
        a aVarA = a(aVar);
        if (b(aVarA, str)) {
            new p(this.a).a(OTConsentInteractionType.SYNC_PROFILE, h.b, aVarA, true, (OTCallback) null);
            z2 = true;
        } else {
            z2 = false;
        }
        OTLogger.a("authenticatedConsentFlow", 3, "saveOTSDKAuthenticatedConsentConfiguration = 0");
        if (h.a && z) {
            sharedPreferences5 = aVar2;
        } else if (z) {
            sharedPreferences5 = gVar;
        }
        sharedPreferences5.edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", "0").apply();
        if (z2 && "1".equalsIgnoreCase(string3)) {
            Context context2 = this.a;
            if (h.a) {
                i = 0;
                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            Context context3 = this.a;
            SharedPreferences sharedPreferences6 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
            boolean z7 = h.a;
            if (z7) {
                if (z7) {
                    eVar5 = new e(context3, ".OT_CMP_DEFAULT_USER", i);
                } else {
                    eVar5 = new e(context3, "OTT_DEFAULT_USER", i);
                }
                if (d.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences6, string4);
                    gVar2 = null;
                } else {
                    if (h.a) {
                        z3 = false;
                        eVar4 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z3 = false;
                        eVar4 = new e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new g(context3, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar3 = null;
                    } else {
                        z4 = z3;
                        aVar3 = null;
                        gVar2 = null;
                    }
                }
                z4 = true;
            } else {
                if (h.a) {
                    z3 = false;
                    eVar4 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z3 = false;
                    eVar4 = new e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context3, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    z4 = true;
                } else {
                    z4 = z3;
                    aVar3 = null;
                    gVar2 = null;
                }
            }
            if (h.a && z4) {
                sharedPreferences2 = aVar3;
            } else {
                sharedPreferences2 = z4 ? gVar2 : sharedPreferences6;
            }
            String string5 = sharedPreferences2.getString("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC", null);
            if (com.onetrust.otpublishers.headless.Internal.d.a(string5)) {
                return;
            }
            if (string5 != null && !com.onetrust.otpublishers.headless.Internal.d.a(string5)) {
                eVar3.b().edit().putString("OT_MULTI_PROFILE_DELETE_ID", string5).apply();
            }
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Marking previous profile for deletion: ", 3, string5, "authenticatedConsentFlow");
            if (h.a && z4) {
                sharedPreferences6 = aVar3;
            } else if (z4) {
                sharedPreferences6 = gVar2;
            }
            sharedPreferences6.edit().remove("OT_PREVIOUS_PROFILE_ID_FOR_CONSENT_SYNC").apply();
            try {
                new c(this.a).a(string5);
            } catch (JSONException unused) {
                com.onetrust.otpublishers.headless.Internal.Helper.b.a("Failed to delete previous profile: ", 6, string5, "authenticatedConsentFlow");
            }
        }
    }

    public static a a(e eVar) {
        String string = eVar.b().getString("OT_CMP_OT_CONSENT_STR", "");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return null;
        }
        long jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0065a.a(eVar);
        if (jA == 0) {
            return null;
        }
        SharedPreferences sharedPreferencesB = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB, "sharedPreferences");
        String string2 = sharedPreferencesB.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (string2 == null || string2.length() == 0) {
            string2 = sharedPreferencesB.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        String str = com.onetrust.otpublishers.headless.Internal.d.a(string2) ? "" : string2;
        SharedPreferences sharedPreferencesB2 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB2, "sharedPreferences");
        String string3 = sharedPreferencesB2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        String str2 = com.onetrust.otpublishers.headless.Internal.d.a(string3) ? "" : string3;
        SharedPreferences sharedPreferencesB3 = eVar.b();
        Intrinsics.checkNotNullParameter(sharedPreferencesB3, "sharedPreferences");
        String string4 = sharedPreferencesB3.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        return new a(string, str, str2, com.onetrust.otpublishers.headless.Internal.d.a(string4) ? "" : string4, jA);
    }
}
