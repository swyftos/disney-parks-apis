package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.AutoCarouselPushTemplate;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.CarouselPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AutoCarouselNotificationBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\fJU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\b\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/AutoCarouselNotificationBuilder;", "", "()V", "SELF_TAG", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AutoCarouselPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "populateAutoCarouselImages", "", "expandedLayout", "Landroid/widget/RemoteViews;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate;", "items", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$CarouselItem;", "packageName", "populateAutoCarouselImages$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoCarouselNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/AutoCarouselNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1549#2:154\n1620#2,3:155\n*S KotlinDebug\n*F\n+ 1 AutoCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/AutoCarouselNotificationBuilder\n*L\n52#1:154\n52#1:155,3\n*E\n"})
public final class AutoCarouselNotificationBuilder {
    public static final AutoCarouselNotificationBuilder INSTANCE = new AutoCarouselNotificationBuilder();
    private static final String SELF_TAG = "AutoCarouselNotificationBuilder";

    private AutoCarouselNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, AutoCarouselPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building an auto carousel template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, R.layout.push_template_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, R.layout.push_template_auto_carousel);
        PushTemplateImageUtils pushTemplateImageUtils = PushTemplateImageUtils.INSTANCE;
        List<CarouselPushTemplate.CarouselItem> carouselItems$notificationbuilder_phoneRelease = pushTemplate.getCarouselItems$notificationbuilder_phoneRelease();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(carouselItems$notificationbuilder_phoneRelease, 10));
        Iterator<T> it = carouselItems$notificationbuilder_phoneRelease.iterator();
        while (it.hasNext()) {
            arrayList.add(((CarouselPushTemplate.CarouselItem) it.next()).getImageUri());
        }
        if (pushTemplateImageUtils.cacheImages$notificationbuilder_phoneRelease(arrayList) < 3) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Less than 3 images are available for the auto carousel push template, falling back to a basic push template.", new Object[0]);
            return BasicNotificationBuilder.INSTANCE.fallbackToBasicNotification$notificationbuilder_phoneRelease(context, trackerActivityClass, broadcastReceiverClass, pushTemplate.getData());
        }
        populateAutoCarouselImages$notificationbuilder_phoneRelease(context, trackerActivityClass, remoteViews2, pushTemplate, pushTemplate.getCarouselItems$notificationbuilder_phoneRelease(), packageName);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return AEPPushNotificationBuilder.INSTANCE.construct(context, pushTemplate, NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, pushTemplate), trackerActivityClass, remoteViews, remoteViews2, R.id.carousel_container_layout);
    }

    public final List<String> populateAutoCarouselImages$notificationbuilder_phoneRelease(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, CarouselPushTemplate pushTemplate, List<CarouselPushTemplate.CarouselItem> items, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (CarouselPushTemplate.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            Bitmap cachedImage$notificationbuilder_phoneRelease = PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(imageUri);
            if (cachedImage$notificationbuilder_phoneRelease == null) {
                Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                RemoteViews remoteViews = new RemoteViews(packageName, R.layout.push_template_carousel_item);
                arrayList.add(imageUri);
                remoteViews.setImageViewBitmap(R.id.carousel_item_image_view, cachedImage$notificationbuilder_phoneRelease);
                remoteViews.setTextViewText(R.id.carousel_item_caption, carouselItem.getCaptionText());
                if (trackerActivityClass != null) {
                    String interactionUri = carouselItem.getInteractionUri();
                    if (interactionUri == null) {
                        interactionUri = pushTemplate.getActionUri();
                    }
                    RemoteViewsExtensionsKt.setRemoteViewClickAction(remoteViews, context, trackerActivityClass, R.id.carousel_item_image_view, interactionUri, null, null, pushTemplate.getData().getExtras());
                }
                expandedLayout.addView(R.id.auto_carousel_view_flipper, remoteViews);
            }
        }
        return arrayList;
    }
}
