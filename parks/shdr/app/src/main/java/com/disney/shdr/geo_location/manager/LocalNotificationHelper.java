package com.disney.shdr.geo_location.manager;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.disney.shdr.geo_location.R;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LocalNotificationHelper {
    private static LocalNotificationHelper instance = null;
    private static boolean isCreateChannel = false;
    public static boolean isEnabled = false;
    private static int notificationId = 1001;

    private LocalNotificationHelper() {
    }

    public static Notification buildLocalGeofencingNotification(Context context, String str, String str2, int i) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        PushAutoTrackHelper.hookIntentGetActivity(context, 0, intent, 67108864);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 67108864);
        PushAutoTrackHelper.hookPendingIntentGetActivity(activity, context, 0, intent, 67108864);
        String packageName = context.getPackageName();
        if (!isCreateChannel) {
            NotificationChannel notificationChannel = new NotificationChannel(packageName, "geofence", 3);
            notificationChannel.enableLights(false);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.setShowBadge(true);
            ((NotificationManager) context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME)).createNotificationChannel(notificationChannel);
            isCreateChannel = true;
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, packageName);
        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
        if (!TextUtils.isEmpty(str)) {
            builder.setContentTitle(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            builder.setContentText(str2);
        }
        if (i > 0) {
            builder.setSmallIcon(i);
        } else {
            builder.setSmallIcon(R.drawable.ic_launcher);
        }
        builder.setWhen(System.currentTimeMillis()).setShowWhen(true).setContentIntent(activity).setPriority(2).setStyle(bigTextStyle.bigText(str2));
        return builder.build();
    }

    public static LocalNotificationHelper getInstance() {
        if (instance == null) {
            instance = new LocalNotificationHelper();
        }
        return instance;
    }

    public void sendLocalNotification(Context context, String str, String str2) {
        if (isEnabled) {
            Notification notificationBuildLocalGeofencingNotification = buildLocalGeofencingNotification(context, str, str2, R.drawable.ic_launcher);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
            int i = notificationId;
            notificationManager.notify(i, notificationBuildLocalGeofencingNotification);
            PushAutoTrackHelper.onNotify(notificationManager, i, notificationBuildLocalGeofencingNotification);
            notificationId++;
        }
    }

    public void sendLocalNotification(Context context, String str, String str2, int i) {
        if (isEnabled) {
            Notification notificationBuildLocalGeofencingNotification = buildLocalGeofencingNotification(context, str, str2, i);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
            int i2 = notificationId;
            notificationManager.notify(i2, notificationBuildLocalGeofencingNotification);
            PushAutoTrackHelper.onNotify(notificationManager, i2, notificationBuildLocalGeofencingNotification);
            notificationId++;
        }
    }
}
