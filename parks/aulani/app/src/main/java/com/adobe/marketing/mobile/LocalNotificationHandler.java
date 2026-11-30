package com.adobe.marketing.mobile;

import android.R;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import java.security.SecureRandom;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LocalNotificationHandler extends BroadcastReceiver {
    private static final int DEFAULT_ICON_RESOURCE_ID = -1;
    private static final String LOG_TAG = "Campaign";
    private static final String NOTIFICATION_CHANNEL_DESCRIPTION = "Adobe Experience Platform SDK Notifications";
    private static final String NOTIFICATION_CHANNEL_ID = "ADOBE_EXPERIENCE_PLATFORM_SDK";
    private static final String NOTIFICATION_CHANNEL_NAME = "ADOBE_EXPERIENCE_PLATFORM_SDK";
    private static final String NOTIFICATION_CONTENT_KEY = "NOTIFICATION_CONTENT";
    private static final String NOTIFICATION_DEEPLINK_KEY = "NOTIFICATION_DEEPLINK";
    private static final String NOTIFICATION_IDENTIFIER_KEY = "NOTIFICATION_IDENTIFIER";
    private static final String NOTIFICATION_REQUEST_CODE_KEY = "NOTIFICATION_REQUEST_CODE";
    private static final int NOTIFICATION_SENDER_CODE = 750183;
    private static final String NOTIFICATION_SENDER_CODE_KEY = "NOTIFICATION_SENDER_CODE";
    private static final String NOTIFICATION_SOUND_KEY = "NOTIFICATION_SOUND";
    private static final String NOTIFICATION_TITLE = "NOTIFICATION_TITLE";
    private static final String NOTIFICATION_USER_INFO_KEY = "NOTIFICATION_USER_INFO";
    private static final String SELF_TAG = "LocalNotificationHandler";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intent intent2;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            Log.debug(LOG_TAG, SELF_TAG, "Failed to load extras from local notification intent", new Object[0]);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String string = extras.getString(NOTIFICATION_CONTENT_KEY);
        extras.getInt(NOTIFICATION_REQUEST_CODE_KEY);
        int i = extras.getInt(NOTIFICATION_SENDER_CODE_KEY);
        String string2 = extras.getString(NOTIFICATION_IDENTIFIER_KEY);
        String string3 = extras.getString(NOTIFICATION_DEEPLINK_KEY);
        extras.getString(NOTIFICATION_SOUND_KEY);
        HashMap map = (HashMap) extras.getSerializable(NOTIFICATION_USER_INFO_KEY);
        String string4 = extras.getString(NOTIFICATION_TITLE);
        if (i != NOTIFICATION_SENDER_CODE) {
            Log.trace(LOG_TAG, SELF_TAG, "Request code does not match", new Object[0]);
            return;
        }
        if (string == null) {
            Log.debug(LOG_TAG, SELF_TAG, "%s (local notification message)", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (string3 != null && !string3.isEmpty()) {
            intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(string3));
        } else {
            intent2 = currentActivity != null ? currentActivity.getIntent() : intent;
        }
        intent2.setFlags(603979776);
        intent2.putExtra(NOTIFICATION_IDENTIFIER_KEY, string2);
        intent2.putExtra(NOTIFICATION_USER_INFO_KEY, map);
        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
        try {
            PendingIntent activity = PendingIntent.getActivity(applicationContext, i, intent2, 201326592);
            if (activity == null) {
                Log.debug(LOG_TAG, SELF_TAG, "Failed to retrieve sender from broadcast, unable to post notification", new Object[0]);
                return;
            }
            String applicationName = ServiceProvider.getInstance().getDeviceInfoService().getApplicationName();
            if (notificationManager.getNotificationChannel("ADOBE_EXPERIENCE_PLATFORM_SDK") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("ADOBE_EXPERIENCE_PLATFORM_SDK", "ADOBE_EXPERIENCE_PLATFORM_SDK", 4);
                notificationChannel.setDescription(NOTIFICATION_CHANNEL_DESCRIPTION);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context, "ADOBE_EXPERIENCE_PLATFORM_SDK").setStyle(new NotificationCompat.BigTextStyle()).setSound(RingtoneManager.getDefaultUri(2)).setPriority(1).setStyle(new NotificationCompat.BigTextStyle()).setSmallIcon(getSmallIcon());
            Bitmap largeIcon = getLargeIcon(context);
            if (largeIcon != null) {
                smallIcon.setLargeIcon(largeIcon);
            }
            if (!StringUtils.isNullOrEmpty(string4)) {
                smallIcon.setContentTitle(string4);
            } else {
                smallIcon.setContentTitle(applicationName);
            }
            smallIcon.setContentText(string);
            smallIcon.setContentIntent(activity);
            Intent intent3 = new Intent(applicationContext, (Class<?>) NotificationDismissalHandler.class);
            intent3.putExtra(NOTIFICATION_USER_INFO_KEY, map);
            smallIcon.setDeleteIntent(PendingIntent.getBroadcast(applicationContext, i, intent3, 201326592));
            smallIcon.setAutoCancel(true);
            notificationManager.notify(new SecureRandom().nextInt(), smallIcon.build());
        } catch (Exception e) {
            Log.warning(LOG_TAG, SELF_TAG, "unexpected error posting notification (%s)", e);
        }
    }

    private int getSmallIcon() {
        return MobileCore.getSmallIconResourceID() != -1 ? MobileCore.getSmallIconResourceID() : R.drawable.sym_def_app_icon;
    }

    private Bitmap getLargeIcon(Context context) {
        Drawable applicationIcon;
        if (context == null) {
            return null;
        }
        int largeIconResourceID = MobileCore.getLargeIconResourceID();
        if (largeIconResourceID != -1) {
            applicationIcon = ContextCompat.getDrawable(context, largeIconResourceID);
        } else {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            applicationIcon = (applicationInfo == null || context.getPackageManager() == null) ? null : context.getPackageManager().getApplicationIcon(applicationInfo);
        }
        if (applicationIcon == null) {
            return null;
        }
        if (applicationIcon instanceof BitmapDrawable) {
            return ((BitmapDrawable) applicationIcon).getBitmap();
        }
        return getBitmapFromDrawable(applicationIcon);
    }

    private Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
