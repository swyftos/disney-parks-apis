package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideInventoryCheckApiFactory implements e<InventoryCheckApi> {
    private final j<InventoryCheckApiImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideInventoryCheckApiFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<InventoryCheckApiImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideInventoryCheckApiFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<InventoryCheckApiImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideInventoryCheckApiFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static InventoryCheckApi provideInventoryCheckApi(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, InventoryCheckApiImpl inventoryCheckApiImpl) {
        return (InventoryCheckApi) i.e(mobileOrderCartFragmentModule.provideInventoryCheckApi(inventoryCheckApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckApi m60get() {
        return provideInventoryCheckApi(this.module, (InventoryCheckApiImpl) this.implProvider.get());
    }
}
