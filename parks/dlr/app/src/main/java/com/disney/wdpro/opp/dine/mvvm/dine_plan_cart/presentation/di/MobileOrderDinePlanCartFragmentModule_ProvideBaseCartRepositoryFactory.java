package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideBaseCartRepositoryFactory implements e<MobileOrderBaseCartRepository> {
    private final j<MobileOrderDinePlanCartRepositoryImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideBaseCartRepositoryFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideBaseCartRepositoryFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideBaseCartRepositoryFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderBaseCartRepository provideBaseCartRepository(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartRepositoryImpl mobileOrderDinePlanCartRepositoryImpl) {
        return (MobileOrderBaseCartRepository) i.e(mobileOrderDinePlanCartFragmentModule.provideBaseCartRepository(mobileOrderDinePlanCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderBaseCartRepository m128get() {
        return provideBaseCartRepository(this.module, (MobileOrderDinePlanCartRepositoryImpl) this.implProvider.get());
    }
}
