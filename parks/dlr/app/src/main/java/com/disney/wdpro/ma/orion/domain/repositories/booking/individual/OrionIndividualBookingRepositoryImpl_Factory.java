package com.disney.wdpro.ma.orion.domain.repositories.booking.individual;

import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionIndividualBookingRepositoryImpl_Factory implements e<OrionIndividualBookingRepositoryImpl> {
    private final j<IndividualsResource> individualsResourceProvider;
    private final j<OrionBookingInformationFromResponseMapper> mapBookingInformationProvider;

    private OrionIndividualBookingRepositoryImpl_Factory(j<IndividualsResource> jVar, j<OrionBookingInformationFromResponseMapper> jVar2) {
        this.individualsResourceProvider = jVar;
        this.mapBookingInformationProvider = jVar2;
    }

    public static OrionIndividualBookingRepositoryImpl_Factory create(j<IndividualsResource> jVar, j<OrionBookingInformationFromResponseMapper> jVar2) {
        return new OrionIndividualBookingRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionIndividualBookingRepositoryImpl newInstance(IndividualsResource individualsResource, OrionBookingInformationFromResponseMapper orionBookingInformationFromResponseMapper) {
        return new OrionIndividualBookingRepositoryImpl(individualsResource, orionBookingInformationFromResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualBookingRepositoryImpl m15get() {
        return newInstance((IndividualsResource) this.individualsResourceProvider.get(), (OrionBookingInformationFromResponseMapper) this.mapBookingInformationProvider.get());
    }
}
