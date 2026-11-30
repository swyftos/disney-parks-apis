package com.disney.wdpro.queueit;

import android.app.Activity;
import android.webkit.WebView;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class v {
    private static String DeviceUserAgent = null;
    public static final String SDKVersion = "com.disney.wdpro.queueit@2.3.0";

    public static String a() {
        return DeviceUserAgent + " (sdk: " + SDKVersion + ")";
    }

    public static void b(Activity activity) {
        DeviceUserAgent = new WebView(activity).getSettings().getUserAgentString();
    }
}
