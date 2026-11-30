package com.disney.wdpro.opp.dine.common.config;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderLiveConfigurations_Factory implements e<MobileOrderLiveConfigurations> {
    private final j<a> appVersionUtilsProvider;
    private final j<MobileOrderConfigurationRepository> mobileOrderConfigRepositoryProvider;

    private MobileOrderLiveConfigurations_Factory(j<MobileOrderConfigurationRepository> jVar, j<a> jVar2) {
        this.mobileOrderConfigRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static MobileOrderLiveConfigurations_Factory create(j<MobileOrderConfigurationRepository> jVar, j<a> jVar2) {
        return new MobileOrderLiveConfigurations_Factory(jVar, jVar2);
    }

    public static MobileOrderLiveConfigurations newInstance(MobileOrderConfigurationRepository mobileOrderConfigurationRepository, a aVar) {
        return new MobileOrderLiveConfigurations(mobileOrderConfigurationRepository, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderLiveConfigurations m997get() {
        return newInstance((MobileOrderConfigurationRepository) this.mobileOrderConfigRepositoryProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
