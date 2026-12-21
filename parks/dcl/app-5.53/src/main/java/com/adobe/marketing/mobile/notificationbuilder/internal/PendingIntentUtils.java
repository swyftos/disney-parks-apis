package com.adobe.marketing.mobile.notificationbuilder.internal;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PendingIntentUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002JQ\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0002\b\u0017J\u0017\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0002\b\u001cJ7\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\b2\u0010\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020 \u0018\u00010\u00102\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/PendingIntentUtils;", "", "()V", "SELF_TAG", "", "addActionDetailsToIntent", "", "intent", "Landroid/content/Intent;", PushTemplateConstants.TrackingKeys.ACTION_URI, PushTemplateConstants.TrackingKeys.ACTION_ID, "createPendingIntentForTrackerActivity", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "actionID", "actionType", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "intentExtras", "Landroid/os/Bundle;", "createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease", "isExactAlarmsAllowed", "", "alarmManager", "Landroid/app/AlarmManager;", "isExactAlarmsAllowed$notificationbuilder_phoneRelease", "scheduleNotification", "scheduledIntent", "broadcastReceiverClass", "Landroid/content/BroadcastReceiver;", "triggerAtSeconds", "", "scheduleNotification$notificationbuilder_phoneRelease", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPendingIntentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PendingIntentUtils.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/PendingIntentUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class PendingIntentUtils {
    public static final PendingIntentUtils INSTANCE = new PendingIntentUtils();
    private static final String SELF_TAG = "PendingIntentUtils";

    private PendingIntentUtils() {
    }

    public final void scheduleNotification$notificationbuilder_phoneRelease(Context context, Intent scheduledIntent, Class<? extends BroadcastReceiver> broadcastReceiverClass, long triggerAtSeconds) {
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
        if (isExactAlarmsAllowed$notificationbuilder_phoneRelease(alarmManager)) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Exact alarms are permitted, scheduling an exact alarm for the current notification.", new Object[0]);
            alarmManager.setExactAndAllowWhileIdle(0, triggerAtSeconds * ((long) 1000), broadcast);
        } else {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Exact alarms are not permitted, scheduling an inexact alarm for the current notification.", new Object[0]);
            alarmManager.setAndAllowWhileIdle(0, triggerAtSeconds * ((long) 1000), broadcast);
        }
    }

    public final boolean isExactAlarmsAllowed$notificationbuilder_phoneRelease(AlarmManager alarmManager) {
        return alarmManager != null ? alarmManager.canScheduleExactAlarms() : false;
    }

    public final PendingIntent createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(Context context, Class<? extends Activity> trackerActivityClass, String actionUri, String actionID, PushTemplateConstants.ActionType actionType, Bundle intentExtras) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        if (PushTemplateConstants.ActionType.DISMISS == actionType) {
            intent = new Intent(PushTemplateConstants.NotificationAction.DISMISSED);
        } else {
            intent = new Intent(PushTemplateConstants.NotificationAction.CLICKED);
        }
        if (trackerActivityClass != null) {
            intent.setClass(context.getApplicationContext(), trackerActivityClass);
        }
        intent.setFlags(603979776);
        if (intentExtras != null) {
            intent.putExtras(intentExtras);
        }
        addActionDetailsToIntent(intent, actionUri, actionID);
        return PendingIntent.getActivity(context, new Random().nextInt(), intent, 201326592);
    }

    private final void addActionDetailsToIntent(Intent intent, String actionUri, String actionId) {
        if (actionUri != null && actionUri.length() != 0) {
            intent.putExtra(PushTemplateConstants.TrackingKeys.ACTION_URI, actionUri);
        }
        if (actionId == null || actionId.length() == 0) {
            return;
        }
        intent.putExtra(PushTemplateConstants.TrackingKeys.ACTION_ID, actionId);
    }
}
