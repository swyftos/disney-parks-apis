package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FreezeArrivalTimeWindowUseCase_Factory implements e<FreezeArrivalTimeWindowUseCase> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderHomeResourceWrapper> homeScreenResourceWrapperProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<MobileOrderArrivalWindowsRepository> repositoryProvider;

    private FreezeArrivalTimeWindowUseCase_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeResourceWrapper> jVar4) {
        this.repositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileOrderCopyProvider = jVar3;
        this.homeScreenResourceWrapperProvider = jVar4;
    }

    public static FreezeArrivalTimeWindowUseCase_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeResourceWrapper> jVar4) {
        return new FreezeArrivalTimeWindowUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FreezeArrivalTimeWindowUseCase newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, f fVar, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper) {
        return new FreezeArrivalTimeWindowUseCase(mobileOrderArrivalWindowsRepository, fVar, mobileOrderCopyProvider, mobileOrderHomeResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FreezeArrivalTimeWindowUseCase m152get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.repositoryProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (MobileOrderHomeResourceWrapper) this.homeScreenResourceWrapperProvider.get());
    }
}
