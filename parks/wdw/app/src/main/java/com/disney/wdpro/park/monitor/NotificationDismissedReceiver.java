package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.content.Intent;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes22.dex */
public class NotificationDismissedReceiver extends dagger.android.e {

    @Inject
    vm.a adobeNotificationTrackingHelper;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        this.adobeNotificationTrackingHelper.g(intent);
    }
}
