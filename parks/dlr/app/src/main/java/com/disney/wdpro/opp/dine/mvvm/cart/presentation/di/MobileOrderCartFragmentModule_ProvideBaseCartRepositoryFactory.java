package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepositoryImpl;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideBaseCartRepositoryFactory implements e<MobileOrderBaseCartRepository> {
    private final j<MobileOrderCartRepositoryImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideBaseCartRepositoryFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartRepositoryImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideBaseCartRepositoryFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartRepositoryImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideBaseCartRepositoryFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static MobileOrderBaseCartRepository provideBaseCartRepository(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, MobileOrderCartRepositoryImpl mobileOrderCartRepositoryImpl) {
        return (MobileOrderBaseCartRepository) i.e(mobileOrderCartFragmentModule.provideBaseCartRepository(mobileOrderCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderBaseCartRepository m54get() {
        return provideBaseCartRepository(this.module, (MobileOrderCartRepositoryImpl) this.implProvider.get());
    }
}
