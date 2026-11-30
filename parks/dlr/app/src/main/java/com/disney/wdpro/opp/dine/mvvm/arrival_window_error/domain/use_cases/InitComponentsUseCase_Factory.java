package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class InitComponentsUseCase_Factory implements e<InitComponentsUseCase> {
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private InitComponentsUseCase_Factory(j<MobileOrderArrivalWindowErrorRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static InitComponentsUseCase_Factory create(j<MobileOrderArrivalWindowErrorRepository> jVar) {
        return new InitComponentsUseCase_Factory(jVar);
    }

    public static InitComponentsUseCase newInstance(MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        return new InitComponentsUseCase(mobileOrderArrivalWindowErrorRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InitComponentsUseCase m18get() {
        return newInstance((MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get());
    }
}
