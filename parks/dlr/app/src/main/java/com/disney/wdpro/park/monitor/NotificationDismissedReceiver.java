package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.content.Intent;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class NotificationDismissedReceiver extends dagger.android.e {

    @Inject
    cm.a adobeNotificationTrackingHelper;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        this.adobeNotificationTrackingHelper.g(intent);
    }
}
