package com.disney.wdpro.ma.detail.domain.repositories.details.di;

import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsRepositoryModule_ProvideParkPassEntitlementRepositoryFactory implements e<DetailsEntitlementRepository> {
    private final j<DetailsEntitlementRepositoryImpl> entitlementsRepositoryProvider;
    private final MAParkPassDetailsRepositoryModule module;

    private MAParkPassDetailsRepositoryModule_ProvideParkPassEntitlementRepositoryFactory(MAParkPassDetailsRepositoryModule mAParkPassDetailsRepositoryModule, j<DetailsEntitlementRepositoryImpl> jVar) {
        this.module = mAParkPassDetailsRepositoryModule;
        this.entitlementsRepositoryProvider = jVar;
    }

    public static MAParkPassDetailsRepositoryModule_ProvideParkPassEntitlementRepositoryFactory create(MAParkPassDetailsRepositoryModule mAParkPassDetailsRepositoryModule, j<DetailsEntitlementRepositoryImpl> jVar) {
        return new MAParkPassDetailsRepositoryModule_ProvideParkPassEntitlementRepositoryFactory(mAParkPassDetailsRepositoryModule, jVar);
    }

    public static DetailsEntitlementRepository provideParkPassEntitlementRepository(MAParkPassDetailsRepositoryModule mAParkPassDetailsRepositoryModule, DetailsEntitlementRepositoryImpl detailsEntitlementRepositoryImpl) {
        return (DetailsEntitlementRepository) i.e(mAParkPassDetailsRepositoryModule.provideParkPassEntitlementRepository(detailsEntitlementRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementRepository m20get() {
        return provideParkPassEntitlementRepository(this.module, (DetailsEntitlementRepositoryImpl) this.entitlementsRepositoryProvider.get());
    }
}
