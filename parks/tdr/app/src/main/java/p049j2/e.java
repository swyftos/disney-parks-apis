package p049j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import p019d2.l;

/* JADX INFO: compiled from: NetworkStateTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends d<p039h2.b> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f17883j = l.f("NetworkStateTracker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f17884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f17885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f17886i;

    /* JADX INFO: compiled from: NetworkStateTracker.java */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            l.c().a(e.f17883j, "Network broadcast received", new Throwable[0]);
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
            l.c().a(e.f17883j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            l.c().a(e.f17883j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }
    }

    public e(Context context, p068n2.a aVar) {
        super(context, aVar);
        this.f17884g = (ConnectivityManager) this.f17877b.getSystemService("connectivity");
        if (j()) {
            this.f17885h = new b();
        } else {
            this.f17886i = new a();
        }
    }

    private static boolean j() {
        return true;
    }

    @Override // p049j2.d
    public void e() {
        if (!j()) {
            l.c().a(f17883j, "Registering broadcast receiver", new Throwable[0]);
            this.f17877b.registerReceiver(this.f17886i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            l.c().a(f17883j, "Registering network callback", new Throwable[0]);
            this.f17884g.registerDefaultNetworkCallback(this.f17885h);
        } catch (IllegalArgumentException | SecurityException e5) {
            l.c().b(f17883j, "Received exception while registering network callback", e5);
        }
    }

    @Override // p049j2.d
    public void f() {
        if (!j()) {
            l.c().a(f17883j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f17877b.unregisterReceiver(this.f17886i);
            return;
        }
        try {
            l.c().a(f17883j, "Unregistering network callback", new Throwable[0]);
            this.f17884g.unregisterNetworkCallback(this.f17885h);
        } catch (IllegalArgumentException | SecurityException e5) {
            l.c().b(f17883j, "Received exception while unregistering network callback", e5);
        }
    }

    p039h2.b g() {
        NetworkInfo activeNetworkInfo = this.f17884g.getActiveNetworkInfo();
        boolean z4 = false;
        boolean z5 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zI = i();
        boolean zA = p042i0.a.a(this.f17884g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z4 = true;
        }
        return new p039h2.b(z5, zI, zA, z4);
    }

    @Override // p049j2.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public p039h2.b b() {
        return g();
    }

    boolean i() {
        try {
            NetworkCapabilities networkCapabilities = this.f17884g.getNetworkCapabilities(this.f17884g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e5) {
            l.c().b(f17883j, "Unable to validate active network", e5);
            return false;
        }
    }
}
