package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideInventoryCheckRepositoryFactory implements e<InventoryCheckRepository> {
    private final j<InventoryCheckRepositoryImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideInventoryCheckRepositoryFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<InventoryCheckRepositoryImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideInventoryCheckRepositoryFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<InventoryCheckRepositoryImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideInventoryCheckRepositoryFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static InventoryCheckRepository provideInventoryCheckRepository(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, InventoryCheckRepositoryImpl inventoryCheckRepositoryImpl) {
        return (InventoryCheckRepository) i.e(mobileOrderCartFragmentModule.provideInventoryCheckRepository(inventoryCheckRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckRepository m62get() {
        return provideInventoryCheckRepository(this.module, (InventoryCheckRepositoryImpl) this.implProvider.get());
    }
}
