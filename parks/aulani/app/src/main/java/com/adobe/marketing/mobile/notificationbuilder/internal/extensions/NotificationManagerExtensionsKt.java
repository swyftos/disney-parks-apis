package com.adobe.marketing.mobile.notificationbuilder.internal.extensions;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.RingtoneManager;
import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.AEPPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationManagerExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"SELF_TAG", "", "createNotificationChannelIfRequired", "Landroid/app/NotificationManager;", "context", "Landroid/content/Context;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NotificationManagerExtensionsKt {
    private static final String SELF_TAG = "NotificationManagerExtensions";

    public static final String createNotificationChannelIfRequired(NotificationManager notificationManager, Context context, AEPPushTemplate aEPPushTemplate) {
        String channelId;
        Uri defaultUri;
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
        StringBuilder sbAppend = new StringBuilder("Creating a new notification channel with ID: ").append(aEPPushTemplate.getChannelId()).append(". ");
        String sound2 = aEPPushTemplate.getSound();
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, sbAppend.append((sound2 == null || sound2.length() == 0) ? "and default sound." : "and custom sound: " + aEPPushTemplate.getSound() + '.').toString(), new Object[0]);
        notificationManager.createNotificationChannel(notificationChannel);
        return channelId;
    }
}
