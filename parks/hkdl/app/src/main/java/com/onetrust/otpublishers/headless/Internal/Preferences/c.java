package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.os.Bundle;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.v;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c {
    public final e a;

    public c(e eVar) {
        this.a = eVar;
    }

    public static Bundle a(HashMap map, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        String strOptString = jSONObject.optString("groupId");
        String strOptString2 = jSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE, "");
        try {
            if (!jSONObject.getBoolean("isIabPurpose") && !com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.getJSONArray("generalVendorsIds"))) {
                map.put(strOptString, strOptString2);
            }
            if (jSONObject.has("children")) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (!jSONObject2.getBoolean("isIabPurpose")) {
                        map.put(jSONObject2.getString("groupId"), jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("General vendor: error while setting filtered groups "), 6, "GeneralVendors");
            return bundle;
        }
    }

    public static JSONObject c(Map<String, String> map, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            if (map.isEmpty()) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                try {
                    String string = jSONArrayNames.getString(i);
                    e(map, jSONObject2, string, jSONObject.getJSONObject(string));
                } catch (JSONException e) {
                    g0.a("General Vendor: error on filtering", e, 6, "GeneralVendors");
                }
            }
            OTLogger.a("GeneralVendors", 4, "General Vendor: filtered vendors:" + jSONObject2);
            return jSONObject2;
        }
        return new JSONObject();
    }

    public static void e(Map<String, String> map, JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter("CookiesCategoryIds", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("linkedGroupIds", "cmpKeyName");
        String str2 = com.onetrust.otpublishers.headless.cmp.h.a ? "linkedGroupIds" : "CookiesCategoryIds";
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2) || !jSONObject2.has(str2)) {
            return;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray(str2);
        for (int i = 0; i < jSONArray.length(); i++) {
            if (map.containsKey(jSONArray.getString(i).trim())) {
                jSONObject.put(str, jSONObject2);
                return;
            }
        }
    }

    public final JSONObject b() {
        String string = this.a.b().getString("OT_GENERAL_VENDORS", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                g0.a("Something went wrong while parsing savedGeneral Vendors: ", e, 3, "GeneralVendors");
            }
        }
        return new JSONObject();
    }

    public final void d(String str) {
        v.a(this.a, "OT_GENERAL_VENDORS", str);
    }

    public final void f(boolean z) {
        this.a.b().edit().putBoolean("OT_GENERAL_VENDORS_CONFIGURED", z).apply();
    }

    public final void g(boolean z) {
        this.a.b().edit().putBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", z).apply();
    }

    public final boolean h() {
        return this.a.b().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }
}
