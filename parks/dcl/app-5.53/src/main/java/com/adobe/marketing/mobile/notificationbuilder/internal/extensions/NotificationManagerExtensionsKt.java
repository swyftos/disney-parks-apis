package com.adobe.marketing.mobile.notificationbuilder.internal.extensions;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.RingtoneManager;
import android.net.Uri;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.AEPPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationManagerExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"SELF_TAG", "", "createNotificationChannelIfRequired", "Landroid/app/NotificationManager;", "context", "Landroid/content/Context;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NotificationManagerExtensionsKt {
    private static final String SELF_TAG = "NotificationManagerExtensions";

    public static final String createNotificationChannelIfRequired(NotificationManager notificationManager, Context context, AEPPushTemplate aEPPushTemplate) {
        String channelId;
        Uri defaultUri;
        String str;
        Intrinsics.checkNotNullParameter(notificationManager, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aEPPushTemplate, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
        if (aEPPushTemplate.getIsFromIntent()) {
            channelId = PushTemplateConstants.DefaultValues.SILENT_NOTIFICATION_CHANNEL_ID;
        } else {
            channelId = aEPPushTemplate.getChannelId();
            if (channelId == null) {
                channelId = PushTemplateConstants.DefaultValues.DEFAULT_CHANNEL_ID;
            }
        }
        if (notificationManager.getNotificationChannel(channelId) != null) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Using previously created notification channel: " + channelId + '.', new Object[0]);
            return channelId;
        }
        NotificationChannel notificationChannel = new NotificationChannel(channelId, aEPPushTemplate.getIsFromIntent() ? PushTemplateConstants.DefaultValues.SILENT_CHANNEL_NAME : PushTemplateConstants.DefaultValues.DEFAULT_CHANNEL_NAME, aEPPushTemplate.getNotificationImportance());
        if (aEPPushTemplate.getIsFromIntent()) {
            notificationChannel.setSound(null, null);
        } else {
            String sound = aEPPushTemplate.getSound();
            if (sound == null || sound.length() == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                defaultUri = AppResourceExtensionsKt.getSoundUriForResourceName(context, aEPPushTemplate.getSound());
            }
            notificationChannel.setSound(defaultUri, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Creating a new notification channel with ID: ");
        sb.append(aEPPushTemplate.getChannelId());
        sb.append(". ");
        String sound2 = aEPPushTemplate.getSound();
        if (sound2 == null || sound2.length() == 0) {
            str = "and default sound.";
        } else {
            str = "and custom sound: " + aEPPushTemplate.getSound() + '.';
        }
        sb.append(str);
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
        notificationManager.createNotificationChannel(notificationChannel);
        return channelId;
    }
}
