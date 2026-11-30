package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.os.Bundle;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c {
    public final e a;

    public c(e eVar) {
        this.a = eVar;
    }

    public final void a(boolean z) {
        this.a.b().edit().putBoolean("OT_GENERAL_VENDORS_CONFIGURED", z).apply();
    }

    public final boolean b() {
        return this.a.b().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }

    public final void b(boolean z) {
        this.a.b().edit().putBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", z).apply();
    }

    public final JSONObject a() {
        String string = this.a.b().getString("OT_GENERAL_VENDORS", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0164n.a("Something went wrong while parsing savedGeneral Vendors: ", e, 3, "GeneralVendors");
            }
        }
        return new JSONObject();
    }

    public final void a(String str) {
        C0153c.a(this.a, "OT_GENERAL_VENDORS", str);
    }

    public static JSONObject a(Map<String, String> map, JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return new JSONObject();
        }
        if (map.isEmpty()) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            try {
                String string = jSONArrayNames.getString(i);
                a(map, jSONObject2, string, jSONObject.getJSONObject(string));
            } catch (JSONException e) {
                C0164n.a("General Vendor: error on filtering", e, 6, "GeneralVendors");
            }
        }
        OTLogger.a("GeneralVendors", 4, "General Vendor: filtered vendors:" + jSONObject2);
        return jSONObject2;
    }

    public static void a(Map<String, String> map, JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter("CookiesCategoryIds", "nonCMPKeyName");
        Intrinsics.checkNotNullParameter("linkedGroupIds", "cmpKeyName");
        String str2 = com.onetrust.otpublishers.headless.cmp.g.a ? "linkedGroupIds" : "CookiesCategoryIds";
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2) || !jSONObject2.has(str2)) {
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

    public static Bundle a(HashMap map, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        String strOptString = jSONObject.optString("groupId");
        String strOptString2 = jSONObject.optString("type", "");
        try {
            if (!jSONObject.getBoolean("isIabPurpose") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONArray("generalVendorsIds"))) {
                map.put(strOptString, strOptString2);
            }
            if (jSONObject.has("children")) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (!jSONObject2.getBoolean("isIabPurpose")) {
                        map.put(jSONObject2.getString("groupId"), jSONObject2.getString("type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("General vendor: error while setting filtered groups "), 6, "GeneralVendors");
            return bundle;
        }
    }
}
