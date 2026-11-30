package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class y {
    public String a;
    public String b;
    public String c;
    public final Context d;

    public y(Context context) {
        this.d = context;
    }

    public static void a(boolean z, boolean z2, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar) {
        JSONObject jSONObject;
        boolean zB = gVar.c.b();
        boolean z3 = gVar.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
        if (!zB || !z3) {
            if (z3) {
                OTLogger.a("GeneralVendors", 3, "General Vendors consent not saved : No Vendors configured");
                return;
            } else {
                OTLogger.a("GeneralVendors", 4, "General Vendors consent not saved : Vendor Opt-out disabled from admin settings");
                return;
            }
        }
        z zVar = new z(gVar.c.a());
        JSONArray jSONArrayNames = zVar.a.names();
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
            jSONObject = null;
        } else {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                zVar.a(jSONArrayNames.getString(i), z);
            }
            jSONObject = zVar.a;
        }
        if (z2) {
            OTLogger.a("GeneralVendors", 4, "General Vendors saved as :" + jSONObject);
        } else if (jSONObject != null) {
            gVar.c.a(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            OTLogger.a("GeneralVendors", 4, "General Vendors saved as :" + jSONObject);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    public static int a(JSONObject jSONObject, boolean z, int i, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        String string;
        if (!z) {
            return i;
        }
        gVar.getClass();
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (gVar.b(jSONArray.getString(i2).trim())) {
                    return 2;
                }
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("CookiesCategoryIds");
            if (jSONArray2.length() > 0) {
                string = jSONArray2.getString(jSONArray2.length() - 1);
            } else {
                string = "";
            }
        } else {
            string = "";
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return 1;
        }
        return oTPublishersHeadlessSDK.getConsentStatusForGroupId(string);
    }

    public final y a() {
        try {
            JSONObject jSONObjectA = new com.onetrust.otpublishers.headless.UI.UIProperty.o(this.d).a();
            if (jSONObjectA.has("generalVendors")) {
                JSONObject jSONObject = jSONObjectA.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.a = jSONObject2.optString(MessagingConstants.ContentCard.UIKeys.TEXT);
                    this.c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.b = jSONObject2.optString("vendorListLabelText");
                }
            }
            return this;
        } catch (JSONException e) {
            C0164n.a("Error while parsing General Vendor labels:", e, 6, "GeneralVendors");
            return this;
        }
    }

    public static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        for (int i = 0; i < jSONArray2.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "generalVendorsIds" : "GeneralVendorsIds"))) {
                    jSONArray.put(jSONObject);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("generalVendorsIds", "cmpKeyName");
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "generalVendorsIds" : "GeneralVendorsIds"))) {
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
            } catch (JSONException e) {
                C0164n.a("error while filtering groups: ", e, 6, "GeneralVendors");
                return jSONArray;
            }
        }
        return jSONArray;
    }
}
