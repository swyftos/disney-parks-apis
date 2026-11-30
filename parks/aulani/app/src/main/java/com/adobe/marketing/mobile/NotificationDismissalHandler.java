package com.adobe.marketing.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.adobe.marketing.mobile.services.Log;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NotificationDismissalHandler extends BroadcastReceiver {
    private static final String KEY_ACTION = "action";
    private static final String KEY_BROADLOG_ID = "broadlogId";
    private static final String KEY_DELIVERY_ID = "deliveryId";
    private static final String LOG_TAG = "Campaign";
    private static final int MESSAGE_INFO_MAP_SIZE = 3;
    private static final String NOTIFICATION_USER_INFO_KEY = "NOTIFICATION_USER_INFO";
    private static final String SELF_TAG = "NotificationDismissalHandler";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.hasExtra(NOTIFICATION_USER_INFO_KEY)) {
            Log.debug(LOG_TAG, SELF_TAG, "Notification dismissed", new Object[0]);
            Map map = (Map) intent.getSerializableExtra(NOTIFICATION_USER_INFO_KEY);
            if (map != null) {
                HashMap map2 = new HashMap(3);
                map2.put(KEY_BROADLOG_ID, map.get(KEY_BROADLOG_ID));
                map2.put(KEY_DELIVERY_ID, map.get(KEY_DELIVERY_ID));
                map2.put("action", AdobeNotificationTrackingHelper.ACTION_CLICKED);
                MobileCore.collectMessageInfo(map2);
            }
        }
    }
}
