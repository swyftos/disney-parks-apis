package com.disney.wdpro.ma.support.core.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MAParkAppConfiguration_Factory implements e<MAParkAppConfiguration> {
    private final j<o> crashHelperProvider;
    private final j<n> parkAppConfigurationProvider;

    private MAParkAppConfiguration_Factory(j<n> jVar, j<o> jVar2) {
        this.parkAppConfigurationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MAParkAppConfiguration_Factory create(j<n> jVar, j<o> jVar2) {
        return new MAParkAppConfiguration_Factory(jVar, jVar2);
    }

    public static MAParkAppConfiguration newInstance(n nVar, o oVar) {
        return new MAParkAppConfiguration(nVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAParkAppConfiguration m16get() {
        return newInstance((n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
