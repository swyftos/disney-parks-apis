package com.disney.wdpro.opp.dine.mvvm.router.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepository;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterActivityModule_ProvideMobileOrderRouterRepositoryFactory implements e<MobileOrderRouterRepository> {
    private final j<MobileOrderRouterRepositoryImpl> implProvider;
    private final MobileOrderRouterActivityModule module;

    private MobileOrderRouterActivityModule_ProvideMobileOrderRouterRepositoryFactory(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, j<MobileOrderRouterRepositoryImpl> jVar) {
        this.module = mobileOrderRouterActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderRouterActivityModule_ProvideMobileOrderRouterRepositoryFactory create(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, j<MobileOrderRouterRepositoryImpl> jVar) {
        return new MobileOrderRouterActivityModule_ProvideMobileOrderRouterRepositoryFactory(mobileOrderRouterActivityModule, jVar);
    }

    public static MobileOrderRouterRepository provideMobileOrderRouterRepository(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, MobileOrderRouterRepositoryImpl mobileOrderRouterRepositoryImpl) {
        return (MobileOrderRouterRepository) i.e(mobileOrderRouterActivityModule.provideMobileOrderRouterRepository(mobileOrderRouterRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderRouterRepository m320get() {
        return provideMobileOrderRouterRepository(this.module, (MobileOrderRouterRepositoryImpl) this.implProvider.get());
    }
}
