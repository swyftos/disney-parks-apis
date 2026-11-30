package ue0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006&"}, d2 = {"Lue0/a;", "", "Landroid/content/Context;", "context", "", "channelId", "", "notificationId", "<init>", "(Landroid/content/Context;Ljava/lang/String;I)V", "iconName", "c", "(Ljava/lang/String;)I", "Landroid/app/PendingIntent;", "b", "()Landroid/app/PendingIntent;", "channelName", "", "d", "(Ljava/lang/String;)V", "Lue0/f;", "options", "", "notify", "e", "(Lue0/f;Z)V", "isVisible", "f", "Landroid/app/Notification;", "a", "()Landroid/app/Notification;", "Landroid/content/Context;", "Ljava/lang/String;", "I", "Lue0/f;", "Landroidx/core/app/NotificationCompat$Builder;", "Landroidx/core/app/NotificationCompat$Builder;", "builder", "location_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String channelId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int notificationId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private NotificationOptions options;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private NotificationCompat.Builder builder;

    public a(@NotNull Context context, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "channelId");
        this.context = context;
        this.channelId = str;
        this.notificationId = i;
        this.options = new NotificationOptions(null, null, null, null, null, null, false, 127, null);
        NotificationCompat.Builder priority = new NotificationCompat.Builder(context, str).setPriority(1);
        Intrinsics.checkNotNullExpressionValue(priority, "setPriority(...)");
        this.builder = priority;
        e(this.options, false);
    }

    private final PendingIntent b() {
        Intent intent;
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName());
        Intent flags = (launchIntentForPackage == null || (intent = launchIntentForPackage.setPackage(null)) == null) ? null : intent.setFlags(270532608);
        if (flags != null) {
            return PendingIntent.getActivity(this.context, 0, flags, 67108864);
        }
        return null;
    }

    private final int c(String iconName) {
        return this.context.getResources().getIdentifier(iconName, "drawable", this.context.getPackageName());
    }

    private final void d(String channelName) {
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.context);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        NotificationChannel notificationChannel = new NotificationChannel(this.channelId, channelName, 0);
        notificationChannel.setLockscreenVisibility(0);
        notificationManagerCompatFrom.createNotificationChannel(notificationChannel);
    }

    private final void e(NotificationOptions options, boolean notify) {
        NotificationCompat.Builder colorized;
        NotificationCompat.Builder contentIntent;
        int iC = c(options.getIconName());
        if (iC == 0) {
            iC = c("navigation_empty_icon");
        }
        NotificationCompat.Builder subText = this.builder.setContentTitle(options.getTitle()).setSmallIcon(iC).setContentText(options.getSubtitle()).setSubText(options.getDescription());
        Intrinsics.checkNotNullExpressionValue(subText, "setSubText(...)");
        this.builder = subText;
        if (options.getColor() != null) {
            colorized = this.builder.setColor(options.getColor().intValue()).setColorized(true);
            Intrinsics.checkNotNull(colorized);
        } else {
            colorized = this.builder.setColor(0).setColorized(false);
            Intrinsics.checkNotNull(colorized);
        }
        this.builder = colorized;
        if (options.getOnTapBringToFront()) {
            contentIntent = this.builder.setContentIntent(b());
            Intrinsics.checkNotNull(contentIntent);
        } else {
            contentIntent = this.builder.setContentIntent((PendingIntent) null);
            Intrinsics.checkNotNull(contentIntent);
        }
        this.builder = contentIntent;
        if (notify) {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.context);
            Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
            notificationManagerCompatFrom.notify(this.notificationId, this.builder.build());
        }
    }

    @NotNull
    public final Notification a() {
        d(this.options.getChannelName());
        Notification notificationBuild = this.builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void f(@NotNull NotificationOptions options, boolean isVisible) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (!Intrinsics.areEqual(options.getChannelName(), this.options.getChannelName())) {
            d(options.getChannelName());
        }
        e(options, isVisible);
        this.options = options;
    }
}
