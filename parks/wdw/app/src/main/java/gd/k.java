package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lgd/k;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lid/k;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/k;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class k {

    @NotNull
    public static final k a = new k();

    private k() {
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.k pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "ZeroBezelNotificationBuilder", "Building a zero bezel template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_zero_bezel_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, ed.h.push_template_zero_bezel_expanded);
        fd.c cVar = fd.c.a;
        if (cVar.h(CollectionsKt.listOf(pushTemplate.getImageUrl())) > 0) {
            Bitmap bitmapL = cVar.l(pushTemplate.getImageUrl());
            remoteViews2.setImageViewBitmap(ed.g.expanded_template_image, bitmapL);
            if (pushTemplate.getCollapsedStyle() == id.k.a.IMAGE) {
                remoteViews.setImageViewBitmap(ed.g.collapsed_template_image, bitmapL);
            } else {
                remoteViews.setViewVisibility(ed.g.collapsed_template_image, 8);
                remoteViews.setViewVisibility(ed.g.gradient_template_image, 8);
            }
        } else {
            t.e("PushTemplates", "ZeroBezelNotificationBuilder", "No image found for zero bezel push template.", new Object[0]);
            remoteViews2.setViewVisibility(ed.g.expanded_template_image, 8);
            remoteViews2.setViewVisibility(ed.g.gradient_template_image, 8);
            remoteViews.setViewVisibility(ed.g.collapsed_template_image, 8);
            remoteViews.setViewVisibility(ed.g.gradient_template_image, 8);
        }
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return a.a.a(context, pushTemplate, hd.c.a((NotificationManager) systemService, context, pushTemplate), trackerActivityClass, remoteViews, remoteViews2, ed.g.zero_bezel_expanded_layout);
    }
}
