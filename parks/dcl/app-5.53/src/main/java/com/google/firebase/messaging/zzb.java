package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.Bus;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class zzb {
    private static final AtomicInteger zza = new AtomicInteger((int) SystemClock.elapsedRealtime());

    @TargetApi(26)
    private static boolean zza(Resources resources, int i) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    static zza zza(Context context, zzt zztVar) {
        Uri defaultUri;
        Intent intent;
        PendingIntent activity;
        Bundle bundleZza = zza(context.getPackageManager(), context.getPackageName());
        String packageName = context.getPackageName();
        String strZzb = zzb(context, zztVar.zza("gcm.n.android_channel_id"), bundleZza);
        Resources resources = context.getResources();
        PackageManager packageManager = context.getPackageManager();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, strZzb);
        String strZza = zztVar.zza(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strZza)) {
            builder.setContentTitle(strZza);
        }
        String strZza2 = zztVar.zza(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strZza2)) {
            builder.setContentText(strZza2);
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(strZza2));
        }
        builder.setSmallIcon(zza(packageManager, resources, packageName, zztVar.zza("gcm.n.icon"), bundleZza));
        String strZzb2 = zztVar.zzb();
        Integer num = null;
        if (TextUtils.isEmpty(strZzb2)) {
            defaultUri = null;
        } else if (Bus.DEFAULT_IDENTIFIER.equals(strZzb2) || resources.getIdentifier(strZzb2, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 24 + String.valueOf(strZzb2).length());
            sb.append("android.resource://");
            sb.append(packageName);
            sb.append("/raw/");
            sb.append(strZzb2);
            defaultUri = Uri.parse(sb.toString());
        }
        if (defaultUri != null) {
            builder.setSound(defaultUri);
        }
        String strZza3 = zztVar.zza("gcm.n.click_action");
        if (TextUtils.isEmpty(strZza3)) {
            Uri uriZza = zztVar.zza();
            if (uriZza != null) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setPackage(packageName);
                intent.setData(uriZza);
            } else {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    LogInstrumentation.w("FirebaseMessaging", "No activity found to launch app");
                }
                intent = launchIntentForPackage;
            }
        } else {
            intent = new Intent(strZza3);
            intent.setPackage(packageName);
            intent.setFlags(268435456);
        }
        if (intent == null) {
            activity = null;
        } else {
            intent.addFlags(67108864);
            intent.putExtras(zztVar.zze());
            activity = PendingIntent.getActivity(context, zza.incrementAndGet(), intent, 1073741824);
            if (zztVar.zzb("google.c.a.e")) {
                activity = zza(context, new Intent("com.google.firebase.messaging.NOTIFICATION_OPEN").putExtras(zztVar.zzf()).putExtra("pending_intent", activity));
            }
        }
        builder.setContentIntent(activity);
        PendingIntent pendingIntentZza = !zztVar.zzb("google.c.a.e") ? null : zza(context, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(zztVar.zzf()));
        if (pendingIntentZza != null) {
            builder.setDeleteIntent(pendingIntentZza);
        }
        Integer numZza = zza(context, zztVar.zza("gcm.n.color"), bundleZza);
        if (numZza != null) {
            builder.setColor(numZza.intValue());
        }
        builder.setAutoCancel(!zztVar.zzb("gcm.n.sticky"));
        builder.setLocalOnly(zztVar.zzb("gcm.n.local_only"));
        String strZza4 = zztVar.zza("gcm.n.ticker");
        if (strZza4 != null) {
            builder.setTicker(strZza4);
        }
        Integer numZzc = zztVar.zzc("gcm.n.notification_priority");
        if (numZzc == null) {
            numZzc = null;
        } else if (numZzc.intValue() < -2 || numZzc.intValue() > 2) {
            String strValueOf = String.valueOf(numZzc);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 72);
            sb2.append("notificationPriority is invalid ");
            sb2.append(strValueOf);
            sb2.append(". Skipping setting notificationPriority.");
            LogInstrumentation.w("FirebaseMessaging", sb2.toString());
            numZzc = null;
        }
        if (numZzc != null) {
            builder.setPriority(numZzc.intValue());
        }
        Integer numZzc2 = zztVar.zzc("gcm.n.visibility");
        if (numZzc2 == null) {
            numZzc2 = null;
        } else if (numZzc2.intValue() < -1 || numZzc2.intValue() > 1) {
            String strValueOf2 = String.valueOf(numZzc2);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 53);
            sb3.append("visibility is invalid: ");
            sb3.append(strValueOf2);
            sb3.append(". Skipping setting visibility.");
            LogInstrumentation.w("NotificationParams", sb3.toString());
            numZzc2 = null;
        }
        if (numZzc2 != null) {
            builder.setVisibility(numZzc2.intValue());
        }
        Integer numZzc3 = zztVar.zzc("gcm.n.notification_count");
        if (numZzc3 != null) {
            if (numZzc3.intValue() < 0) {
                String strValueOf3 = String.valueOf(numZzc3);
                StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 67);
                sb4.append("notificationCount is invalid: ");
                sb4.append(strValueOf3);
                sb4.append(". Skipping setting notificationCount.");
                LogInstrumentation.w("FirebaseMessaging", sb4.toString());
            } else {
                num = numZzc3;
            }
        }
        if (num != null) {
            builder.setNumber(num.intValue());
        }
        Long lZzd = zztVar.zzd("gcm.n.event_time");
        if (lZzd != null) {
            builder.setShowWhen(true);
            builder.setWhen(lZzd.longValue());
        }
        long[] jArrZzc = zztVar.zzc();
        if (jArrZzc != null) {
            builder.setVibrate(jArrZzc);
        }
        int[] iArrZzd = zztVar.zzd();
        if (iArrZzd != null) {
            builder.setLights(iArrZzd[0], iArrZzd[1], iArrZzd[2]);
        }
        boolean zZzb = zztVar.zzb("gcm.n.default_sound");
        ?? r9 = zZzb;
        if (zztVar.zzb("gcm.n.default_vibrate_timings")) {
            r9 = (zZzb ? 1 : 0) | 2;
        }
        int i = r9;
        if (zztVar.zzb("gcm.n.default_light_settings")) {
            i = (r9 == true ? 1 : 0) | 4;
        }
        builder.setDefaults(i);
        String strZza5 = zztVar.zza("gcm.n.tag");
        if (TextUtils.isEmpty(strZza5)) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            StringBuilder sb5 = new StringBuilder(37);
            sb5.append("FCM-Notification:");
            sb5.append(jUptimeMillis);
            strZza5 = sb5.toString();
        }
        return new zza(builder, strZza5, 0);
    }

    private static int zza(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && zza(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && zza(resources, identifier2)) {
                return identifier2;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 61);
            sb.append("Icon resource ");
            sb.append(str2);
            sb.append(" not found. Notification will use default icon.");
            LogInstrumentation.w("FirebaseMessaging", sb.toString());
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i == 0 || !zza(resources, i)) {
            try {
                i = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e) {
                String strValueOf = String.valueOf(e);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35);
                sb2.append("Couldn't get own application info: ");
                sb2.append(strValueOf);
                LogInstrumentation.w("FirebaseMessaging", sb2.toString());
            }
        }
        return (i == 0 || !zza(resources, i)) ? R.drawable.sym_def_app_icon : i;
    }

    private static Integer zza(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56);
                sb.append("Color is invalid: ");
                sb.append(str);
                sb.append(". Notification will use default color.");
                LogInstrumentation.w("FirebaseMessaging", sb.toString());
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i == 0) {
            return null;
        }
        try {
            return Integer.valueOf(ContextCompat.getColor(context, i));
        } catch (Resources.NotFoundException unused2) {
            LogInstrumentation.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    private static Bundle zza(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
            sb.append("Couldn't get own application info: ");
            sb.append(strValueOf);
            LogInstrumentation.w("FirebaseMessaging", sb.toString());
        }
        return Bundle.EMPTY;
    }

    @TargetApi(26)
    private static String zzb(Context context, String str, Bundle bundle) {
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 122);
                sb.append("Notification Channel requested (");
                sb.append(str);
                sb.append(") has not been created by the app. Manifest configuration, or default, value will be used.");
                LogInstrumentation.w("FirebaseMessaging", sb.toString());
            }
            String string = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (!TextUtils.isEmpty(string)) {
                if (notificationManager.getNotificationChannel(string) != null) {
                    return string;
                }
                LogInstrumentation.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            } else {
                LogInstrumentation.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", context.getString(context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName())), 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static PendingIntent zza(Context context, Intent intent) {
        return PendingIntent.getBroadcast(context, zza.incrementAndGet(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), 1073741824);
    }
}
