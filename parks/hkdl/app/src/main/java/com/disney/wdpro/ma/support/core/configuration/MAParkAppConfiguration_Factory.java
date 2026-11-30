package com.disney.wdpro.ma.support.core.configuration;

import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MAParkAppConfiguration_Factory implements e<MAParkAppConfiguration> {
    private final j<n> crashHelperProvider;
    private final j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private MAParkAppConfiguration_Factory(j<com.disney.wdpro.commons.n> jVar, j<n> jVar2) {
        this.parkAppConfigurationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MAParkAppConfiguration_Factory create(j<com.disney.wdpro.commons.n> jVar, j<n> jVar2) {
        return new MAParkAppConfiguration_Factory(jVar, jVar2);
    }

    public static MAParkAppConfiguration newInstance(com.disney.wdpro.commons.n nVar, n nVar2) {
        return new MAParkAppConfiguration(nVar, nVar2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAParkAppConfiguration m8get() {
        return newInstance((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (n) this.crashHelperProvider.get());
    }
}
