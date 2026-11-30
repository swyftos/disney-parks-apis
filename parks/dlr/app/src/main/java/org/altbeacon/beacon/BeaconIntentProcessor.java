package org.altbeacon.beacon;

import android.app.IntentService;
import android.content.Intent;
import pn0.f;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class BeaconIntentProcessor extends IntentService {
    public BeaconIntentProcessor() {
        super("BeaconIntentProcessor");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        new f().a(getApplicationContext(), intent);
    }
}
