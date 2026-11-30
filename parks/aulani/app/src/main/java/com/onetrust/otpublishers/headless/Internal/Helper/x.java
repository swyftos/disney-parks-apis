package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class x {
    public final Context a;
    public JSONObject b = new JSONObject();
    public JSONObject c = new JSONObject();
    public final SharedPreferences d;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g e;
    public String f;
    public final K g;
    public final com.onetrust.otpublishers.headless.cmp.consent.a h;

    /* JADX WARN: Code duplicated, block: B:10:0x0062  */
    /* JADX WARN: Code duplicated, block: B:12:0x0066  */
    /* JADX WARN: Code duplicated, block: B:13:0x006c  */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    public x(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.a = context;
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
        this.d = sharedPreferences;
        this.e = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        this.g = new K(context);
        this.h = new com.onetrust.otpublishers.headless.cmp.consent.a(context);
    }

    public static void a(E e, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        for (int i = 0; i < jSONObject2.length(); i++) {
            String string = jSONObject2.names().getString(i);
            if (e.e(string)) {
                jSONObject.getJSONObject(e.c(string)).put(E.b(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.a("CustomGroupDetails", 3, "IAB purposes updated : " + jSONObject);
    }

    public final int b(String str) {
        try {
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                return this.b.has(str) ? this.b.getInt(str) : this.e.a(str);
            }
            com.onetrust.otpublishers.headless.cmp.consent.a aVar = this.h;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (aVar.b.has(str)) {
                return aVar.b.optBoolean(str) ? 1 : 0;
            }
            if (aVar.d.has(str)) {
                return aVar.d.getInt(str);
            }
            return -1;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a7 A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ab A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2 A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x0129 A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x012d A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0134 A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x014f A[Catch: JSONException -> 0x01ab, TryCatch #1 {JSONException -> 0x01ab, blocks: (B:22:0x006c, B:24:0x0077, B:26:0x008b, B:36:0x00e0, B:39:0x00ef, B:41:0x00fa, B:43:0x010e, B:51:0x0158, B:57:0x0164, B:64:0x0195, B:63:0x0190, B:62:0x0177, B:40:0x00f5, B:44:0x0129, B:46:0x012d, B:48:0x013b, B:50:0x014f, B:47:0x0134, B:23:0x0072, B:27:0x00a7, B:29:0x00ab, B:31:0x00b8, B:33:0x00cc, B:30:0x00b2, B:59:0x0170), top: B:74:0x0068, inners: #0 }] */
    public final int c(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        try {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                com.onetrust.otpublishers.headless.cmp.consent.a aVar2 = this.h;
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(str, "groupId");
                if (aVar2.c.has(str)) {
                    return aVar2.c.optBoolean(str) ? 1 : 0;
                }
                if (aVar2.e.has(str)) {
                    return aVar2.e.getInt(str);
                }
                return -1;
            }
            if (this.c.has(str)) {
                return this.c.getInt(str);
            }
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, "OTT_DEFAULT_USER");
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            try {
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            z = false;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        z = false;
                        hVar = null;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string3 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(string3);
                    } catch (JSONException e) {
                        OTLogger.a("OneTrust", 6, "error while returning culture domain data, err: " + e.getMessage());
                        jSONObject = new JSONObject();
                    }
                }
                return new E(this.a).a(E.b(str), "purposeLegitimateInterests", "active", eVar3, false, jSONObject);
            } catch (JSONException e2) {
                e = e2;
                C0159i.a(e, new StringBuilder("Error while getting updated value of Purpose Legit Interest "), 6, "CustomGroupDetails");
                return -1;
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    public final void d() {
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
        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(0, sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_GDPRAPPLIES : OTIABTCFKeys.IABTCF_GDPRAPPLIES);
        OTLogger.a("CustomGroupDetails", 4, "Setting gdprApplies value to 0.");
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:130:0x0325 A[PHI: r2 r11 r27
  0x0325: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v10 java.lang.String) binds: [B:129:0x0314, B:125:0x0301] A[DONT_GENERATE, DONT_INLINE]
  0x0325: PHI (r11v5 java.lang.String) = (r11v3 java.lang.String), (r11v21 java.lang.String) binds: [B:129:0x0314, B:125:0x0301] A[DONT_GENERATE, DONT_INLINE]
  0x0325: PHI (r27v4 java.lang.String) = (r27v2 java.lang.String), (r27v7 java.lang.String) binds: [B:129:0x0314, B:125:0x0301] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x0387  */
    /* JADX WARN: Code duplicated, block: B:146:0x038b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0392  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:169:0x0409  */
    /* JADX WARN: Code duplicated, block: B:171:0x040d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0414  */
    /* JADX WARN: Code duplicated, block: B:175:0x0426  */
    /* JADX WARN: Code duplicated, block: B:176:0x0431  */
    /* JADX WARN: Code duplicated, block: B:229:0x054c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0552  */
    /* JADX WARN: Code duplicated, block: B:233:0x0563  */
    /* JADX WARN: Code duplicated, block: B:236:0x057a  */
    /* JADX WARN: Code duplicated, block: B:255:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0218  */
    /* JADX WARN: Code duplicated, block: B:81:0x021c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0223  */
    /* JADX WARN: Code duplicated, block: B:85:0x0235  */
    /* JADX WARN: Code duplicated, block: B:86:0x0245  */
    public final void a(boolean z, boolean z2) {
        boolean zA;
        String str;
        String str2;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences;
        String string;
        long j;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        boolean z3;
        SharedPreferences hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        String str4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        boolean zB;
        JSONObject jSONObject;
        String string3 = this.d.getString("OTT_CONSENT_STATUS", "");
        String string4 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        com.onetrust.otpublishers.headless.Internal.Models.d dVar2 = new com.onetrust.otpublishers.headless.Internal.Models.d(this.a);
        JSONObject jSONObjectC = com.onetrust.otpublishers.headless.Internal.d.c(string3);
        try {
            zA = dVar2.a(this.e.e());
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while getting old consent "), 6, "CustomGroupDetails");
            zA = false;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.h(this.a) && !z2) {
            E e2 = new E(this.a);
            String string5 = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject = new JSONObject(string5);
                try {
                    if (this.b.length() > 0) {
                        a(e2, jSONObject, this.b);
                    } else {
                        OTLogger.a("CustomGroupDetails", 3, "No IAB groups are updated");
                    }
                    if (this.c.length() > 0) {
                        int i4 = 0;
                        while (i4 < this.c.length()) {
                            String string6 = this.c.names().getString(i4);
                            if (e2.e(string6)) {
                                jSONObject.getJSONObject("purposeLegitimateInterests").put(E.b(string6), this.c.getInt(string6));
                            }
                            i4++;
                            e2 = e2;
                        }
                    }
                    OTLogger.a("CustomGroupDetails", 3, "Saved Purpose Legitimate Interests Changes: " + this.c);
                } catch (JSONException e3) {
                    e = e3;
                    jSONObject2 = jSONObject;
                    C0159i.a(e, new StringBuilder("Error while updating IAB group consent object "), 6, "CustomGroupDetails");
                    jSONObject = jSONObject2;
                }
            } catch (JSONException e4) {
                e = e4;
            }
            a(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), (JSONObject) null, false);
        }
        if (!z2 && !com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
            this.g.c(string4);
        }
        String str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        boolean z5 = zA;
        if (this.b.length() > 0) {
            JSONObject jSONObject3 = this.b;
            StringBuilder sb = new StringBuilder("saved consent changes = ");
            JSONObject jSONObject4 = this.b;
            OTLogger.a("CustomGroupDetails", 3, sb.append(!(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4)).append(". resetting keys.").toString());
            this.b = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            try {
                zB = b(string3, jSONObject3, jSONObject5);
                try {
                    a();
                } catch (JSONException e5) {
                    e = e5;
                    C0161k.a(e, new StringBuilder("Error while updating consents, e: "), 6, "CustomGroupDetails");
                    zB = zB;
                }
            } catch (JSONException e6) {
                e = e6;
                zB = false;
            }
            new v(this.a).a(jSONObject3, z);
            try {
                if (z5) {
                    new r(this.a).b(jSONObject3);
                } else {
                    if (zB) {
                        new r(this.a).b(jSONObject5);
                    }
                    str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                    str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                    str = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                }
            } catch (Exception e7) {
                C0160j.a(e7, new StringBuilder("Error while getting domaindata, err : "), 6, "CustomGroupDetails");
            }
            str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
            str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            str = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        } else {
            str = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            if (jSONObjectC != null) {
                a();
                new v(this.a).a(jSONObjectC, z);
                try {
                    if (z5) {
                        str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                        str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        str = str;
                    } else {
                        Context context = this.a;
                        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z6) {
                            if (z6) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string7);
                                sharedPreferences2 = sharedPreferences2;
                                str = str;
                                hVar = null;
                                i2 = 1;
                                aVar = aVar3;
                                i = 0;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    i2 = 1;
                                } else {
                                    i2 = i;
                                    hVar = null;
                                }
                                aVar = null;
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i2 = 1;
                            } else {
                                i2 = i;
                                hVar = null;
                            }
                            aVar = null;
                        }
                        SharedPreferences sharedPreferences3 = context.getSharedPreferences(str, i);
                        boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z7) {
                            if (z7) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                StringBuilder sbA = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                String strD2 = dVar3.d(string8);
                                if (strD2 == null) {
                                    strD2 = dVar3.d();
                                }
                                C0156f.a(sbA, strD2, context, 0, sharedPreferences3);
                            } else {
                                i3 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && i2 != 0) {
                                sharedPreferences = aVar;
                            } else if (i2 != 0) {
                                sharedPreferences = hVar;
                            } else {
                                sharedPreferences = sharedPreferences2;
                            }
                            str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                            string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", str2);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string);
                            }
                            if (0 == j) {
                            }
                            OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
                        } else {
                            hVar = hVar;
                            i3 = i;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            String strD3 = dVar4.d(string9);
                            if (strD3 == null) {
                                strD3 = dVar4.d();
                            }
                            C0156f.a(sb2, strD3, context, 0, sharedPreferences3);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i2 != 0) {
                                sharedPreferences = hVar;
                            } else {
                                sharedPreferences = sharedPreferences2;
                            }
                        } else if (i2 != 0) {
                            sharedPreferences = hVar;
                        } else {
                            sharedPreferences = sharedPreferences2;
                        }
                        str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                        string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", str2);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string);
                        }
                        if (0 == j) {
                        }
                        OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
                    }
                    new r(this.a).a(new JSONObject(string4));
                } catch (JSONException unused) {
                    OTLogger.a("CustomGroupDetails", 6, "Error while broadcasting SDK without any modification");
                }
                new r(this.a).b(jSONObjectC);
                OTLogger.a("CustomGroupDetails", 5, "save consent status called without modifying anything");
            } else {
                str2 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
                str5 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                str = str;
                OTLogger.a("CustomGroupDetails", 6, "Empty consent object ");
            }
        }
        Context context2 = this.a;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences(str, 0);
            boolean z8 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z8) {
                if (z8) {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string10);
                    z4 = true;
                    hVar2 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                    } else {
                        z4 = false;
                        hVar2 = null;
                    }
                    aVar2 = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z4) {
                str3 = str5;
                hVar2 = aVar2;
            } else {
                if (!z4) {
                    hVar2 = sharedPreferences4;
                }
                str3 = str5;
            }
        } else {
            str3 = str5;
            SharedPreferences sharedPreferences5 = context2.getSharedPreferences(str3, 0);
            boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z9) {
                if (z9) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string11 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences5, string11);
                    z3 = true;
                    hVar2 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        z3 = false;
                        hVar2 = null;
                    }
                    aVar2 = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                hVar2 = aVar2;
            } else if (!z3) {
                hVar2 = sharedPreferences5;
            }
        }
        hVar2.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
        if (!this.e.a.b().getBoolean("isServiceSpecific", true)) {
            this.d.edit().putBoolean("isServiceSpecific", true).apply();
        }
        String string12 = this.d.getString("OT_UI_VALID_GROUP_IDS", "{}");
        try {
            JSONObject jSONObject6 = new JSONObject(this.d.getString("OT_ALL_CONSENTED_GROUPS", "{}"));
            JSONObject jSONObject7 = new JSONObject(string12);
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject6)) {
                jSONObject6 = jSONObject7;
            } else if (jSONObject6.length() > 0 && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject7)) {
                JSONArray jSONArrayNames = jSONObject7.names();
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                    int i5 = 0;
                    while (i5 < jSONArrayNames.length()) {
                        String string13 = jSONArrayNames.getString(i5);
                        if (!jSONObject6.has(string13)) {
                            jSONObject6.put(string13, -1);
                        }
                        i5++;
                        jSONArrayNames = jSONArrayNames;
                    }
                }
            }
            SharedPreferences.Editor editorEdit = this.d.edit();
            if (jSONObject6 instanceof JSONObject) {
                string2 = JSONObjectInstrumentation.toString(jSONObject6);
            } else {
                string2 = jSONObject6.toString();
            }
            editorEdit.putString("OT_ALL_CONSENTED_GROUPS", string2).apply();
        } catch (JSONException e8) {
            C0164n.a("updateHasGroupConfigChangedFlag:", e8, 6, "CustomGroupDetails");
        }
        c();
        this.e.g(String.valueOf(System.currentTimeMillis()));
        String strH = this.e.h();
        Context context3 = this.a;
        int i6 = 0;
        SharedPreferences sharedPreferences6 = context3.getSharedPreferences(str3, 0);
        boolean z10 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z10) {
            if (z10) {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string14 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA2 = C0152b.a("activeprofileId = ", string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                String strD4 = dVar5.d(string14);
                if (strD4 == null) {
                    strD4 = dVar5.d();
                }
                C0156f.a(sbA2, strD4, context3, 0, sharedPreferences6);
            } else {
                i6 = 0;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i6);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i6);
                }
                if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string15 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                    strD = dVar.d(string15);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    C0156f.a(sb3, strD, context3, 0, sharedPreferences6);
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", i6);
            } else {
                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", i6);
            }
            if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string16 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context3);
                strD = dVar.d(string16);
                if (strD == null) {
                    strD = dVar.d();
                }
                C0156f.a(sb4, strD, context3, 0, sharedPreferences6);
            }
        }
        boolean z11 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (strH == null || com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
            str4 = str2;
        } else {
            try {
                JSONObject jSONObject8 = new JSONObject(strH);
                if (jSONObject8.has("LastReconsentDate")) {
                    String string17 = jSONObject8.isNull("LastReconsentDate") ? "" : jSONObject8.get("LastReconsentDate").toString();
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string17) && jSONObject8.isNull("LastReconsentDate")) {
                        str4 = str2;
                    } else {
                        str4 = string17;
                    }
                } else {
                    str4 = str2;
                }
            } catch (JSONException e9) {
                C0159i.a(e9, new StringBuilder("Error on get re-consent date, msg = "), 4, "ShowBanner");
            }
        }
        C0165o.a(dVar2.b, "OTT_LAST_RE_CONSENT_DATE", str4);
        try {
            A a = new A(this.a);
            OTGeolocationModel oTGeolocationModelA = a.a(2);
            if (oTGeolocationModelA != null) {
                a.a(oTGeolocationModelA.country, 3, oTGeolocationModelA.state);
                OTLogger.a("GLDataHandler", 4, "Consent given location saved as country:" + oTGeolocationModelA.country + " state:" + oTGeolocationModelA.state);
            } else {
                OTLogger.a("CustomGroupDetails", 3, "Consented location update failed, data downloaded location is empty.");
            }
        } catch (Exception e10) {
            C0160j.a(e10, new StringBuilder("Error on saving consented location. Error msg = "), 6, "CustomGroupDetails");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.h(this.a)) {
            return;
        }
        d();
    }

    public final void a() {
        new com.onetrust.otpublishers.headless.gpp.templates.e(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.b(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.g(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.c(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.d(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.templates.f(this.a).a();
        new com.onetrust.otpublishers.headless.gpp.d(this.a).a();
    }

    public final boolean a(boolean z, boolean z2, JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has("special_feature_opt_ins")) {
            jSONObject3 = jSONObject.getJSONObject("special_feature_opt_ins");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.a("CustomGroupDetails", 6, "No categories found to update");
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= jSONArray.length()) {
                return true;
            }
            String string = jSONArray.getString(i);
            if (a(string, jSONObject2, jSONObject3)) {
                if (!z2) {
                    c(string, z);
                } else {
                    c(string, this.e.a(string) == 1);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    /* JADX WARN: Code duplicated, block: B:15:0x0069  */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z = false;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        hVar = hVar2;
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
                    com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    hVar = hVar3;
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
            String string2 = sharedPreferences.getString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", "{}");
            return (string2 == null || string2.length() == 0) ? "[]" : string2;
        }
        String string3 = this.e.a.b().getString("OTT_PARENT_CHILD_GROUPS", "");
        String string4 = this.d.getString("OTT_CONSENT_STATUS", "");
        String string5 = this.e.a.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
            JSONObject jSONObject3 = new JSONObject(string5);
            if (jSONObject3.has("purposes")) {
                jSONObject = jSONObject3.getJSONObject("purposes");
            }
            if (jSONObject3.has("special_feature_opt_ins")) {
                jSONObject2 = jSONObject3.getJSONObject("special_feature_opt_ins");
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            jSONObject4 = new JSONObject(string3);
        }
        JSONObject jSONObject5 = new JSONObject();
        Iterator<String> itKeys = jSONObject4.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject4.getJSONArray(next);
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string6 = jSONArray.getString(i);
                this.e.getClass();
                if (com.onetrust.otpublishers.headless.Internal.Preferences.g.a(string6, string4) && a(string6, jSONObject, jSONObject2)) {
                    jSONArray2.put(string6);
                }
            }
            jSONObject5.put(next, jSONArray2);
        }
        return !(jSONObject5 instanceof JSONObject) ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5);
    }

    public static boolean a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if ((str.startsWith("IAB") || str.startsWith("ISF")) && !jSONObject.has(E.b(str))) {
            return str.startsWith("ISF") && jSONObject2.has(E.b(str));
        }
        return true;
    }

    public final void a(boolean z, boolean z2, JSONObject jSONObject, boolean z3) throws JSONException {
        JSONObject jSONObject2;
        if (jSONObject.length() > 0) {
            JSONArray jSONArrayNames = jSONObject.getJSONObject("purposes").names();
            JSONArray jSONArrayNames2 = jSONObject.getJSONObject("special_feature_opt_ins").names();
            JSONArray jSONArrayNames3 = jSONObject.getJSONObject("stacks").names();
            JSONArray jSONArrayNames4 = jSONObject.getJSONObject("purposeLegitimateInterests").names();
            String strA = new E(this.a).a();
            if (com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = new JSONObject(strA);
            }
            if (!z2 && com.onetrust.otpublishers.headless.Internal.d.h(this.a)) {
                if (jSONArrayNames != null && jSONArrayNames.length() > 0) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        jSONObject.getJSONObject("purposes").put(jSONArrayNames.getString(i), z ? 1 : 0);
                    }
                }
                if (jSONArrayNames2 != null && jSONArrayNames2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayNames2.length(); i2++) {
                        jSONObject.getJSONObject("special_feature_opt_ins").put(jSONArrayNames2.getString(i2), z ? 1 : 0);
                    }
                }
                if (jSONArrayNames3 != null && jSONArrayNames3.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayNames3.length(); i3++) {
                        jSONObject.getJSONObject("stacks").put(jSONArrayNames3.getString(i3), z ? 1 : 0);
                    }
                }
                OTLogger.a("RejectAllFlow", 3, "Is interaction type reject all = " + (!z) + " , reject all type isRejectObjectToLI = " + z3);
                for (int i4 = 0; i4 < jSONObject2.length(); i4++) {
                    JSONArray jSONArrayNames5 = jSONObject2.names();
                    if (jSONArrayNames5 != null) {
                        if (jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                            jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).put(OTVendorUtils.CONSENT_TYPE, z ? 1 : 0);
                        }
                        if (jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0 && (z || z3)) {
                            jSONObject2.getJSONObject(jSONArrayNames5.get(i4).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z ? 1 : 0);
                        }
                    }
                }
                if ((z || z3) && jSONArrayNames4 != null && jSONArrayNames4.length() > 0) {
                    for (int i5 = 0; i5 < jSONArrayNames4.length(); i5++) {
                        if (!AdobeNotificationTrackingHelper.ACTION_OPENED.equals(jSONArrayNames4.getString(i5))) {
                            jSONObject.getJSONObject("purposeLegitimateInterests").put(jSONArrayNames4.getString(i5), z ? 1 : 0);
                        }
                    }
                }
            }
            a(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), jSONObject2, true);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.h(this.a)) {
            return;
        }
        d();
    }

    public final boolean c(String str, boolean z) {
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            this.h.a(str, z);
            return true;
        }
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.Internal.Preferences.g.a(str, eVar.b().getString("OTT_CONSENT_STATUS", ""))) {
            boolean zB = b(str, z);
            if (zB) {
                a(str, z);
            }
            return zB;
        }
        OTLogger.a("CustomGroupDetails", 4, "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
        return false;
    }

    public final void a(String str, JSONObject jSONObject, boolean z) {
        if (z) {
            C0154d.a("updated IAB user choices", 4, str, "CustomGroupDetails");
            C0165o.a(this.d, "OTT_IAB_CONSENTABLE_PURPOSES", str);
            if (jSONObject != null) {
                C0157g.a(jSONObject, this.d.edit(), "OT_IAB_ACTIVE_VENDORLIST");
            }
            OTLogger.a("CustomGroupDetails", 4, "is IAB enabled : " + com.onetrust.otpublishers.headless.Internal.d.h(this.a));
            if (com.onetrust.otpublishers.headless.Internal.d.h(this.a)) {
                Context context = this.a;
                new E(context).a(context, false);
            }
        } else {
            C0154d.a("updated IAB user choices ", 4, str, "CustomGroupDetails");
            this.d.edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", str).apply();
            this.c = new JSONObject();
            Context context2 = this.a;
            new E(context2).a(context2, false);
        }
        Context context3 = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = this.e;
        if (gVar.m()) {
            JSONObject jSONObjectA = gVar.a();
            JSONObject jSONObject2 = null;
            try {
                String string = gVar.a.b().getString("OT_GOOGLE_VENDOR_DATA", null);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject2 = new JSONObject(string);
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while getting culture data json on getGoogleVendorsData, err: "), 6, "OneTrust");
            }
            try {
                if (jSONObjectA == null) {
                    OTLogger.a("GoogleVendorHelper", 5, "Google additional string not generated: Google vendor data is null");
                    return;
                }
                String string2 = AdobeNotificationTrackingHelper.ACTION_OPENED;
                if (jSONObject2 != null && jSONObject2.has("vendorListVersion")) {
                    string2 = jSONObject2.getString("vendorListVersion");
                }
                String string3 = "" + string2 + "~";
                JSONArray jSONArrayNames = jSONObjectA.names();
                if (jSONArrayNames != null) {
                    string3 = D.a(jSONObjectA, string3, jSONArrayNames).toString();
                }
                PreferenceManager.getDefaultSharedPreferences(context3).edit().putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, string3).apply();
                OTLogger.a("GoogleVendorHelper", 4, "Google consent string, IABTCF_AddtlConsent = " + string3);
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("Error on parsing google vendor status.Error message = "), 6, "GoogleVendorHelper");
            }
        }
    }

    public final void c() {
        if (this.d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    public final boolean b(String str, boolean z) {
        try {
            if (!this.e.b(str)) {
                this.b.put(str, z ? 1 : 0);
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    this.h.a(str, z);
                }
                OTLogger.a("CustomGroupDetails", 3, "Consent updated for group : " + str + " with value : " + z);
                return true;
            }
            OTLogger.a("CustomGroupDetails", 4, "Consent not updated for Always Active group : " + str);
            return false;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error in updating consent status. err = "), 6, "CustomGroupDetails");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0023 A[SYNTHETIC] */
    public final boolean b(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3;
        C0168s c0168s = new C0168s(this.a);
        String strB = c0168s.b();
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            jSONObject3 = new JSONObject();
        } else {
            jSONObject3 = new JSONObject(str);
        }
        Iterator<String> itKeys = jSONObject.keys();
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i = jSONObject.getInt(next);
            if (jSONObject3.has(next)) {
                int i2 = jSONObject3.getInt(next);
                if (this.d.getBoolean("FIRST_TIME_CONSENT_LOG", true) || i2 != i) {
                    jSONObject3.put(next, i);
                    jSONObject2.put(next, i);
                }
                if (!next.equals(strB)) {
                    c0168s.a(i == 1, false);
                }
            } else {
                jSONObject3.put(next, i);
                jSONObject2.put(next, i);
            }
            z = true;
            if (!next.equals(strB)) {
                c0168s.a(i == 1, false);
            }
        }
        OTLogger.a("CustomGroupDetails", 4, "consent values saved as  " + jSONObject3);
        this.d.edit().putBoolean("FIRST_TIME_CONSENT_LOG", false).apply();
        C0157g.a(jSONObject3, this.d.edit(), "OTT_CONSENT_STATUS");
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:52:0x0158 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0161 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0165 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x016b A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0171 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0175 A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017b A[Catch: JSONException -> 0x018d, TryCatch #0 {JSONException -> 0x018d, blocks: (B:6:0x003c, B:8:0x0047, B:9:0x004c, B:11:0x0057, B:12:0x005c, B:15:0x006e, B:16:0x0075, B:20:0x0093, B:22:0x009e, B:24:0x00b4, B:35:0x010f, B:41:0x011d, B:43:0x0130, B:46:0x0138, B:47:0x0142, B:49:0x0148, B:56:0x0161, B:58:0x0165, B:59:0x016b, B:60:0x0171, B:62:0x0175, B:63:0x017b, B:52:0x0158, B:65:0x0183, B:66:0x0188, B:26:0x00da, B:28:0x00de, B:30:0x00ea, B:32:0x00fe, B:29:0x00e4, B:21:0x0099), top: B:71:0x003c }] */
    public final void b(boolean z, boolean z2) {
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        boolean z3;
        String next;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string = this.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.d.contains("OT_GROUP_ID_OBJECT")) {
            I.a(this.e.j(), this.d);
        }
        String string3 = this.d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                jSONObject2 = new JSONObject(string3);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject3 = new JSONObject(string);
            }
            boolean zA = a(z, z2, jSONObject2.names(), jSONObject3);
            if (this.e.m() && !z2) {
                D.a(this.d, this.e, z);
            }
            y.a(z, z2, this.e);
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z4) {
                if (z4) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                i = 1;
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                    i2 = 1;
                    hVar = null;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && i2 != 0) {
                    sharedPreferences = aVar;
                } else if (i2 != 0) {
                    sharedPreferences = hVar;
                }
                a(z, z2, jSONObject3, !"LIActiveIfLegalBasis".equalsIgnoreCase(sharedPreferences.getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI")));
                if (zA && !com.onetrust.otpublishers.headless.Internal.d.d(string2) && string2 != null) {
                    jSONObject = new JSONObject(string2);
                    itKeys = jSONObject.keys();
                    z3 = false;
                    while (itKeys.hasNext()) {
                        next = itKeys.next();
                        if (jSONObject.getInt(next) == i) {
                            z3 = true;
                        } else if (jSONObject.getInt(next) == 0) {
                            z3 = false;
                        }
                        if (z2) {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                this.h.c(next, z3);
                            } else {
                                this.g.b(next, z3);
                            }
                        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            this.h.c(next, z);
                        } else {
                            this.g.b(next, z);
                        }
                        i = 1;
                    }
                    this.g.c(string2);
                }
                a(z2, true);
            }
            i = 1;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                i2 = i;
            } else {
                i2 = 0;
                hVar = null;
            }
            aVar = null;
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (i2 != 0) {
                    sharedPreferences = hVar;
                }
            } else if (i2 != 0) {
                sharedPreferences = hVar;
            }
            a(z, z2, jSONObject3, !"LIActiveIfLegalBasis".equalsIgnoreCase(sharedPreferences.getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI")));
            if (zA) {
                jSONObject = new JSONObject(string2);
                itKeys = jSONObject.keys();
                z3 = false;
                while (itKeys.hasNext()) {
                    next = itKeys.next();
                    if (jSONObject.getInt(next) == i) {
                        z3 = true;
                    } else if (jSONObject.getInt(next) == 0) {
                        z3 = false;
                    }
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            this.h.c(next, z3);
                        } else {
                            this.g.b(next, z3);
                        }
                    } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        this.h.c(next, z);
                    } else {
                        this.g.b(next, z);
                    }
                    i = 1;
                }
                this.g.c(string2);
            }
            a(z2, true);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while fetching all categories"), 6, "CustomGroupDetails");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    public final void a(String str, boolean z, OTVendorUtils oTVendorUtils, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        Context context = this.a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z3) {
            if (z3) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z4) {
            if (z4) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
            sharedPreferences = aVar;
        } else {
            sharedPreferences = z2 ? hVar : sharedPreferences2;
        }
        if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences2 = aVar;
            } else if (z2) {
                sharedPreferences2 = hVar;
            }
            if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f)) {
                    try {
                        this.f = b();
                    } catch (JSONException unused) {
                        OTLogger.a("CustomGroupDetails", 6, "Error on creating valid consent able parent child map.");
                    }
                }
                oTVendorUtils.updateVendorConsentStatusBasedOnCategoryStatus(OTVendorListMode.GENERAL, str, this.f, z, oTPublishersHeadlessSDK);
                return;
            }
        }
        OTLogger.a("GeneralVendors", 5, "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
    }

    public final String a(String str) {
        JSONObject jSONObject = new JSONObject(this.e.a.b().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public final void a(String str, boolean z) {
        JSONArray jSONArrayB = new K(this.a).b(str);
        OTLogger.a("CustomGroupDetails", 4, "SDK Ids of  : " + str + " is " + jSONArrayB);
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                this.g.b(jSONArrayB.get(i).toString(), z);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
            }
        }
    }
}
