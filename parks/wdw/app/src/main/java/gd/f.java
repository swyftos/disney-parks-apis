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
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJA\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u000b¢\u0006\u0004\b \u0010!J#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b#\u0010$J1\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0007H\u0001¢\u0006\u0004\b&\u0010'JA\u0010)\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0013H\u0001¢\u0006\u0004\b)\u0010*JY\u0010+\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b+\u0010,Ja\u0010-\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b-\u0010.JC\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00132\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u0013H\u0001¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lgd/f;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Triple;", "", "newIndices", "Lid/f;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/widget/RemoteViews;", "expandedLayout", "", "Lid/d$a;", "validCarouselItems", "", "packageName", "", "i", "(Landroid/content/Context;Lkotlin/Triple;Lid/f;Ljava/lang/Class;Landroid/widget/RemoteViews;Ljava/util/List;Ljava/lang/String;)V", "centerIndex", "listSize", "e", "(II)Lkotlin/Triple;", "f", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/f;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "items", "c", "(Ljava/util/List;)Ljava/util/List;", "carouselSize", "d", "(Lid/f;I)Lkotlin/Triple;", "channelId", "j", "(Landroid/content/Context;Lid/f;Ljava/lang/Class;Landroid/widget/RemoteViews;Ljava/lang/String;)V", "h", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;ILid/f;Ljava/lang/Class;Landroid/widget/RemoteViews;)V", "g", "(Landroid/content/Context;Ljava/util/List;Lkotlin/Triple;Lid/f;Ljava/lang/Class;Landroid/widget/RemoteViews;)V", "intentAction", "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;Lid/f;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Landroid/app/PendingIntent;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nManualCarouselNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ManualCarouselNotificationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,478:1\n1549#2:479\n1620#2,3:480\n*S KotlinDebug\n*F\n+ 1 ManualCarouselNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/ManualCarouselNotificationBuilder\n*L\n53#1:479\n53#1:480,3\n*E\n"})
public final class f {

    @NotNull
    public static final f a = new f();

    private f() {
    }

    private final Triple<Integer, Integer, Integer> e(int centerIndex, int listSize) {
        int i = ((centerIndex - 1) + listSize) % listSize;
        int i2 = ((i - 1) + listSize) % listSize;
        t.e("PushTemplates", "ManualCarouselNotificationBuilder", "Calculated new indices. New center index is " + i + ", new left index is " + i2 + ", and new right index is " + centerIndex + '.', new Object[0]);
        return new Triple<>(Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(centerIndex));
    }

    private final Triple<Integer, Integer, Integer> f(int centerIndex, int listSize) {
        int i = (centerIndex + 1) % listSize;
        int i2 = (i + 1) % listSize;
        t.e("PushTemplates", "ManualCarouselNotificationBuilder", "Calculated new indices. New center index is " + i + ", new left index is " + centerIndex + ", and new right index is " + i2 + '.', new Object[0]);
        return new Triple<>(Integer.valueOf(centerIndex), Integer.valueOf(i), Integer.valueOf(i2));
    }

    private final void i(Context context, Triple<Integer, Integer, Integer> newIndices, id.f pushTemplate, Class<? extends Activity> trackerActivityClass, RemoteViews expandedLayout, List<id.d.CarouselItem> validCarouselItems, String packageName) {
        if (Intrinsics.areEqual(pushTemplate.getCarouselLayout(), "filmstrip")) {
            g(context, validCarouselItems, newIndices, pushTemplate, trackerActivityClass, expandedLayout);
        } else {
            h(context, validCarouselItems, packageName, ((Number) newIndices.getSecond()).intValue(), pushTemplate, trackerActivityClass, expandedLayout);
        }
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.f pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "ManualCarouselNotificationBuilder", "Building a manual carousel template push notification.", new Object[0]);
        fd.c cVar = fd.c.a;
        List<id.d.CarouselItem> listZ = pushTemplate.z();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZ, 10));
        Iterator<T> it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((id.d.CarouselItem) it.next()).getImageUri());
        }
        if (cVar.h(arrayList) < 3) {
            t.f("PushTemplates", "ManualCarouselNotificationBuilder", "Less than 3 images are available for the manual carousel push template, falling back to a basic push template.", new Object[0]);
            return c.a.c(context, trackerActivityClass, broadcastReceiverClass, pushTemplate.getData());
        }
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_collapsed);
        RemoteViews remoteViews2 = Intrinsics.areEqual(pushTemplate.getCarouselLayout(), "filmstrip") ? new RemoteViews(packageName, ed.h.push_template_filmstrip_carousel) : new RemoteViews(packageName, ed.h.push_template_manual_carousel);
        List<id.d.CarouselItem> listC = c(pushTemplate.z());
        Triple<Integer, Integer, Integer> tripleD = d(pushTemplate, listC.size());
        pushTemplate.D(((Number) tripleD.getSecond()).intValue());
        i(context, tripleD, pushTemplate, trackerActivityClass, remoteViews2, listC, packageName);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        NotificationCompat.Builder builderA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews2, ed.g.carousel_container_layout);
        j(context, pushTemplate, broadcastReceiverClass, remoteViews2, strA);
        return builderA;
    }

    @Nullable
    public final PendingIntent b(@NotNull Context context, @NotNull id.f pushTemplate, @NotNull String intentAction, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass, @NotNull String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(intentAction, "intentAction");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        if (broadcastReceiverClass == null) {
            return null;
        }
        Intent intentB = a.a.b(intentAction, pushTemplate);
        intentB.putExtra("adb_channel_id", channelId);
        intentB.putExtra("centerImageIndex", String.valueOf(pushTemplate.getCenterImageIndex()));
        intentB.setClass(context, broadcastReceiverClass);
        return PendingIntent.getBroadcast(context, 0, intentB, 167772160);
    }

    @NotNull
    public final List<id.d.CarouselItem> c(@NotNull List<id.d.CarouselItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        for (id.d.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            if (fd.c.a.l(imageUri) == null) {
                t.f("PushTemplates", "ManualCarouselNotificationBuilder", "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                arrayList.add(carouselItem);
            }
        }
        return arrayList;
    }

    @NotNull
    public final Triple<Integer, Integer, Integer> d(@NotNull id.f pushTemplate, int carouselSize) {
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        String intentAction = pushTemplate.getIntentAction();
        if (intentAction == null || intentAction.length() <= 0) {
            return Intrinsics.areEqual(pushTemplate.getCarouselLayout(), "filmstrip") ? new Triple<>(0, 1, 2) : new Triple<>(Integer.valueOf(carouselSize - 1), 0, 1);
        }
        return (Intrinsics.areEqual(pushTemplate.getIntentAction(), "manual_left") || Intrinsics.areEqual(pushTemplate.getIntentAction(), "filmstrip_left")) ? e(pushTemplate.getCenterImageIndex(), carouselSize) : f(pushTemplate.getCenterImageIndex(), carouselSize);
    }

    public final void g(@NotNull Context context, @NotNull List<id.d.CarouselItem> validCarouselItems, @NotNull Triple<Integer, Integer, Integer> newIndices, @NotNull id.f pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @NotNull RemoteViews expandedLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(validCarouselItems, "validCarouselItems");
        Intrinsics.checkNotNullParameter(newIndices, "newIndices");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        expandedLayout.setTextViewText(ed.g.manual_carousel_filmstrip_caption, validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getCaptionText());
        fd.c cVar = fd.c.a;
        String strK = cVar.k();
        if (strK == null || strK.length() == 0) {
            t.f("PushTemplates", "ManualCarouselNotificationBuilder", "Asset cache location is null or empty, unable to retrieve filmstrip carousel images.", new Object[0]);
            return;
        }
        expandedLayout.setImageViewBitmap(ed.g.manual_carousel_filmstrip_left, cVar.l(validCarouselItems.get(((Number) newIndices.getFirst()).intValue()).getImageUri()));
        expandedLayout.setImageViewBitmap(ed.g.manual_carousel_filmstrip_center, cVar.l(validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getImageUri()));
        expandedLayout.setImageViewBitmap(ed.g.manual_carousel_filmstrip_right, cVar.l(validCarouselItems.get(((Number) newIndices.getThird()).intValue()).getImageUri()));
        String interactionUri = validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getInteractionUri();
        hd.d.g(expandedLayout, context, trackerActivityClass, ed.g.manual_carousel_filmstrip_center, (interactionUri == null || interactionUri.length() == 0) ? pushTemplate.getActionUri() : validCarouselItems.get(((Number) newIndices.getSecond()).intValue()).getInteractionUri(), null, null, pushTemplate.getData().getExtras());
    }

    public final void h(@NotNull Context context, @NotNull List<id.d.CarouselItem> items, @Nullable String packageName, int centerIndex, @NotNull id.f pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @NotNull RemoteViews expandedLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        for (id.d.CarouselItem carouselItem : items) {
            String imageUri = carouselItem.getImageUri();
            Bitmap bitmapL = fd.c.a.l(imageUri);
            if (bitmapL == null) {
                t.f("PushTemplates", "ManualCarouselNotificationBuilder", "Failed to retrieve an image from " + imageUri + ", will not create a new carousel item.", new Object[0]);
            } else {
                RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_carousel_item);
                remoteViews.setImageViewBitmap(ed.g.carousel_item_image_view, bitmapL);
                remoteViews.setTextViewText(ed.g.carousel_item_caption, carouselItem.getCaptionText());
                String interactionUri = carouselItem.getInteractionUri();
                String actionUri = (interactionUri == null || interactionUri.length() == 0) ? pushTemplate.getActionUri() : carouselItem.getInteractionUri();
                if (actionUri != null) {
                    hd.d.g(remoteViews, context, trackerActivityClass, ed.g.carousel_item_image_view, actionUri, null, null, pushTemplate.getData().getExtras());
                }
                expandedLayout.addView(ed.g.manual_carousel_view_flipper, remoteViews);
                expandedLayout.setDisplayedChild(ed.g.manual_carousel_view_flipper, centerIndex);
            }
        }
    }

    public final void j(@NotNull Context context, @NotNull id.f pushTemplate, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass, @NotNull RemoteViews expandedLayout, @NotNull String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Pair pair = Intrinsics.areEqual(pushTemplate.getCarouselLayout(), "default") ? new Pair("manual_left", "manual_right") : new Pair("filmstrip_left", "filmstrip_right");
        PendingIntent pendingIntentB = b(context, pushTemplate, (String) pair.getFirst(), broadcastReceiverClass, channelId);
        PendingIntent pendingIntentB2 = b(context, pushTemplate, (String) pair.getSecond(), broadcastReceiverClass, channelId);
        expandedLayout.setOnClickPendingIntent(ed.g.leftImageButton, pendingIntentB);
        expandedLayout.setOnClickPendingIntent(ed.g.rightImageButton, pendingIntentB2);
    }
}
