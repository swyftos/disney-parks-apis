package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c {
    public final Context a;
    public final HashMap b = new HashMap();
    public final com.onetrust.otpublishers.headless.Internal.Preferences.b c;

    public c(Context context) {
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.b(context);
        this.a = context;
        c();
    }

    public final void a() {
        if (this.b.isEmpty()) {
            c();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                this.c.a(str);
            }
        }
    }

    public final void b() {
        if (this.b.isEmpty()) {
            c();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && str.startsWith("IABGPP_TCFEU2_")) {
                this.c.a(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0127  */
    /* JADX WARN: Code duplicated, block: B:12:0x012b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0132  */
    /* JADX WARN: Code duplicated, block: B:16:0x0144  */
    /* JADX WARN: Code duplicated, block: B:18:0x0156  */
    /* JADX WARN: Code duplicated, block: B:27:0x019b  */
    /* JADX WARN: Code duplicated, block: B:29:0x019f  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b9  */
    public final void c() {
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
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        h hVar = null;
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
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    z = false;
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
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                z = false;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        boolean z4 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        C0155e.a("Is iab2V2TypeFlag = ", z4, 3, "IAB2V2Flow");
        if (z4 || com.onetrust.otpublishers.headless.cmp.g.a) {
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

    public final void d(JSONObject jSONObject) {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
                        this.c.a(str, jSONObject.optString(str));
                    }
                }
            }
        }
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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

    public final void a(String str, String str2, String str3) {
        OTLogger.a("GppDataStorage", 3, "Saving Gpp data to default Shared Preferences");
        OTLogger.a("OneTrust", 3, "Gpp string: " + str);
        this.c.a(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str);
        OTLogger.a("GppDataStorage", 3, "Gpp version: 1");
        this.c.a(1, OTGppKeys.IAB_GPP_HDR_VERSION);
        OTLogger.a("GppDataStorage", 3, "Gpp Section Ids: " + str2);
        this.c.a(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2);
        OTLogger.a("GppDataStorage", 3, "Gpp current region section id: " + str3);
        this.c.a(OTGppKeys.IAB_GPP_GPP_SID, str3);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c A[Catch: JSONException -> 0x00b7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008e, B:26:0x0099, B:28:0x00a3, B:30:0x00af, B:29:0x00a8, B:7:0x0024, B:11:0x005c, B:13:0x0060, B:15:0x006b, B:17:0x007f, B:14:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0060 A[Catch: JSONException -> 0x00b7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008e, B:26:0x0099, B:28:0x00a3, B:30:0x00af, B:29:0x00a8, B:7:0x0024, B:11:0x005c, B:13:0x0060, B:15:0x006b, B:17:0x007f, B:14:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0066 A[Catch: JSONException -> 0x00b7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008e, B:26:0x0099, B:28:0x00a3, B:30:0x00af, B:29:0x00a8, B:7:0x0024, B:11:0x005c, B:13:0x0060, B:15:0x006b, B:17:0x007f, B:14:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x007f A[Catch: JSONException -> 0x00b7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:2:0x0000, B:6:0x001e, B:8:0x0029, B:10:0x003d, B:20:0x008e, B:26:0x0099, B:28:0x00a3, B:30:0x00af, B:29:0x00a8, B:7:0x0024, B:11:0x005c, B:13:0x0060, B:15:0x006b, B:17:0x007f, B:14:0x0066), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    public final void a(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        try {
            c(jSONObject);
            Context context = this.a;
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            h hVar = null;
            if (z2) {
                if (z2) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            editorEdit.putString("OT_GPP_DATA_BACKUP", string).apply();
        } catch (JSONException e) {
            C0164n.a("GppDataStoragebackupAndClearDataFromGppKeys failed:", e, 6, "OneTrust");
        }
    }

    public final void c(JSONObject jSONObject) throws JSONException {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                Integer num = (Integer) this.b.get(str);
                Integer num2 = 10;
                if (num2.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getInt(str, -1));
                }
                Integer num3 = 30;
                if (num3.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.a.getString(str, ""));
                }
                this.c.a(str);
            }
        }
    }
}
