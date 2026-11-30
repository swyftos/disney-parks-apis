package com.adobe.marketing.mobile;

import android.util.Base64;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyMessageTemplateCallback extends LegacyMessage {
    private static final String ADB_TEMPLATE_CALLBACK_BODY = "templatebody";
    private static final String ADB_TEMPLATE_CALLBACK_CONTENT_TYPE = "contenttype";
    private static final String ADB_TEMPLATE_CALLBACK_LOG_PREFIX = "Postbacks";
    private static final String ADB_TEMPLATE_CALLBACK_TIMEOUT = "timeout";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ALL_JSON_ENCODED = "%all_json%";
    private static final String ADB_TEMPLATE_CALLBACK_TOKEN_ALL_URL_ENCODED = "%all_url%";
    private static final String ADB_TEMPLATE_CALLBACK_URL = "templateurl";
    private static final int ADB_TEMPLATE_TIMEOUT_DEFAULT = 2;
    protected String contentType;
    protected String templateBody;
    protected String templateUrl;
    protected int timeout;

    LegacyMessageTemplateCallback() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected boolean initWithPayloadObject(JSONObject jSONObject) {
        byte[] bArrDecode;
        if (jSONObject == null || jSONObject.length() <= 0 || !super.initWithPayloadObject(jSONObject)) {
            return false;
        }
        String strLogPrefix = logPrefix();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AssuranceConstants.AssuranceEventKeys.PAYLOAD);
            if (jSONObject2.length() <= 0) {
                LegacyStaticMethods.logDebugFormat("%s - Unable to create data callback %s, \"payload\" is empty", strLogPrefix, this.messageId);
                return false;
            }
            try {
                String string = jSONObject2.getString("templateurl");
                this.templateUrl = string;
                if (string.length() <= 0) {
                    LegacyStaticMethods.logDebugFormat("%s - Unable to create data callback %s, \"templateurl\" is empty", strLogPrefix, this.messageId);
                    return false;
                }
                try {
                    this.timeout = jSONObject2.getInt("timeout");
                } catch (JSONException unused) {
                    LegacyStaticMethods.logDebugFormat("%s - Tried to read \"timeout\" for data callback, but found none.  Using default value of two (2) seconds", strLogPrefix);
                    this.timeout = 2;
                }
                try {
                    String string2 = jSONObject2.getString("templatebody");
                    if (string2 != null && string2.length() > 0 && (bArrDecode = Base64.decode(string2, 0)) != null) {
                        String str = new String(bArrDecode, Key.STRING_CHARSET_NAME);
                        if (str.length() > 0) {
                            this.templateBody = str;
                        }
                    }
                } catch (UnsupportedEncodingException e) {
                    LegacyStaticMethods.logDebugFormat("%s - Failed to decode \"templatebody\" for data callback (%s).  This is not a required field", strLogPrefix, e.getLocalizedMessage());
                } catch (IllegalArgumentException e2) {
                    LegacyStaticMethods.logDebugFormat("%s - Failed to decode \"templatebody\" for data callback (%s).  This is not a required field", strLogPrefix, e2.getLocalizedMessage());
                } catch (JSONException unused2) {
                    LegacyStaticMethods.logDebugFormat("%s - Tried to read \"templatebody\" for data callback, but found none.  This is not a required field", strLogPrefix);
                }
                String str2 = this.templateBody;
                if (str2 == null || str2.length() <= 0) {
                    return true;
                }
                try {
                    this.contentType = jSONObject2.getString("contenttype");
                    return true;
                } catch (JSONException unused3) {
                    LegacyStaticMethods.logDebugFormat("%s - Tried to read \"contenttype\" for data callback, but found none.  This is not a required field", strLogPrefix);
                    return true;
                }
            } catch (JSONException unused4) {
                LegacyStaticMethods.logDebugFormat("%s - Unable to create data callback %s, \"templateurl\" is required", strLogPrefix, this.messageId);
                return false;
            }
        } catch (JSONException unused5) {
            LegacyStaticMethods.logDebugFormat("%s - Unable to create create data callback %s, \"payload\" is required", strLogPrefix, this.messageId);
            return false;
        }
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected void show() {
        String expandedUrl = getExpandedUrl();
        String expandedBody = getExpandedBody();
        LegacyStaticMethods.logDebugFormat("%s - Request Queued (url:%s body:%s contentType:%s)", logPrefix(), expandedUrl, expandedBody, this.contentType);
        getQueue().queue(expandedUrl, expandedBody, this.contentType, LegacyStaticMethods.getTimeSince1970(), this.timeout);
    }

    protected String getExpandedUrl() {
        String str = this.templateUrl;
        if (str == null || str.length() <= 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("{%all_url%}");
        HashMap<String, String> mapBuildExpansionsForTokens = buildExpansionsForTokens(findTokensForExpansion(this.templateUrl), true);
        mapBuildExpansionsForTokens.putAll(buildExpansionsForTokens(arrayList, false));
        return LegacyStaticMethods.expandTokens(this.templateUrl, mapBuildExpansionsForTokens);
    }

    private String getExpandedBody() {
        String str = this.templateBody;
        if (str == null || str.length() <= 0) {
            return null;
        }
        String str2 = this.contentType;
        HashMap<String, String> mapBuildExpansionsForTokens = buildExpansionsForTokens(findTokensForExpansion(this.templateBody), !(str2 == null ? false : str2.toLowerCase().contains("application/json")));
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("{%all_url%}");
        arrayList.add("{%all_json%}");
        mapBuildExpansionsForTokens.putAll(buildExpansionsForTokens(arrayList, false));
        return LegacyStaticMethods.expandTokens(this.templateBody, mapBuildExpansionsForTokens);
    }

    protected LegacyThirdPartyQueue getQueue() {
        return LegacyThirdPartyQueue.sharedInstance();
    }

    protected String logPrefix() {
        return ADB_TEMPLATE_CALLBACK_LOG_PREFIX;
    }
}
