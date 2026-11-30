package com.disney.wdpro.commons.broadcastreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NetworkBroadcastReceiver extends BroadcastReceiver {
    private final NetworkBroadcastListener listener;

    public interface NetworkBroadcastListener {
        void onNetworkChangedEvent(NetworkChangedEvent networkChangedEvent);
    }

    public static class NetworkChangedEvent {
        private final NetworkInfo networkInfo;

        private NetworkChangedEvent(NetworkInfo networkInfo) {
            this.networkInfo = networkInfo;
        }

        public NetworkInfo getActiveNetworkInfo() {
            return this.networkInfo;
        }

        public boolean hasConnection() {
            NetworkInfo networkInfo = this.networkInfo;
            if (networkInfo != null) {
                return networkInfo.isConnected();
            }
            return false;
        }
    }

    public NetworkBroadcastReceiver(NetworkBroadcastListener networkBroadcastListener) {
        this.listener = networkBroadcastListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        this.listener.onNetworkChangedEvent(new NetworkChangedEvent(((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()));
    }
}
