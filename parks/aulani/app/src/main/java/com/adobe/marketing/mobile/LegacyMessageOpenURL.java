package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageOpenURL extends LegacyMessageTemplateCallback {
    private static final String ADB_TEMPLATE_OPEN_URL_LOG_PREFIX = "OpenURL";

    LegacyMessageOpenURL() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageTemplateCallback, com.adobe.marketing.mobile.LegacyMessage
    protected void show() {
        try {
            Activity currentActivity = LegacyStaticMethods.getCurrentActivity();
            if (this.showRule == LegacyMessages.MessageShowRule.MESSAGE_SHOW_RULE_ONCE) {
                blacklist();
            }
            String expandedUrl = getExpandedUrl();
            LegacyStaticMethods.logDebugFormat("%s - Creating intent with uri: %s", logPrefix(), expandedUrl);
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(expandedUrl));
                currentActivity.startActivity(intent);
            } catch (Exception e) {
                LegacyStaticMethods.logDebugFormat("%s - Could not load intent for message (%s)", logPrefix(), e.toString());
            }
        } catch (LegacyStaticMethods.NullActivityException e2) {
            LegacyStaticMethods.logErrorFormat(e2.getMessage(), new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageTemplateCallback
    protected String logPrefix() {
        return ADB_TEMPLATE_OPEN_URL_LOG_PREFIX;
    }
}
