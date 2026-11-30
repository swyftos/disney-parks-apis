package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DiningTimesHelper;
import oo.a0;

/* JADX INFO: loaded from: classes33.dex */
public final class DineFacilityManagerImpl_Factory implements jm0.e<DineFacilityManagerImpl> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<DiningTimesHelper> diningTimesHelperProvider;
    private final jm0.j<x> mTimeProvider;
    private final jm0.j<a0> mealPeriodRepositoryProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private DineFacilityManagerImpl_Factory(jm0.j<x> jVar, jm0.j<a0> jVar2, jm0.j<DiningTimesHelper> jVar3, jm0.j<RemoteConfiguration> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        this.mTimeProvider = jVar;
        this.mealPeriodRepositoryProvider = jVar2;
        this.diningTimesHelperProvider = jVar3;
        this.remoteConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static DineFacilityManagerImpl_Factory create(jm0.j<x> jVar, jm0.j<a0> jVar2, jm0.j<DiningTimesHelper> jVar3, jm0.j<RemoteConfiguration> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        return new DineFacilityManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DineFacilityManagerImpl newInstance(x xVar, a0 a0Var, DiningTimesHelper diningTimesHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new DineFacilityManagerImpl(xVar, a0Var, diningTimesHelper, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineFacilityManagerImpl m546get() {
        return newInstance((x) this.mTimeProvider.get(), (a0) this.mealPeriodRepositoryProvider.get(), (DiningTimesHelper) this.diningTimesHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
