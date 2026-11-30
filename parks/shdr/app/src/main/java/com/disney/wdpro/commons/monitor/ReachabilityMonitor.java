package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.Bus;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class ReachabilityMonitor implements NetworkBroadcastReceiver.NetworkBroadcastListener {
    private static final long TIME_INTERVAL = 30000;
    private final Bus bus;
    private final Context context;
    private final CommonsEnvironment environment;
    private boolean forceRefreshed;
    private NetworkBroadcastReceiver.NetworkChangedEvent lastNevNetworkChangedEvent;
    private volatile NetworkReachabilityEvent previousEvent;
    private Timer timer;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final AtomicBoolean isConnected = new AtomicBoolean(true);
    private final NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);

    private class EmitTask extends TimerTask {
        private EmitTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ReachabilityMonitor.this.emitEvent(ReachabilityMonitor.this.isConnected.get() ? NetworkUtils.isHostReachable(ReachabilityMonitor.this.environment.getServiceBaseUrl()) : false);
        }
    }

    public class NetworkReachabilityEvent {
        private final long lastEventTime = SystemClock.elapsedRealtime();
        private final NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent;
        private final boolean reachable;

        NetworkReachabilityEvent(boolean z, NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent) {
            this.reachable = z;
            this.networkChangedEvent = networkChangedEvent;
        }

        public NetworkBroadcastReceiver.NetworkChangedEvent getChangeEvent() {
            return this.networkChangedEvent;
        }

        public long getLastEventTime() {
            return this.lastEventTime;
        }

        public boolean isReachable() {
            return this.reachable;
        }
    }

    @Inject
    public ReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment) {
        this.bus = bus;
        this.context = context;
        this.environment = commonsEnvironment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitEvent(final boolean z) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.commons.monitor.ReachabilityMonitor.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ReachabilityMonitor reachabilityMonitor = ReachabilityMonitor.this;
                NetworkReachabilityEvent networkReachabilityEvent = reachabilityMonitor.new NetworkReachabilityEvent(z, reachabilityMonitor.lastNevNetworkChangedEvent);
                if (!ReachabilityMonitor.this.forceRefreshed && ReachabilityMonitor.this.previousEvent != null && ReachabilityMonitor.this.previousEvent.isReachable() == networkReachabilityEvent.isReachable()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ReachabilityMonitor.this.previousEvent = networkReachabilityEvent;
                ReachabilityMonitor.this.forceRefreshed = false;
                ReachabilityMonitor.this.bus.post(networkReachabilityEvent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void forceUpdatePreviousEvent() {
        if (this.timer == null) {
            this.timer = new Timer();
        }
        this.forceRefreshed = true;
        this.timer.schedule(new EmitTask(), 0L);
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

    protected Timer getTimer() {
        return this.timer;
    }

    protected AtomicBoolean isConnected() {
        return this.isConnected;
    }

    protected AtomicBoolean isRunning() {
        return this.isRunning;
    }

    @Override // com.disney.wdpro.commons.broadcastreceiver.NetworkBroadcastReceiver.NetworkBroadcastListener
    public void onNetworkChangedEvent(NetworkBroadcastReceiver.NetworkChangedEvent networkChangedEvent) {
        this.isConnected.set(networkChangedEvent.hasConnection());
        this.lastNevNetworkChangedEvent = networkChangedEvent;
    }

    public void startMonitor() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.context.registerReceiver(this.networkBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        if (this.timer == null) {
            Timer timer = new Timer();
            this.timer = timer;
            timer.scheduleAtFixedRate(new EmitTask(), 0L, 30000L);
        }
    }

    public void stopMonitor() {
        if (this.isRunning.getAndSet(false)) {
            this.context.unregisterReceiver(this.networkBroadcastReceiver);
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
                this.timer = null;
            }
        }
    }
}
