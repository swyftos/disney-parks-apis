package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HtmlContentSchemaData implements SchemaData {
    private static final String SELF_TAG = "HtmlContentSchemaData";
    private String content;
    private ContentType format;

    HtmlContentSchemaData(JSONObject jSONObject) {
        this.content = null;
        this.format = null;
        try {
            String strOptString = jSONObject.optString("format");
            if (StringUtils.isNullOrEmpty(strOptString)) {
                this.format = ContentType.TEXT_HTML;
            } else {
                this.format = ContentType.fromString(strOptString);
            }
            this.content = jSONObject.getString("content");
        } catch (JSONException e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating HtmlContentSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    @Override // com.adobe.marketing.mobile.messaging.SchemaData
    public String getContent() {
        return this.content;
    }

    public ContentType getFormat() {
        return this.format;
    }
}
