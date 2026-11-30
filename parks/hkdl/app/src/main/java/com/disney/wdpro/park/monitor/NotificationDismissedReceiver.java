package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.content.Intent;
import cl0.e;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class NotificationDismissedReceiver extends e {

    @Inject
    ko.a adobeNotificationTrackingHelper;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        this.adobeNotificationTrackingHelper.g(intent);
    }
}
