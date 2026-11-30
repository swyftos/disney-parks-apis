package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationCompatBuilderExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.BasicPushTemplate;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.services.Log;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicNotificationBuilder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\fJ9\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0013JA\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/BasicNotificationBuilder;", "", "()V", "SELF_TAG", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "createRemindPendingIntent", "Landroid/app/PendingIntent;", "channelId", "createRemindPendingIntent$notificationbuilder_phoneRelease", "fallbackToBasicNotification", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "fallbackToBasicNotification$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BasicNotificationBuilder {
    public static final BasicNotificationBuilder INSTANCE = new BasicNotificationBuilder();
    private static final String SELF_TAG = "BasicNotificationBuilder";

    private BasicNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, BasicPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws NotificationConstructionFailedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building a basic template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, R.layout.push_template_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, R.layout.push_template_expanded);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        BasicPushTemplate basicPushTemplate = pushTemplate;
        String strCreateNotificationChannelIfRequired = NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, basicPushTemplate);
        NotificationCompat.Builder builderConstruct = AEPPushNotificationBuilder.INSTANCE.construct(context, basicPushTemplate, strCreateNotificationChannelIfRequired, trackerActivityClass, remoteViews, remoteViews2, R.id.basic_expanded_layout);
        RemoteViewsExtensionsKt.setRemoteViewImage(remoteViews2, pushTemplate.getImageUrl(), R.id.expanded_template_image);
        NotificationCompatBuilderExtensionsKt.addActionButtons(builderConstruct, context, trackerActivityClass, pushTemplate.getActionButtonsList$notificationbuilder_phoneRelease(), pushTemplate.getData().getExtras());
        String remindLaterText = pushTemplate.getRemindLaterText();
        if (remindLaterText != null && (pushTemplate.getRemindLaterTimestamp() != null || pushTemplate.getRemindLaterDuration() != null)) {
            builderConstruct.addAction(0, remindLaterText, INSTANCE.createRemindPendingIntent$notificationbuilder_phoneRelease(context, broadcastReceiverClass, strCreateNotificationChannelIfRequired, pushTemplate));
        }
        return builderConstruct;
    }

    public final NotificationCompat.Builder fallbackToBasicNotification$notificationbuilder_phoneRelease(Context context, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass, NotificationData data) throws NotificationConstructionFailedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        return construct(context, new BasicPushTemplate(data), trackerActivityClass, broadcastReceiverClass);
    }

    public final PendingIntent createRemindPendingIntent$notificationbuilder_phoneRelease(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelId, BasicPushTemplate pushTemplate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        if (broadcastReceiverClass == null) {
            return null;
        }
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Creating a remind later pending intent from a push template object.", new Object[0]);
        Intent intentCreateIntent$notificationbuilder_phoneRelease = AEPPushNotificationBuilder.INSTANCE.createIntent$notificationbuilder_phoneRelease(PushTemplateConstants.IntentActions.REMIND_LATER_CLICKED, pushTemplate);
        intentCreateIntent$notificationbuilder_phoneRelease.putExtra("adb_channel_id", channelId);
        intentCreateIntent$notificationbuilder_phoneRelease.setClass(context.getApplicationContext(), broadcastReceiverClass);
        return PendingIntent.getBroadcast(context, 0, intentCreateIntent$notificationbuilder_phoneRelease, 167772160);
    }
}
