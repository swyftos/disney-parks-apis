package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<i> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l.a> listenerProvider;
    private final dl0.j<LocationManager> mgrProvider;

    private k(dl0.j<Context> jVar, dl0.j<l.a> jVar2, dl0.j<LocationManager> jVar3) {
        this.contextProvider = jVar;
        this.listenerProvider = jVar2;
        this.mgrProvider = jVar3;
    }

    public static k a(dl0.j<Context> jVar, dl0.j<l.a> jVar2, dl0.j<LocationManager> jVar3) {
        return new k(jVar, jVar2, jVar3);
    }

    public static i c(Context context, l.a aVar, LocationManager locationManager) {
        return new i(context, aVar, locationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (l.a) this.listenerProvider.get(), (LocationManager) this.mgrProvider.get());
    }
}
