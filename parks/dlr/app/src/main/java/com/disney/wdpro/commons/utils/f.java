package com.disney.wdpro.commons.utils;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;

    private f(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.commons.k> jVar2) {
        this.locationMonitorProvider = jVar;
        this.mapConfigurationProvider = jVar2;
    }

    public static f a(tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.commons.k> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar) {
        return new e(lVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get());
    }
}
