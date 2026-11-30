package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class c {
    public final Context a;
    public final HashMap b = new HashMap();
    public final com.onetrust.otpublishers.headless.Internal.Preferences.b c;

    public c(Context context) {
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
        this.a = context;
        f();
    }

    public final void a() {
        if (this.b.isEmpty()) {
            f();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                this.c.c(str);
            }
        }
    }

    public final void b(String str, String str2, String str3) {
        OTLogger.a("GppDataStorage", 3, "Saving Gpp data to default Shared Preferences");
        OTLogger.a("OneTrust", 3, "Gpp string: " + str);
        this.c.d(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str);
        OTLogger.a("GppDataStorage", 3, "Gpp version: 1");
        this.c.a(1, OTGppKeys.IAB_GPP_HDR_VERSION);
        OTLogger.a("GppDataStorage", 3, "Gpp Section Ids: " + str2);
        this.c.d(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2);
        OTLogger.a("GppDataStorage", 3, "Gpp current region section id: " + str3);
        this.c.d(OTGppKeys.IAB_GPP_GPP_SID, str3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005c A[Catch: JSONException -> 0x00b1, TryCatch #0 {JSONException -> 0x00b1, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008d, B:26:0x0098, B:28:0x00a0, B:30:0x00a9, B:29:0x00a5, B:7:0x0024, B:12:0x005c, B:14:0x0060, B:16:0x006b, B:18:0x007f, B:15:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0060 A[Catch: JSONException -> 0x00b1, TryCatch #0 {JSONException -> 0x00b1, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008d, B:26:0x0098, B:28:0x00a0, B:30:0x00a9, B:29:0x00a5, B:7:0x0024, B:12:0x005c, B:14:0x0060, B:16:0x006b, B:18:0x007f, B:15:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[Catch: JSONException -> 0x00b1, TryCatch #0 {JSONException -> 0x00b1, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008d, B:26:0x0098, B:28:0x00a0, B:30:0x00a9, B:29:0x00a5, B:7:0x0024, B:12:0x005c, B:14:0x0060, B:16:0x006b, B:18:0x007f, B:15:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x007f A[Catch: JSONException -> 0x00b1, TryCatch #0 {JSONException -> 0x00b1, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008d, B:26:0x0098, B:28:0x00a0, B:30:0x00a9, B:29:0x00a5, B:7:0x0024, B:12:0x005c, B:14:0x0060, B:16:0x006b, B:18:0x007f, B:15:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    public final void c(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        try {
            g(jSONObject);
            Context context = this.a;
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (h.a) {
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
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            sharedPreferences.edit().putString("OT_GPP_DATA_BACKUP", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            g0.a("GppDataStoragebackupAndClearDataFromGppKeys failed:", e, 6, "OneTrust");
        }
    }

    public final void d() {
        if (this.b.isEmpty()) {
            f();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && str.startsWith("IABGPP_TCFEU2_")) {
                this.c.c(str);
            }
        }
    }

    public final void e(JSONObject jSONObject) throws JSONException {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                Integer num = (Integer) this.b.get(str);
                Integer num2 = 10;
                if (num2.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getInt(str, -1));
                }
                Integer num3 = 30;
                if (num3.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getString(str, ""));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0128  */
    /* JADX WARN: Code duplicated, block: B:13:0x012c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0133  */
    /* JADX WARN: Code duplicated, block: B:17:0x0145  */
    /* JADX WARN: Code duplicated, block: B:18:0x0155  */
    /* JADX WARN: Code duplicated, block: B:27:0x0199  */
    /* JADX WARN: Code duplicated, block: B:29:0x019d  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b7  */
    public final void f() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        this.b.put(OTGppKeys.IAB_GPP_HDR_GPP_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_HDR_VERSION, 10);
        this.b.put(OTGppKeys.IAB_GPP_HDR_SECTIONS, 30);
        this.b.put(OTGppKeys.IAB_GPP_GPP_SID, 30);
        this.b.put(OTGppKeys.IAB_GPP_TCFEU2_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USP1_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_US_NAT_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USVA_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USCO_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USCT_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USUT_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USFL_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USMT_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USOR_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USTX_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USDE_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USIA_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USNE_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USNH_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USNJ_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_USTN_STRING, 30);
        this.b.put(OTGppKeys.IAB_GPP_CMPSDKID, 10);
        this.b.put(OTGppKeys.IAB_GPP_CMPSDKVERSION, 10);
        this.b.put(OTGppKeys.IAB_GPP_POLICYVERSION, 10);
        this.b.put(OTGppKeys.IAB_GPP_GDPRAPPLIES, 10);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCC, 30);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, 10);
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    z = false;
                }
            }
            z = true;
        } else {
            if (h.a) {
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
                z = false;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        boolean z4 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        x.a("Is iab2V2TypeFlag = ", z4, 3, "IAB2V2Flow");
        if (z4 || h.a) {
            this.b.put(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, 10);
        } else {
            this.b.put(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, 10);
        }
        this.b.put(OTGppKeys.IAB_GPP_VENDORCONSENTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSECONSENTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_1, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_2, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_3, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_4, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_5, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_6, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_7, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_8, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_9, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_10, 30);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_11, 30);
        this.b.put(OTGppKeys.IAB_GPP_USP1_VERSION, 10);
        this.b.put(OTGppKeys.IAB_GPP_USP1_NOTICE, 30);
        this.b.put(OTGppKeys.IAB_GPP_USP1_OPT_OUT, 30);
        this.b.put(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, 30);
        this.b.put("IABGPP_TCFEU2_DisclosedVendors", 30);
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                Integer num = (Integer) this.b.get(str);
                Integer num2 = 10;
                if (num2.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getInt(str, -1));
                }
                Integer num3 = 30;
                if (num3.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getString(str, ""));
                }
                this.c.c(str);
            }
        }
    }

    public final void h(JSONObject jSONObject) {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                Integer num = (Integer) this.b.get(str);
                if (jSONObject.has(str)) {
                    Integer num2 = 10;
                    if (num2.equals(num)) {
                        this.c.a(jSONObject.optInt(str), str);
                    }
                }
                if (jSONObject.has(str)) {
                    Integer num3 = 30;
                    if (num3.equals(num)) {
                        this.c.d(str, jSONObject.optString(str));
                    }
                }
            }
        }
    }
}
