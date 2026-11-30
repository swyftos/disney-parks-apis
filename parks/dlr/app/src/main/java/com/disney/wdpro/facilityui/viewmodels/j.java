package com.disney.wdpro.facilityui.viewmodels;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> facilityFetcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> schedulesFetcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> waitTimesFetcherProvider;

    private j(tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> jVar, tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar2, tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar3) {
        this.facilityFetcherProvider = jVar;
        this.waitTimesFetcherProvider = jVar2;
        this.schedulesFetcherProvider = jVar3;
    }

    public static j a(tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> jVar, tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar2, tk0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(com.disney.wdpro.facilityui.datasources.fetchers.d dVar, com.disney.wdpro.facilityui.datasources.fetchers.n nVar, com.disney.wdpro.facilityui.datasources.fetchers.l lVar) {
        return new i(dVar, nVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((com.disney.wdpro.facilityui.datasources.fetchers.d) this.facilityFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.n) this.waitTimesFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.l) this.schedulesFetcherProvider.get());
    }
}
