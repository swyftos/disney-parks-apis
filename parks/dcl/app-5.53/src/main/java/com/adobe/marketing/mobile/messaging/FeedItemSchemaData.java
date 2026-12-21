package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Deprecated
public class FeedItemSchemaData implements SchemaData {
    private static final String SELF_TAG = "FeedItemSchemaData";
    private Object content;
    private ContentType contentType;
    private int expiryDate;
    private Map<String, Object> meta;
    PropositionItem parent;
    private int publishedDate;

    FeedItemSchemaData(JSONObject jSONObject) {
        try {
            ContentType contentTypeFromString = ContentType.fromString(jSONObject.optString("contentType"));
            this.contentType = contentTypeFromString;
            if (contentTypeFromString.equals(ContentType.APPLICATION_JSON)) {
                this.content = JSONUtils.toMap(jSONObject.getJSONObject(MessagingConstants.ContentCard.UIKeys.CONTENT));
            } else {
                this.content = jSONObject.getString(MessagingConstants.ContentCard.UIKeys.CONTENT);
            }
            this.publishedDate = jSONObject.optInt("publishedDate");
            this.expiryDate = jSONObject.optInt("expiryDate");
            this.meta = JSONUtils.toMap(jSONObject.optJSONObject("meta"));
        } catch (JSONException e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating FeedItemSchemaData from json object: %s", e.getLocalizedMessage());
        }
    }

    @Override // com.adobe.marketing.mobile.messaging.SchemaData
    public Object getContent() {
        return this.content;
    }

    public ContentType getContentType() {
        return this.contentType;
    }

    public int getPublishedDate() {
        return this.publishedDate;
    }

    public int getExpiryDate() {
        return this.expiryDate;
    }

    public Map<String, Object> getMeta() {
        return this.meta;
    }

    static FeedItemSchemaData getEmpty() {
        return new FeedItemSchemaData(new JSONObject());
    }

    public FeedItem getFeedItem() {
        if (!this.contentType.equals(ContentType.APPLICATION_JSON)) {
            return null;
        }
        try {
            HashMap map = (HashMap) this.content;
            String strOptString = DataReader.optString(map, "title", "");
            String strOptString2 = DataReader.optString(map, "body", "");
            String strOptString3 = DataReader.optString(map, "imageUrl", "");
            String strOptString4 = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.ACTION_URL, "");
            return new FeedItem.Builder(strOptString, strOptString2).setImageUrl(strOptString3).setActionUrl(strOptString4).setActionTitle(DataReader.optString(map, "actionTitle", "")).setParent(this).build();
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void track(String str, MessagingEdgeEventType messagingEdgeEventType) {
        PropositionItem propositionItem = this.parent;
        if (propositionItem == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track FeedItemSchemaData, parent proposition item is unavailable.", new Object[0]);
        } else {
            propositionItem.track(str, messagingEdgeEventType, null);
        }
    }
}
