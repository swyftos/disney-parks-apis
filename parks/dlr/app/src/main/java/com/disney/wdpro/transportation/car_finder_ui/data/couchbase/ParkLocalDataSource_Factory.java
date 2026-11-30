package com.disney.wdpro.transportation.car_finder_ui.data.couchbase;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ParkLocalDataSource_Factory implements e<ParkLocalDataSource> {
    private final j<i> channelProvider;
    private final j<w> databaseProvider;

    private ParkLocalDataSource_Factory(j<w> jVar, j<i> jVar2) {
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
    }

    public static ParkLocalDataSource_Factory create(j<w> jVar, j<i> jVar2) {
        return new ParkLocalDataSource_Factory(jVar, jVar2);
    }

    public static ParkLocalDataSource newInstance(w wVar, i iVar) {
        return new ParkLocalDataSource(wVar, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkLocalDataSource m65get() {
        return newInstance((w) this.databaseProvider.get(), (i) this.channelProvider.get());
    }
}
