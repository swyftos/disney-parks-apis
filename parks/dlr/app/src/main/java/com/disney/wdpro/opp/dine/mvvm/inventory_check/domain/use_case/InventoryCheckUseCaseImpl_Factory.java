package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class InventoryCheckUseCaseImpl_Factory implements e<InventoryCheckUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderInventoryCheckEventRecorder> eventRecorderProvider;
    private final j<InventoryCheckRepository> inventoryCheckRepositoryProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;

    private InventoryCheckUseCaseImpl_Factory(j<MobileOrderLiveConfigurations> jVar, j<InventoryCheckRepository> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderInventoryCheckEventRecorder> jVar4) {
        this.liveConfigurationsProvider = jVar;
        this.inventoryCheckRepositoryProvider = jVar2;
        this.copyProvider = jVar3;
        this.eventRecorderProvider = jVar4;
    }

    public static InventoryCheckUseCaseImpl_Factory create(j<MobileOrderLiveConfigurations> jVar, j<InventoryCheckRepository> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderInventoryCheckEventRecorder> jVar4) {
        return new InventoryCheckUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static InventoryCheckUseCaseImpl newInstance(MobileOrderLiveConfigurations mobileOrderLiveConfigurations, InventoryCheckRepository inventoryCheckRepository, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        return new InventoryCheckUseCaseImpl(mobileOrderLiveConfigurations, inventoryCheckRepository, mobileOrderCopyProvider, mobileOrderInventoryCheckEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckUseCaseImpl m197get() {
        return newInstance((MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get(), (InventoryCheckRepository) this.inventoryCheckRepositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderInventoryCheckEventRecorder) this.eventRecorderProvider.get());
    }
}
