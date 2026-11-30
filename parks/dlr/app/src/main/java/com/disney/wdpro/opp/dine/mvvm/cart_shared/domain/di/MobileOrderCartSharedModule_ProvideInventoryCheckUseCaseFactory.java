package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartSharedModule_ProvideInventoryCheckUseCaseFactory implements e<InventoryCheckUseCase> {
    private final j<InventoryCheckUseCaseImpl> implProvider;
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProvideInventoryCheckUseCaseFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<InventoryCheckUseCaseImpl> jVar) {
        this.module = mobileOrderCartSharedModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartSharedModule_ProvideInventoryCheckUseCaseFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<InventoryCheckUseCaseImpl> jVar) {
        return new MobileOrderCartSharedModule_ProvideInventoryCheckUseCaseFactory(mobileOrderCartSharedModule, jVar);
    }

    public static InventoryCheckUseCase provideInventoryCheckUseCase(MobileOrderCartSharedModule mobileOrderCartSharedModule, InventoryCheckUseCaseImpl inventoryCheckUseCaseImpl) {
        return (InventoryCheckUseCase) i.e(mobileOrderCartSharedModule.provideInventoryCheckUseCase(inventoryCheckUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckUseCase m70get() {
        return provideInventoryCheckUseCase(this.module, (InventoryCheckUseCaseImpl) this.implProvider.get());
    }
}
