package com.adobe.marketing.mobile.notificationbuilder.internal.builders;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.R;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.CarouselPushTemplate;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.ManualCarouselPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ManualCarouselNotificationBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\fJA\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u0014J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0001¢\u0006\u0002\b\u0019J/\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001eJ*\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0002J*\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001cH\u0002J_\u0010#\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)JW\u0010*\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b,Jd\u0010-\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u0006\u0010'\u001a\u00020(2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010+\u001a\u0004\u0018\u00010\u0004H\u0002J?\u0010.\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u0004H\u0001¢\u0006\u0002\b/R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/ManualCarouselNotificationBuilder;", "", "()V", "SELF_TAG", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ManualCarouselPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "createCarouselNavigationClickPendingIntent", "Landroid/app/PendingIntent;", "intentAction", "channelId", "createCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease", "downloadCarouselItems", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$CarouselItem;", "items", "downloadCarouselItems$notificationbuilder_phoneRelease", "getCarouselIndices", "Lkotlin/Triple;", "", "carouselSize", "getCarouselIndices$notificationbuilder_phoneRelease", "getNewIndicesForNavigateLeft", "centerIndex", "listSize", "getNewIndicesForNavigateRight", "populateFilmstripCarouselImages", "", "validCarouselItems", "newIndices", "expandedLayout", "Landroid/widget/RemoteViews;", "populateFilmstripCarouselImages$notificationbuilder_phoneRelease", "populateManualCarouselImages", "packageName", "populateManualCarouselImages$notificationbuilder_phoneRelease", "setupCarouselImages", "setupNavigationButtons", "setupNavigationButtons$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nManualCarouselNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ManualCarouselNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,478:1\n1549#2:479\n1620#2,3:480\n*S KotlinDebug\n*F\n+ 1 ManualCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ManualCarouselNotificationBuilder\n*L\n53#1:479\n53#1:480,3\n*E\n"})
public final class ManualCarouselNotificationBuilder {
    public static final ManualCarouselNotificationBuilder INSTANCE = new ManualCarouselNotificationBuilder();
    private static final String SELF_TAG = "ManualCarouselNotificationBuilder";

    private ManualCarouselNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, ManualCarouselPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws NotificationConstructionFailedException {
        RemoteViews remoteViews;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building a manual carousel template push notification.", new Object[0]);
        PushTemplateImageUtils pushTemplateImageUtils = PushTemplateImageUtils.INSTANCE;
        List<CarouselPushTemplate.CarouselItem> carouselItems$notificationbuilder_phoneRelease = pushTemplate.getCarouselItems$notificationbuilder_phoneRelease();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(carouselItems$notificationbuilder_phoneRelease, 10));
        Iterator<T> it = carouselItems$notificationbuilder_phoneRelease.iterator();
        while (it.hasNext()) {
            arrayList.add(((CarouselPushTemplate.CarouselItem) it.next()).getImageUri());
        }
        if (pushTemplateImageUtils.cacheImages$notificationbuilder_phoneRelease(arrayList) < 3) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Less than 3 images are available for the manual carousel push template, falling back to a basic push template.", new Object[0]);
            return BasicNotificationBuilder.INSTANCE.fallbackToBasicNotification$notificationbuilder_phoneRelease(context, trackerActivityClass, broadcastReceiverClass, pushTemplate.getData());
        }
        String packageName = context.getPackageName();
        RemoteViews remoteViews2 = new RemoteViews(packageName, R.layout.push_template_collapsed);
        if (Intrinsics.areEqual(pushTemplate.getCarouselLayout(), PushTemplateConstants.DefaultValues.FILMSTRIP_CAROUSEL_MODE)) {
            remoteViews = new RemoteViews(packageName, R.layout.push_template_filmstrip_carousel);
        } else {
            remoteViews = new RemoteViews(packageName, R.layout.push_template_manual_carousel);
        }
        RemoteViews remoteViews3 = remoteViews;
        List<CarouselPushTemplate.CarouselItem> listDownloadCarouselItems$notificationbuilder_phoneRelease = downloadCarouselItems$notificationbuilder_phoneRelease(pushTemplate.getCarouselItems$notificationbuilder_phoneRelease());
        Triple<Integer, Integer, Integer> carouselIndices$notificationbuilder_phoneRelease = getCarouselIndices$notificationbuilder_phoneRelease(pushTemplate, listDownloadCarouselItems$notificationbuilder_phoneRelease.size());
        pushTemplate.setCenterImageIndex$notificationbuilder_phoneRelease(((Number) carouselIndices$notificationbuilder_phoneRelease.getSecond()).intValue());
        setupCarouselImages(context, carouselIndices$notificationbuilder_phoneRelease, pushTemplate, trackerActivityClass, remoteViews3, listDownloadCarouselItems$notificationbuilder_phoneRelease, packageName);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strCreateNotificationChannelIfRequired = NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, pushTemplate);
        NotificationCompat.Builder builderConstruct = AEPPushNotificationBuilder.INSTANCE.construct(context, pushTemplate, strCreateNotificationChannelIfRequired, trackerActivityClass, remoteViews2, remoteViews3, R.id.carousel_container_layout);
        setupNavigationButtons$notificationbuilder_phoneRelease(context, pushTemplate, broadcastReceiverClass, remoteViews3, strCreateNotificationChannelIfRequired);
        return builderConstruct;
    }

    public final List<CarouselPushTemplate.CarouselItem> downloadCarouselItems$notificationbuilder_phoneRelease(List<CarouselPushTemplate.CarouselItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (CarouselPushTemplate.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            if (PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(imageUri) == null) {
                Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                arrayList.add(carouselItem);
            }
        }
        return arrayList;
    }

    public final Triple<Integer, Integer, Integer> getCarouselIndices$notificationbuilder_phoneRelease(ManualCarouselPushTemplate pushTemplate, int carouselSize) {
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        String intentAction = pushTemplate.getIntentAction();
        if (intentAction == null || intentAction.length() <= 0) {
            return Intrinsics.areEqual(pushTemplate.getCarouselLayout(), PushTemplateConstants.DefaultValues.FILMSTRIP_CAROUSEL_MODE) ? new Triple<>(0, 1, 2) : new Triple<>(Integer.valueOf(carouselSize - 1), 0, 1);
        }
        return (Intrinsics.areEqual(pushTemplate.getIntentAction(), PushTemplateConstants.IntentActions.MANUAL_CAROUSEL_LEFT_CLICKED) || Intrinsics.areEqual(pushTemplate.getIntentAction(), PushTemplateConstants.IntentActions.FILMSTRIP_LEFT_CLICKED)) ? getNewIndicesForNavigateLeft(pushTemplate.getCenterImageIndex(), carouselSize) : getNewIndicesForNavigateRight(pushTemplate.getCenterImageIndex(), carouselSize);
    }

    private final void setupCarouselImages(Context context, Triple<Integer, Integer, Integer> newIndices, ManualCarouselPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, List<CarouselPushTemplate.CarouselItem> validCarouselItems, String packageName) {
        if (Intrinsics.areEqual(pushTemplate.getCarouselLayout(), PushTemplateConstants.DefaultValues.FILMSTRIP_CAROUSEL_MODE)) {
            populateFilmstripCarouselImages$notificationbuilder_phoneRelease(context, validCarouselItems, newIndices, pushTemplate, trackerActivityClass, expandedLayout);
        } else {
            populateManualCarouselImages$notificationbuilder_phoneRelease(context, validCarouselItems, packageName, ((Number) newIndices.getSecond()).intValue(), pushTemplate, trackerActivityClass, expandedLayout);
        }
    }

    public final void setupNavigationButtons$notificationbuilder_phoneRelease(Context context, ManualCarouselPushTemplate pushTemplate, Class<? extends BroadcastReceiver> broadcastReceiverClass, RemoteViews expandedLayout, String channelId) {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        if (Intrinsics.areEqual(pushTemplate.getCarouselLayout(), PushTemplateConstants.DefaultValues.DEFAULT_MANUAL_CAROUSEL_MODE)) {
            pair = new Pair(PushTemplateConstants.IntentActions.MANUAL_CAROUSEL_LEFT_CLICKED, PushTemplateConstants.IntentActions.MANUAL_CAROUSEL_RIGHT_CLICKED);
        } else {
            pair = new Pair(PushTemplateConstants.IntentActions.FILMSTRIP_LEFT_CLICKED, PushTemplateConstants.IntentActions.FILMSTRIP_RIGHT_CLICKED);
        }
        PendingIntent pendingIntentCreateCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease = createCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease(context, pushTemplate, (String) pair.getFirst(), broadcastReceiverClass, channelId);
        PendingIntent pendingIntentCreateCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease2 = createCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease(context, pushTemplate, (String) pair.getSecond(), broadcastReceiverClass, channelId);
        expandedLayout.setOnClickPendingIntent(R.id.leftImageButton, pendingIntentCreateCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease);
        expandedLayout.setOnClickPendingIntent(R.id.rightImageButton, pendingIntentCreateCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease2);
    }

    public final void populateManualCarouselImages$notificationbuilder_phoneRelease(Context context, List<CarouselPushTemplate.CarouselItem> items, String packageName, int centerIndex, ManualCarouselPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        for (CarouselPushTemplate.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            Bitmap cachedImage$notificationbuilder_phoneRelease = PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(imageUri);
            if (cachedImage$notificationbuilder_phoneRelease == null) {
                Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                RemoteViews remoteViews = new RemoteViews(packageName, R.layout.push_template_carousel_item);
                remoteViews.setImageViewBitmap(R.id.carousel_item_image_view, cachedImage$notificationbuilder_phoneRelease);
                remoteViews.setTextViewText(R.id.carousel_item_caption, carouselItem.getCaptionText());
                String interactionUri = carouselItem.getInteractionUri();
                String actionUri = (interactionUri == null || interactionUri.length() == 0) ? pushTemplate.getActionUri() : carouselItem.getInteractionUri();
                if (actionUri != null) {
                    RemoteViewsExtensionsKt.setRemoteViewClickAction(remoteViews, context, trackerActivityClass, R.id.carousel_item_image_view, actionUri, null, null, pushTemplate.getData().getExtras());
                }
                expandedLayout.addView(R.id.manual_carousel_view_flipper, remoteViews);
                expandedLayout.setDisplayedChild(R.id.manual_carousel_view_flipper, centerIndex);
            }
        }
    }

    public final void populateFilmstripCarouselImages$notificationbuilder_phoneRelease(Context context, List<CarouselPushTemplate.CarouselItem> validCarouselItems, Triple<Integer, Integer, Integer> newIndices, ManualCarouselPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(validCarouselItems, "validCarouselItems");
        Intrinsics.checkNotNullParameter(newIndices, "newIndices");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        expandedLayout.setTextViewText(R.id.manual_carousel_filmstrip_caption, validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getCaptionText());
        PushTemplateImageUtils pushTemplateImageUtils = PushTemplateImageUtils.INSTANCE;
        String assetCacheLocation$notificationbuilder_phoneRelease = pushTemplateImageUtils.getAssetCacheLocation$notificationbuilder_phoneRelease();
        if (assetCacheLocation$notificationbuilder_phoneRelease == null || assetCacheLocation$notificationbuilder_phoneRelease.length() == 0) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Asset cache location is null or empty, unable to retrieve filmstrip carousel images.", new Object[0]);
            return;
        }
        expandedLayout.setImageViewBitmap(R.id.manual_carousel_filmstrip_left, pushTemplateImageUtils.getCachedImage$notificationbuilder_phoneRelease(validCarouselItems.get(((Number) newIndices.getFirst()).intValue()).getImageUri()));
        expandedLayout.setImageViewBitmap(R.id.manual_carousel_filmstrip_center, pushTemplateImageUtils.getCachedImage$notificationbuilder_phoneRelease(validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getImageUri()));
        expandedLayout.setImageViewBitmap(R.id.manual_carousel_filmstrip_right, pushTemplateImageUtils.getCachedImage$notificationbuilder_phoneRelease(validCarouselItems.get(((Number) newIndices.getThird()).intValue()).getImageUri()));
        String interactionUri = validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getInteractionUri();
        RemoteViewsExtensionsKt.setRemoteViewClickAction(expandedLayout, context, trackerActivityClass, R.id.manual_carousel_filmstrip_center, (interactionUri == null || interactionUri.length() == 0) ? pushTemplate.getActionUri() : validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getInteractionUri(), null, null, pushTemplate.getData().getExtras());
    }

    private final Triple<Integer, Integer, Integer> getNewIndicesForNavigateLeft(int centerIndex, int listSize) {
        int i = ((centerIndex - 1) + listSize) % listSize;
        int i2 = ((i - 1) + listSize) % listSize;
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Calculated new indices. New center index is " + i + ", new left index is " + i2 + ", and new right index is " + centerIndex + '.', new Object[0]);
        return new Triple<>(Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(centerIndex));
    }

    private final Triple<Integer, Integer, Integer> getNewIndicesForNavigateRight(int centerIndex, int listSize) {
        int i = (centerIndex + 1) % listSize;
        int i2 = (i + 1) % listSize;
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Calculated new indices. New center index is " + i + ", new left index is " + centerIndex + ", and new right index is " + i2 + '.', new Object[0]);
        return new Triple<>(Integer.valueOf(centerIndex), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final PendingIntent createCarouselNavigationClickPendingIntent$notificationbuilder_phoneRelease(Context context, ManualCarouselPushTemplate pushTemplate, String intentAction, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(intentAction, "intentAction");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        if (broadcastReceiverClass == null) {
            return null;
        }
        Intent intentCreateIntent$notificationbuilder_phoneRelease = AEPPushNotificationBuilder.INSTANCE.createIntent$notificationbuilder_phoneRelease(intentAction, pushTemplate);
        intentCreateIntent$notificationbuilder_phoneRelease.putExtra("adb_channel_id", channelId);
        intentCreateIntent$notificationbuilder_phoneRelease.putExtra(PushTemplateConstants.IntentKeys.CENTER_IMAGE_INDEX, String.valueOf(pushTemplate.getCenterImageIndex()));
        intentCreateIntent$notificationbuilder_phoneRelease.setClass(context, broadcastReceiverClass);
        return PendingIntent.getBroadcast(context, 0, intentCreateIntent$notificationbuilder_phoneRelease, 167772160);
    }
}
