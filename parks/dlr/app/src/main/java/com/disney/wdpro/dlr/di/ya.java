package com.disney.wdpro.dlr.di;

import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ya implements tk0.e<ConfigurationRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final ua module;

    private ya(ua uaVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = uaVar;
        this.finderDBProvider = jVar;
    }

    public static ya a(ua uaVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new ya(uaVar, jVar);
    }

    public static ConfigurationRepository c(ua uaVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ConfigurationRepository) tk0.i.e(uaVar.d(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
