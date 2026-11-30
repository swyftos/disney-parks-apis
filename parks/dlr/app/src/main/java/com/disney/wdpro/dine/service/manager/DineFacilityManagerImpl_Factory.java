package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DiningTimesHelper;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineFacilityManagerImpl_Factory implements tk0.e<DineFacilityManagerImpl> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<DiningTimesHelper> diningTimesHelperProvider;
    private final tk0.j<x> mTimeProvider;
    private final tk0.j<z> mealPeriodRepositoryProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private DineFacilityManagerImpl_Factory(tk0.j<x> jVar, tk0.j<z> jVar2, tk0.j<DiningTimesHelper> jVar3, tk0.j<RemoteConfiguration> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        this.mTimeProvider = jVar;
        this.mealPeriodRepositoryProvider = jVar2;
        this.diningTimesHelperProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static DineFacilityManagerImpl_Factory create(tk0.j<x> jVar, tk0.j<z> jVar2, tk0.j<DiningTimesHelper> jVar3, tk0.j<RemoteConfiguration> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        return new DineFacilityManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DineFacilityManagerImpl newInstance(x xVar, z zVar, DiningTimesHelper diningTimesHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new DineFacilityManagerImpl(xVar, zVar, diningTimesHelper, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineFacilityManagerImpl m466get() {
        return newInstance((x) this.mTimeProvider.get(), (z) this.mealPeriodRepositoryProvider.get(), (DiningTimesHelper) this.diningTimesHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
