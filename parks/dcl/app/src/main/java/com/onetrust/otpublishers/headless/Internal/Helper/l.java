package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class l {
    public JSONObject a;
    public JSONObject b;

    public l(JSONObject jSONObject) {
        new JSONObject();
        this.a = jSONObject;
    }

    public void a(String str, boolean z) {
        String str2;
        if (this.a.has(str)) {
            try {
                JSONObject jSONObject = this.a.getJSONObject(str);
                int iOptInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                if (-1 == iOptInt || 2 == iOptInt) {
                    return;
                }
                jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z ? 1 : 0));
                OTLogger.a(4, "GeneralVendors", "Consent updated for Vendor: " + str + " as " + z);
                return;
            } catch (JSONException e) {
                str2 = "error while updating Vendor status:" + e;
            }
        } else {
            str2 = "Given Vendor ID " + str + " does not match with any existing vendors. Please check and pass the correct Vendor ID";
        }
        OTLogger.a(6, "GeneralVendors", str2);
    }

    public void a(JSONObject jSONObject) {
        this.b = null;
    }
}
