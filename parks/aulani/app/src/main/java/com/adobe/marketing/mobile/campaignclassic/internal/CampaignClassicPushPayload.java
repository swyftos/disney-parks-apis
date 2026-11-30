package com.adobe.marketing.mobile.campaignclassic.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationPriority;
import com.adobe.marketing.mobile.notificationbuilder.NotificationVisibility;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: CampaignClassicPushPayload.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001d\b\u0016\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushPayload;", "", MessagingConstants.Inbox.UIKeys.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "remoteMessageData", "", "", "(Ljava/util/Map;)V", "ACC_PAYLOAD_BODY", "deliveryId", "getDeliveryId", "()Ljava/lang/String;", "messageData", "", "getMessageData", "()Ljava/util/Map;", MessagingConstants.Push.TrackingKeys.MESSAGE_ID, "getMessageId", "tag", "getTag", "setTag", "(Ljava/lang/String;)V", "convertNotificationPayloadData", "", "notification", "Lcom/google/firebase/messaging/RemoteMessage$Notification;", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class CampaignClassicPushPayload {
    private final String ACC_PAYLOAD_BODY;
    private final String deliveryId;
    private final Map<String, String> messageData;
    private final String messageId;
    private String tag;

    public final Map<String, String> getMessageData() {
        return this.messageData;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getDeliveryId() {
        return this.deliveryId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public CampaignClassicPushPayload(RemoteMessage remoteMessage) throws IllegalArgumentException {
        RemoteMessage.Notification notification;
        this((Map<String, String>) (remoteMessage != null ? remoteMessage.getData() : null));
        if (remoteMessage == null || (notification = remoteMessage.getNotification()) == null) {
            return;
        }
        convertNotificationPayloadData(notification);
    }

    public CampaignClassicPushPayload(Map<String, String> map) throws IllegalArgumentException {
        this.ACC_PAYLOAD_BODY = "_msg";
        if (map == null || map.isEmpty()) {
            throw new IllegalArgumentException("Failed to create CampaignClassicPushPayload, remote message data payload is null or empty.");
        }
        String str = map.get("_mId");
        this.messageId = str;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("Failed to create CampaignClassicPushPayload, message id is null or empty.");
        }
        String str3 = map.get("_dId");
        this.deliveryId = str3;
        String str4 = str3;
        if (str4 == null || str4.length() == 0) {
            throw new IllegalArgumentException("Failed to create CampaignClassicPushPayload, delivery id is null or empty.");
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(map);
        this.messageData = mutableMap;
        String str5 = mutableMap.get(PushTemplateConstants.PushPayloadKeys.TAG);
        if (str5 != null && str5.length() != 0) {
            this.tag = mutableMap.get(PushTemplateConstants.PushPayloadKeys.TAG);
        } else {
            mutableMap.put(PushTemplateConstants.PushPayloadKeys.TAG, str);
            this.tag = str;
        }
        String str6 = mutableMap.get("adb_body");
        if (str6 == null || str6.length() == 0) {
            mutableMap.put("adb_body", DataReader.optString(mutableMap, "_msg", null));
        }
    }

    private final void convertNotificationPayloadData(RemoteMessage.Notification notification) {
        String str = this.messageData.get(PushTemplateConstants.PushPayloadKeys.TAG);
        if (str == null || str.length() == 0) {
            String tag = notification.getTag();
            this.tag = tag;
            this.messageData.put(PushTemplateConstants.PushPayloadKeys.TAG, tag);
        }
        String str2 = this.messageData.get(PushTemplateConstants.PushPayloadKeys.SMALL_ICON);
        if (str2 == null || str2.length() == 0) {
            this.messageData.put(PushTemplateConstants.PushPayloadKeys.SMALL_ICON, notification.getIcon());
        }
        String str3 = this.messageData.get("adb_sound");
        if (str3 == null || str3.length() == 0) {
            this.messageData.put("adb_sound", notification.getSound());
        }
        String str4 = this.messageData.get("adb_uri");
        if (str4 == null || str4.length() == 0) {
            this.messageData.put("adb_uri", notification.getClickAction());
        }
        String str5 = this.messageData.get("adb_channel_id");
        if (str5 == null || str5.length() == 0) {
            this.messageData.put("adb_channel_id", notification.getChannelId());
        }
        String str6 = this.messageData.get(PushTemplateConstants.PushPayloadKeys.TICKER);
        if (str6 == null || str6.length() == 0) {
            this.messageData.put(PushTemplateConstants.PushPayloadKeys.TICKER, notification.getTicker());
        }
        String str7 = this.messageData.get(PushTemplateConstants.PushPayloadKeys.STICKY);
        if (str7 == null || str7.length() == 0) {
            this.messageData.put(PushTemplateConstants.PushPayloadKeys.STICKY, String.valueOf(notification.getSticky()));
        }
        String str8 = this.messageData.get("adb_n_visibility");
        if (str8 == null || str8.length() == 0) {
            this.messageData.put("adb_n_visibility", NotificationVisibility.INSTANCE.fromValue(notification.getVisibility()).getStringValue());
        }
        String str9 = this.messageData.get("adb_n_priority");
        if (str9 == null || str9.length() == 0) {
            this.messageData.put("adb_n_priority", NotificationPriority.INSTANCE.fromValue(notification.getNotificationPriority()).getStringValue());
        }
        String str10 = this.messageData.get("adb_n_count");
        if (str10 == null || str10.length() == 0) {
            this.messageData.put("adb_n_count", String.valueOf(notification.getNotificationCount()));
        }
        String str11 = this.messageData.get("adb_body");
        if (str11 == null || str11.length() == 0) {
            this.messageData.put("adb_body", notification.getBody());
        }
        String str12 = this.messageData.get("adb_title");
        if (str12 == null || str12.length() == 0) {
            this.messageData.put("adb_title", notification.getTitle());
        }
        String str13 = this.messageData.get("adb_image");
        if (str13 == null || str13.length() == 0) {
            this.messageData.put("adb_image", String.valueOf(notification.getImageUrl()));
        }
    }
}
