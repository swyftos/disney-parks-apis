package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import com.disney.wdpro.ma.support.facility.MAFacilityRepository;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsSelectionConfirmedViewTypeFactory_Factory implements jm0.e<OrionFlexModsSelectionConfirmedViewTypeFactory> {
    private final jm0.j<MAFacilityRepository> facilityRepositoryProvider;

    private OrionFlexModsSelectionConfirmedViewTypeFactory_Factory(jm0.j<MAFacilityRepository> jVar) {
        this.facilityRepositoryProvider = jVar;
    }

    public static OrionFlexModsSelectionConfirmedViewTypeFactory_Factory create(jm0.j<MAFacilityRepository> jVar) {
        return new OrionFlexModsSelectionConfirmedViewTypeFactory_Factory(jVar);
    }

    public static OrionFlexModsSelectionConfirmedViewTypeFactory newInstance(MAFacilityRepository mAFacilityRepository) {
        return new OrionFlexModsSelectionConfirmedViewTypeFactory(mAFacilityRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsSelectionConfirmedViewTypeFactory m398get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get());
    }
}
