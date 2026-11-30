package zc;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.o;
import ed.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJW\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lzc/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lbd/b;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroidx/core/app/o$e;", "a", "(Landroid/content/Context;Lbd/b;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/o$e;", "Landroid/widget/RemoteViews;", "expandedLayout", "Lbd/d;", "", "Lbd/d$a;", "items", "", "packageName", "", "b", "(Landroid/content/Context;Ljava/lang/Class;Landroid/widget/RemoteViews;Lbd/d;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoCarouselNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/AutoCarouselNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1549#2:154\n1620#2,3:155\n*S KotlinDebug\n*F\n+ 1 AutoCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/AutoCarouselNotificationBuilder\n*L\n52#1:154\n52#1:155,3\n*E\n"})
public final class b {
    public static final b a = new b();

    private b() {
    }

    public final o.e a(Context context, bd.b pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "AutoCarouselNotificationBuilder", "Building an auto carousel template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, xc.h.e);
        RemoteViews remoteViews2 = new RemoteViews(packageName, xc.h.c);
        yc.c cVar = yc.c.a;
        List<bd.d.CarouselItem> listZ = pushTemplate.z();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZ, 10));
        Iterator<T> it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((bd.d.CarouselItem) it.next()).getImageUri());
        }
        if (cVar.h(arrayList) < 3) {
            t.f("PushTemplates", "AutoCarouselNotificationBuilder", "Less than 3 images are available for the auto carousel push template, falling back to a basic push template.", new Object[0]);
            return c.a.c(context, trackerActivityClass, broadcastReceiverClass, pushTemplate.getData());
        }
        b(context, trackerActivityClass, remoteViews2, pushTemplate, pushTemplate.z(), packageName);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return a.a.a(context, pushTemplate, ad.c.a((NotificationManager) systemService, context, pushTemplate), trackerActivityClass, remoteViews, remoteViews2, xc.g.d);
    }

    public final List<String> b(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, bd.d pushTemplate, List<bd.d.CarouselItem> items, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (bd.d.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            Bitmap bitmapL = yc.c.a.l(imageUri);
            if (bitmapL == null) {
                t.e("PushTemplates", "AutoCarouselNotificationBuilder", "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                RemoteViews remoteViews = new RemoteViews(packageName, xc.h.d);
                arrayList.add(imageUri);
                remoteViews.setImageViewBitmap(xc.g.f, bitmapL);
                remoteViews.setTextViewText(xc.g.e, carouselItem.getCaptionText());
                if (trackerActivityClass != null) {
                    String interactionUri = carouselItem.getInteractionUri();
                    if (interactionUri == null) {
                        interactionUri = pushTemplate.getActionUri();
                    }
                    ad.d.g(remoteViews, context, trackerActivityClass, xc.g.f, interactionUri, null, null, pushTemplate.getData().getExtras());
                }
                expandedLayout.addView(xc.g.a, remoteViews);
            }
        }
        return arrayList;
    }
}
