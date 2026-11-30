package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class s0 {
    public String a;
    public String b;
    public String c;
    public final Context d;

    public s0(Context context) {
        this.d = context;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    public static int a(JSONObject jSONObject, boolean z, int i, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        String string;
        if (!z) {
            return i;
        }
        gVar.getClass();
        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (gVar.l(jSONArray.getString(i2).trim())) {
                    return 2;
                }
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) || !jSONObject.has("CookiesCategoryIds")) {
            string = "";
        } else {
            JSONArray jSONArray2 = jSONObject.getJSONArray("CookiesCategoryIds");
            if (jSONArray2.length() > 0) {
                string = jSONArray2.getString(jSONArray2.length() - 1);
            } else {
                string = "";
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return 1;
        }
        return oTPublishersHeadlessSDK.getConsentStatusForGroupId(string);
    }

    public static JSONArray c(JSONArray jSONArray, JSONArray jSONArray2) {
        for (int i = 0; i < jSONArray2.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "generalVendorsIds" : "GeneralVendorsIds"))) {
                    jSONArray.put(jSONObject);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
                        if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject2.optJSONArray(com.onetrust.otpublishers.headless.cmp.h.a ? "generalVendorsIds" : "GeneralVendorsIds"))) {
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
            } catch (JSONException e) {
                g0.a("error while filtering groups: ", e, 6, "GeneralVendors");
                return jSONArray;
            }
        }
        return jSONArray;
    }

    public static void d(boolean z, boolean z2, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        JSONObject jSONObject;
        boolean zH = gVar.c.h();
        boolean z3 = gVar.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
        if (!zH || !z3) {
            if (z3) {
                OTLogger.a("GeneralVendors", 3, "General Vendors consent not saved : No Vendors configured");
                return;
            } else {
                OTLogger.a("GeneralVendors", 4, "General Vendors consent not saved : Vendor Opt-out disabled from admin settings");
                return;
            }
        }
        t0 t0Var = new t0(gVar.c.b());
        JSONArray jSONArrayNames = t0Var.a.names();
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayNames)) {
            jSONObject = null;
        } else {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                t0Var.a(jSONArrayNames.getString(i), z);
            }
            jSONObject = t0Var.a;
        }
        if (z2) {
            OTLogger.a("GeneralVendors", 4, "General Vendors saved as :" + jSONObject);
        } else if (jSONObject != null) {
            gVar.c.d(JSONObjectInstrumentation.toString(jSONObject));
            OTLogger.a("GeneralVendors", 4, "General Vendors saved as :" + jSONObject);
        }
    }

    public final s0 b() {
        try {
            JSONObject jSONObjectH = new com.onetrust.otpublishers.headless.UI.UIProperty.t(this.d).h();
            if (jSONObjectH.has("generalVendors")) {
                JSONObject jSONObject = jSONObjectH.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.a = jSONObject2.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                    this.c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.b = jSONObject2.optString("vendorListLabelText");
                    return this;
                }
            }
            return this;
        } catch (JSONException e) {
            g0.a("Error while parsing General Vendor labels:", e, 6, "GeneralVendors");
            return this;
        }
    }
}
