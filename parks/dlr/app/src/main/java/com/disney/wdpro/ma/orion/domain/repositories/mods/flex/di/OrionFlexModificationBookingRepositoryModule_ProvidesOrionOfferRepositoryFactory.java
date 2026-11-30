package com.disney.wdpro.ma.orion.domain.repositories.mods.flex.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModificationBookingRepositoryModule_ProvidesOrionOfferRepositoryFactory implements e<OrionFlexModsBookingRepository> {
    private final j<OrionFlexModsBookingRepositoryImpl> implProvider;
    private final OrionFlexModificationBookingRepositoryModule module;

    private OrionFlexModificationBookingRepositoryModule_ProvidesOrionOfferRepositoryFactory(OrionFlexModificationBookingRepositoryModule orionFlexModificationBookingRepositoryModule, j<OrionFlexModsBookingRepositoryImpl> jVar) {
        this.module = orionFlexModificationBookingRepositoryModule;
        this.implProvider = jVar;
    }

    public static OrionFlexModificationBookingRepositoryModule_ProvidesOrionOfferRepositoryFactory create(OrionFlexModificationBookingRepositoryModule orionFlexModificationBookingRepositoryModule, j<OrionFlexModsBookingRepositoryImpl> jVar) {
        return new OrionFlexModificationBookingRepositoryModule_ProvidesOrionOfferRepositoryFactory(orionFlexModificationBookingRepositoryModule, jVar);
    }

    public static OrionFlexModsBookingRepository providesOrionOfferRepository(OrionFlexModificationBookingRepositoryModule orionFlexModificationBookingRepositoryModule, OrionFlexModsBookingRepositoryImpl orionFlexModsBookingRepositoryImpl) {
        return (OrionFlexModsBookingRepository) i.e(orionFlexModificationBookingRepositoryModule.providesOrionOfferRepository(orionFlexModsBookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsBookingRepository m56get() {
        return providesOrionOfferRepository(this.module, (OrionFlexModsBookingRepositoryImpl) this.implProvider.get());
    }
}
