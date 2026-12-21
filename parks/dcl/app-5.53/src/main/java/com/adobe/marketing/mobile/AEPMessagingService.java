package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicPushBroadcastReceiver;
import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicPushPayload;
import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicPushTrackerActivity;
import com.adobe.marketing.mobile.notificationbuilder.NotificationBuilder;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.firebase.messaging.RemoteMessage;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AEPMessagingService {
    private static final String LOG_TAG = "CampaignClassicExtension";
    static final String SELF_TAG = "AEPMessagingService";
    static final String TRACK_INFO_KEY_DELIVERY_ID = "_dId";
    static final String TRACK_INFO_KEY_MESSAGE_ID = "_mId";

    public static boolean handleRemoteMessage(Context context, RemoteMessage remoteMessage) {
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        try {
            CampaignClassicPushPayload campaignClassicPushPayload = new CampaignClassicPushPayload(remoteMessage);
            String tag = campaignClassicPushPayload.getTag();
            if (StringUtils.isNullOrEmpty(tag)) {
                Log.warning(LOG_TAG, SELF_TAG, "Failed to create a push notification, the notification tag is null or empty.", new Object[0]);
                return false;
            }
            notificationManagerCompatFrom.notify(tag.hashCode(), NotificationBuilder.constructNotificationBuilder(campaignClassicPushPayload.getMessageData(), (Class<? extends Activity>) CampaignClassicPushTrackerActivity.class, (Class<? extends BroadcastReceiver>) CampaignClassicPushBroadcastReceiver.class).build());
            trackNotificationReceive(campaignClassicPushPayload);
            return true;
        } catch (NotificationConstructionFailedException e) {
            Log.error(LOG_TAG, SELF_TAG, "Failed to create a push notification, a notification construction failed exception occurred: %s", e.getLocalizedMessage());
            return false;
        } catch (IllegalArgumentException e2) {
            Log.error(LOG_TAG, SELF_TAG, "Failed to create a push notification, an illegal argument exception occurred: %s", e2.getLocalizedMessage());
            return false;
        }
    }

    private static void trackNotificationReceive(CampaignClassicPushPayload campaignClassicPushPayload) {
        Log.trace(LOG_TAG, SELF_TAG, "Received push payload is valid, sending notification receive track request.", new Object[0]);
        CampaignClassic.trackNotificationReceive(new HashMap<String, String>() { // from class: com.adobe.marketing.mobile.AEPMessagingService.1
            {
                put(AEPMessagingService.TRACK_INFO_KEY_MESSAGE_ID, this.val$payload.getMessageId());
                put(AEPMessagingService.TRACK_INFO_KEY_DELIVERY_ID, this.val$payload.getDeliveryId());
            }
        });
    }
}
