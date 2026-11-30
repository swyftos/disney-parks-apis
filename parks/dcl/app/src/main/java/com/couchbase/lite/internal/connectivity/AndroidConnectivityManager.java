package com.couchbase.lite.internal.connectivity;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.internal.replicator.NetworkConnectivityManager;
import com.couchbase.lite.internal.utils.Fn;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidConnectivityManager implements NetworkConnectivityManager {
    private final int androidVersion;
    private final AtomicReference<ConnectivityWatcher> listener;
    private final WeakHashMap<NetworkConnectivityManager.Observer, Boolean> observers;
    private final Fn.Runner runner;

    public static AndroidConnectivityManager newInstance() {
        final Handler handler = new Handler(Looper.getMainLooper());
        return new AndroidConnectivityManager(new Fn.Runner() { // from class: com.couchbase.lite.internal.connectivity.AndroidConnectivityManager$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Runner
            public final void run(Runnable runnable) {
                handler.post(runnable);
            }
        });
    }

    AndroidConnectivityManager(Fn.Runner runner) {
        this(Build.VERSION.SDK_INT, runner);
    }

    public AndroidConnectivityManager(int i, Fn.Runner runner) {
        this.observers = new WeakHashMap<>();
        this.listener = new AtomicReference<>(null);
        this.runner = runner;
        this.androidVersion = i;
    }

    @Override // com.couchbase.lite.internal.replicator.NetworkConnectivityManager
    public boolean isConnected() {
        ConnectivityWatcher connectivityWatcher = this.listener.get();
        return connectivityWatcher != null && connectivityWatcher.isConnected();
    }

    @Override // com.couchbase.lite.internal.replicator.NetworkConnectivityManager
    public void registerObserver(NetworkConnectivityManager.Observer observer) {
        boolean zIsEmpty;
        synchronized (this.observers) {
            zIsEmpty = this.observers.isEmpty();
            this.observers.put(observer, Boolean.TRUE);
        }
        if (zIsEmpty) {
            start();
        }
    }

    @Override // com.couchbase.lite.internal.replicator.NetworkConnectivityManager
    public void unregisterObserver(NetworkConnectivityManager.Observer observer) {
        boolean zIsEmpty;
        synchronized (this.observers) {
            this.observers.remove(observer);
            zIsEmpty = this.observers.isEmpty();
        }
        if (zIsEmpty) {
            stop();
        }
    }

    public void connectivityChanged(final boolean z) {
        HashSet<NetworkConnectivityManager.Observer> hashSet;
        synchronized (this.observers) {
            hashSet = new HashSet(this.observers.keySet());
        }
        if (hashSet.isEmpty()) {
            stop();
            return;
        }
        for (final NetworkConnectivityManager.Observer observer : hashSet) {
            this.runner.run(new Runnable() { // from class: com.couchbase.lite.internal.connectivity.AndroidConnectivityManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    observer.onConnectivityChanged(z);
                }
            });
        }
    }

    public boolean isRunning() {
        return this.listener.get() != null;
    }

    public void clear() {
        HashSet hashSet;
        synchronized (this.observers) {
            hashSet = new HashSet(this.observers.keySet());
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            unregisterObserver((NetworkConnectivityManager.Observer) it.next());
        }
    }

    @SuppressLint({"NewApi"})
    private void start() {
        ConnectivityWatcher connectivityListenerPost28;
        if (this.listener.get() != null) {
            return;
        }
        int i = this.androidVersion;
        if (i < 24) {
            connectivityListenerPost28 = new ConnectivityListener21to23(this);
        } else if (i < 29) {
            connectivityListenerPost28 = new ConnectivityListener24to28(this);
        } else {
            connectivityListenerPost28 = new ConnectivityListenerPost28(this);
        }
        if (MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.listener, null, connectivityListenerPost28)) {
            connectivityListenerPost28.start();
        }
    }

    private void stop() {
        ConnectivityWatcher andSet = this.listener.getAndSet(null);
        if (andSet != null) {
            andSet.stop();
        }
    }
}
