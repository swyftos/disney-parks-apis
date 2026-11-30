package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class AlarmManagerCompat {

    static class Api31Impl {
        private Api31Impl() {
        }

        static boolean canScheduleExactAlarms(AlarmManager alarmManager) {
            return alarmManager.canScheduleExactAlarms();
        }
    }

    private AlarmManagerCompat() {
    }

    public static boolean canScheduleExactAlarms(AlarmManager alarmManager) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.canScheduleExactAlarms(alarmManager);
        }
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public static void setAlarmClock(AlarmManager alarmManager, long j6, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j6, pendingIntent), pendingIntent2);
    }

    public static void setAndAllowWhileIdle(AlarmManager alarmManager, int i6, long j6, PendingIntent pendingIntent) {
        alarmManager.setAndAllowWhileIdle(i6, j6, pendingIntent);
    }

    @Deprecated
    public static void setExact(AlarmManager alarmManager, int i6, long j6, PendingIntent pendingIntent) {
        alarmManager.setExact(i6, j6, pendingIntent);
    }

    public static void setExactAndAllowWhileIdle(AlarmManager alarmManager, int i6, long j6, PendingIntent pendingIntent) {
        alarmManager.setExactAndAllowWhileIdle(i6, j6, pendingIntent);
    }
}
