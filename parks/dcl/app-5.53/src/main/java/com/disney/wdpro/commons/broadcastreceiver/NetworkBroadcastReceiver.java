package com.disney.wdpro.commons.broadcastreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NetworkBroadcastReceiver extends BroadcastReceiver {
    private final NetworkBroadcastListener listener;

    public interface NetworkBroadcastListener {
        void onNetworkChangedEvent(NetworkChangedEvent networkChangedEvent);
    }

    public NetworkBroadcastReceiver(NetworkBroadcastListener networkBroadcastListener) {
        this.listener = networkBroadcastListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.listener.onNetworkChangedEvent(new NetworkChangedEvent(((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()));
    }

    public static class NetworkChangedEvent {
        private final NetworkInfo networkInfo;

        private NetworkChangedEvent(NetworkInfo networkInfo) {
            this.networkInfo = networkInfo;
        }

        public boolean hasConnection() {
            NetworkInfo networkInfo = this.networkInfo;
            if (networkInfo != null) {
                return networkInfo.isConnected();
            }
            return false;
        }
    }
}
