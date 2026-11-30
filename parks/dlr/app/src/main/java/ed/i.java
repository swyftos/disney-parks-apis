package ed;

import ae.n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationManagerCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld.k0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Led/i;", "", "<init>", "()V", "Landroid/content/Intent;", "remindLaterIntent", "Ljava/lang/Class;", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "", "a", "(Landroid/content/Intent;Ljava/lang/Class;)V", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nRemindLaterHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemindLaterHandler.kt\ncom/adobe/marketing/mobile/notificationbuilder/RemindLaterHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class i {

    @NotNull
    public static final i a = new i();

    private i() {
    }

    @JvmStatic
    public static final void a(@NotNull Intent remindLaterIntent, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws b, IllegalArgumentException {
        Long longOrNull;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(remindLaterIntent, "remindLaterIntent");
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            throw new b("Application context is null, cannot schedule notification for later.");
        }
        Bundle extras = remindLaterIntent.getExtras();
        if (extras == null) {
            throw new b("Intent extras are null, cannot schedule notification for later.");
        }
        String string = extras.getString("adb_rem_ts");
        long jLongValue = (string == null || (longOrNull2 = StringsKt.toLongOrNull(string)) == null) ? 0L : longOrNull2.longValue();
        String string2 = extras.getString("adb_rem_sec");
        long jLongValue2 = (string2 == null || (longOrNull = StringsKt.toLongOrNull(string2)) == null) ? 0L : longOrNull.longValue();
        long jH = jLongValue2 > 0 ? jLongValue2 : jLongValue - n.h();
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        String string3 = extras.getString("adb_tag");
        if (jH <= 0) {
            if (string3 != null) {
                notificationManagerCompatFrom.cancel(string3.hashCode());
            }
            throw new IllegalArgumentException("Remind later timestamp or duration is less than or equal to current timestamp, cannot schedule notification for later.");
        }
        t.e("PushTemplates", "RemindLaterHandler", "Remind later pressed, will reschedule the notification to be displayed " + jH + " seconds from now", new Object[0]);
        if (jLongValue2 > 0) {
            jLongValue = n.h() + jLongValue2;
        }
        long j = jLongValue;
        if (broadcastReceiverClass == null) {
            t.f("PushTemplates", "RemindLaterHandler", "Broadcast receiver class is null, cannot schedule notification for later.", new Object[0]);
            if (string3 != null) {
                notificationManagerCompatFrom.cancel(string3.hashCode());
                return;
            }
            return;
        }
        Intent intent = new Intent("scheduled_notification_broadcast");
        intent.setFlags(536870912);
        intent.putExtras(extras);
        fd.a.a.d(applicationContext, intent, broadcastReceiverClass, j);
        if (string3 != null) {
            notificationManagerCompatFrom.cancel(string3.hashCode());
        }
    }
}
