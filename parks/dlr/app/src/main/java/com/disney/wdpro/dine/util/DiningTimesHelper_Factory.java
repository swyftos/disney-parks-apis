package com.disney.wdpro.dine.util;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DiningTimesHelper_Factory implements tk0.e<DiningTimesHelper> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<x> timeProvider;

    private DiningTimesHelper_Factory(j<x> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.timeProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static DiningTimesHelper_Factory create(j<x> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new DiningTimesHelper_Factory(jVar, jVar2, jVar3);
    }

    public static DiningTimesHelper newInstance(x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new DiningTimesHelper(xVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningTimesHelper m593get() {
        return newInstance((x) this.timeProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
