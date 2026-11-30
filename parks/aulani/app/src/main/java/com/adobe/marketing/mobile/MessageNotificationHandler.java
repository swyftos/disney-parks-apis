package com.adobe.marketing.mobile;

import android.R;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MessageNotificationHandler extends BroadcastReceiver {
    private static final String NOTIFICATION_CHANNEL_DESCRIPTION = "Adobe Experience Platform SDK Notifications";
    private static final String NOTIFICATION_CHANNEL_ID = "ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES";
    private static final String NOTIFICATION_CHANNEL_NAME = "ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Activity currentActivity;
        Intent intent2;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            LegacyStaticMethods.logDebugFormat("Messages - unable to load extras from local notification intent", new Object[0]);
            return;
        }
        try {
            String string = extras.getString("alarm_message");
            int i = extras.getInt("adbMessageCode");
            int i2 = extras.getInt("requestCode");
            String string2 = extras.getString("NOTIFICATION_IDENTIFIER");
            String string3 = extras.getString("adb_deeplink");
            String string4 = extras.getString("userData");
            if (i != LegacyMessages.MESSAGE_LOCAL_IDENTIFIER.intValue()) {
                return;
            }
            if (string == null) {
                LegacyStaticMethods.logDebugFormat("Messages - local notification message was empty ", new Object[0]);
                return;
            }
            try {
                Activity currentActivity2 = LegacyStaticMethods.getCurrentActivity();
                try {
                    Context sharedContext = LegacyStaticMethods.getSharedContext();
                    try {
                        currentActivity = LegacyStaticMethods.getCurrentActivity();
                    } catch (LegacyStaticMethods.NullActivityException unused) {
                        LegacyStaticMethods.logErrorFormat("Messages - unable to find activity for your notification, using default", new Object[0]);
                        currentActivity = null;
                    }
                    if (string3 != null && !string3.isEmpty()) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(Uri.parse(string3));
                        intent2 = intent3;
                    } else {
                        intent2 = currentActivity != null ? currentActivity.getIntent() : intent;
                    }
                    intent2.setFlags(603979776);
                    intent2.putExtra("NOTIFICATION_IDENTIFIER", string2);
                    intent2.putExtra("userData", string4);
                    try {
                        NotificationManager notificationManager = (NotificationManager) currentActivity2.getSystemService("notification");
                        Field field = PendingIntent.class.getField("FLAG_IMMUTABLE");
                        field.setAccessible(true);
                        PendingIntent activity = PendingIntent.getActivity(sharedContext, i2, intent2, ((Integer) field.get(null)).intValue() | 134217728);
                        if (activity == null) {
                            LegacyStaticMethods.logDebugFormat("Messages - could not retrieve sender from broadcast, unable to post notification", new Object[0]);
                            return;
                        }
                        ClassLoader classLoader = BroadcastReceiver.class.getClassLoader();
                        Class<?> clsLoadClass = classLoader.loadClass("android.app.Notification$Builder");
                        Class<?> clsLoadClass2 = classLoader.loadClass("android.app.NotificationChannel");
                        Constructor<?> constructor = clsLoadClass2.getConstructor(String.class, CharSequence.class, Integer.TYPE);
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance("ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES", "ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES", 4);
                        clsLoadClass2.getMethod("setDescription", String.class).invoke(objNewInstance, NOTIFICATION_CHANNEL_DESCRIPTION);
                        notificationManager.createNotificationChannel((NotificationChannel) objNewInstance);
                        Constructor<?> constructor2 = clsLoadClass.getConstructor(Context.class, "ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES".getClass());
                        constructor2.setAccessible(true);
                        Object objNewInstance2 = constructor2.newInstance(context.getApplicationContext(), "ADOBE_EXPERIENCE_PLATFORM_MOBILE_SERVICES");
                        clsLoadClass.getDeclaredMethod("setSmallIcon", Integer.TYPE).invoke(objNewInstance2, Integer.valueOf(getSmallIcon()));
                        Bitmap largeIcon = getLargeIcon();
                        if (largeIcon != null) {
                            clsLoadClass.getDeclaredMethod("setLargeIcon", Bitmap.class).invoke(objNewInstance2, largeIcon);
                        }
                        clsLoadClass.getDeclaredMethod("setContentTitle", CharSequence.class).invoke(objNewInstance2, getAppName());
                        clsLoadClass.getDeclaredMethod("setContentText", CharSequence.class).invoke(objNewInstance2, string);
                        clsLoadClass.getDeclaredMethod("setContentIntent", PendingIntent.class).invoke(objNewInstance2, activity);
                        clsLoadClass.getDeclaredMethod("setAutoCancel", Boolean.TYPE).invoke(objNewInstance2, true);
                        Object objInvoke = clsLoadClass.getDeclaredMethod("build", new Class[0]).invoke(objNewInstance2, new Object[0]);
                        if (objInvoke == null) {
                            return;
                        }
                        notificationManager.notify(new SecureRandom().nextInt(), (Notification) objInvoke);
                    } catch (LegacyStaticMethods.NullContextException e) {
                        LegacyStaticMethods.logErrorFormat("Messages - error posting notification (%s)", e.getMessage());
                    } catch (ClassNotFoundException e2) {
                        LegacyStaticMethods.logErrorFormat("Messages - error posting notification, class not found (%s)", e2.getMessage());
                    } catch (NoSuchMethodException e3) {
                        LegacyStaticMethods.logErrorFormat("Messages - error posting notification, method not found (%s)", e3.getMessage());
                    } catch (Exception e4) {
                        LegacyStaticMethods.logErrorFormat("Messages - unexpected error posting notification (%s)", e4.getMessage());
                    }
                } catch (LegacyStaticMethods.NullContextException e5) {
                    LegacyStaticMethods.logErrorFormat(e5.getMessage(), new Object[0]);
                }
            } catch (LegacyStaticMethods.NullActivityException e6) {
                LegacyStaticMethods.logErrorFormat(e6.getMessage(), new Object[0]);
            }
        } catch (Exception e7) {
            LegacyStaticMethods.logDebugFormat("Messages - unable to load message from local notification (%s)", e7.getMessage());
        }
    }

    private String getAppName() {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = LegacyStaticMethods.getSharedContext().getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(LegacyStaticMethods.getSharedContext().getPackageName(), 0)) == null || packageManager.getApplicationLabel(applicationInfo) == null) {
                return "";
            }
            return (String) packageManager.getApplicationLabel(applicationInfo);
        } catch (PackageManager.NameNotFoundException e) {
            LegacyStaticMethods.logDebugFormat("Messages - unable to retrieve app name for local notification (%s)", e.getMessage());
        } catch (LegacyStaticMethods.NullContextException e2) {
            LegacyStaticMethods.logDebugFormat("Messages - unable to get app name (%s)", e2.getMessage());
        }
        return "";
    }

    private int getSmallIcon() {
        return MobileServicesPlatform.getSmallIconResourceID() != -1 ? MobileServicesPlatform.getSmallIconResourceID() : R.drawable.sym_def_app_icon;
    }

    private Bitmap getLargeIcon() throws IllegalAccessException, LegacyStaticMethods.NullContextException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Drawable applicationIcon;
        PackageManager packageManager;
        int largeIconResourceID = MobileServicesPlatform.getLargeIconResourceID();
        if (largeIconResourceID != -1) {
            Context sharedContext = LegacyStaticMethods.getSharedContext();
            applicationIcon = (Drawable) Resources.class.getDeclaredMethod("getDrawable", Integer.TYPE, Resources.Theme.class).invoke(sharedContext.getResources(), Integer.valueOf(largeIconResourceID), sharedContext.getTheme());
        } else {
            ApplicationInfo applicationInfo = LegacyStaticMethods.getSharedContext().getApplicationInfo();
            applicationIcon = (applicationInfo == null || (packageManager = LegacyStaticMethods.getSharedContext().getPackageManager()) == null) ? null : packageManager.getApplicationIcon(applicationInfo);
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
