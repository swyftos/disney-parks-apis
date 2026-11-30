package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e {
    public static e E;
    public String D;
    public JSONObject a;
    public JSONObject b;
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public String m = "";
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public String r = "";
    public String s = "";
    public String t = "";
    public String u = "";
    public String v = "";
    public String w = "";
    public String x = "";
    public String y = "";
    public String z = "";
    public String A = "";
    public String B = "";
    public String C = OTVendorListMode.IAB;

    public static synchronized e a() {
        if (E == null) {
            E = new e();
        }
        return E;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
        for (int i = 0; i < jSONArray.length(); i++) {
            jSONArray2.put(jSONObject.getJSONObject(jSONArray.get(i).toString()));
        }
    }

    public static String a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        String strOptString;
        String strOptString2 = jSONObject.optString("SDKLanguageCode");
        if (jSONObject2.has("urls")) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("urls");
                String str = null;
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                        if (!strOptString2.equalsIgnoreCase(jSONObject3.optString("langId"))) {
                            strOptString = null;
                        } else if (z) {
                            strOptString = jSONObject3.optString("legIntClaim");
                        } else {
                            strOptString = jSONObject3.optString("privacy");
                        }
                        if (strOptString != null) {
                            str = strOptString;
                            break;
                        }
                    }
                }
                return str != null ? str : "";
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting iab2v2 vendor policy url, error = "), 6, "IAB2V2Flow");
                return "";
            }
        }
        return "";
    }

    public final void a(String str, JSONObject jSONObject) {
        String strOptString;
        String strA;
        this.b = jSONObject;
        this.C = str;
        if (this.a == null || jSONObject == null) {
            return;
        }
        this.c = jSONObject.optString("name");
        this.h = this.a.optString("PCenterVendorListLifespan") + " : ";
        this.j = this.a.optString("PCenterVendorListDisclosure");
        this.k = this.a.optString("BConsentPurposesText");
        this.l = this.a.optString("BLegitimateInterestPurposesText");
        this.o = this.a.optString("BSpecialFeaturesText");
        this.n = this.a.optString("BSpecialPurposesText");
        this.m = this.a.optString("BFeaturesText");
        this.D = this.a.optString("IabType");
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.C)) {
            String str2 = this.D;
            JSONObject jSONObject2 = this.a;
            JSONObject jSONObject3 = this.b;
            if (com.onetrust.otpublishers.headless.Internal.d.e(str2)) {
                strOptString = a(jSONObject2, jSONObject3, false);
            } else {
                strOptString = jSONObject3.optString("policyUrl");
            }
        } else {
            strOptString = this.b.optString("policyUrl");
        }
        this.d = strOptString;
        String str3 = this.D;
        JSONObject jSONObject4 = this.a;
        JSONObject jSONObject5 = this.b;
        if (com.onetrust.otpublishers.headless.Internal.d.e(str3)) {
            strA = a(jSONObject4, jSONObject5, true);
        } else {
            strA = "";
        }
        this.e = strA;
        this.f = this.a.optString("PCenterViewPrivacyPolicyText");
        this.g = this.a.optString("PCIABVendorLegIntClaimText");
        this.i = n.a(this.b.optLong("cookieMaxAgeSeconds"), this.a);
        this.p = this.a.optString("PCenterVendorListNonCookieUsage");
        this.y = this.a.optString("PCVListDataDeclarationText");
        this.z = this.a.optString("PCVListDataRetentionText");
        this.A = this.a.optString("PCVListStdRetentionText");
        this.B = this.a.optString("PCenterVendorListLifespanDays");
        this.q = this.b.optString("deviceStorageDisclosureUrl");
        this.r = this.a.optString("PCenterVendorListStorageIdentifier") + " : ";
        this.s = this.a.optString("PCenterVendorListStorageType") + " : ";
        this.t = this.a.optString("PCenterVendorListLifespan") + " : ";
        this.u = this.a.optString("PCenterVendorListStorageDomain") + " : ";
        this.v = this.a.optString("PCenterVendorListStoragePurposes") + " : ";
        this.w = this.a.optString("PCVLSDomainsUsed");
        this.x = this.a.optString("PCVLSUse") + " : ";
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject.has("identifier") || jSONObject.has("name")) {
            return jSONObject.optString("identifier").isEmpty() ? jSONObject.optString("name") : jSONObject.optString("identifier");
        }
        return "";
    }
}
