package com.disney.wdpro.commons.monitor;

import android.location.Location;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public void a() {
        this.bus.post(new b());
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void b(Location location) {
        this.bus.post(new d(location));
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void c(Location location) {
        this.bus.post(new c(location));
    }

    @Override // com.disney.wdpro.commons.monitor.l.a
    public void d() {
        this.bus.post(new a());
    }
}
