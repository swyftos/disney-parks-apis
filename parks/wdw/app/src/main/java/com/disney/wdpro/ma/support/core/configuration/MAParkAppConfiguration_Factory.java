package com.disney.wdpro.ma.support.core.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes16.dex */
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
