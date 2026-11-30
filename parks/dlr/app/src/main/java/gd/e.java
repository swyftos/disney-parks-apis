package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lgd/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lid/c;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/c;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    private e() {
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.c pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "LegacyNotificationBuilder", "Building a legacy style push notification.", new Object[0]);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationCompat.Builder number = new NotificationCompat.Builder(context, hd.c.a((NotificationManager) systemService, context, pushTemplate)).setTicker(pushTemplate.getTicker()).setContentTitle(pushTemplate.r()).setContentText(pushTemplate.e()).setNumber(pushTemplate.getBadgeCount());
        Intrinsics.checkNotNullExpressionValue(number, "Builder(context, channel…(pushTemplate.badgeCount)");
        NotificationCompat.Builder visibility = hd.b.f(hd.b.c(number, pushTemplate.getImageUrl(), pushTemplate.r(), pushTemplate.getExpandedBodyText()), context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).setVisibility(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(visibility, "Builder(context, channel…emplate.visibility.value)");
        return hd.b.e(hd.b.d(hd.b.h(hd.b.a(visibility, context, trackerActivityClass, pushTemplate.A(), pushTemplate.getData().getExtras()), context, pushTemplate.getSound()), context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
    }
}
