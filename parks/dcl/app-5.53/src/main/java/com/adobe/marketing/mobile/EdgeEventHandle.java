package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EdgeEventHandle {
    private final int eventIndex;
    private final List<Map<String, Object>> payload;
    private final String type;

    EdgeEventHandle(JSONObject jSONObject) throws IllegalArgumentException {
        if (jSONObject == null) {
            throw new IllegalArgumentException("The Event handle cannot be null");
        }
        String strOptString = jSONObject.optString("type");
        this.type = StringUtils.isNullOrEmpty(strOptString) ? null : strOptString;
        this.eventIndex = jSONObject.optInt("eventIndex", 0);
        this.payload = Utils.toListOfMaps(jSONObject.optJSONArray(AssuranceConstants.AssuranceEventKeys.PAYLOAD));
    }

    public String getType() {
        return this.type;
    }

    public List<Map<String, Object>> getPayload() {
        return this.payload;
    }

    int getEventIndex() {
        return this.eventIndex;
    }

    Map<String, Object> toMap() {
        HashMap map = new HashMap();
        String str = this.type;
        if (str != null) {
            map.put("type", str);
        }
        List<Map<String, Object>> list = this.payload;
        if (list != null) {
            map.put(AssuranceConstants.AssuranceEventKeys.PAYLOAD, Utils.deepCopy(list));
        }
        return map;
    }

    public String toString() {
        Map<String, Object> map = toMap();
        return map != null ? map.toString() : "";
    }
}
