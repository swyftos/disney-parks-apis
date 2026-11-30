package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetAllCartEntriesIdUseCase_Factory implements e<GetAllCartEntriesIdUseCase> {
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private GetAllCartEntriesIdUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static GetAllCartEntriesIdUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar) {
        return new GetAllCartEntriesIdUseCase_Factory(jVar);
    }

    public static GetAllCartEntriesIdUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new GetAllCartEntriesIdUseCase(mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetAllCartEntriesIdUseCase m104get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
