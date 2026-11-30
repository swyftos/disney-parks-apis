package com.disney.wdpro.ma.orion.domain.repositories.pam.payment;

import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOrderInformationRepositoryImpl_Factory implements e<OrionOrderInformationRepositoryImpl> {
    private final j<GenieResource> genieResourceProvider;
    private final j<IndividualsResource> individualsResourceProvider;
    private final j<OrionOrderInformationFromOrderResponseMapper> mapOrderInformationFromOrderResponseProvider;

    private OrionOrderInformationRepositoryImpl_Factory(j<OrionOrderInformationFromOrderResponseMapper> jVar, j<IndividualsResource> jVar2, j<GenieResource> jVar3) {
        this.mapOrderInformationFromOrderResponseProvider = jVar;
        this.individualsResourceProvider = jVar2;
        this.genieResourceProvider = jVar3;
    }

    public static OrionOrderInformationRepositoryImpl_Factory create(j<OrionOrderInformationFromOrderResponseMapper> jVar, j<IndividualsResource> jVar2, j<GenieResource> jVar3) {
        return new OrionOrderInformationRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionOrderInformationRepositoryImpl newInstance(OrionOrderInformationFromOrderResponseMapper orionOrderInformationFromOrderResponseMapper, IndividualsResource individualsResource, GenieResource genieResource) {
        return new OrionOrderInformationRepositoryImpl(orionOrderInformationFromOrderResponseMapper, individualsResource, genieResource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationRepositoryImpl m70get() {
        return newInstance((OrionOrderInformationFromOrderResponseMapper) this.mapOrderInformationFromOrderResponseProvider.get(), (IndividualsResource) this.individualsResourceProvider.get(), (GenieResource) this.genieResourceProvider.get());
    }
}
