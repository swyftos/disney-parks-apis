package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMenuModule_ProvideMenuRepositoryFactory implements e<MobileOrderMenuRepository> {
    private final j<MobileOrderMenuRepositoryImpl> implProvider;
    private final MobileOrderMenuModule module;

    private MobileOrderMenuModule_ProvideMenuRepositoryFactory(MobileOrderMenuModule mobileOrderMenuModule, j<MobileOrderMenuRepositoryImpl> jVar) {
        this.module = mobileOrderMenuModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMenuModule_ProvideMenuRepositoryFactory create(MobileOrderMenuModule mobileOrderMenuModule, j<MobileOrderMenuRepositoryImpl> jVar) {
        return new MobileOrderMenuModule_ProvideMenuRepositoryFactory(mobileOrderMenuModule, jVar);
    }

    public static MobileOrderMenuRepository provideMenuRepository(MobileOrderMenuModule mobileOrderMenuModule, MobileOrderMenuRepositoryImpl mobileOrderMenuRepositoryImpl) {
        return (MobileOrderMenuRepository) i.e(mobileOrderMenuModule.provideMenuRepository(mobileOrderMenuRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuRepository m213get() {
        return provideMenuRepository(this.module, (MobileOrderMenuRepositoryImpl) this.implProvider.get());
    }
}
