package com.disney.wdpro.dlr.di;

import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class xa implements tk0.e<ParkRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final ua module;

    private xa(ua uaVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = uaVar;
        this.finderDBProvider = jVar;
    }

    public static xa a(ua uaVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new xa(uaVar, jVar);
    }

    public static ParkRepository c(ua uaVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ParkRepository) tk0.i.e(uaVar.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ParkRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
