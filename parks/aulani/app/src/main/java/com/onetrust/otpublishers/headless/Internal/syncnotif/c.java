package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.profile.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c {
    public boolean c;
    public int d;
    public JSONObject a = new JSONObject();
    public JSONObject b = new JSONObject();
    public int e = 10;

    /* JADX WARN: Code duplicated, block: B:104:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x025e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0267  */
    /* JADX WARN: Code duplicated, block: B:10:0x0064  */
    /* JADX WARN: Code duplicated, block: B:110:0x026d  */
    /* JADX WARN: Code duplicated, block: B:111:0x026f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0071  */
    /* JADX WARN: Code duplicated, block: B:16:0x0083  */
    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x015e A[Catch: JSONException -> 0x0164, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0164, blocks: (B:45:0x0142, B:52:0x0152, B:54:0x015e), top: B:124:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:92:0x0224  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:95:0x022f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x0251  */
    public final void a(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String str;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        int i;
        boolean z2;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences;
        boolean z3;
        boolean z4;
        e eVar2;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        int i2;
        e eVar3;
        JSONObject jSONObject2;
        boolean z6;
        SharedPreferences sharedPreferences2;
        String string;
        SharedPreferences sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z7 = g.a;
        h hVar2 = null;
        if (z7) {
            if (C0158h.a(Boolean.FALSE, (z7 ? new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences3, string2);
                hVar = null;
            } else {
                str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                if (g.a) {
                    eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (g.a) {
                eVar = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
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
        SharedPreferences sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z8 = g.a;
        try {
            if (z8) {
                if (C0158h.a(Boolean.FALSE, (z8 ? new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    z2 = z;
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string3, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    d dVar = new d(fragmentActivity);
                    String strD = dVar.d(string3);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sbA.append(strD).toString(), 0));
                } else {
                    i = 0;
                }
                if (!g.a && z2) {
                    sharedPreferences2 = aVar3;
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                string = sharedPreferences2.getString("OT_MOBILE_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                }
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                    z4 = false;
                    i2 = 10;
                } else {
                    try {
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("ntfyConfigData")) {
                            jSONObject2 = jSONObject.getJSONObject("ntfyConfigData");
                            this.c = jSONObject2.optBoolean("show");
                            this.d = jSONObject2.optInt("duration") * 1000;
                            if (this.c && jSONObject2.has("complete") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("complete"))) {
                                this.b = jSONObject2.getJSONObject("complete");
                            }
                            if (this.c && jSONObject2.has("sync") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("sync"))) {
                                this.a = jSONObject2.getJSONObject("sync");
                            }
                        }
                    } catch (JSONException e) {
                        C0164n.a("parsing failed: ", e, 6, "SyncNotification");
                    }
                    if (this.c) {
                        sharedPreferences = fragmentActivity.getSharedPreferences(str, 0);
                        z3 = g.a;
                        if (z3) {
                            if (z3) {
                                eVar3 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string4);
                                z5 = true;
                                z4 = false;
                            } else {
                                if (g.a) {
                                    z4 = false;
                                    eVar2 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z4 = false;
                                    eVar2 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z5 = true;
                                } else {
                                    z5 = z4;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            if (g.a) {
                                z4 = false;
                                eVar2 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z4 = false;
                                eVar2 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z5 = true;
                            } else {
                                z5 = z4;
                                aVar2 = null;
                            }
                        }
                        if (!g.a && z5) {
                            sharedPreferences = aVar2;
                        } else if (z5) {
                            sharedPreferences = hVar2;
                        }
                        i2 = sharedPreferences.getInt("OT_SHOW_SYNC_NOTIFICATION", 10);
                    } else {
                        z4 = false;
                        i2 = 10;
                    }
                }
                this.e = i2;
                if (i2 > 10) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (z6 || this.d <= 0) {
                    OTLogger.a("SyncNotification", 4, "Show Sync Notification:" + z6 + ",duration: " + this.d);
                }
                OTLogger.a("SyncNotification", 4, "Showing Sync Notification");
                Snackbar snackbarA = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity).a(fragmentActivity) == 101 ? new b().a(fragmentActivity, oTConfiguration, oTPublishersHeadlessSDK, this) : new a().a(fragmentActivity, oTConfiguration, oTPublishersHeadlessSDK, this);
                if (snackbarA != null) {
                    snackbarA.show();
                    a(fragmentActivity);
                    return;
                }
                return;
            }
            hVar = hVar;
            i = 0;
            if (!g.a) {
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
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("error while getting mobile data json, err: "), 6, "OneTrust");
        }
        z2 = z;
        if (C0158h.a(Boolean.FALSE, (g.a ? new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", i) : new e((Context) fragmentActivity, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            d dVar2 = new d(fragmentActivity);
            String strD2 = dVar2.d(string5);
            if (strD2 == null) {
                strD2 = dVar2.d();
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb.append(strD2).toString(), 0));
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                jSONObject2 = jSONObject.getJSONObject("ntfyConfigData");
                this.c = jSONObject2.optBoolean("show");
                this.d = jSONObject2.optInt("duration") * 1000;
                if (this.c) {
                    this.b = jSONObject2.getJSONObject("complete");
                }
                if (this.c) {
                    this.a = jSONObject2.getJSONObject("sync");
                }
            }
            if (this.c) {
                sharedPreferences = fragmentActivity.getSharedPreferences(str, 0);
                z3 = g.a;
                if (z3) {
                    if (g.a) {
                        z4 = false;
                        eVar2 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z4 = false;
                        eVar2 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z5 = true;
                    } else {
                        z5 = z4;
                        aVar2 = null;
                    }
                } else {
                    if (z3) {
                        eVar3 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string6);
                        z5 = true;
                        z4 = false;
                    } else {
                        if (g.a) {
                            z4 = false;
                            eVar2 = new e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z4 = false;
                            eVar2 = new e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z5 = true;
                        } else {
                            z5 = z4;
                            aVar2 = null;
                        }
                    }
                }
                if (!g.a) {
                    if (z5) {
                        sharedPreferences = hVar2;
                    }
                } else if (z5) {
                    sharedPreferences = hVar2;
                }
                i2 = sharedPreferences.getInt("OT_SHOW_SYNC_NOTIFICATION", 10);
            } else {
                z4 = false;
                i2 = 10;
            }
        } else {
            z4 = false;
            i2 = 10;
        }
        this.e = i2;
        if (i2 > 10) {
            z6 = true;
        } else {
            z6 = z4;
        }
        if (z6) {
        }
        OTLogger.a("SyncNotification", 4, "Show Sync Notification:" + z6 + ",duration: " + this.d);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    public static void a(Context context) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, "AppDataParser")) {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = g.a;
            h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }
}
