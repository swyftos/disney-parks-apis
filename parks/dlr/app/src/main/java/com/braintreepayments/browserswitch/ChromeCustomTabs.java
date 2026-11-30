package com.braintreepayments.browserswitch;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ChromeCustomTabs {
    public static Intent addChromeCustomTabsExtras(Context context, Intent intent) {
        if (isAvailable(context)) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
            intent.addFlags(134250496);
        }
        return intent;
    }

    public static boolean isAvailable(Context context) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService").setPackage("com.android.chrome");
        ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.braintreepayments.browserswitch.ChromeCustomTabs.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
            }
        };
        boolean zBindService = context.bindService(intent, serviceConnection, 33);
        context.unbindService(serviceConnection);
        return zBindService;
    }
}
