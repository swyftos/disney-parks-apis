package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusDeleteOrderItemUseCaseImpl_Factory implements e<OrionGeniePlusDeleteOrderItemUseCaseImpl> {
    private final j<OrionGeniePlusOrderRepository> repositoryProvider;

    private OrionGeniePlusDeleteOrderItemUseCaseImpl_Factory(j<OrionGeniePlusOrderRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusDeleteOrderItemUseCaseImpl_Factory create(j<OrionGeniePlusOrderRepository> jVar) {
        return new OrionGeniePlusDeleteOrderItemUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusDeleteOrderItemUseCaseImpl newInstance(OrionGeniePlusOrderRepository orionGeniePlusOrderRepository) {
        return new OrionGeniePlusDeleteOrderItemUseCaseImpl(orionGeniePlusOrderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusDeleteOrderItemUseCaseImpl m116get() {
        return newInstance((OrionGeniePlusOrderRepository) this.repositoryProvider.get());
    }
}
