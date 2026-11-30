package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class z {
    public JSONObject a;
    public JSONObject b;

    public z(JSONObject jSONObject) {
        new JSONObject();
        this.a = jSONObject;
    }

    public final void a(String str, boolean z) {
        String str2 = "toggleStatus";
        if (!this.a.has(str)) {
            OTLogger.a("GeneralVendors", 6, "Given Vendor ID " + str + " does not match with any existing vendors. Please check and pass the correct Vendor ID");
            return;
        }
        try {
            JSONObject jSONObject = this.a.getJSONObject(str);
            Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
            int iOptInt = jSONObject.optInt(com.onetrust.otpublishers.headless.cmp.g.a ? "toggleStatus" : OTVendorUtils.CONSENT_TYPE, -1);
            if (-1 == iOptInt || 2 == iOptInt) {
                return;
            }
            Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                str2 = OTVendorUtils.CONSENT_TYPE;
            }
            jSONObject.put(str2, String.valueOf(z ? 1 : 0));
            OTLogger.a("GeneralVendors", 4, "Consent updated for Vendor: " + str + " as " + z);
        } catch (JSONException e) {
            C0164n.a("error while updating Vendor status:", e, 6, "GeneralVendors");
        }
    }
}
