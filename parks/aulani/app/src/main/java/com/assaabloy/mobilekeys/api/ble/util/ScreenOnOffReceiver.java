package com.assaabloy.mobilekeys.api.ble.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ScreenOnOffReceiver extends BroadcastReceiver {
    private final Context context;
    private final ScreenOnOffListener listener;
    private boolean registered;

    public interface ScreenOnOffListener {
        void onScreenOff();

        void onScreenOn();
    }

    public ScreenOnOffReceiver(ScreenOnOffListener screenOnOffListener, Context context) {
        this.listener = screenOnOffListener;
        this.context = context;
    }

    public IntentFilter getFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            this.listener.onScreenOn();
        } else if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            this.listener.onScreenOff();
        }
    }

    public void register() {
        if (this.registered) {
            return;
        }
        this.registered = true;
        try {
            this.context.registerReceiver(this, getFilter());
        } catch (IllegalArgumentException unused) {
        }
    }

    public void unRegister() {
        if (this.registered) {
            this.registered = false;
            try {
                this.context.unregisterReceiver(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
