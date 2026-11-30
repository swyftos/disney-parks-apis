package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildFacilityAndGuestCouponMapUseCase_Factory implements e<BuildFacilityAndGuestCouponMapUseCase> {
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private BuildFacilityAndGuestCouponMapUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static BuildFacilityAndGuestCouponMapUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar) {
        return new BuildFacilityAndGuestCouponMapUseCase_Factory(jVar);
    }

    public static BuildFacilityAndGuestCouponMapUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new BuildFacilityAndGuestCouponMapUseCase(mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildFacilityAndGuestCouponMapUseCase m98get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
