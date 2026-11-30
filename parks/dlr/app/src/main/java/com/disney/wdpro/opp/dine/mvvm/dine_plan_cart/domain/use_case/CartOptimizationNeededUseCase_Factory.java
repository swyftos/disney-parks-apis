package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class CartOptimizationNeededUseCase_Factory implements e<CartOptimizationNeededUseCase> {
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private CartOptimizationNeededUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static CartOptimizationNeededUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar) {
        return new CartOptimizationNeededUseCase_Factory(jVar);
    }

    public static CartOptimizationNeededUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new CartOptimizationNeededUseCase(mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartOptimizationNeededUseCase m100get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
