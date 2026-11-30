package com.disney.wdpro.analytics;

import android.text.TextUtils;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class AnalyticsLibConstants {
    public static String convertValue(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace(".", BridgeUtil.UNDERLINE_STR);
    }

    public static JSONObject mapToJSONObj(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() != 0) {
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(convertValue(str), map.get(str));
                } catch (JSONException e) {
                    e.toString();
                }
            }
        }
        return jSONObject;
    }
}
