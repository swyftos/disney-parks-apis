package co.ujet.android.app.common;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import co.ujet.android.R;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.style.UjetStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UjetNotificationManager {
    public final int a;
    public Boolean b;
    public final Context c;

    public UjetNotificationManager(Context context) {
        this.c = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getColorPrimary();
        a("ujet_alarm_channel", R.string.ujet_common_support, 4);
    }

    public final PendingIntent a(int i) {
        return PendingIntent.getActivity(this.c, i, new Intent(this.c, (Class<?>) UjetActivity.class), 335544320);
    }

    public final void b(int i) {
        NotificationManager notificationManager = (NotificationManager) this.c.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(i);
        }
    }

    public final void a(String str, int i, int i2) {
        NotificationManager notificationManager = (NotificationManager) this.c.getSystemService("notification");
        if (notificationManager == null) {
            Logger.f("Failed to get notification service", new Object[0]);
            return;
        }
        if (notificationManager.getNotificationChannel(str) != null) {
            Logger.b("Notification channel %s already exists", str);
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel(str, this.c.getString(i), i2);
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(this.a);
        notificationChannel.enableVibration(true);
        notificationChannel.setVibrationPattern(new long[]{500});
        notificationChannel.setSound(RingtoneManager.getDefaultUri(2), new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public final NotificationCompat.Builder a(String str) {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue() ? new NotificationCompat.Builder(this.c, str) : new NotificationCompat.Builder(this.c);
        }
        try {
            this.b = Boolean.TRUE;
            return new NotificationCompat.Builder(this.c, str);
        } catch (NoSuchMethodError unused) {
            Logger.a("Not using v4 support library 26.1.0 or above");
            this.b = Boolean.FALSE;
            return new NotificationCompat.Builder(this.c);
        }
    }

    public final void a(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) this.c.getSystemService("notification");
        if (notificationManager == null) {
            Logger.f("NotificationManager is null", new Object[0]);
            return;
        }
        Logger.b("Display notification for [%d] [%s]", Integer.valueOf(i), str);
        String strC = ApplicationUtil.c(this.c);
        int i2 = this.c.getApplicationInfo().icon;
        if (i2 == 0) {
            i2 = R.drawable.ujet_agent_default;
        }
        notificationManager.notify(i, a("ujet_alarm_channel").setContentTitle(strC).setContentText(str).setVisibility(1).setPriority(2).setContentIntent(a(i)).setSmallIcon(i2).setTicker(str).setAutoCancel(true).setDefaults(1).setVibrate(new long[]{500}).setSound(RingtoneManager.getDefaultUri(2)).build());
        PowerManager powerManager = (PowerManager) this.c.getSystemService("power");
        if (powerManager != null) {
            try {
                powerManager.newWakeLock(128 | 268435456, "ujet:notification_wake").acquire(15000L);
            } catch (IllegalArgumentException e) {
                Logger.c("Unable to create/acquire lock", e);
            }
        }
    }
}
