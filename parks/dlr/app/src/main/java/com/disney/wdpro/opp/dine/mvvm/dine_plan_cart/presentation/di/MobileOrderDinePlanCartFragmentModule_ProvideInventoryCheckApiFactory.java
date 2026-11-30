package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckApiFactory implements e<InventoryCheckApi> {
    private final j<InventoryCheckApiImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckApiFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<InventoryCheckApiImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckApiFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<InventoryCheckApiImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideInventoryCheckApiFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static InventoryCheckApi provideInventoryCheckApi(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, InventoryCheckApiImpl inventoryCheckApiImpl) {
        return (InventoryCheckApi) i.e(mobileOrderDinePlanCartFragmentModule.provideInventoryCheckApi(inventoryCheckApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckApi m132get() {
        return provideInventoryCheckApi(this.module, (InventoryCheckApiImpl) this.implProvider.get());
    }
}
