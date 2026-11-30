package com.onetrust.otpublishers.headless.Internal.Preferences;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public d a;

    public b(d dVar) {
        this.a = dVar;
    }

    public JSONObject a() {
        String string = this.a.a().getString("OT_GENERAL_VENDORS", "");
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(3, "GeneralVendors", "Something went wrong while parsing savedGeneral Vendors: " + e);
            }
        }
        return new JSONObject();
    }

    public boolean b() {
        return this.a.a().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }

    public boolean c() {
        return this.a.a().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
    }

    public static JSONObject a(Map<String, String> map, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            if (map.isEmpty()) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                try {
                    String string = jSONArrayNames.getString(i);
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3) && jSONObject3.has("CookiesCategoryIds")) {
                        JSONArray jSONArray = jSONObject3.getJSONArray("CookiesCategoryIds");
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            if (map.containsKey(jSONArray.getString(i2).trim())) {
                                jSONObject2.put(string, jSONObject3);
                                break;
                            }
                        }
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "GeneralVendors", "General Vendor: error on filtering" + e);
                }
            }
            OTLogger.a(4, "GeneralVendors", "General Vendor: filtered vendors:" + jSONObject2);
            return jSONObject2;
        }
        return new JSONObject();
    }
}
