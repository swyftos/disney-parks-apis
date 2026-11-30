package com.disney.wdpro.commons.broadcastreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes3.dex */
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
        this.listener.onNetworkChangedEvent(new NetworkChangedEvent(((ConnectivityManager) context.getSystemService(AnalyticsConstants.CONNECTIVITY)).getActiveNetworkInfo()));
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
