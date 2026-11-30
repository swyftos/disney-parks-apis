package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideCartRepositoryFactory implements e<MobileOrderCartRepository> {
    private final j<MobileOrderCartRepositoryImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideCartRepositoryFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartRepositoryImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideCartRepositoryFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartRepositoryImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideCartRepositoryFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static MobileOrderCartRepository provideCartRepository(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, MobileOrderCartRepositoryImpl mobileOrderCartRepositoryImpl) {
        return (MobileOrderCartRepository) i.e(mobileOrderCartFragmentModule.provideCartRepository(mobileOrderCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartRepository m55get() {
        return provideCartRepository(this.module, (MobileOrderCartRepositoryImpl) this.implProvider.get());
    }
}
