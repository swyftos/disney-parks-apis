package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class to2 {
    public static void a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        vc0.j(context, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, i);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, i);
        }
    }
}
