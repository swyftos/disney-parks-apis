package com.disney.wdpro.commons.adobe;

import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Guest;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobeNotificationTrackingHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0010\u001a\n \u0011*\u0004\u0018\u00010\u00040\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004J&\u0010\u0018\u001a\u00020\u00152\u0016\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c2\u0006\u0010\u001b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper;", "", "()V", "ACTION_CLICKED", "", "ACTION_IMPRESSION", "ACTION_OPENED", "ACTION_TRACKING_ACC", "ACTION_TRACKING_ACS", "KEY_BROAD_LOG_ID", "KEY_DELIVERY_ID", "KEY_LOCAL_BROAD_LOG_ID", "KEY_LOCAL_DELIVERY_ID", "KEY_SENDING_SYSTEM", AdobeNotificationTrackingHelper.NOTIFICATION_USER_INFO, "SENDING_SYSTEM_ACC", "getBroadlogId", "kotlin.jvm.PlatformType", AdobeNotificationTrackingHelper.KEY_SENDING_SYSTEM, MessagingConstants.Push.TrackingKeys.MESSAGE_ID, "handleLocalPushTracking", "", "intent", "Landroid/content/Intent;", "trackMessageImpression", Guest.DATA, "Landroid/os/Bundle;", "trackValue", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AdobeNotificationTrackingHelper {
    public static final String ACTION_CLICKED = "2";
    public static final String ACTION_IMPRESSION = "7";
    public static final String ACTION_OPENED = "1";
    private static final String ACTION_TRACKING_ACC = "trackingACC";
    private static final String ACTION_TRACKING_ACS = "tracking";
    public static final AdobeNotificationTrackingHelper INSTANCE = new AdobeNotificationTrackingHelper();
    private static final String KEY_BROAD_LOG_ID = "_mId";
    private static final String KEY_DELIVERY_ID = "_dId";
    private static final String KEY_LOCAL_BROAD_LOG_ID = "broadlogId";
    private static final String KEY_LOCAL_DELIVERY_ID = "deliveryId";
    private static final String KEY_SENDING_SYSTEM = "sendingSystem";
    private static final String NOTIFICATION_USER_INFO = "NOTIFICATION_USER_INFO";
    private static final String SENDING_SYSTEM_ACC = "ACC";

    private AdobeNotificationTrackingHelper() {
    }

    public final void handleLocalPushTracking(Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(NOTIFICATION_USER_INFO)) == null) {
            return;
        }
        Map<String, String> map = (Map) obj;
        AdobeNotificationTrackingHelper adobeNotificationTrackingHelper = INSTANCE;
        adobeNotificationTrackingHelper.trackMessageImpression(map, ACTION_CLICKED);
        adobeNotificationTrackingHelper.trackMessageImpression(map, ACTION_OPENED);
    }

    public final void trackMessageImpression(Bundle data, String trackValue) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Intrinsics.checkNotNullParameter(trackValue, "trackValue");
        HashMap map = new HashMap();
        for (String str : data.keySet()) {
            Object obj = data.get(str);
            map.put(str, obj != null ? obj.toString() : null);
        }
        trackMessageImpression(map, trackValue);
    }

    public final void trackMessageImpression(Map<String, String> data, String trackValue) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Intrinsics.checkNotNullParameter(trackValue, "trackValue");
        if (data.isEmpty()) {
            return;
        }
        String str = data.get(KEY_DELIVERY_ID);
        if (str == null) {
            str = data.get(KEY_LOCAL_DELIVERY_ID);
        }
        String str2 = data.get(KEY_BROAD_LOG_ID);
        if (str2 == null) {
            str2 = data.get(KEY_LOCAL_BROAD_LOG_ID);
        }
        String str3 = data.get(KEY_SENDING_SYSTEM);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str2 == null) {
            return;
        }
        linkedHashMap.put(KEY_LOCAL_DELIVERY_ID, str);
        linkedHashMap.put(KEY_LOCAL_BROAD_LOG_ID, getBroadlogId(str3, str2));
        linkedHashMap.put(KEY_SENDING_SYSTEM, str3);
        linkedHashMap.put("action", trackValue);
        linkedHashMap.put("actionType", trackValue);
        MobileCore.trackAction((str3 == null || !Intrinsics.areEqual(str3, SENDING_SYSTEM_ACC)) ? ACTION_TRACKING_ACS : ACTION_TRACKING_ACC, linkedHashMap);
    }

    private final String getBroadlogId(String sendingSystem, String messageId) {
        try {
            if (Intrinsics.areEqual(SENDING_SYSTEM_ACC, sendingSystem)) {
                return Integer.toHexString(Integer.parseInt(messageId));
            }
        } catch (NumberFormatException unused) {
        }
        return messageId;
    }
}
