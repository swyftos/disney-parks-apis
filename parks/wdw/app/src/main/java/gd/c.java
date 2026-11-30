package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgd/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lid/c;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/c;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "Ljd/b;", "data", "c", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljd/b;)Landroidx/core/app/NotificationCompat$Builder;", "", "channelId", "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lid/c;)Landroid/app/PendingIntent;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    private c() {
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.c pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "BasicNotificationBuilder", "Building a basic template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, ed.h.push_template_expanded);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        NotificationCompat.Builder builderA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews2, ed.g.basic_expanded_layout);
        hd.d.h(remoteViews2, pushTemplate.getImageUrl(), ed.g.expanded_template_image);
        hd.b.a(builderA, context, trackerActivityClass, pushTemplate.A(), pushTemplate.getData().getExtras());
        String remindLaterText = pushTemplate.getRemindLaterText();
        if (remindLaterText != null && (pushTemplate.getRemindLaterTimestamp() != null || pushTemplate.getRemindLaterDuration() != null)) {
            builderA.addAction(0, remindLaterText, a.b(context, broadcastReceiverClass, strA, pushTemplate));
        }
        return builderA;
    }

    @Nullable
    public final PendingIntent b(@NotNull Context context, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass, @NotNull String channelId, @NotNull id.c pushTemplate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        if (broadcastReceiverClass == null) {
            return null;
        }
        t.e("PushTemplates", "BasicNotificationBuilder", "Creating a remind later pending intent from a push template object.", new Object[0]);
        Intent intentB = a.a.b("remind_clicked", pushTemplate);
        intentB.putExtra("adb_channel_id", channelId);
        intentB.setClass(context.getApplicationContext(), broadcastReceiverClass);
        return PendingIntent.getBroadcast(context, 0, intentB, 167772160);
    }

    @NotNull
    public final NotificationCompat.Builder c(@NotNull Context context, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass, @NotNull jd.b data) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        return a(context, new id.c(data), trackerActivityClass, broadcastReceiverClass);
    }
}
