package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusV2OrderCheckoutUseCaseImpl_Factory implements e<OrionGeniePlusV2OrderCheckoutUseCaseImpl> {
    private final j<OrionGeniePlusOrderRepository> repositoryProvider;

    private OrionGeniePlusV2OrderCheckoutUseCaseImpl_Factory(j<OrionGeniePlusOrderRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusV2OrderCheckoutUseCaseImpl_Factory create(j<OrionGeniePlusOrderRepository> jVar) {
        return new OrionGeniePlusV2OrderCheckoutUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusV2OrderCheckoutUseCaseImpl newInstance(OrionGeniePlusOrderRepository orionGeniePlusOrderRepository) {
        return new OrionGeniePlusV2OrderCheckoutUseCaseImpl(orionGeniePlusOrderRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2OrderCheckoutUseCaseImpl m120get() {
        return newInstance((OrionGeniePlusOrderRepository) this.repositoryProvider.get());
    }
}
