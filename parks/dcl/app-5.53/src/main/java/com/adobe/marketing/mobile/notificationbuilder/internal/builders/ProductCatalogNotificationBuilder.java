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
import com.adobe.marketing.mobile.notificationbuilder.internal.PendingIntentUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.NotificationManagerExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.extensions.RemoteViewsExtensionsKt;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.ProductCatalogPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProductCatalogNotificationBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u000eJ<\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J2\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0002JH\u0010\u001a\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u000b\u001a\u00020\fH\u0002J2\u0010\u001f\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010 \u001a\u00020\u0017*\u00020\u00192\u0006\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0002J\u001e\u0010#\u001a\u00020\u0017*\u00020\u00192\u0006\u0010!\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/builders/ProductCatalogNotificationBuilder;", "", "()V", "SELF_TAG", "", "downloadedImageCount", "", "construct", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "pushTemplate", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "createThumbnailInteractionPendingIntent", "Landroid/app/PendingIntent;", "channelId", "currentIndex", "populateCenterImage", "", "expandedLayout", "Landroid/widget/RemoteViews;", "populateThumbnails", "channelIdToUse", "catalogItems", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate$CatalogItem;", "setupCtaButton", "setCtaButtonColor", "containerViewId", "buttonColor", "setCtaButtonTextColor", "buttonTextColor", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nProductCatalogNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductCatalogNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ProductCatalogNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,341:1\n1549#2:342\n1620#2,3:343\n*S KotlinDebug\n*F\n+ 1 ProductCatalogNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ProductCatalogNotificationBuilder\n*L\n53#1:342\n53#1:343,3\n*E\n"})
public final class ProductCatalogNotificationBuilder {
    public static final ProductCatalogNotificationBuilder INSTANCE = new ProductCatalogNotificationBuilder();
    private static final String SELF_TAG = "ProductCatalogNotificationBuilder";
    private static int downloadedImageCount;

    private ProductCatalogNotificationBuilder() {
    }

    public final NotificationCompat.Builder construct(Context context, ProductCatalogPushTemplate pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws NotificationConstructionFailedException {
        RemoteViews remoteViews;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Building a product catalog push notification.", new Object[0]);
        List<ProductCatalogPushTemplate.CatalogItem> catalogItems$notificationbuilder_phoneRelease = pushTemplate.getCatalogItems$notificationbuilder_phoneRelease();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(catalogItems$notificationbuilder_phoneRelease, 10));
        Iterator<T> it = catalogItems$notificationbuilder_phoneRelease.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductCatalogPushTemplate.CatalogItem) it.next()).getImg());
        }
        int iCacheImages$notificationbuilder_phoneRelease = PushTemplateImageUtils.INSTANCE.cacheImages$notificationbuilder_phoneRelease(arrayList);
        downloadedImageCount = iCacheImages$notificationbuilder_phoneRelease;
        if (iCacheImages$notificationbuilder_phoneRelease != arrayList.size()) {
            Log.error(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to download all images for the product catalog notification.", new Object[0]);
            throw new NotificationConstructionFailedException("Failed to download all images for the product catalog notification.");
        }
        String packageName = context.getPackageName();
        RemoteViews remoteViews2 = new RemoteViews(packageName, R.layout.push_template_collapsed);
        if (Intrinsics.areEqual(pushTemplate.getDisplayLayout(), PushTemplateConstants.DefaultValues.PRODUCT_CATALOG_VERTICAL_LAYOUT)) {
            remoteViews = new RemoteViews(packageName, R.layout.push_tempate_vertical_catalog);
        } else {
            remoteViews = new RemoteViews(packageName, R.layout.push_template_horizontal_catalog);
        }
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strCreateNotificationChannelIfRequired = NotificationManagerExtensionsKt.createNotificationChannelIfRequired((NotificationManager) systemService, context, pushTemplate);
        RemoteViews remoteViews3 = remoteViews;
        NotificationCompat.Builder builderConstruct = AEPPushNotificationBuilder.INSTANCE.construct(context, pushTemplate, strCreateNotificationChannelIfRequired, trackerActivityClass, remoteViews2, remoteViews3, R.id.catalog_container_layout);
        List<ProductCatalogPushTemplate.CatalogItem> catalogItems$notificationbuilder_phoneRelease2 = pushTemplate.getCatalogItems$notificationbuilder_phoneRelease();
        populateCenterImage(context, trackerActivityClass, remoteViews3, pushTemplate);
        remoteViews3.setTextViewText(R.id.product_title, catalogItems$notificationbuilder_phoneRelease2.get(pushTemplate.getCurrentIndex()).getTitle());
        remoteViews3.setTextViewText(R.id.product_description, catalogItems$notificationbuilder_phoneRelease2.get(pushTemplate.getCurrentIndex()).getBody());
        remoteViews3.setTextViewText(R.id.product_price, catalogItems$notificationbuilder_phoneRelease2.get(pushTemplate.getCurrentIndex()).getPrice());
        setupCtaButton(context, trackerActivityClass, remoteViews3, pushTemplate);
        populateThumbnails(context, broadcastReceiverClass, strCreateNotificationChannelIfRequired, remoteViews3, catalogItems$notificationbuilder_phoneRelease2, pushTemplate);
        return builderConstruct;
    }

    private final void populateCenterImage(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, ProductCatalogPushTemplate pushTemplate) {
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Populating center image for product catalog notification.", new Object[0]);
        expandedLayout.setImageViewBitmap(R.id.product_image, PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(pushTemplate.getCatalogItems$notificationbuilder_phoneRelease().get(pushTemplate.getCurrentIndex()).getImg()));
        expandedLayout.setOnClickPendingIntent(R.id.product_image, PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context, trackerActivityClass, pushTemplate.getCatalogItems$notificationbuilder_phoneRelease().get(pushTemplate.getCurrentIndex()).getUri(), PushTemplateConstants.CatalogActionIds.PRODUCT_IMAGE_CLICKED, null, pushTemplate.getData().getExtras()));
    }

    private final void populateThumbnails(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelIdToUse, RemoteViews expandedLayout, List<ProductCatalogPushTemplate.CatalogItem> catalogItems, ProductCatalogPushTemplate pushTemplate) throws NotificationConstructionFailedException {
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Populating product catalog thumbnails.", new Object[0]);
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.id.product_thumbnail_1), Integer.valueOf(R.id.product_thumbnail_2), Integer.valueOf(R.id.product_thumbnail_3)});
        int size = catalogItems.size();
        for (int i = 0; i < size; i++) {
            Bitmap cachedImage$notificationbuilder_phoneRelease = PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(catalogItems.get(i).getImg());
            if (cachedImage$notificationbuilder_phoneRelease == null) {
                Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "No image found for catalog item thumbnail.", new Object[0]);
                throw new NotificationConstructionFailedException("No image found for catalog item thumbnail.");
            }
            expandedLayout.setImageViewBitmap(((Number) listListOf.get(i)).intValue(), cachedImage$notificationbuilder_phoneRelease);
            expandedLayout.setOnClickPendingIntent(((Number) listListOf.get(i)).intValue(), createThumbnailInteractionPendingIntent(context, broadcastReceiverClass, channelIdToUse, pushTemplate, i));
        }
    }

    private final void setupCtaButton(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, ProductCatalogPushTemplate pushTemplate) {
        setCtaButtonColor(expandedLayout, R.id.cta_button, pushTemplate.getCtaButtonColor());
        expandedLayout.setTextViewText(R.id.cta_button, pushTemplate.getCtaButtonText());
        setCtaButtonTextColor(expandedLayout, R.id.cta_button, pushTemplate.getCtaButtonTextColor());
        expandedLayout.setOnClickPendingIntent(R.id.cta_button, PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context, trackerActivityClass, pushTemplate.getCtaButtonUri(), PushTemplateConstants.CatalogActionIds.CTA_BUTTON_CLICKED, null, pushTemplate.getData().getExtras()));
    }

    private final void setCtaButtonColor(RemoteViews remoteViews, int i, String str) {
        RemoteViewsExtensionsKt.setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, PushTemplateConstants.FriendlyViewNames.CTA_BUTTON);
    }

    private final void setCtaButtonTextColor(RemoteViews remoteViews, int i, String str) {
        RemoteViewsExtensionsKt.setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_TEXT_COLOR, PushTemplateConstants.FriendlyViewNames.CTA_BUTTON);
    }

    private final PendingIntent createThumbnailInteractionPendingIntent(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelId, ProductCatalogPushTemplate pushTemplate, int currentIndex) {
        if (broadcastReceiverClass == null) {
            return null;
        }
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Creating a thumbnail interaction pending intent for thumbnail at index " + currentIndex, new Object[0]);
        Intent intentCreateIntent$notificationbuilder_phoneRelease = AEPPushNotificationBuilder.INSTANCE.createIntent$notificationbuilder_phoneRelease(PushTemplateConstants.IntentActions.CATALOG_THUMBNAIL_CLICKED, pushTemplate);
        intentCreateIntent$notificationbuilder_phoneRelease.setClass(context.getApplicationContext(), broadcastReceiverClass);
        intentCreateIntent$notificationbuilder_phoneRelease.putExtra("adb_channel_id", channelId);
        intentCreateIntent$notificationbuilder_phoneRelease.putExtra(PushTemplateConstants.IntentKeys.CATALOG_ITEM_INDEX, String.valueOf(currentIndex));
        String tag = pushTemplate.getTag();
        return PendingIntent.getBroadcast(context, (tag != null ? tag.hashCode() : 0) + currentIndex, intentCreateIntent$notificationbuilder_phoneRelease, 167772160);
    }
}
