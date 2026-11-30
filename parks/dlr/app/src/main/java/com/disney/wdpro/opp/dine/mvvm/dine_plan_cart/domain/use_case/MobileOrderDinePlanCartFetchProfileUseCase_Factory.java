package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFetchProfileUseCase_Factory implements e<MobileOrderDinePlanCartFetchProfileUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderBaseCartRepository> repositoryProvider;

    private MobileOrderDinePlanCartFetchProfileUseCase_Factory(j<MobileOrderBaseCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static MobileOrderDinePlanCartFetchProfileUseCase_Factory create(j<MobileOrderBaseCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new MobileOrderDinePlanCartFetchProfileUseCase_Factory(jVar, jVar2);
    }

    public static MobileOrderDinePlanCartFetchProfileUseCase newInstance(MobileOrderBaseCartRepository mobileOrderBaseCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderDinePlanCartFetchProfileUseCase(mobileOrderBaseCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartFetchProfileUseCase m109get() {
        return newInstance((MobileOrderBaseCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
