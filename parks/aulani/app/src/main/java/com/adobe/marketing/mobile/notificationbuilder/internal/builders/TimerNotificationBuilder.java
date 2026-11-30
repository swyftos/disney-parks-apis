package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.PendingIntentUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.TimerPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.TimeUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimerNotificationBuilder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\nJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0002J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002¨\u0006\u001e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/TimerNotificationBuilder;", "", "()V", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "createIntent", "Landroid/content/Intent;", "initializeLayouts", "Lkotlin/Pair;", "Landroid/widget/RemoteViews;", "isExpired", "", "isExactAlarmsAllowed", "setTimerClock", "", "smallLayout", "expandedLayout", "remainingTime", "", "timerColor", "", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TimerNotificationBuilder {
    public static final TimerNotificationBuilder INSTANCE = new TimerNotificationBuilder();

    private TimerNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, TimerPushTemplate template, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws NotificationConstructionFailedException {
        StatusBarNotification statusBarNotification;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
        if (!isExactAlarmsAllowed(context)) {
            throw new NotificationConstructionFailedException("Exact alarms are not allowed on this device. Ignoring to build Timer template push notifications.");
        }
        Log.trace(PushTemplateConstants.LOG_TAG, "TimerNotificationBuilder", "Building a timer template push notification.", new Object[0]);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        TimerPushTemplate timerPushTemplate = template;
        String strCreateNotificationChannelIfRequired = NotificationManagerExtensionsKt.createNotificationChannelIfRequired(notificationManager, context, timerPushTemplate);
        boolean zIsExpired$notificationbuilder_phoneRelease = template.isExpired$notificationbuilder_phoneRelease();
        Pair<RemoteViews, RemoteViews> pairInitializeLayouts = initializeLayouts(context, zIsExpired$notificationbuilder_phoneRelease);
        RemoteViews remoteViews = (RemoteViews) pairInitializeLayouts.component1();
        RemoteViews remoteViews2 = (RemoteViews) pairInitializeLayouts.component2();
        NotificationCompat.Builder builderConstruct = AEPPushNotificationBuilder.INSTANCE.construct(context, timerPushTemplate, strCreateNotificationChannelIfRequired, trackerActivityClass, remoteViews, remoteViews2, R.id.basic_expanded_layout);
        remoteViews.setTextViewText(R.id.notification_title, template.getTimerContent().getTitle());
        remoteViews.setTextViewText(R.id.notification_body, template.getTimerContent().getBody());
        remoteViews2.setTextViewText(R.id.notification_title, template.getTimerContent().getTitle());
        remoteViews2.setTextViewText(R.id.notification_body_expanded, template.getTimerContent().getExpandedBody());
        RemoteViewsExtensionsKt.setRemoteViewImage(remoteViews2, template.getTimerContent().getImageUrl(), R.id.expanded_template_image);
        if (!zIsExpired$notificationbuilder_phoneRelease) {
            long expiryTime = template.getExpiryTime() - TimeUtils.getUnixTimeInSeconds();
            setTimerClock(remoteViews, remoteViews2, expiryTime, template.getTimerColor());
            Intent intentCreateIntent = createIntent(template);
            if (broadcastReceiverClass != null) {
                intentCreateIntent.setClass(context, broadcastReceiverClass);
            }
            PendingIntentUtils.INSTANCE.scheduleNotification$notificationbuilder_phoneRelease(context, intentCreateIntent, broadcastReceiverClass, TimeUtils.getUnixTimeInSeconds() + expiryTime);
            return builderConstruct;
        }
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        Intrinsics.checkNotNullExpressionValue(activeNotifications, "notificationManager.activeNotifications");
        StatusBarNotification[] statusBarNotificationArr = activeNotifications;
        int length = statusBarNotificationArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                statusBarNotification = null;
                break;
            }
            statusBarNotification = statusBarNotificationArr[i];
            StatusBarNotification statusBarNotification2 = statusBarNotification;
            String tag$notificationbuilder_phoneRelease = template.getTag();
            if (tag$notificationbuilder_phoneRelease != null && statusBarNotification2.getId() == tag$notificationbuilder_phoneRelease.hashCode()) {
                break;
            }
            i++;
        }
        if (statusBarNotification != null) {
            return builderConstruct;
        }
        Log.debug(PushTemplateConstants.LOG_TAG, "TimerNotificationBuilder", "Notification with tag '" + template.getTag() + "' is not present in the system tray. The timer notification has already been dismissed. The expired view will not be displayed.", new Object[0]);
        throw new NotificationConstructionFailedException("Timer Notification cancelled. Expired view will not be displayed.");
    }

    private final Pair<RemoteViews, RemoteViews> initializeLayouts(Context context, boolean isExpired) {
        String packageName = context.getPackageName();
        return TuplesKt.to(new RemoteViews(packageName, isExpired ? R.layout.push_template_collapsed : R.layout.push_template_timer_collapsed), new RemoteViews(packageName, isExpired ? R.layout.push_template_expanded : R.layout.push_template_timer_expanded));
    }

    private final void setTimerClock(RemoteViews smallLayout, RemoteViews expandedLayout, long remainingTime, String timerColor) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + (remainingTime * ((long) 1000));
        smallLayout.setChronometer(R.id.timer_text, jElapsedRealtime, null, true);
        expandedLayout.setChronometer(R.id.timer_text, jElapsedRealtime, null, true);
        RemoteViewsExtensionsKt.setTimerTextColor(smallLayout, timerColor, R.id.timer_text);
        RemoteViewsExtensionsKt.setTimerTextColor(expandedLayout, timerColor, R.id.timer_text);
        smallLayout.setChronometerCountDown(R.id.timer_text, true);
        expandedLayout.setChronometerCountDown(R.id.timer_text, true);
    }

    private final Intent createIntent(TimerPushTemplate template) {
        Intent intentCreateIntent$notificationbuilder_phoneRelease = AEPPushNotificationBuilder.INSTANCE.createIntent$notificationbuilder_phoneRelease(PushTemplateConstants.IntentActions.TIMER_EXPIRED, template);
        intentCreateIntent$notificationbuilder_phoneRelease.removeExtra(PushTemplateConstants.PushPayloadKeys.TimerKeys.TIMER_DURATION);
        intentCreateIntent$notificationbuilder_phoneRelease.removeExtra(PushTemplateConstants.PushPayloadKeys.TimerKeys.TIMER_END_TIME);
        return intentCreateIntent$notificationbuilder_phoneRelease;
    }

    private final boolean isExactAlarmsAllowed(Context context) {
        Object systemService = context.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        return ((AlarmManager) systemService).canScheduleExactAlarms();
    }
}
