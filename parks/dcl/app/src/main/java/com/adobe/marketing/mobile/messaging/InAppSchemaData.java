package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class InAppSchemaData implements SchemaData {
    private static final String LOG_TAG = "Messaging";
    private static final String SELF_TAG = "InAppSchemaData";
    private Object content;
    private ContentType contentType;
    private int expiryDate;
    private Map<String, Object> meta;
    private Map<String, Object> mobileParameters;
    private int publishedDate;
    private List<String> remoteAssets;
    private Map<String, Object> webParameters;

    InAppSchemaData(JSONObject jSONObject) {
        this.content = null;
        this.contentType = null;
        this.publishedDate = 0;
        this.expiryDate = 0;
        this.meta = null;
        this.mobileParameters = null;
        this.webParameters = null;
        this.remoteAssets = null;
        try {
            String strOptString = jSONObject.optString(AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
            if (StringUtils.isNullOrEmpty(strOptString)) {
                this.contentType = ContentType.fromString(strOptString);
                return;
            }
            ContentType contentTypeFromString = ContentType.fromString(strOptString);
            this.contentType = contentTypeFromString;
            if (contentTypeFromString.equals(ContentType.APPLICATION_JSON)) {
                try {
                    this.content = JSONUtils.toMap(jSONObject.getJSONObject("content"));
                } catch (JSONException unused) {
                    this.content = JSONUtils.toList(jSONObject.getJSONArray("content"));
                }
            } else {
                this.content = jSONObject.getString("content");
            }
            this.publishedDate = jSONObject.optInt("publishedDate");
            this.expiryDate = jSONObject.optInt("expiryDate");
            this.meta = JSONUtils.toMap(jSONObject.optJSONObject("meta"));
            this.mobileParameters = JSONUtils.toMap(jSONObject.optJSONObject("mobileParameters"));
            this.webParameters = JSONUtils.toMap(jSONObject.optJSONObject("webParameters"));
            List<Object> list = JSONUtils.toList(jSONObject.optJSONArray("remoteAssets"));
            if (MessagingUtils.isNullOrEmpty(list)) {
                return;
            }
            this.remoteAssets = new ArrayList();
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                this.remoteAssets.add(it.next().toString());
            }
        } catch (JSONException e) {
            Log.trace("Messaging", SELF_TAG, "Exception occurred creating InAppSchemaData from json object: %s", e.getLocalizedMessage());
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

    public Map<String, Object> getMobileParameters() {
        return this.mobileParameters;
    }

    public Map<String, Object> getWebParameters() {
        return this.webParameters;
    }

    public List<String> getRemoteAssets() {
        return this.remoteAssets;
    }
}
