package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperiencesModalViewItemsFactory_Factory implements e<OrionBookedExperiencesModalViewItemsFactory> {
    private final j<OrionFlexBookedExperienceOptionItemsFactoryImpl> gplusOptionItemsFactoryProvider;
    private final j<OrionIndividualLLBookedExperienceOptionItemsFactory> individualLLOptionItemsFactoryProvider;
    private final j<OrionVirtualQueueBookedExperienceOptionItemsFactory> virtualQueueOptionItemsFactoryProvider;

    private OrionBookedExperiencesModalViewItemsFactory_Factory(j<OrionFlexBookedExperienceOptionItemsFactoryImpl> jVar, j<OrionIndividualLLBookedExperienceOptionItemsFactory> jVar2, j<OrionVirtualQueueBookedExperienceOptionItemsFactory> jVar3) {
        this.gplusOptionItemsFactoryProvider = jVar;
        this.individualLLOptionItemsFactoryProvider = jVar2;
        this.virtualQueueOptionItemsFactoryProvider = jVar3;
    }

    public static OrionBookedExperiencesModalViewItemsFactory_Factory create(j<OrionFlexBookedExperienceOptionItemsFactoryImpl> jVar, j<OrionIndividualLLBookedExperienceOptionItemsFactory> jVar2, j<OrionVirtualQueueBookedExperienceOptionItemsFactory> jVar3) {
        return new OrionBookedExperiencesModalViewItemsFactory_Factory(jVar, jVar2, jVar3);
    }

    public static OrionBookedExperiencesModalViewItemsFactory newInstance(OrionFlexBookedExperienceOptionItemsFactoryImpl orionFlexBookedExperienceOptionItemsFactoryImpl, OrionIndividualLLBookedExperienceOptionItemsFactory orionIndividualLLBookedExperienceOptionItemsFactory, OrionVirtualQueueBookedExperienceOptionItemsFactory orionVirtualQueueBookedExperienceOptionItemsFactory) {
        return new OrionBookedExperiencesModalViewItemsFactory(orionFlexBookedExperienceOptionItemsFactoryImpl, orionIndividualLLBookedExperienceOptionItemsFactory, orionVirtualQueueBookedExperienceOptionItemsFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperiencesModalViewItemsFactory m28get() {
        return newInstance((OrionFlexBookedExperienceOptionItemsFactoryImpl) this.gplusOptionItemsFactoryProvider.get(), (OrionIndividualLLBookedExperienceOptionItemsFactory) this.individualLLOptionItemsFactoryProvider.get(), (OrionVirtualQueueBookedExperienceOptionItemsFactory) this.virtualQueueOptionItemsFactoryProvider.get());
    }
}
