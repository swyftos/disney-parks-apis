package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ%\u0010\u001d\u001a\u00020\r*\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\r*\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010\u001eJC\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%JA\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u0006¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010)¨\u0006+"}, d2 = {"Lgd/h;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/widget/RemoteViews;", "expandedLayout", "Lid/h;", "pushTemplate", "", "c", "(Landroid/content/Context;Ljava/lang/Class;Landroid/widget/RemoteViews;Lid/h;)V", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "", "channelIdToUse", "", "Lid/h$a;", "catalogItems", "d", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/widget/RemoteViews;Ljava/util/List;Lid/h;)V", "g", "", "containerViewId", "buttonColor", "e", "(Landroid/widget/RemoteViews;ILjava/lang/String;)V", "buttonTextColor", "f", "channelId", "currentIndex", "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lid/h;I)Landroid/app/PendingIntent;", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/h;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "I", "downloadedImageCount", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nProductCatalogNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductCatalogNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ProductCatalogNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,341:1\n1549#2:342\n1620#2,3:343\n*S KotlinDebug\n*F\n+ 1 ProductCatalogNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ProductCatalogNotificationBuilder\n*L\n53#1:342\n53#1:343,3\n*E\n"})
public final class h {

    @NotNull
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static int downloadedImageCount;

    private h() {
    }

    private final PendingIntent b(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelId, id.h pushTemplate, int currentIndex) {
        if (broadcastReceiverClass == null) {
            return null;
        }
        t.e("PushTemplates", "ProductCatalogNotificationBuilder", "Creating a thumbnail interaction pending intent for thumbnail at index " + currentIndex, new Object[0]);
        Intent intentB = a.a.b("thumbnail_clicked", pushTemplate);
        intentB.setClass(context.getApplicationContext(), broadcastReceiverClass);
        intentB.putExtra("adb_channel_id", channelId);
        intentB.putExtra("catalogItemIndex", String.valueOf(currentIndex));
        String tag = pushTemplate.getTag();
        return PendingIntent.getBroadcast(context, (tag != null ? tag.hashCode() : 0) + currentIndex, intentB, 167772160);
    }

    private final void c(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, id.h pushTemplate) {
        t.e("PushTemplates", "ProductCatalogNotificationBuilder", "Populating center image for product catalog notification.", new Object[0]);
        expandedLayout.setImageViewBitmap(ed.g.product_image, fd.c.a.l(pushTemplate.z().get(pushTemplate.getCurrentIndex()).getImg()));
        expandedLayout.setOnClickPendingIntent(ed.g.product_image, fd.a.a.b(context, trackerActivityClass, pushTemplate.z().get(pushTemplate.getCurrentIndex()).getUri(), "product_image_clicked", null, pushTemplate.getData().getExtras()));
    }

    private final void d(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelIdToUse, RemoteViews expandedLayout, List<id.h.CatalogItem> catalogItems, id.h pushTemplate) throws ed.b {
        t.e("PushTemplates", "ProductCatalogNotificationBuilder", "Populating product catalog thumbnails.", new Object[0]);
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(ed.g.product_thumbnail_1), Integer.valueOf(ed.g.product_thumbnail_2), Integer.valueOf(ed.g.product_thumbnail_3)});
        int size = catalogItems.size();
        for (int i = 0; i < size; i++) {
            Bitmap bitmapL = fd.c.a.l(catalogItems.get(i).getImg());
            if (bitmapL == null) {
                t.f("PushTemplates", "ProductCatalogNotificationBuilder", "No image found for catalog item thumbnail.", new Object[0]);
                throw new ed.b("No image found for catalog item thumbnail.");
            }
            expandedLayout.setImageViewBitmap(((Number) listListOf.get(i)).intValue(), bitmapL);
            expandedLayout.setOnClickPendingIntent(((Number) listListOf.get(i)).intValue(), b(context, broadcastReceiverClass, channelIdToUse, pushTemplate, i));
        }
    }

    private final void e(RemoteViews remoteViews, int i, String str) {
        hd.d.b(remoteViews, i, '#' + str, "setBackgroundColor", "product catalog cta button");
    }

    private final void f(RemoteViews remoteViews, int i, String str) {
        hd.d.b(remoteViews, i, '#' + str, "setTextColor", "product catalog cta button");
    }

    private final void g(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, id.h pushTemplate) {
        e(expandedLayout, ed.g.cta_button, pushTemplate.getCtaButtonColor());
        expandedLayout.setTextViewText(ed.g.cta_button, pushTemplate.getCtaButtonText());
        f(expandedLayout, ed.g.cta_button, pushTemplate.getCtaButtonTextColor());
        expandedLayout.setOnClickPendingIntent(ed.g.cta_button, fd.a.a.b(context, trackerActivityClass, pushTemplate.getCtaButtonUri(), "cta_button_clicked", null, pushTemplate.getData().getExtras()));
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.h pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "ProductCatalogNotificationBuilder", "Building a product catalog push notification.", new Object[0]);
        List<id.h.CatalogItem> listZ = pushTemplate.z();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZ, 10));
        Iterator<T> it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((id.h.CatalogItem) it.next()).getImg());
        }
        int iH = fd.c.a.h(arrayList);
        downloadedImageCount = iH;
        if (iH != arrayList.size()) {
            t.b("PushTemplates", "ProductCatalogNotificationBuilder", "Failed to download all images for the product catalog notification.", new Object[0]);
            throw new ed.b("Failed to download all images for the product catalog notification.");
        }
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_collapsed);
        RemoteViews remoteViews2 = Intrinsics.areEqual(pushTemplate.getDisplayLayout(), "vertical") ? new RemoteViews(packageName, ed.h.push_tempate_vertical_catalog) : new RemoteViews(packageName, ed.h.push_template_horizontal_catalog);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        RemoteViews remoteViews3 = remoteViews2;
        NotificationCompat.Builder builderA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews3, ed.g.catalog_container_layout);
        List<id.h.CatalogItem> listZ2 = pushTemplate.z();
        c(context, trackerActivityClass, remoteViews3, pushTemplate);
        remoteViews3.setTextViewText(ed.g.product_title, listZ2.get(pushTemplate.getCurrentIndex()).getTitle());
        remoteViews3.setTextViewText(ed.g.product_description, listZ2.get(pushTemplate.getCurrentIndex()).getBody());
        remoteViews3.setTextViewText(ed.g.product_price, listZ2.get(pushTemplate.getCurrentIndex()).getPrice());
        g(context, trackerActivityClass, remoteViews3, pushTemplate);
        d(context, broadcastReceiverClass, strA, remoteViews3, listZ2, pushTemplate);
        return builderA;
    }
}
