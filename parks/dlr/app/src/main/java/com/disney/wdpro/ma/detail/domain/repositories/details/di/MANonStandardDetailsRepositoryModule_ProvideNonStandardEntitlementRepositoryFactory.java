package com.disney.wdpro.ma.detail.domain.repositories.details.di;

import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsRepositoryModule_ProvideNonStandardEntitlementRepositoryFactory implements e<DetailsEntitlementRepository> {
    private final j<DetailsEntitlementItineraryRepositoryImpl> entitlementItineraryRepositoryImplProvider;
    private final MANonStandardDetailsRepositoryModule module;

    private MANonStandardDetailsRepositoryModule_ProvideNonStandardEntitlementRepositoryFactory(MANonStandardDetailsRepositoryModule mANonStandardDetailsRepositoryModule, j<DetailsEntitlementItineraryRepositoryImpl> jVar) {
        this.module = mANonStandardDetailsRepositoryModule;
        this.entitlementItineraryRepositoryImplProvider = jVar;
    }

    public static MANonStandardDetailsRepositoryModule_ProvideNonStandardEntitlementRepositoryFactory create(MANonStandardDetailsRepositoryModule mANonStandardDetailsRepositoryModule, j<DetailsEntitlementItineraryRepositoryImpl> jVar) {
        return new MANonStandardDetailsRepositoryModule_ProvideNonStandardEntitlementRepositoryFactory(mANonStandardDetailsRepositoryModule, jVar);
    }

    public static DetailsEntitlementRepository provideNonStandardEntitlementRepository(MANonStandardDetailsRepositoryModule mANonStandardDetailsRepositoryModule, DetailsEntitlementItineraryRepositoryImpl detailsEntitlementItineraryRepositoryImpl) {
        return (DetailsEntitlementRepository) i.e(mANonStandardDetailsRepositoryModule.provideNonStandardEntitlementRepository(detailsEntitlementItineraryRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementRepository m19get() {
        return provideNonStandardEntitlementRepository(this.module, (DetailsEntitlementItineraryRepositoryImpl) this.entitlementItineraryRepositoryImplProvider.get());
    }
}
