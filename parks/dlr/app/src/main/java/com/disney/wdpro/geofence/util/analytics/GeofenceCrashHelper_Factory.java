package com.disney.wdpro.geofence.util.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.Vendomatic;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceCrashHelper_Factory implements e<GeofenceCrashHelper> {
    private final j<o> crashHelperProvider;
    private final j<Vendomatic> vendomaticProvider;

    private GeofenceCrashHelper_Factory(j<o> jVar, j<Vendomatic> jVar2) {
        this.crashHelperProvider = jVar;
        this.vendomaticProvider = jVar2;
    }

    public static GeofenceCrashHelper_Factory create(j<o> jVar, j<Vendomatic> jVar2) {
        return new GeofenceCrashHelper_Factory(jVar, jVar2);
    }

    public static GeofenceCrashHelper newInstance(o oVar, Vendomatic vendomatic) {
        return new GeofenceCrashHelper(oVar, vendomatic);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceCrashHelper m38get() {
        return newInstance((o) this.crashHelperProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}
