package com.disney.wdpro.shdr.deeplink;

import android.text.TextUtils;
import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DeeplinkAnalyticsHelper {
    private static final String ACTION_PUSH_MESSAGE = "PushMessage";
    public static final String ALERT_MESSAGE = "alert.message";
    public static final String MESSAGE_ID = "message.id";
    public static final String MESSAGE_TYPE = "message.type";
    public static final String ONESOURCE_ID = "onesourceid";

    public static void trackPushOpenAction(AnalyticsHelper analyticsHelper, String str, String str2, String str3, String str4) {
        Map defaultContext = analyticsHelper.getDefaultContext();
        defaultContext.put("alert.message", str);
        defaultContext.put("message.type", str2);
        defaultContext.put(MESSAGE_ID, str3);
        if (!TextUtils.isEmpty(str4)) {
            defaultContext.put("onesourceid", str4);
        }
        analyticsHelper.trackAction(ACTION_PUSH_MESSAGE, defaultContext);
    }
}
