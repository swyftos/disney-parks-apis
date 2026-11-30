package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i implements tk0.e<com.disney.wdpro.commons.i> {
    private final tk0.j<DLRConfig> configProvider;
    private final a module;

    private i(a aVar, tk0.j<DLRConfig> jVar) {
        this.module = aVar;
        this.configProvider = jVar;
    }

    public static i a(a aVar, tk0.j<DLRConfig> jVar) {
        return new i(aVar, jVar);
    }

    public static com.disney.wdpro.commons.i c(a aVar, DLRConfig dLRConfig) {
        return (com.disney.wdpro.commons.i) tk0.i.e(aVar.h(dLRConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.i get() {
        return c(this.module, (DLRConfig) this.configProvider.get());
    }
}
