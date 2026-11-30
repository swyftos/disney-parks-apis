package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGeniePlusV2DeleteOrderUseCaseImpl_Factory implements e<OrionGeniePlusV2DeleteOrderUseCaseImpl> {
    private final j<OrionGeniePlusOrderRepository> orderRepositoryProvider;

    private OrionGeniePlusV2DeleteOrderUseCaseImpl_Factory(j<OrionGeniePlusOrderRepository> jVar) {
        this.orderRepositoryProvider = jVar;
    }

    public static OrionGeniePlusV2DeleteOrderUseCaseImpl_Factory create(j<OrionGeniePlusOrderRepository> jVar) {
        return new OrionGeniePlusV2DeleteOrderUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusV2DeleteOrderUseCaseImpl newInstance(OrionGeniePlusOrderRepository orionGeniePlusOrderRepository) {
        return new OrionGeniePlusV2DeleteOrderUseCaseImpl(orionGeniePlusOrderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2DeleteOrderUseCaseImpl m118get() {
        return newInstance((OrionGeniePlusOrderRepository) this.orderRepositoryProvider.get());
    }
}
