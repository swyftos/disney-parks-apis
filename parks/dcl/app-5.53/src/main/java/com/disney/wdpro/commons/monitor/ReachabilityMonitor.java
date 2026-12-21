package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.os.SystemClock;
import com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver;
import com.squareup.otto.Bus;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
public class ReachabilityMonitor implements NetworkBroadcastReceiver.NetworkBroadcastListener {
    private final Bus bus;
    private final Context context;
    private NetworkBroadcastReceiver.NetworkChangedEvent lastNevNetworkChangedEvent;
    private volatile NetworkReachabilityEvent previousEvent;
    private final ReachabilityUrlProvider reachabilityUrlProvider;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final AtomicBoolean isConnected = new AtomicBoolean(true);
    private final NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);

    @Inject
    public ReachabilityMonitor(Context context, Bus bus, ReachabilityUrlProvider reachabilityUrlProvider) {
        this.bus = bus;
        this.context = context;
        this.reachabilityUrlProvider = reachabilityUrlProvider;
    }

    public static class NetworkReachabilityEvent {
        private final long lastEventTime = SystemClock.elapsedRealtime();
        private final NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent;
        private final boolean reachable;

        public NetworkReachabilityEvent(boolean z, NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent) {
            this.reachable = z;
            this.networkChangedEvent = networkChangedEvent;
        }

        public boolean isReachable() {
            return this.reachable;
        }
    }

    @Override // com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver.NetworkBroadcastListener
    public void onNetworkChangedEvent(NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent) {
        this.isConnected.set(networkChangedEvent.hasConnection());
        this.lastNevNetworkChangedEvent = networkChangedEvent;
    }

    public NetworkBroadcastReceiver.NetworkChangedEvent getLastNetworkChangedEvent() {
        if (this.lastNevNetworkChangedEvent == null) {
            this.networkBroadcastReceiver.onReceive(this.context, null);
        }
        return this.lastNevNetworkChangedEvent;
    }

    public NetworkReachabilityEvent getPreviousEvent() {
        return this.previousEvent;
    }
}
