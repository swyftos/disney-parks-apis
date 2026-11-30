package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckRepositoryFactory implements e<InventoryCheckRepository> {
    private final j<InventoryCheckRepositoryImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckRepositoryFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<InventoryCheckRepositoryImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckRepositoryFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<InventoryCheckRepositoryImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckRepositoryFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static InventoryCheckRepository provideInventoryCheckRepository(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, InventoryCheckRepositoryImpl inventoryCheckRepositoryImpl) {
        return (InventoryCheckRepository) i.e(mobileOrderDinePlanCartFragmentModule.provideInventoryCheckRepository(inventoryCheckRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckRepository m134get() {
        return provideInventoryCheckRepository(this.module, (InventoryCheckRepositoryImpl) this.implProvider.get());
    }
}
