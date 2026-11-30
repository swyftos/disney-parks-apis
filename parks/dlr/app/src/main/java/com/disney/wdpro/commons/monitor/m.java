package com.disney.wdpro.commons.monitor;

import android.location.Location;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class m implements l.a {
    private Bus bus;

    public static class a {
    }

    public static class b {
    }

    public static class c {
        private final Location location;

        public c(Location location) {
            this.location = location;
        }

        public Location a() {
            return this.location;
        }
    }

    public static class d {
        private final Location location;

        public d(Location location) {
            this.location = location;
        }

        public Location a() {
            return this.location;
        }
    }

    @Inject
    public m(Bus bus) {
        this.bus = bus;
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void onLocationAlreadyListening() {
        this.bus.post(new a());
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void onLocationUnchanged(Location location) {
        this.bus.post(new c(location));
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void onLocationUpdate(Location location) {
        this.bus.post(new d(location));
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void onNoLocationProvider() {
        this.bus.post(new b());
    }
}
