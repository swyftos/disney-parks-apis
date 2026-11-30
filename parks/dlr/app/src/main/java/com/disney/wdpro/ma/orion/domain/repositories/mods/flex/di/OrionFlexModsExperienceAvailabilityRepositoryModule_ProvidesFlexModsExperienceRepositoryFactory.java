package com.disney.wdpro.ma.orion.domain.repositories.mods.flex.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsExperienceAvailabilityRepositoryModule_ProvidesFlexModsExperienceRepositoryFactory implements e<OrionFlexModsExperiencesAvailabilityRepository> {
    private final OrionFlexModsExperienceAvailabilityRepositoryModule module;
    private final j<OrionFlexModsExperiencesAvailabilityRepositoryImpl> orionFlexModsRepositoryProvider;

    private OrionFlexModsExperienceAvailabilityRepositoryModule_ProvidesFlexModsExperienceRepositoryFactory(OrionFlexModsExperienceAvailabilityRepositoryModule orionFlexModsExperienceAvailabilityRepositoryModule, j<OrionFlexModsExperiencesAvailabilityRepositoryImpl> jVar) {
        this.module = orionFlexModsExperienceAvailabilityRepositoryModule;
        this.orionFlexModsRepositoryProvider = jVar;
    }

    public static OrionFlexModsExperienceAvailabilityRepositoryModule_ProvidesFlexModsExperienceRepositoryFactory create(OrionFlexModsExperienceAvailabilityRepositoryModule orionFlexModsExperienceAvailabilityRepositoryModule, j<OrionFlexModsExperiencesAvailabilityRepositoryImpl> jVar) {
        return new OrionFlexModsExperienceAvailabilityRepositoryModule_ProvidesFlexModsExperienceRepositoryFactory(orionFlexModsExperienceAvailabilityRepositoryModule, jVar);
    }

    public static OrionFlexModsExperiencesAvailabilityRepository providesFlexModsExperienceRepository(OrionFlexModsExperienceAvailabilityRepositoryModule orionFlexModsExperienceAvailabilityRepositoryModule, OrionFlexModsExperiencesAvailabilityRepositoryImpl orionFlexModsExperiencesAvailabilityRepositoryImpl) {
        return (OrionFlexModsExperiencesAvailabilityRepository) i.e(orionFlexModsExperienceAvailabilityRepositoryModule.providesFlexModsExperienceRepository(orionFlexModsExperiencesAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsExperiencesAvailabilityRepository m58get() {
        return providesFlexModsExperienceRepository(this.module, (OrionFlexModsExperiencesAvailabilityRepositoryImpl) this.orionFlexModsRepositoryProvider.get());
    }
}
