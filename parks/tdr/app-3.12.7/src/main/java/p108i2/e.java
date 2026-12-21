package p108i2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import p030c2.l;

/* JADX INFO: compiled from: NetworkStateTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends d<p082g2.b> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f34381j = l.f("NetworkStateTracker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f34382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f34383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f34384i;

    /* JADX INFO: compiled from: NetworkStateTracker.java */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            l.c().a(e.f34381j, "Network broadcast received", new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }
    }

    /* JADX INFO: compiled from: NetworkStateTracker.java */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            l.c().a(e.f34381j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            l.c().a(e.f34381j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }
    }

    public e(Context context, p161m2.a aVar) {
        super(context, aVar);
        this.f34382g = (ConnectivityManager) this.f34375b.getSystemService("connectivity");
        if (j()) {
            this.f34383h = new b();
        } else {
            this.f34384i = new a();
        }
    }

    private static boolean j() {
        return true;
    }

    @Override // p108i2.d
    public void e() {
        if (!j()) {
            l.c().a(f34381j, "Registering broadcast receiver", new Throwable[0]);
            this.f34375b.registerReceiver(this.f34384i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            l.c().a(f34381j, "Registering network callback", new Throwable[0]);
            this.f34382g.registerDefaultNetworkCallback(this.f34383h);
        } catch (IllegalArgumentException | SecurityException e10) {
            l.c().b(f34381j, "Received exception while registering network callback", e10);
        }
    }

    @Override // p108i2.d
    public void f() {
        if (!j()) {
            l.c().a(f34381j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f34375b.unregisterReceiver(this.f34384i);
            return;
        }
        try {
            l.c().a(f34381j, "Unregistering network callback", new Throwable[0]);
            this.f34382g.unregisterNetworkCallback(this.f34383h);
        } catch (IllegalArgumentException | SecurityException e10) {
            l.c().b(f34381j, "Received exception while unregistering network callback", e10);
        }
    }

    p082g2.b g() {
        NetworkInfo activeNetworkInfo = this.f34382g.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zI = i();
        boolean zA = p093h0.a.a(this.f34382g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new p082g2.b(z11, zI, zA, z10);
    }

    @Override // p108i2.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public p082g2.b b() {
        return g();
    }

    boolean i() {
        try {
            NetworkCapabilities networkCapabilities = this.f34382g.getNetworkCapabilities(this.f34382g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e10) {
            l.c().b(f34381j, "Unable to validate active network", e10);
            return false;
        }
    }
}
