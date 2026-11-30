package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusGetOrderDetailsUseCaseImpl_Factory implements e<OrionGeniePlusGetOrderDetailsUseCaseImpl> {
    private final j<OrionGeniePlusOrderRepository> repositoryProvider;

    private OrionGeniePlusGetOrderDetailsUseCaseImpl_Factory(j<OrionGeniePlusOrderRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusGetOrderDetailsUseCaseImpl_Factory create(j<OrionGeniePlusOrderRepository> jVar) {
        return new OrionGeniePlusGetOrderDetailsUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusGetOrderDetailsUseCaseImpl newInstance(OrionGeniePlusOrderRepository orionGeniePlusOrderRepository) {
        return new OrionGeniePlusGetOrderDetailsUseCaseImpl(orionGeniePlusOrderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusGetOrderDetailsUseCaseImpl m117get() {
        return newInstance((OrionGeniePlusOrderRepository) this.repositoryProvider.get());
    }
}
