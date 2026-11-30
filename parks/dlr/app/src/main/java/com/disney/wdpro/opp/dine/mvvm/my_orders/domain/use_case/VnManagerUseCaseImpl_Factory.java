package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class VnManagerUseCaseImpl_Factory implements e<VnManagerUseCaseImpl> {
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<VnRepository> vnRepositoryProvider;

    private VnManagerUseCaseImpl_Factory(j<VnRepository> jVar, j<MobileOrderLiveConfigurations> jVar2) {
        this.vnRepositoryProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static VnManagerUseCaseImpl_Factory create(j<VnRepository> jVar, j<MobileOrderLiveConfigurations> jVar2) {
        return new VnManagerUseCaseImpl_Factory(jVar, jVar2);
    }

    public static VnManagerUseCaseImpl newInstance(VnRepository vnRepository, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new VnManagerUseCaseImpl(vnRepository, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManagerUseCaseImpl m244get() {
        return newInstance((VnRepository) this.vnRepositoryProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
