package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionDeleteFlexModsOfferUseCaseImpl_Factory implements e<OrionDeleteFlexModsOfferUseCaseImpl> {
    private final j<OrionOfferRepository> offerRepositoryProvider;

    private OrionDeleteFlexModsOfferUseCaseImpl_Factory(j<OrionOfferRepository> jVar) {
        this.offerRepositoryProvider = jVar;
    }

    public static OrionDeleteFlexModsOfferUseCaseImpl_Factory create(j<OrionOfferRepository> jVar) {
        return new OrionDeleteFlexModsOfferUseCaseImpl_Factory(jVar);
    }

    public static OrionDeleteFlexModsOfferUseCaseImpl newInstance(OrionOfferRepository orionOfferRepository) {
        return new OrionDeleteFlexModsOfferUseCaseImpl(orionOfferRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeleteFlexModsOfferUseCaseImpl m113get() {
        return newInstance((OrionOfferRepository) this.offerRepositoryProvider.get());
    }
}
