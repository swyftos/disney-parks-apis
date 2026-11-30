package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetCartEntryUseCase_Factory implements e<GetCartEntryUseCase> {
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private GetCartEntryUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static GetCartEntryUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar) {
        return new GetCartEntryUseCase_Factory(jVar);
    }

    public static GetCartEntryUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new GetCartEntryUseCase(mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCartEntryUseCase m106get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
