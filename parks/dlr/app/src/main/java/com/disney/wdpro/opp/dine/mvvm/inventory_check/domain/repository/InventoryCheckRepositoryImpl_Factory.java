package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class InventoryCheckRepositoryImpl_Factory implements e<InventoryCheckRepositoryImpl> {
    private final j<InventoryCheckApi> apiProvider;
    private final j<OppSession> oppSessionProvider;

    private InventoryCheckRepositoryImpl_Factory(j<InventoryCheckApi> jVar, j<OppSession> jVar2) {
        this.apiProvider = jVar;
        this.oppSessionProvider = jVar2;
    }

    public static InventoryCheckRepositoryImpl_Factory create(j<InventoryCheckApi> jVar, j<OppSession> jVar2) {
        return new InventoryCheckRepositoryImpl_Factory(jVar, jVar2);
    }

    public static InventoryCheckRepositoryImpl newInstance(InventoryCheckApi inventoryCheckApi, OppSession oppSession) {
        return new InventoryCheckRepositoryImpl(inventoryCheckApi, oppSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckRepositoryImpl m195get() {
        return newInstance((InventoryCheckApi) this.apiProvider.get(), (OppSession) this.oppSessionProvider.get());
    }
}
