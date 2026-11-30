package com.wdpr.ee.ra.rahybrid.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.webkit.WebView;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class UserAgentUtil {
    private static final String SEPARATOR = "/";
    private static final String SINGLE_SPACE = " ";
    public static final String TAG = "UserAgentUtil";
    private static final String USER_AGENT = "DisneyRAWebView/Android";

    public static String buildUserAgentString(WebView webView) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String customUserAgentString = getCustomUserAgentString(webView.getContext());
        if (userAgentString.contains(customUserAgentString)) {
            return userAgentString;
        }
        return userAgentString + " " + customUserAgentString;
    }

    public static String getAppInfo(Context context) {
        if (context == null) {
            return Utils.Str.EMPTY_STRING;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.packageName + "/" + packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, "Error on reading package information", e);
            return Utils.Str.EMPTY_STRING;
        }
    }

    public static String getCustomUserAgentString(Context context) {
        return getAppInfo(context) + " " + getFrameworkInfo() + " DisneyRAWebView/Android";
    }

    public static String getFrameworkInfo() {
        return "com.wdpr.ee.ra.rahybrid/8.7.0";
    }
}
