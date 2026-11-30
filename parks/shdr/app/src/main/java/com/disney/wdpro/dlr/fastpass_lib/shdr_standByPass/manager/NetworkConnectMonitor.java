package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager;

import android.content.Context;
import android.content.IntentFilter;
import com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver;
import com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNetworkReachabilityManager;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class NetworkConnectMonitor implements NetworkBroadcastReceiver.NetworkBroadcastListener {
    private static final String CONNECTION_CHANGE_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
    private final Context context;
    private DLRFastPassNetworkReachabilityManager networkHandler;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private boolean connection = true;
    private final NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);

    @Inject
    public NetworkConnectMonitor(Context context, DLRFastPassNetworkReachabilityManager dLRFastPassNetworkReachabilityManager) {
        this.context = context;
        this.networkHandler = dLRFastPassNetworkReachabilityManager;
    }

    public boolean hasConnection() {
        return this.connection;
    }

    @Override // com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver.NetworkBroadcastListener
    public void onNetworkChangedEvent(NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent) {
        boolean zHasConnection = networkChangedEvent.hasConnection();
        this.connection = zHasConnection;
        if (zHasConnection) {
            return;
        }
        this.networkHandler.showNetworkBanner();
    }

    public void startMonitor() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.context.registerReceiver(this.networkBroadcastReceiver, new IntentFilter(CONNECTION_CHANGE_ACTION));
    }

    public void stopMonitor() {
        if (this.isRunning.getAndSet(false)) {
            this.context.unregisterReceiver(this.networkBroadcastReceiver);
        }
    }
}
