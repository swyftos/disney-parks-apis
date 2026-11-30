package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class f implements o {
    private final ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback networkCallback;
    private final AtomicBoolean wasValidated = new AtomicBoolean(false);

    class a extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ o.a val$listener;

        a(o.a aVar) {
            this.val$listener = aVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            f.this.wasValidated.set(false);
            this.val$listener.c();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !f.this.wasValidated.getAndSet(true)) {
                this.val$listener.b();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            f.this.wasValidated.set(false);
            this.val$listener.a();
        }
    }

    @Inject
    public f(Context context) {
        this.connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
    }

    @Override // com.disney.wdpro.commons.monitor.o
    public void a(o.a aVar) {
        this.wasValidated.set(false);
        a aVar2 = new a(aVar);
        this.networkCallback = aVar2;
        this.connectivityManager.registerDefaultNetworkCallback(aVar2);
    }

    @Override // com.disney.wdpro.commons.monitor.o
    public void unregister() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            try {
                this.connectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (IllegalArgumentException unused) {
            }
            this.networkCallback = null;
        }
    }
}
