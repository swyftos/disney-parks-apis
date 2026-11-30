package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideRepositoryFactory implements e<MobileOrderDinePlanCartRepository> {
    private final j<MobileOrderDinePlanCartRepositoryImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideRepositoryFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideRepositoryFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideRepositoryFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderDinePlanCartRepository provideRepository(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartRepositoryImpl mobileOrderDinePlanCartRepositoryImpl) {
        return (MobileOrderDinePlanCartRepository) i.e(mobileOrderDinePlanCartFragmentModule.provideRepository(mobileOrderDinePlanCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartRepository m138get() {
        return provideRepository(this.module, (MobileOrderDinePlanCartRepositoryImpl) this.implProvider.get());
    }
}
