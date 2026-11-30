package v6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.media3.exoplayer.scheduler.Requirements;
import com.google.common.base.p;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    private final Context a;
    private final c b;
    private final Requirements c;
    private final Handler d = t0.B();
    private b e;
    private int f;
    private d g;

    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            a.this.e();
        }
    }

    public interface c {
        void a(a aVar, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends ConnectivityManager.NetworkCallback {
        private boolean a;
        private boolean b;

        private d() {
        }

        public static /* synthetic */ void a(d dVar) {
            if (a.this.g != null) {
                a.this.g();
            }
        }

        public static /* synthetic */ void b(d dVar) {
            if (a.this.g != null) {
                a.this.e();
            }
        }

        private void c() {
            a.this.d.post(new Runnable() { // from class: v6.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.d.b(this.a);
                }
            });
        }

        private void d() {
            a.this.d.post(new Runnable() { // from class: v6.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.d.a(this.a);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            c();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (z) {
                return;
            }
            d();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.a && this.b == zHasCapability) {
                if (zHasCapability) {
                    d();
                }
            } else {
                this.a = true;
                this.b = zHasCapability;
                c();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            c();
        }
    }

    public a(Context context, c cVar, Requirements requirements) {
        this.a = context.getApplicationContext();
        this.b = cVar;
        this.c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int iB = this.c.b(this.a);
        if (this.f != iB) {
            this.f = iB;
            this.b.a(this, iB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if ((this.f & 3) == 0) {
            return;
        }
        e();
    }

    private void h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) p.s((ConnectivityManager) this.a.getSystemService("connectivity"));
        d dVar = new d();
        this.g = dVar;
        connectivityManager.registerDefaultNetworkCallback(dVar);
    }

    private void k() {
        ((ConnectivityManager) p.s((ConnectivityManager) this.a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) p.s(this.g));
        this.g = null;
    }

    public Requirements f() {
        return this.c;
    }

    public int i() {
        this.f = this.c.b(this.a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.c.i()) {
            h();
        }
        if (this.c.c()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.c.g()) {
            intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        if (this.c.k()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        b bVar = new b();
        this.e = bVar;
        this.a.registerReceiver(bVar, intentFilter, null, this.d);
        return this.f;
    }

    public void j() {
        this.a.unregisterReceiver((BroadcastReceiver) p.s(this.e));
        this.e = null;
        if (this.g != null) {
            k();
        }
    }
}
