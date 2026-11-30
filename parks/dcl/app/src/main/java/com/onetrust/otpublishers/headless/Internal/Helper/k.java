package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class k {
    public String a;
    public String b;
    public String c;
    public Context d;

    public k(Context context) {
        this.d = context;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public static int a(JSONObject jSONObject, boolean z, int i, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String string;
        if (!z) {
            return i;
        }
        if (eVar.a(jSONObject)) {
            return 2;
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) || !jSONObject.has("CookiesCategoryIds")) {
            string = "";
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            if (jSONArray.length() > 0) {
                string = jSONArray.getString(jSONArray.length() - 1);
            } else {
                string = "";
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            return 1;
        }
        return oTPublishersHeadlessSDK.getConsentStatusForGroupId(string);
    }

    public k a() {
        try {
            JSONObject jSONObjectA = new com.onetrust.otpublishers.headless.UI.UIProperty.n(this.d).a();
            if (jSONObjectA.has("generalVendors")) {
                JSONObject jSONObject = jSONObjectA.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.a = jSONObject2.optString("text");
                    this.c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.b = jSONObject2.optString("vendorListLabelText");
                    return this;
                }
            }
            return this;
        } catch (JSONException e) {
            OTLogger.a(6, "GeneralVendors", "Error while parsing General Vendor labels:" + e);
            return this;
        }
    }

    public static void a(boolean z, boolean z2, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        String str;
        StringBuilder sb;
        boolean zB = eVar.b.b();
        boolean zC = eVar.b.c();
        if (zB && zC) {
            JSONObject jSONObjectA = eVar.b.a();
            new JSONObject();
            JSONArray jSONArrayNames = jSONObjectA.names();
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                jSONObjectA = null;
            } else {
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String string = jSONArrayNames.getString(i);
                    if (jSONObjectA.has(string)) {
                        try {
                            JSONObject jSONObject = jSONObjectA.getJSONObject(string);
                            int iOptInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                            if (-1 != iOptInt && 2 != iOptInt) {
                                jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z ? 1 : 0));
                                OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + string + " as " + z);
                            }
                        } catch (JSONException e) {
                            sb = new StringBuilder();
                            sb.append("error while updating Vendor status:");
                            sb.append(e);
                            OTLogger.a(6, "GeneralVendors", sb.toString());
                        }
                    } else {
                        sb = new StringBuilder();
                        sb.append("Given Vendor ID ");
                        sb.append(string);
                        sb.append(" does not match with any existing vendors. Please check and pass the correct Vendor ID");
                    }
                    OTLogger.a(6, "GeneralVendors", sb.toString());
                }
            }
            if (z2) {
                OTLogger.a(4, "GeneralVendors", "General Vendors saved as :" + jSONObjectA);
                return;
            }
            if (jSONObjectA == null) {
                return;
            }
            eVar.b.a.a().edit().putString("OT_GENERAL_VENDORS", JSONObjectInstrumentation.toString(jSONObjectA)).apply();
            str = "General Vendors saved as :" + jSONObjectA;
        } else {
            if (zC) {
                OTLogger.a(3, "GeneralVendors", "General Vendors consent not saved : No Vendors configured");
                return;
            }
            str = "General Vendors consent not saved : Vendor Opt-out disabled from admin settings";
        }
        OTLogger.a(4, "GeneralVendors", str);
    }
}
