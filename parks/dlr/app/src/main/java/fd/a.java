package fd;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import ed.e;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJS\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\r\u001a\u00020\f2\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001b\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lfd/a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "actionUri", "actionId", "", "a", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "scheduledIntent", "Ljava/lang/Class;", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "", "triggerAtSeconds", "d", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Class;J)V", "Landroid/app/AlarmManager;", "alarmManager", "", "c", "(Landroid/app/AlarmManager;)Z", "Landroid/app/Activity;", "trackerActivityClass", "actionID", "Led/e;", "actionType", "Landroid/os/Bundle;", "intentExtras", "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Led/e;Landroid/os/Bundle;)Landroid/app/PendingIntent;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPendingIntentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PendingIntentUtils.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/PendingIntentUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    private a() {
    }

    private final void a(Intent intent, String actionUri, String actionId) {
        if (actionUri != null && actionUri.length() != 0) {
            intent.putExtra("actionUri", actionUri);
        }
        if (actionId == null || actionId.length() == 0) {
            return;
        }
        intent.putExtra("actionId", actionId);
    }

    @Nullable
    public final PendingIntent b(@NotNull Context context, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable String actionUri, @Nullable String actionID, @Nullable e actionType, @Nullable Bundle intentExtras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = e.DISMISS == actionType ? new Intent("Notification Dismissed") : new Intent("Notification Clicked");
        if (trackerActivityClass != null) {
            intent.setClass(context.getApplicationContext(), trackerActivityClass);
        }
        intent.setFlags(603979776);
        if (intentExtras != null) {
            intent.putExtras(intentExtras);
        }
        a(intent, actionUri, actionID);
        return PendingIntent.getActivity(context, new Random().nextInt(), intent, 201326592);
    }

    public final boolean c(@Nullable AlarmManager alarmManager) {
        if (Build.VERSION.SDK_INT >= 31) {
            return alarmManager != null ? alarmManager.canScheduleExactAlarms() : false;
        }
        return true;
    }

    public final void d(@NotNull Context context, @NotNull Intent scheduledIntent, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass, long triggerAtSeconds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheduledIntent, "scheduledIntent");
        if (broadcastReceiverClass != null) {
            scheduledIntent.setClass(context, broadcastReceiverClass);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, new Random().nextInt(), scheduledIntent, 167772160);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(\n          …_UPDATE_CURRENT\n        )");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        if (c(alarmManager)) {
            t.e("PushTemplates", "PendingIntentUtils", "Exact alarms are permitted, scheduling an exact alarm for the current notification.", new Object[0]);
            alarmManager.setExactAndAllowWhileIdle(0, triggerAtSeconds * ((long) TextModalViewModel.MAX_IMAGE_WIDTH), broadcast);
        } else {
            t.e("PushTemplates", "PendingIntentUtils", "Exact alarms are not permitted, scheduling an inexact alarm for the current notification.", new Object[0]);
            alarmManager.setAndAllowWhileIdle(0, triggerAtSeconds * ((long) TextModalViewModel.MAX_IMAGE_WIDTH), broadcast);
        }
    }
}
