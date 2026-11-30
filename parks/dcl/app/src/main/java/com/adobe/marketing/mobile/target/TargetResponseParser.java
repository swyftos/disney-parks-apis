package com.adobe.marketing.mobile.target;

import apptentive.com.android.feedback.utils.FileStorageUtil;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;
import org.jivesoftware.smackx.xhtmlim.packet.XHTMLExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class TargetResponseParser {
    private static final String CLASS_NAME = "TargetResponseParser";

    TargetResponseParser() {
    }

    JSONObject parseResponseToJson(HttpConnecting httpConnecting) {
        if (httpConnecting != null) {
            try {
                String asString = StreamUtils.readAsString(httpConnecting.getInputStream());
                if (StringUtils.isNullOrEmpty(asString)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(asString);
                Log.debug("Target", CLASS_NAME, "Target Response was received : %s", asString);
                return jSONObject;
            } catch (JSONException e) {
                Log.error("Target", CLASS_NAME, "Unable to parse Target Response, Error (%s)", e);
            }
        }
        return null;
    }

    private JSONArray getMboxesFromKey(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            Log.debug("Target", CLASS_NAME, "getMboxesFromKey - Unable to retrieve mboxes from key, json is null", new Object[0]);
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mboxes");
        if (jSONArrayOptJSONArray != null) {
            return jSONArrayOptJSONArray;
        }
        Log.debug("Target", CLASS_NAME, "getMboxesFromKey - Unable to retrieve mboxes from key, mboxes array is null", new Object[0]);
        return null;
    }

    Map<String, JSONObject> extractBatchedMBoxes(JSONObject jSONObject) {
        JSONArray mboxesFromKey = getMboxesFromKey(jSONObject, "execute");
        if (mboxesFromKey == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < mboxesFromKey.length(); i++) {
            JSONObject jSONObjectOptJSONObject = mboxesFromKey.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name", "");
                if (!StringUtils.isNullOrEmpty(strOptString)) {
                    map.put(strOptString, jSONObjectOptJSONObject);
                }
            }
        }
        return map;
    }

    Map<String, JSONObject> extractPrefetchedMboxes(JSONObject jSONObject) {
        JSONArray mboxesFromKey = getMboxesFromKey(jSONObject, FileStorageUtil.PREFETCH_DIR);
        if (mboxesFromKey == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < mboxesFromKey.length(); i++) {
            JSONObject jSONObjectOptJSONObject = mboxesFromKey.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name", "");
                if (!StringUtils.isNullOrEmpty(strOptString)) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    ArrayList<String> arrayList = new ArrayList();
                    while (itKeys.hasNext()) {
                        arrayList.add(itKeys.next());
                    }
                    for (String str : arrayList) {
                        if (!TargetJson.CACHED_MBOX_ACCEPTED_KEYS.contains(str)) {
                            jSONObjectOptJSONObject.remove(str);
                        }
                    }
                    map.put(strOptString, jSONObjectOptJSONObject);
                }
            }
        }
        return map;
    }

    String getTntId(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("id");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("tntId", "");
    }

    String getEdgeHost(JSONObject jSONObject) {
        return jSONObject.optString("edgeHost", "");
    }

    Map<String, String> getAnalyticsForTargetPayload(JSONObject jSONObject, String str) {
        return preprocessAnalyticsForTargetPayload(getAnalyticsForTargetPayload(jSONObject), str);
    }

    Map<String, String> preprocessAnalyticsForTargetPayload(Map<String, String> map, String str) {
        if (TargetUtils.isNullOrEmpty(map)) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(AnalyticsConstants.VAR_ESCAPE_PREFIX + entry.getKey(), entry.getValue());
        }
        if (!StringUtils.isNullOrEmpty(str)) {
            map2.put("a.target.sessionId", str);
        }
        return map2;
    }

    Map<String, String> getAnalyticsForTargetPayload(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("analytics")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("payload")) == null) {
            return null;
        }
        return TargetUtils.toStringMap(jSONObjectOptJSONObject2);
    }

    Map<String, Object> getResponseTokens(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (JSONUtils.isNullOrEmpty(jSONArrayOptJSONArray) || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("responseTokens")) == null) {
            return null;
        }
        try {
            return JSONUtils.toMap(jSONObjectOptJSONObject2);
        } catch (JSONException e) {
            Log.debug("Target", CLASS_NAME, "Exception (%s) is thrown when parsing response tokens to create an object Map.", e);
            return null;
        }
    }

    Map<String, String> extractClickMetricAnalyticsPayload(JSONObject jSONObject) {
        return getAnalyticsForTargetPayload(getClickMetric(jSONObject));
    }

    JSONObject getClickMetric(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metrics");
        if (JSONUtils.isNullOrEmpty(jSONArrayOptJSONArray)) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && "click".equals(jSONObjectOptJSONObject.optString("type", null)) && !StringUtils.isNullOrEmpty(jSONObjectOptJSONObject.optString("eventToken", null))) {
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    String getErrorMessage(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("message", null);
    }

    String extractMboxContent(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject == null) {
            Log.debug("Target", CLASS_NAME, "extractMboxContent - unable to extract mbox contents, mbox json is null", new Object[0]);
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (jSONArrayOptJSONArray == null) {
            Log.debug("Target", CLASS_NAME, "extractMboxContent - unable to extract mbox contents, options array is null", new Object[0]);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String string = "";
                if (!StringUtils.isNullOrEmpty(jSONObjectOptJSONObject.optString("content", ""))) {
                    String strOptString = jSONObjectOptJSONObject.optString("type", "");
                    if (strOptString.equals(XHTMLExtension.ELEMENT)) {
                        string = jSONObjectOptJSONObject.optString("content", "");
                    } else if (strOptString.equals(JsonPacketExtension.ELEMENT) && (objOpt = jSONObjectOptJSONObject.opt("content")) != null) {
                        string = objOpt.toString();
                    }
                    sb.append(string);
                }
            }
        }
        return sb.toString();
    }
}
