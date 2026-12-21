package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class JsonContentSchemaData implements SchemaData {
    private static final String SELF_TAG = "JsonContentSchemaData";
    private Object content;
    private ContentType format;

    JsonContentSchemaData(JSONObject jSONObject) {
        this.content = null;
        this.format = null;
        try {
            String strOptString = jSONObject.optString("format");
            if (StringUtils.isNullOrEmpty(strOptString)) {
                this.format = ContentType.APPLICATION_JSON;
            } else {
                this.format = ContentType.fromString(strOptString);
            }
            try {
                this.content = JSONUtils.toMap(jSONObject.getJSONObject(MessagingConstants.ContentCard.UIKeys.CONTENT));
            } catch (JSONException unused) {
                this.content = JSONUtils.toList(jSONObject.getJSONArray(MessagingConstants.ContentCard.UIKeys.CONTENT));
            }
        } catch (JSONException e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating HtmlContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    Map<String, Object> getJsonObjectContent() {
        Object obj = this.content;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    List<Map<String, Object>> getJsonArrayContent() {
        Object obj = this.content;
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    ContentType getFormat() {
        return this.format;
    }

    @Override // com.adobe.marketing.mobile.messaging.SchemaData
    public Object getContent() {
        return this.content;
    }
}
