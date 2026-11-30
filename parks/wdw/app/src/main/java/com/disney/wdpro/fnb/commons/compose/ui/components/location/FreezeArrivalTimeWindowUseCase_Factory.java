package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class FreezeArrivalTimeWindowUseCase_Factory implements e<FreezeArrivalTimeWindowUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderHomeResourceWrapper> homeScreenResourceWrapperProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<MobileOrderArrivalWindowsRepository> repositoryProvider;

    private FreezeArrivalTimeWindowUseCase_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeResourceWrapper> jVar4) {
        this.repositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.mobileOrderCopyProvider = jVar3;
        this.homeScreenResourceWrapperProvider = jVar4;
    }

    public static FreezeArrivalTimeWindowUseCase_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeResourceWrapper> jVar4) {
        return new FreezeArrivalTimeWindowUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FreezeArrivalTimeWindowUseCase newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, AuthenticationManager authenticationManager, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper) {
        return new FreezeArrivalTimeWindowUseCase(mobileOrderArrivalWindowsRepository, authenticationManager, mobileOrderCopyProvider, mobileOrderHomeResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FreezeArrivalTimeWindowUseCase m152get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.repositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (MobileOrderHomeResourceWrapper) this.homeScreenResourceWrapperProvider.get());
    }
}
