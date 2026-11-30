package com.adobe.marketing.mobile;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileServices {
    public static void registerExtension() {
        MobileCore.registerExtension(MobileServicesExtension.class, new ExtensionErrorCallback<ExtensionError>() { // from class: com.adobe.marketing.mobile.MobileServices.1
            public void error(ExtensionError extensionError) {
                Log.error("Mobile Services Extension", "Failed to register Mobile Services Extension (%s)", new Object[]{extensionError.getErrorName()});
            }
        });
    }

    public static void trackAdobeDeepLink(Uri uri) {
        LegacyConfig.trackAdobeDeepLink(uri);
    }

    public static void processReferrer(Context context, final Intent intent) {
        LegacyStaticMethods.setSharedContext(context);
        LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServices.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                LegacyReferrerHandler.processIntent(intent);
            }
        });
    }

    public static void processGooglePlayInstallReferrerUrl(final String str) {
        LegacyStaticMethods.getAnalyticsExecutor().execute(new Runnable() { // from class: com.adobe.marketing.mobile.MobileServices.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                LegacyReferrerHandler.processPlayInstallReferrerUrl(str);
            }
        });
    }
}
