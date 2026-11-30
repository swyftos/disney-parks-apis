package gd;

import ae.n;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001c2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001f\u0018\u00010\u001c¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lgd/j;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isExpired", "Lkotlin/Pair;", "Landroid/widget/RemoteViews;", "c", "(Landroid/content/Context;Z)Lkotlin/Pair;", "smallLayout", "expandedLayout", "", "remainingTime", "", "timerColor", "", "e", "(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;JLjava/lang/String;)V", "Lid/j;", "template", "Landroid/content/Intent;", "b", "(Lid/j;)Landroid/content/Intent;", "d", "(Landroid/content/Context;)Z", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/j;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nTimerNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerNotificationBuilder.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/builders/TimerNotificationBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class j {

    @NotNull
    public static final j a = new j();

    private j() {
    }

    private final Intent b(id.j template) {
        Intent intentB = a.a.b("timer_expired", template);
        intentB.removeExtra("adb_tmr_dur");
        intentB.removeExtra("adb_tmr_end");
        return intentB;
    }

    private final Pair<RemoteViews, RemoteViews> c(Context context, boolean isExpired) {
        String packageName = context.getPackageName();
        return TuplesKt.to(new RemoteViews(packageName, isExpired ? ed.h.push_template_collapsed : ed.h.push_template_timer_collapsed), new RemoteViews(packageName, isExpired ? ed.h.push_template_expanded : ed.h.push_template_timer_expanded));
    }

    private final boolean d(Context context) {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        Object systemService = context.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        return ((AlarmManager) systemService).canScheduleExactAlarms();
    }

    private final void e(RemoteViews smallLayout, RemoteViews expandedLayout, long remainingTime, String timerColor) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + (remainingTime * ((long) TextModalViewModel.MAX_IMAGE_WIDTH));
        smallLayout.setChronometer(ed.g.timer_text, jElapsedRealtime, null, true);
        expandedLayout.setChronometer(ed.g.timer_text, jElapsedRealtime, null, true);
        hd.d.i(smallLayout, timerColor, ed.g.timer_text);
        hd.d.i(expandedLayout, timerColor, ed.g.timer_text);
        smallLayout.setChronometerCountDown(ed.g.timer_text, true);
        expandedLayout.setChronometerCountDown(ed.g.timer_text, true);
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.j template, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        StatusBarNotification statusBarNotification;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        if (!d(context)) {
            throw new ed.b("Exact alarms are not allowed on this device. Ignoring to build Timer template push notifications.");
        }
        t.e("PushTemplates", "TimerNotificationBuilder", "Building a timer template push notification.", new Object[0]);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        String strA = hd.c.a(notificationManager, context, template);
        boolean zD = template.D();
        Pair<RemoteViews, RemoteViews> pairC = c(context, zD);
        RemoteViews remoteViews = (RemoteViews) pairC.component1();
        RemoteViews remoteViews2 = (RemoteViews) pairC.component2();
        NotificationCompat.Builder builderA = a.a.a(context, template, strA, trackerActivityClass, remoteViews, remoteViews2, ed.g.basic_expanded_layout);
        remoteViews.setTextViewText(ed.g.notification_title, template.getTimerContent().getTitle());
        remoteViews.setTextViewText(ed.g.notification_body, template.getTimerContent().getBody());
        remoteViews2.setTextViewText(ed.g.notification_title, template.getTimerContent().getTitle());
        remoteViews2.setTextViewText(ed.g.notification_body_expanded, template.getTimerContent().getExpandedBody());
        hd.d.h(remoteViews2, template.getTimerContent().getImageUrl(), ed.g.expanded_template_image);
        if (!zD) {
            long expiryTime = template.getExpiryTime() - n.h();
            e(remoteViews, remoteViews2, expiryTime, template.getTimerColor());
            Intent intentB = b(template);
            if (broadcastReceiverClass != null) {
                intentB.setClass(context, broadcastReceiverClass);
            }
            fd.a.a.d(context, intentB, broadcastReceiverClass, n.h() + expiryTime);
            return builderA;
        }
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        Intrinsics.checkNotNullExpressionValue(activeNotifications, "notificationManager.activeNotifications");
        int length = activeNotifications.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                statusBarNotification = null;
                break;
            }
            statusBarNotification = activeNotifications[i];
            String tag = template.getTag();
            if (tag != null && statusBarNotification.getId() == tag.hashCode()) {
                break;
            }
            i++;
        }
        if (statusBarNotification != null) {
            return builderA;
        }
        t.a("PushTemplates", "TimerNotificationBuilder", "Notification with tag '" + template.getTag() + "' is not present in the system tray. The timer notification has already been dismissed. The expired view will not be displayed.", new Object[0]);
        throw new ed.b("Timer Notification cancelled. Expired view will not be displayed.");
    }
}
