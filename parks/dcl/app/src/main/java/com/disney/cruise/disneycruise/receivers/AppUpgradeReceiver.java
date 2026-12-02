package com.disney.cruise.disneycruise.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.disney.cruise.disneycruise.DclApplication;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AppUpgradeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.MY_PACKAGE_REPLACED".equals(intent.getAction())) {
            ((DclApplication) context.getApplicationContext()).clearAppDataGracefully();
        }
    }
}
