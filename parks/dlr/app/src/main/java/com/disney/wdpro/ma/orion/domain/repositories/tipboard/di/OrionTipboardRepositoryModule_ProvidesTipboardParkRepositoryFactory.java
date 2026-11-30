package com.disney.wdpro.ma.orion.domain.repositories.tipboard.di;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionTipboardRepositoryModule_ProvidesTipboardParkRepositoryFactory implements e<OrionTipBoardParksAvailabilityRepository> {
    private final OrionTipboardRepositoryModule module;
    private final j<OrionTipBoardParksAvailabilityRepositoryImpl> repositoryProvider;

    private OrionTipboardRepositoryModule_ProvidesTipboardParkRepositoryFactory(OrionTipboardRepositoryModule orionTipboardRepositoryModule, j<OrionTipBoardParksAvailabilityRepositoryImpl> jVar) {
        this.module = orionTipboardRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionTipboardRepositoryModule_ProvidesTipboardParkRepositoryFactory create(OrionTipboardRepositoryModule orionTipboardRepositoryModule, j<OrionTipBoardParksAvailabilityRepositoryImpl> jVar) {
        return new OrionTipboardRepositoryModule_ProvidesTipboardParkRepositoryFactory(orionTipboardRepositoryModule, jVar);
    }

    public static OrionTipBoardParksAvailabilityRepository providesTipboardParkRepository(OrionTipboardRepositoryModule orionTipboardRepositoryModule, OrionTipBoardParksAvailabilityRepositoryImpl orionTipBoardParksAvailabilityRepositoryImpl) {
        return (OrionTipBoardParksAvailabilityRepository) i.e(orionTipboardRepositoryModule.providesTipboardParkRepository(orionTipBoardParksAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardParksAvailabilityRepository m102get() {
        return providesTipboardParkRepository(this.module, (OrionTipBoardParksAvailabilityRepositoryImpl) this.repositoryProvider.get());
    }
}
