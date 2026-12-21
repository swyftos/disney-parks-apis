package com.wdpr.ee.ra.rahybrid.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UserAgentUtil {
    public static final String TAG = "UserAgentUtil";

    public static String buildUserAgentString(WebView webView) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String customUserAgentString = getCustomUserAgentString(webView.getContext());
        if (userAgentString.contains(customUserAgentString)) {
            return userAgentString;
        }
        return userAgentString + " " + customUserAgentString;
    }

    public static String getCustomUserAgentString(Context context) {
        return getAppInfo(context) + " " + getFrameworkInfo() + " DisneyRAWebView/Android";
    }

    public static String getAppInfo(Context context) {
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                return packageInfo.packageName + "/" + packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                RAHybridLog.e(TAG, "Error on reading package information", e);
                return "";
            }
        }
        return "";
    }

    public static String getFrameworkInfo() {
        return "com.wdpr.ee.ra.rahybrid/8.6.4";
    }
}
