package com.braintreepayments.browserswitch;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class BrowserSwitchConfig {
    BrowserSwitchConfig() {
    }

    static BrowserSwitchConfig newInstance() {
        return new BrowserSwitchConfig();
    }

    Intent createIntentForBrowserSwitchActivityQuery(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("%s://", str)));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.BROWSABLE");
        return intent;
    }

    Intent createIntentToLaunchUriInBrowser(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        Context applicationContext = context.getApplicationContext();
        if (ChromeCustomTabs.isAvailable(applicationContext)) {
            ChromeCustomTabs.addChromeCustomTabsExtras(applicationContext, intent);
        }
        return intent;
    }
}
