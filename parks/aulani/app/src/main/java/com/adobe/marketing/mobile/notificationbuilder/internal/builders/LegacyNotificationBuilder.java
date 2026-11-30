package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationCompatBuilderExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.BasicPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyNotificationBuilder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/LegacyNotificationBuilder;", "", "()V", "SELF_TAG", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LegacyNotificationBuilder {
    public static final LegacyNotificationBuilder INSTANCE = new LegacyNotificationBuilder();
    private static final String SELF_TAG = "LegacyNotificationBuilder";

    private LegacyNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, BasicPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building a legacy style push notification.", new Object[0]);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationCompat.Builder number = new NotificationCompat.Builder(context, NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, pushTemplate)).setTicker(pushTemplate.getTicker()).setContentTitle(pushTemplate.getTitle$notificationbuilder_phoneRelease()).setContentText(pushTemplate.getBody$notificationbuilder_phoneRelease()).setNumber(pushTemplate.getBadgeCount());
        Intrinsics.checkNotNullExpressionValue(number, "Builder(context, channel…(pushTemplate.badgeCount)");
        NotificationCompat.Builder visibility = NotificationCompatBuilderExtensionsKt.setSmallIcon(NotificationCompatBuilderExtensionsKt.setLargeIcon(number, pushTemplate.getImageUrl(), pushTemplate.getTitle$notificationbuilder_phoneRelease(), pushTemplate.getExpandedBodyText()), context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).setVisibility(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(visibility, "Builder(context, channel…emplate.visibility.value)");
        return NotificationCompatBuilderExtensionsKt.setNotificationDeleteAction(NotificationCompatBuilderExtensionsKt.setNotificationClickAction(NotificationCompatBuilderExtensionsKt.setSound(NotificationCompatBuilderExtensionsKt.addActionButtons(visibility, context, trackerActivityClass, pushTemplate.getActionButtonsList$notificationbuilder_phoneRelease(), pushTemplate.getData().getExtras()), context, pushTemplate.getSound()), context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
    }
}
