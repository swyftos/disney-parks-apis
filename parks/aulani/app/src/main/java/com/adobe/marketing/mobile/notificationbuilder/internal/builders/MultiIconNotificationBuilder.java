package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.MultiIconPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiIconNotificationBuilder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\fJJ\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/MultiIconNotificationBuilder;", "", "()V", "SELF_TAG", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "populateIconsForMultiIconTemplate", "", "notificationLayout", "Landroid/widget/RemoteViews;", "items", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate$MultiIconTemplateItem;", "packageName", "setCancelIcon", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MultiIconNotificationBuilder {
    public static final MultiIconNotificationBuilder INSTANCE = new MultiIconNotificationBuilder();
    public static final String SELF_TAG = "MultiIconNotificationBuilder";

    private MultiIconNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, MultiIconPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass) throws NotificationConstructionFailedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building an icon template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, R.layout.push_template_multi_icon);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        MultiIconPushTemplate multiIconPushTemplate = pushTemplate;
        String strCreateNotificationChannelIfRequired = NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, multiIconPushTemplate);
        populateIconsForMultiIconTemplate(context, trackerActivityClass, remoteViews, pushTemplate, pushTemplate.getTemplateItemList$notificationbuilder_phoneRelease(), packageName);
        setCancelIcon(remoteViews, pushTemplate);
        RemoteViewsExtensionsKt.setRemoteViewClickAction(remoteViews, context, trackerActivityClass, R.id.five_icon_close_button, null, null, PushTemplateConstants.ActionType.DISMISS, pushTemplate.getData().getExtras());
        return AEPPushNotificationBuilder.INSTANCE.construct(context, multiIconPushTemplate, strCreateNotificationChannelIfRequired, trackerActivityClass, remoteViews, remoteViews, R.id.carousel_container_layout);
    }

    private final void setCancelIcon(RemoteViews notificationLayout, MultiIconPushTemplate pushTemplate) {
        RemoteViewsExtensionsKt.setRemoteViewImage(notificationLayout, pushTemplate.getCancelIcon(), R.id.five_icon_close_button);
    }

    private final void populateIconsForMultiIconTemplate(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews notificationLayout, MultiIconPushTemplate pushTemplate, List<MultiIconPushTemplate.MultiIconTemplateItem> items, String packageName) throws NotificationConstructionFailedException {
        Context context2;
        Class<? extends Activity> cls;
        int i = 0;
        for (MultiIconPushTemplate.MultiIconTemplateItem multiIconTemplateItem : items) {
            RemoteViews remoteViews = new RemoteViews(packageName, R.layout.multi_icon_template_item);
            if (RemoteViewsExtensionsKt.setRemoteViewImage(remoteViews, multiIconTemplateItem.getIconUrl(), R.id.icon_item_image_view)) {
                i++;
            }
            if (trackerActivityClass != null) {
                context2 = context;
                cls = trackerActivityClass;
                RemoteViewsExtensionsKt.setRemoteViewClickAction(remoteViews, context2, cls, R.id.icon_item_image_view, multiIconTemplateItem.getActionUri(), null, multiIconTemplateItem.getActionType(), pushTemplate.getData().getExtras());
            } else {
                context2 = context;
                cls = trackerActivityClass;
            }
            notificationLayout.addView(R.id.icons_layout_linear, remoteViews);
            context = context2;
            trackerActivityClass = cls;
        }
        if (i < 3) {
            throw new NotificationConstructionFailedException("Valid icons are less then 3, cannot build a notification.");
        }
    }
}
