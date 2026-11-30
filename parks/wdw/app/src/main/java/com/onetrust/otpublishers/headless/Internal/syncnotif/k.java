package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.r;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public boolean c;
    public int d;
    public JSONObject a = new JSONObject();
    public JSONObject b = new JSONObject();
    public int e = 10;

    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    public static void a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(context, "AppDataParser")) {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023d  */
    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x025a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0265  */
    /* JADX WARN: Code duplicated, block: B:112:0x026d  */
    /* JADX WARN: Code duplicated, block: B:113:0x026f  */
    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    /* JADX WARN: Code duplicated, block: B:128:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    /* JADX WARN: Code duplicated, block: B:18:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:52:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c A[Catch: JSONException -> 0x0162, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0162, blocks: (B:46:0x0140, B:53:0x0150, B:55:0x015c), top: B:126:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01df  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x0203  */
    /* JADX WARN: Code duplicated, block: B:94:0x0220  */
    /* JADX WARN: Code duplicated, block: B:96:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:0x022b  */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0203, please report this as an issue */
    public final void b(r rVar, OTConfiguration oTConfiguration, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        int i;
        boolean z2;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences;
        boolean z3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        int i2;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        JSONObject jSONObject2;
        boolean z6;
        SharedPreferences sharedPreferences2;
        String string;
        SharedPreferences sharedPreferences3 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = null;
        if (z7) {
            if (a0.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences3, string2);
                hVar = null;
            } else {
                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    sharedPreferences3 = sharedPreferences3;
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            z = true;
        } else {
            str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                sharedPreferences3 = sharedPreferences3;
                aVar = null;
                hVar = null;
                z = false;
            }
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
        SharedPreferences sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
        try {
            if (z8) {
                if (a0.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    z2 = z;
                    StringBuilder sbA = u.a("activeprofileId = ", string3, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                    String strP = dVar.p(string3);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    sbA.append(strP);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sbA.toString(), 0));
                } else {
                    i = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences2 = aVar3;
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                string = sharedPreferences2.getString("OT_MOBILE_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                }
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                    z4 = false;
                    i2 = 10;
                    i3 = 10;
                } else {
                    try {
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) && jSONObject.has("ntfyConfigData")) {
                            jSONObject2 = jSONObject.getJSONObject("ntfyConfigData");
                            this.c = jSONObject2.optBoolean("show");
                            this.d = jSONObject2.optInt("duration") * ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE;
                            if (this.c && jSONObject2.has("complete") && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2.getJSONObject("complete"))) {
                                this.b = jSONObject2.getJSONObject("complete");
                            }
                            if (this.c && jSONObject2.has("sync") && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2.getJSONObject("sync"))) {
                                this.a = jSONObject2.getJSONObject("sync");
                            }
                        }
                    } catch (JSONException e) {
                        g0.a("parsing failed: ", e, 6, "SyncNotification");
                    }
                    if (this.c) {
                        sharedPreferences = rVar.getSharedPreferences(str, 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string4);
                                z5 = true;
                                z4 = false;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    z4 = false;
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z4 = false;
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z5 = true;
                                } else {
                                    z5 = z4;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                z4 = false;
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z4 = false;
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z5 = true;
                            } else {
                                z5 = z4;
                                aVar2 = null;
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z5) {
                            sharedPreferences = aVar2;
                        } else if (z5) {
                            sharedPreferences = hVar2;
                        }
                        i2 = 10;
                        i3 = sharedPreferences.getInt("OT_SHOW_SYNC_NOTIFICATION", 10);
                    } else {
                        z4 = false;
                        i2 = 10;
                        i3 = 10;
                    }
                }
                this.e = i3;
                if (i3 > i2) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (z6 || this.d <= 0) {
                    OTLogger.a("SyncNotification", 4, "Show Sync Notification:" + z6 + ",duration: " + this.d);
                }
                OTLogger.a("SyncNotification", 4, "Showing Sync Notification");
                Snackbar snackbarA = new com.onetrust.otpublishers.headless.Internal.Preferences.g(rVar).a(rVar) == 101 ? new j().a(rVar, oTConfiguration, oTPublishersHeadlessSDK, this) : new d().a(rVar, oTConfiguration, oTPublishersHeadlessSDK, this);
                if (snackbarA != null) {
                    snackbarA.show();
                    a(rVar);
                    return;
                }
                return;
            }
            hVar = hVar;
            i = 0;
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
            } else if (z2) {
                sharedPreferences2 = hVar;
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            string = sharedPreferences2.getString("OT_MOBILE_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e2) {
            b0.a(e2, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        z2 = z;
        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", i) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
            String strP2 = dVar2.p(string5);
            if (strP2 == null) {
                strP2 = dVar2.o();
            }
            sb.append(strP2);
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb.toString(), 0));
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                jSONObject2 = jSONObject.getJSONObject("ntfyConfigData");
                this.c = jSONObject2.optBoolean("show");
                this.d = jSONObject2.optInt("duration") * ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE;
                if (this.c) {
                    this.b = jSONObject2.getJSONObject("complete");
                }
                if (this.c) {
                    this.a = jSONObject2.getJSONObject("sync");
                }
            }
            if (this.c) {
                sharedPreferences = rVar.getSharedPreferences(str, 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z4 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z4 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z5 = true;
                    } else {
                        z5 = z4;
                        aVar2 = null;
                    }
                } else {
                    if (z3) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string6);
                        z5 = true;
                        z4 = false;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            z4 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z4 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z5 = true;
                        } else {
                            z5 = z4;
                            aVar2 = null;
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z5) {
                        sharedPreferences = hVar2;
                    }
                } else if (z5) {
                    sharedPreferences = hVar2;
                }
                i2 = 10;
                i3 = sharedPreferences.getInt("OT_SHOW_SYNC_NOTIFICATION", 10);
            } else {
                z4 = false;
                i2 = 10;
                i3 = 10;
            }
        } else {
            z4 = false;
            i2 = 10;
            i3 = 10;
        }
        this.e = i3;
        if (i3 > i2) {
            z6 = true;
        } else {
            z6 = z4;
        }
        if (z6) {
        }
        OTLogger.a("SyncNotification", 4, "Show Sync Notification:" + z6 + ",duration: " + this.d);
    }
}
