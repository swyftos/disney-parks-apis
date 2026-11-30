package com.disney.wdpro.opp.dine.mvvm.router.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ActiveOrdersUseCase_Factory implements e<ActiveOrdersUseCase> {
    private final j<MobileOrderRouterRepository> repositoryProvider;

    private ActiveOrdersUseCase_Factory(j<MobileOrderRouterRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static ActiveOrdersUseCase_Factory create(j<MobileOrderRouterRepository> jVar) {
        return new ActiveOrdersUseCase_Factory(jVar);
    }

    public static ActiveOrdersUseCase newInstance(MobileOrderRouterRepository mobileOrderRouterRepository) {
        return new ActiveOrdersUseCase(mobileOrderRouterRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActiveOrdersUseCase m315get() {
        return newInstance((MobileOrderRouterRepository) this.repositoryProvider.get());
    }
}
