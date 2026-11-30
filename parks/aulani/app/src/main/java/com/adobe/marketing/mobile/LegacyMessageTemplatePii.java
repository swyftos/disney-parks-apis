package com.adobe.marketing.mobile;

import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageTemplatePii extends LegacyMessageTemplateCallback {
    private static final String ADB_TEMPLATE_PII_LOG_PREFIX = "PII";

    LegacyMessageTemplatePii() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageTemplateCallback, com.adobe.marketing.mobile.LegacyMessage
    protected boolean initWithPayloadObject(JSONObject jSONObject) {
        if (!super.initWithPayloadObject(jSONObject)) {
            return false;
        }
        if (this.templateUrl.length() > 0 && this.templateUrl.toLowerCase().trim().startsWith("https")) {
            return true;
        }
        LegacyStaticMethods.logDebugFormat("Data Callback - Unable to create data callback %s, templateurl is empty or does not use https for request", this.messageId);
        return false;
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageTemplateCallback
    protected String logPrefix() {
        return ADB_TEMPLATE_PII_LOG_PREFIX;
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageTemplateCallback
    protected LegacyThirdPartyQueue getQueue() {
        return LegacyPiiQueue.sharedInstance();
    }
}
