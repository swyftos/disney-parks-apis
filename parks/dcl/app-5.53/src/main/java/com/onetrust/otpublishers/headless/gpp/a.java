package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.b;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public final Context a;
    public final HashMap b = new HashMap();
    public final b c;

    public a(Context context) {
        this.c = new b(context);
        this.a = context;
        b();
    }

    public final void a() {
        if (this.b.isEmpty()) {
            b();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!d.a(str)) {
                this.c.a(str);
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
    public final void b() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        e eVar2;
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
        g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    z = false;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        boolean z4 = sharedPreferences.getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        OTLogger.a("IAB2V2Flow", 3, "Is iab2V2TypeFlag = " + z4);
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
}
