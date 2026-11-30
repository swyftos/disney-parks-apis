package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class DeleteProductUseCase_Factory implements e<DeleteProductUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private DeleteProductUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static DeleteProductUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new DeleteProductUseCase_Factory(jVar, jVar2);
    }

    public static DeleteProductUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new DeleteProductUseCase(mobileOrderDinePlanCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeleteProductUseCase m101get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
