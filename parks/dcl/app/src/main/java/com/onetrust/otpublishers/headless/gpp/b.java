package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static final Integer d = 10;
    public static final Integer e = 30;
    public Context a;
    public Map<String, Integer> b = new HashMap();
    public com.onetrust.otpublishers.headless.Internal.Preferences.a c;

    public b(Context context) {
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context);
        this.a = context;
        b();
    }

    public void a() {
        if (this.b.isEmpty()) {
            b();
        }
        if (this.b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                this.c.a(str);
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        for (String str : this.b.keySet()) {
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                Integer num = this.b.get(str);
                if (d.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.b(str));
                }
                if (e.equals(num) && this.c.a.contains(str)) {
                    jSONObject.put(str, this.c.c(str));
                }
                this.c.a(str);
            }
        }
    }

    public final void b() {
        Map<String, Integer> map;
        String str;
        Map<String, Integer> map2 = this.b;
        Integer num = e;
        map2.put(OTGppKeys.IAB_GPP_HDR_GPP_STRING, num);
        Map<String, Integer> map3 = this.b;
        Integer num2 = d;
        map3.put(OTGppKeys.IAB_GPP_HDR_VERSION, num2);
        this.b.put(OTGppKeys.IAB_GPP_HDR_SECTIONS, num);
        this.b.put(OTGppKeys.IAB_GPP_GPP_SID, num);
        this.b.put(OTGppKeys.IAB_GPP_TCFEU2_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_USP1_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_US_NAT_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_USVA_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_USCO_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_USCT_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_USUT_STRING, num);
        this.b.put(OTGppKeys.IAB_GPP_CMPSDKID, num2);
        this.b.put(OTGppKeys.IAB_GPP_CMPSDKVERSION, num2);
        this.b.put(OTGppKeys.IAB_GPP_POLICYVERSION, num2);
        this.b.put(OTGppKeys.IAB_GPP_GDPRAPPLIES, num2);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCC, num);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, num2);
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).t()) {
            map = this.b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
        } else {
            map = this.b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
        }
        map.put(str, num2);
        this.b.put(OTGppKeys.IAB_GPP_VENDORCONSENTS, num);
        this.b.put(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, num);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSECONSENTS, num);
        this.b.put(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, num);
        this.b.put(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_1, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_2, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_3, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_4, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_5, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_6, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_7, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_8, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_9, num);
        this.b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_10, num);
        this.b.put(OTGppKeys.IAB_GPP_USP1_VERSION, num2);
        this.b.put(OTGppKeys.IAB_GPP_USP1_NOTICE, num);
        this.b.put(OTGppKeys.IAB_GPP_USP1_OPT_OUT, num);
        this.b.put(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, num);
    }

    public final void a(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar = this.c;
            aVar.a.edit().putString(str, jSONObject.optString(str)).apply();
        }
    }

    public void a(String str, String str2, String str3) {
        OTLogger.a(3, "GppDataStorage", "Saving Gpp data to default Shared Preferences");
        OTLogger.a(3, "OneTrust", "Gpp string: " + str);
        this.c.a.edit().putString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp version: 1");
        this.c.a.edit().putInt(OTGppKeys.IAB_GPP_HDR_VERSION, 1).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp Section Ids: " + str2);
        this.c.a.edit().putString(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp current region section id: " + str3);
        this.c.a.edit().putString(OTGppKeys.IAB_GPP_GPP_SID, str3).apply();
    }
}
