package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.util.PhotoPassUtilsKt;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class a {
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Bus bus;
    private final Context context;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final C0017a locationListener = new C0017a();
    private final l locationMonitor;
    private NetworkInfo previousEvent;
    private final v reachabilityMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.monitor.a$a, reason: collision with other inner class name */
    private class C0017a {
        private AtomicBoolean registered;

        private void b() {
            if (a.this.locationListener.registered.getAndSet(false)) {
                a.this.bus.unregister(a.this.locationListener);
            }
            a.this.f(((ConnectivityManager) a.this.context.getSystemService("connectivity")).getActiveNetworkInfo());
        }

        @Subscribe
        public void c(m.c cVar) {
            b();
        }

        @Subscribe
        public void d(m.d dVar) {
            b();
        }

        @Subscribe
        public void e(m.b bVar) {
            b();
        }

        private C0017a() {
            this.registered = new AtomicBoolean(false);
        }
    }

    @Inject
    public a(Context context, Bus bus, v vVar, l lVar, com.disney.wdpro.analytics.k kVar) {
        this.context = context;
        this.locationMonitor = lVar;
        this.analyticsHelper = kVar;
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
        Location locationC = this.locationMonitor.c(true);
        HashMap map = (HashMap) this.analyticsHelper.r();
        map.put("previous.reachability", e(this.previousEvent));
        if (locationC != null) {
            map.put(TrackActions.LATITUDE, String.valueOf(locationC.getLatitude()));
            map.put(TrackActions.LONGITUDE, String.valueOf(locationC.getLongitude()));
        }
        map.put("connectivity", (networkInfo == null || !networkInfo.isConnected()) ? PhotoPassUtilsKt.PARTICIPANT_ID : AnalyticsContextData.NUMBER_ONE);
        map.put("reachability", e(networkInfo));
        this.analyticsHelper.p(locationC, map);
        this.previousEvent = networkInfo;
    }

    @Subscribe
    public void g(v.c cVar) {
        if (cVar.a() != null) {
            f(cVar.a().a());
        }
    }

    public void h() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.bus.register(this);
        this.reachabilityMonitor.z();
    }

    public void i() {
        if (this.isRunning.getAndSet(false)) {
            this.bus.unregister(this);
            this.reachabilityMonitor.A();
        }
    }

    public void j(boolean z) {
        if (!this.locationListener.registered.getAndSet(true)) {
            this.bus.register(this.locationListener);
        }
        this.locationMonitor.b(z);
    }
}
