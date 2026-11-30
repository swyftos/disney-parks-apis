package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildHeaderWithCartSizeUseCase_Factory implements e<BuildHeaderWithCartSizeUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private BuildHeaderWithCartSizeUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static BuildHeaderWithCartSizeUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new BuildHeaderWithCartSizeUseCase_Factory(jVar, jVar2);
    }

    public static BuildHeaderWithCartSizeUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new BuildHeaderWithCartSizeUseCase(mobileOrderDinePlanCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildHeaderWithCartSizeUseCase m99get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
