package com.disney.cruise.disneycruise.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.model.ActivityReminder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RemindersNotificationHelper {
    public static void notify(Context context, ActivityReminder activityReminder) {
        String string;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (activityReminder.isSafetyDrill() || activityReminder.getLocation().isEmpty()) {
            string = context.getString(R$string.notification_body_no_venue, activityReminder.getName(), activityReminder.getStartTime());
        } else {
            string = context.getString(R$string.notification_body, activityReminder.getName(), activityReminder.getStartTime(), activityReminder.getLocation());
        }
        NotificationChannel notificationChannel = new NotificationChannel("activity_reminders_channel", "DCL Activity Reminders", 4);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationManager.createNotificationChannel(notificationChannel);
        Intent intent = new Intent(context, (Class<?>) DclFoundationParentActivity.class);
        intent.putExtra("plan_to_focus", activityReminder.getPlan());
        notificationManager.notify(activityReminder.getId(), new NotificationCompat.Builder(context, "activity_reminders_channel").setDefaults(-1).setContentIntent(PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent, 1140850688)).setAutoCancel(true).setSmallIcon(R$drawable.ic_dcl_notification_white).setContentTitle(context.getString(R$string.app_name)).setContentText(string).setStyle(new NotificationCompat.BigTextStyle().bigText(string)).setPriority(1).build());
    }

    public static void clearReminderNotifications(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }
}
