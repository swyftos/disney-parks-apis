package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class DisplayAllUnavailableUseCase_Factory implements e<DisplayAllUnavailableUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<InventoryCheckRepository> repositoryProvider;

    private DisplayAllUnavailableUseCase_Factory(j<InventoryCheckRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static DisplayAllUnavailableUseCase_Factory create(j<InventoryCheckRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new DisplayAllUnavailableUseCase_Factory(jVar, jVar2);
    }

    public static DisplayAllUnavailableUseCase newInstance(InventoryCheckRepository inventoryCheckRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new DisplayAllUnavailableUseCase(inventoryCheckRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisplayAllUnavailableUseCase m196get() {
        return newInstance((InventoryCheckRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
