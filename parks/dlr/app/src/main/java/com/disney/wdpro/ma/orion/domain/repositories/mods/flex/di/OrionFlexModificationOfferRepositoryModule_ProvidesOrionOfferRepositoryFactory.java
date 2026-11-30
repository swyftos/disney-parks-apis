package com.disney.wdpro.ma.orion.domain.repositories.mods.flex.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionModificationOfferRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModificationOfferRepositoryModule_ProvidesOrionOfferRepositoryFactory implements e<OrionFlexModsOfferRepository> {
    private final j<OrionModificationOfferRepositoryImpl> implProvider;
    private final OrionFlexModificationOfferRepositoryModule module;

    private OrionFlexModificationOfferRepositoryModule_ProvidesOrionOfferRepositoryFactory(OrionFlexModificationOfferRepositoryModule orionFlexModificationOfferRepositoryModule, j<OrionModificationOfferRepositoryImpl> jVar) {
        this.module = orionFlexModificationOfferRepositoryModule;
        this.implProvider = jVar;
    }

    public static OrionFlexModificationOfferRepositoryModule_ProvidesOrionOfferRepositoryFactory create(OrionFlexModificationOfferRepositoryModule orionFlexModificationOfferRepositoryModule, j<OrionModificationOfferRepositoryImpl> jVar) {
        return new OrionFlexModificationOfferRepositoryModule_ProvidesOrionOfferRepositoryFactory(orionFlexModificationOfferRepositoryModule, jVar);
    }

    public static OrionFlexModsOfferRepository providesOrionOfferRepository(OrionFlexModificationOfferRepositoryModule orionFlexModificationOfferRepositoryModule, OrionModificationOfferRepositoryImpl orionModificationOfferRepositoryImpl) {
        return (OrionFlexModsOfferRepository) i.e(orionFlexModificationOfferRepositoryModule.providesOrionOfferRepository(orionModificationOfferRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsOfferRepository m57get() {
        return providesOrionOfferRepository(this.module, (OrionModificationOfferRepositoryImpl) this.implProvider.get());
    }
}
