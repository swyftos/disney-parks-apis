package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u00062\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lgd/i;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroid/widget/RemoteViews;", "expandedLayout", "Lid/i;", "pushTemplate", "", "packageName", "channelIdToUse", "", "c", "(Landroid/content/Context;Ljava/lang/Class;Landroid/widget/RemoteViews;Lid/i;Ljava/lang/String;Ljava/lang/String;)V", "channelId", "", "ratingButtonSelection", "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lid/i;I)Landroid/app/PendingIntent;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/i;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class i {

    @NotNull
    public static final i a = new i();

    private i() {
    }

    private final PendingIntent b(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, String channelId, id.i pushTemplate, int ratingButtonSelection) {
        if (broadcastReceiverClass == null) {
            return null;
        }
        t.e("PushTemplates", "ProductRatingNotificationBuilder", "Creating a rating click pending intent from a push template object.", new Object[0]);
        Intent intentB = a.a.b("rating_icon_clicked", pushTemplate);
        intentB.setClass(context.getApplicationContext(), broadcastReceiverClass);
        intentB.putExtra("ratingSelected", String.valueOf(ratingButtonSelection));
        intentB.putExtra("adb_channel_id", channelId);
        String tag = pushTemplate.getTag();
        return PendingIntent.getBroadcast(context, (tag != null ? tag.hashCode() : 0) + ratingButtonSelection, intentB, 167772160);
    }

    private final void c(Context context, Class<? extends BroadcastReceiver> broadcastReceiverClass, RemoteViews expandedLayout, id.i pushTemplate, String packageName, String channelIdToUse) throws ed.b {
        int size = pushTemplate.z().size();
        int i = 0;
        while (i < size) {
            RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_product_rating_icon_layout);
            int i2 = ed.g.rating_icon_image;
            if (i <= pushTemplate.getRatingSelected()) {
                if (!hd.d.h(remoteViews, pushTemplate.getRatingSelectedIcon(), i2)) {
                    throw new ed.b("Image for selected rating icon is invalid.");
                }
            } else if (!hd.d.h(remoteViews, pushTemplate.getRatingUnselectedIcon(), i2)) {
                throw new ed.b("Image for unselected rating icon is invalid.");
            }
            expandedLayout.addView(ed.g.rating_icons_container, remoteViews);
            i iVar = this;
            remoteViews.setOnClickPendingIntent(i2, iVar.b(context, broadcastReceiverClass, channelIdToUse, pushTemplate, i));
            i++;
            this = iVar;
        }
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.i pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "ProductRatingNotificationBuilder", "Building a rating template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, ed.h.push_template_product_rating_expanded);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        NotificationCompat.Builder builderA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews2, ed.g.rating_expanded_layout);
        String imageUrl = pushTemplate.getImageUrl();
        fd.c cVar = fd.c.a;
        if (cVar.h(CollectionsKt.listOf(imageUrl)) == 0) {
            t.e("PushTemplates", "ProductRatingNotificationBuilder", "No image found for rating push template.", new Object[0]);
            remoteViews2.setViewVisibility(ed.g.expanded_template_image, 8);
        } else {
            remoteViews2.setImageViewBitmap(ed.g.expanded_template_image, cVar.l(imageUrl));
        }
        c(context, broadcastReceiverClass, remoteViews2, pushTemplate, packageName, strA);
        if (pushTemplate.getRatingSelected() <= -1) {
            remoteViews2.setViewVisibility(ed.g.rating_confirm, 4);
            return builderA;
        }
        remoteViews2.setViewVisibility(ed.g.rating_confirm, 0);
        hd.d.e(remoteViews2, pushTemplate.getTitleTextColor(), ed.g.rating_confirm);
        Bundle bundle = new Bundle(pushTemplate.getData().getExtras());
        bundle.putString("adb_sticky", "false");
        hd.d.g(remoteViews2, context, trackerActivityClass, ed.g.rating_confirm, pushTemplate.z().get(pushTemplate.getRatingSelected()).getLink(), String.valueOf(pushTemplate.getRatingSelected()), pushTemplate.z().get(pushTemplate.getRatingSelected()).getType(), bundle);
        return builderA;
    }
}
