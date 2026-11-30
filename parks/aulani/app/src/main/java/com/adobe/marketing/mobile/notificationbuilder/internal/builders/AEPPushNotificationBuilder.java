package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationCompatBuilderExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.AEPPushTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AEPPushNotificationBuilder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/AEPPushNotificationBuilder;", "", "()V", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "channelIdToUse", "", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "smallLayout", "Landroid/widget/RemoteViews;", "expandedLayout", "containerLayoutViewId", "", "createIntent", "Landroid/content/Intent;", "action", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "createIntent$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AEPPushNotificationBuilder {
    public static final AEPPushNotificationBuilder INSTANCE = new AEPPushNotificationBuilder();

    private AEPPushNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, AEPPushTemplate pushTemplate, String channelIdToUse, Class<? extends Activity> trackerActivityClass, RemoteViews smallLayout, RemoteViews expandedLayout, int containerLayoutViewId) throws NotificationConstructionFailedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(channelIdToUse, "channelIdToUse");
        Intrinsics.checkNotNullParameter(smallLayout, "smallLayout");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        String title$notificationbuilder_phoneRelease = pushTemplate.getTitle$notificationbuilder_phoneRelease();
        String body$notificationbuilder_phoneRelease = pushTemplate.getBody$notificationbuilder_phoneRelease();
        String expandedBodyText = pushTemplate.getExpandedBodyText();
        String str = title$notificationbuilder_phoneRelease;
        smallLayout.setTextViewText(R.id.notification_title, str);
        smallLayout.setTextViewText(R.id.notification_body, body$notificationbuilder_phoneRelease);
        expandedLayout.setTextViewText(R.id.notification_title, str);
        expandedLayout.setTextViewText(R.id.notification_body_expanded, expandedBodyText);
        RemoteViewsExtensionsKt.setNotificationBackgroundColor(smallLayout, pushTemplate.getBackgroundColor(), R.id.basic_small_layout);
        RemoteViewsExtensionsKt.setNotificationBackgroundColor(expandedLayout, pushTemplate.getBackgroundColor(), containerLayoutViewId);
        RemoteViewsExtensionsKt.setNotificationTitleTextColor(smallLayout, pushTemplate.getTitleTextColor(), R.id.notification_title);
        RemoteViewsExtensionsKt.setNotificationTitleTextColor(expandedLayout, pushTemplate.getTitleTextColor(), R.id.notification_title);
        RemoteViewsExtensionsKt.setNotificationBodyTextColor(smallLayout, pushTemplate.getBodyTextColor(), R.id.notification_body);
        RemoteViewsExtensionsKt.setNotificationBodyTextColor(expandedLayout, pushTemplate.getBodyTextColor(), R.id.notification_body_expanded);
        RemoteViewsExtensionsKt.setRemoteViewImage(smallLayout, pushTemplate.getLargeIcon(), R.id.large_icon);
        RemoteViewsExtensionsKt.setRemoteViewImage(expandedLayout, pushTemplate.getLargeIcon(), R.id.large_icon);
        NotificationCompat.Builder customBigContentView = new NotificationCompat.Builder(context, channelIdToUse).setTicker(pushTemplate.getTicker()).setNumber(pushTemplate.getBadgeCount()).setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setCustomContentView(smallLayout).setCustomBigContentView(expandedLayout);
        Intrinsics.checkNotNullExpressionValue(customBigContentView, "Builder(context, channel…ntentView(expandedLayout)");
        NotificationCompat.Builder visibility = NotificationCompatBuilderExtensionsKt.setSmallIcon(customBigContentView, context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).setVisibility(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(visibility, "Builder(context, channel…emplate.visibility.value)");
        NotificationCompat.Builder notificationDeleteAction = NotificationCompatBuilderExtensionsKt.setNotificationDeleteAction(NotificationCompatBuilderExtensionsKt.setNotificationClickAction(visibility, context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
        if (!pushTemplate.getIsFromIntent()) {
            NotificationCompatBuilderExtensionsKt.setSound(notificationDeleteAction, context, pushTemplate.getSound());
        }
        return notificationDeleteAction;
    }

    public final Intent createIntent$notificationbuilder_phoneRelease(String action, AEPPushTemplate template) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(template, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
        Intent intent = new Intent(action);
        intent.setFlags(536870912);
        intent.putExtras(template.getData().getExtras());
        return intent;
    }
}
