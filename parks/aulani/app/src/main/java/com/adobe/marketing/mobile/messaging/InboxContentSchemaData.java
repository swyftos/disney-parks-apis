package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class InboxContentSchemaData implements SchemaData {
    private static final String SELF_TAG = "InboxContentSchemaData";
    private Map<String, Object> content;
    private Map<String, Object> metadata;

    InboxContentSchemaData(JSONObject jSONObject) {
        this.content = null;
        this.metadata = null;
        try {
            this.content = JSONUtils.toMap(jSONObject.getJSONObject("content"));
            this.metadata = JSONUtils.toMap(jSONObject.getJSONObject("meta"));
        } catch (Exception e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating InboxContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    @Override // com.adobe.marketing.mobile.messaging.SchemaData
    public Map<String, Object> getContent() {
        return this.content;
    }

    public Map<String, Object> getMetadata() {
        return this.metadata;
    }
}
