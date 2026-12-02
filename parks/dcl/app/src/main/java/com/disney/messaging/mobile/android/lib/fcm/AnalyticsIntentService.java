package com.disney.messaging.mobile.android.lib.fcm;

import android.app.IntentService;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AnalyticsIntentService extends IntentService {
    public AnalyticsIntentService() {
        super("AnalyticsIntentService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Bundle extras = intent.getExtras();
        triggerNextBroadcast(extras.getInt("com.disney.messaging.mobile.android.lib.extra.BROADCAST_ID", 0), extras);
    }

    private void triggerNextBroadcast(int i, Bundle bundle) {
        Intent intent = new Intent("com.disney.messaging.mobile.android.lib.gcm.NOTIFICATION_CLICKED");
        intent.putExtras(bundle);
        intent.putExtra("com.disney.messaging.mobile.android.lib.extra.BROADCAST_ID", i);
        sendBroadcast(intent);
    }
}
