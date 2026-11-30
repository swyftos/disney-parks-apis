package com.disney.messaging.mobile.android.lib.fcm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.disney.messaging.mobile.android.lib.util.UmLog;

/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsBroadcastReceiver extends WakefulBroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        UmLog.status("Broadcast Received", new Object[0]);
        WakefulBroadcastReceiver.startWakefulService(context, intent.setComponent(new ComponentName(context.getPackageName(), AnalyticsIntentService.class.getName())));
    }
}
