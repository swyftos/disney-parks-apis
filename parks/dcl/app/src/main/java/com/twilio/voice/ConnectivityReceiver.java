package com.twilio.voice;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes6.dex */
class ConnectivityReceiver extends BroadcastReceiver {
    private static final Logger logger = Logger.getLogger(ConnectivityReceiver.class);
    private NetworkInfo currentNetworkInfo;

    ConnectivityReceiver() {
    }

    static void logNetworkChangeEvent(Voice.NetworkChangeEvent networkChangeEvent, NetworkInfo networkInfo, NetworkInfo networkInfo2, boolean z) {
        Logger logger2 = logger;
        logger2.d("networkChangeEvent: " + networkChangeEvent.name() + " reportedToSdk: " + Boolean.toString(z));
        StringBuilder sb = new StringBuilder();
        sb.append("currentNetworkInfo: ");
        String string = "null";
        sb.append(networkInfo == null ? "null" : networkInfo.toString());
        logger2.d(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("newNetworkInfo: ");
        if (networkInfo2 != null) {
            string = networkInfo2.toString();
        }
        sb2.append(string);
        logger2.d(sb2.toString());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo networkInfo;
        Logger logger2 = logger;
        logger2.d("Network event received");
        if (intent.getAction().equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (isInitialStickyBroadcast()) {
                logger2.d("Ignoring network event, sticky broadcast");
                return;
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(AnalyticsConstants.CONNECTIVITY)).getActiveNetworkInfo();
            Voice.NetworkChangeEvent networkChangeEvent = Voice.NetworkChangeEvent.CONNECTION_CHANGED;
            if (activeNetworkInfo != null && ((networkInfo = this.currentNetworkInfo) == null || networkInfo.getDetailedState() != activeNetworkInfo.getDetailedState() || this.currentNetworkInfo.getType() != activeNetworkInfo.getType() || this.currentNetworkInfo.getSubtype() != activeNetworkInfo.getSubtype())) {
                if (!activeNetworkInfo.isConnectedOrConnecting()) {
                    networkChangeEvent = Voice.NetworkChangeEvent.CONNECTION_LOST;
                }
                logNetworkChangeEvent(networkChangeEvent, this.currentNetworkInfo, activeNetworkInfo, true);
                Voice.onNetworkChanged(networkChangeEvent);
            } else if (activeNetworkInfo == null) {
                Voice.NetworkChangeEvent networkChangeEvent2 = Voice.NetworkChangeEvent.CONNECTION_LOST;
                logNetworkChangeEvent(networkChangeEvent2, this.currentNetworkInfo, activeNetworkInfo, true);
                Voice.onNetworkChanged(networkChangeEvent2);
            } else {
                logNetworkChangeEvent(networkChangeEvent, this.currentNetworkInfo, activeNetworkInfo, false);
            }
            this.currentNetworkInfo = activeNetworkInfo;
        }
    }
}
