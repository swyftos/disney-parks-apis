package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildArrivalWindowErrorHeaderUseCaseImpl_Factory implements e<BuildArrivalWindowErrorHeaderUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private BuildArrivalWindowErrorHeaderUseCaseImpl_Factory(j<MobileOrderCopyProvider> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2) {
        this.copyProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static BuildArrivalWindowErrorHeaderUseCaseImpl_Factory create(j<MobileOrderCopyProvider> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2) {
        return new BuildArrivalWindowErrorHeaderUseCaseImpl_Factory(jVar, jVar2);
    }

    public static BuildArrivalWindowErrorHeaderUseCaseImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        return new BuildArrivalWindowErrorHeaderUseCaseImpl(mobileOrderCopyProvider, mobileOrderArrivalWindowErrorRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildArrivalWindowErrorHeaderUseCaseImpl m16get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get());
    }
}
