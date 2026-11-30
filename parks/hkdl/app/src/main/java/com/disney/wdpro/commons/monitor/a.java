package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class a {
    private final qm.j analyticsHelper;
    private final Bus bus;
    private final Context context;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final C0038a locationListener = new C0038a();
    private final l locationMonitor;
    private NetworkInfo previousEvent;
    private final v reachabilityMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.monitor.a$a, reason: collision with other inner class name */
    private class C0038a {
        private AtomicBoolean registered;

        private void b() {
            if (a.this.locationListener.registered.getAndSet(false)) {
                a.this.bus.unregister(a.this.locationListener);
            }
            a.this.f(((ConnectivityManager) a.this.context.getSystemService("connectivity")).getActiveNetworkInfo());
        }

        @Subscribe
        public void onLocationUnchangedEvent(m.c cVar) {
            b();
        }

        @Subscribe
        public void onLocationUpdateEvent(m.d dVar) {
            b();
        }

        @Subscribe
        public void onNoLocationEvent(m.b bVar) {
            b();
        }

        private C0038a() {
            this.registered = new AtomicBoolean(false);
        }
    }

    @Inject
    public a(Context context, Bus bus, v vVar, l lVar, qm.j jVar) {
        this.context = context;
        this.locationMonitor = lVar;
        this.analyticsHelper = jVar;
        this.reachabilityMonitor = vVar;
        this.bus = bus;
    }

    private String e(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return "Unreachable";
        }
        return networkInfo.getType() == 1 ? "WiFi" : "Phone Carrier";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(NetworkInfo networkInfo) {
        Location locationB = this.locationMonitor.b(true);
        HashMap map = (HashMap) this.analyticsHelper.o();
        map.put("previous.reachability", e(this.previousEvent));
        if (locationB != null) {
            map.put("lat", String.valueOf(locationB.getLatitude()));
            map.put("long", String.valueOf(locationB.getLongitude()));
        }
        map.put("connectivity", (networkInfo == null || !networkInfo.isConnected()) ? HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR : HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR);
        map.put("reachability", e(networkInfo));
        this.analyticsHelper.l(locationB, map);
        this.previousEvent = networkInfo;
    }

    public void g() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.bus.register(this);
        this.reachabilityMonitor.z();
    }

    public void h() {
        if (this.isRunning.getAndSet(false)) {
            this.bus.unregister(this);
            this.reachabilityMonitor.A();
        }
    }

    public void i(boolean z) {
        if (!this.locationListener.registered.getAndSet(true)) {
            this.bus.register(this.locationListener);
        }
        this.locationMonitor.a(z);
    }

    @Subscribe
    public void onNetworkReachabilityEvent(v.c cVar) {
        if (cVar.a() != null) {
            f(cVar.a().a());
        }
    }
}
