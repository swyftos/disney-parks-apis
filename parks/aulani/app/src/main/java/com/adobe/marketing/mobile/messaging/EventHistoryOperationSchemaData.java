package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class EventHistoryOperationSchemaData implements SchemaData {
    private static final String SELF_TAG = "EventHistoryOperationSchemaData";
    private Map<String, Object> content;
    private String operation;

    EventHistoryOperationSchemaData(JSONObject jSONObject) {
        try {
            this.operation = jSONObject.getString("operation");
            this.content = JSONUtils.toMap(jSONObject.getJSONObject("content"));
        } catch (Exception e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Error parsing EventHistoryOperationSchemaData: %s", e.getMessage());
        }
    }

    @Override // com.adobe.marketing.mobile.messaging.SchemaData
    public Object getContent() {
        return this.content;
    }

    String getOperation() {
        return this.operation;
    }

    String getEventType() {
        return DataReader.optString(this.content, "iam.eventType", null);
    }

    String getActivityId() {
        return DataReader.optString(this.content, "iam.id", null);
    }
}
