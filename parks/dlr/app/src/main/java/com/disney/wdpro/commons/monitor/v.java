package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.squareup.otto.Bus;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class v implements dm.a.InterfaceC0116a {
    private static final String CONNECTIVITY_CHANGE_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
    static final int DEBOUNCE_MS = 1000;
    private static final long TIME_INTERVAL = 30000;
    private final ExecutorService backgroundExecutor;
    private final Bus bus;
    private final Context context;
    private final AtomicBoolean isConnected;
    private final AtomicBoolean isRunning;
    private volatile dm.a.b lastNetworkChangedEvent;
    private final Handler mainHandler;
    private final dm.a networkBroadcastReceiver;
    private final o networkConnectivityProvider;
    private Runnable pendingReachabilityCheck;
    private volatile c previousEvent;
    private final x reachabilityUrlProvider;
    private Timer timer;

    class a implements o.a {
        a() {
        }

        @Override // com.disney.wdpro.commons.monitor.o.a
        public void a() {
            v.this.isConnected.set(false);
            v.this.n();
            v.this.o(false);
        }

        @Override // com.disney.wdpro.commons.monitor.o.a
        public void b() {
            if (v.this.previousEvent == null || !v.this.previousEvent.b()) {
                v.this.isConnected.set(true);
                v.this.x();
            }
        }

        @Override // com.disney.wdpro.commons.monitor.o.a
        public void c() {
            v.this.isConnected.set(true);
            v.this.x();
        }
    }

    private class b extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            v.this.o(v.this.isConnected.get() ? p.a(v.this.reachabilityUrlProvider.a()) : false);
            v.this.y();
        }

        private b() {
        }
    }

    public static class c {
        private final long lastEventTime = SystemClock.elapsedRealtime();
        private final dm.a.b networkChangedEvent;
        private final boolean reachable;

        public c(boolean z, dm.a.b bVar) {
            this.reachable = z;
            this.networkChangedEvent = bVar;
        }

        public dm.a.b a() {
            return this.networkChangedEvent;
        }

        public boolean b() {
            return this.reachable;
        }
    }

    @Inject
    public v(Context context, Bus bus, x xVar, o oVar) {
        this.isRunning = new AtomicBoolean(false);
        this.isConnected = new AtomicBoolean(true);
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.backgroundExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.disney.wdpro.commons.monitor.s
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return v.d(runnable);
            }
        });
        this.bus = bus;
        this.context = context;
        this.networkBroadcastReceiver = new dm.a(this);
        this.reachabilityUrlProvider = xVar;
        this.networkConnectivityProvider = oVar;
    }

    public static /* synthetic */ Thread d(Runnable runnable) {
        Thread thread = new Thread(runnable, "ReachabilityMonitor-bg");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Runnable runnable = this.pendingReachabilityCheck;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
            this.pendingReachabilityCheck = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(boolean z) {
        p(z, false);
    }

    private void p(final boolean z, final boolean z2) {
        this.mainHandler.post(new Runnable() { // from class: com.disney.wdpro.commons.monitor.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(z, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(boolean z, boolean z2) {
        if (this.lastNetworkChangedEvent == null) {
            try {
                this.networkBroadcastReceiver.onReceive(this.context, null);
            } catch (Exception unused) {
            }
        }
        c cVar = new c(z, this.lastNetworkChangedEvent);
        if (z2 || this.previousEvent == null || this.previousEvent.b() != cVar.b()) {
            this.previousEvent = cVar;
            this.bus.post(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        p(this.isConnected.get() && p.a(this.reachabilityUrlProvider.a()), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        o(p.a(this.reachabilityUrlProvider.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.backgroundExecutor.execute(new Runnable() { // from class: com.disney.wdpro.commons.monitor.u
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        n();
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.commons.monitor.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w();
            }
        };
        this.pendingReachabilityCheck = runnable;
        this.mainHandler.postDelayed(runnable, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        Timer timer = this.timer;
        if (timer == null || !this.isRunning.get()) {
            return;
        }
        try {
            timer.schedule(new b(), TIME_INTERVAL);
        } catch (IllegalStateException unused) {
        }
    }

    public void A() {
        if (this.isRunning.getAndSet(false)) {
            this.networkConnectivityProvider.unregister();
            this.context.unregisterReceiver(this.networkBroadcastReceiver);
            n();
            this.mainHandler.removeCallbacksAndMessages(null);
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
                this.timer = null;
            }
        }
    }

    @Override // dm.a.InterfaceC0116a
    public void a(dm.a.b bVar) {
        this.isConnected.set(bVar.b());
        this.lastNetworkChangedEvent = bVar;
    }

    public void q() {
        this.backgroundExecutor.execute(new Runnable() { // from class: com.disney.wdpro.commons.monitor.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.u();
            }
        });
    }

    public dm.a.b r() {
        if (this.lastNetworkChangedEvent == null) {
            this.networkBroadcastReceiver.onReceive(this.context, null);
        }
        return this.lastNetworkChangedEvent;
    }

    public c s() {
        return this.previousEvent;
    }

    public void z() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.networkConnectivityProvider.a(new a());
        if (Build.VERSION.SDK_INT >= 33) {
            this.context.registerReceiver(this.networkBroadcastReceiver, new IntentFilter(CONNECTIVITY_CHANGE_ACTION), 4);
        } else {
            this.context.registerReceiver(this.networkBroadcastReceiver, new IntentFilter(CONNECTIVITY_CHANGE_ACTION));
        }
        if (this.timer == null) {
            Timer timer = new Timer();
            this.timer = timer;
            timer.schedule(new b(), 0L);
        }
    }

    public v(Context context, Bus bus, x xVar) {
        this(context, bus, xVar, new f(context));
    }
}
