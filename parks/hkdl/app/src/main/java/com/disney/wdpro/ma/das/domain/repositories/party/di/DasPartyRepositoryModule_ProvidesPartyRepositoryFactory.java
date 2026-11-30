package com.disney.wdpro.ma.das.domain.repositories.party.di;

import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepository;
import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyRepositoryModule_ProvidesPartyRepositoryFactory implements e<DasPartyRepository> {
    private final DasPartyRepositoryModule module;
    private final j<DasPartyRepositoryImpl> partyRepositoryImplProvider;

    private DasPartyRepositoryModule_ProvidesPartyRepositoryFactory(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasPartyRepositoryImpl> jVar) {
        this.module = dasPartyRepositoryModule;
        this.partyRepositoryImplProvider = jVar;
    }

    public static DasPartyRepositoryModule_ProvidesPartyRepositoryFactory create(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasPartyRepositoryImpl> jVar) {
        return new DasPartyRepositoryModule_ProvidesPartyRepositoryFactory(dasPartyRepositoryModule, jVar);
    }

    public static DasPartyRepository providesPartyRepository(DasPartyRepositoryModule dasPartyRepositoryModule, DasPartyRepositoryImpl dasPartyRepositoryImpl) {
        return (DasPartyRepository) i.e(dasPartyRepositoryModule.providesPartyRepository(dasPartyRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartyRepository m31get() {
        return providesPartyRepository(this.module, (DasPartyRepositoryImpl) this.partyRepositoryImplProvider.get());
    }
}
