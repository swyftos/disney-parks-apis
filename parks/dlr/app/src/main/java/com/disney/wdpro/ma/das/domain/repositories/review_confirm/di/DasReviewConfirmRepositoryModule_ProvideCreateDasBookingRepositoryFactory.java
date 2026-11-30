package com.disney.wdpro.ma.das.domain.repositories.review_confirm.di;

import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepository;
import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasReviewConfirmRepositoryModule_ProvideCreateDasBookingRepositoryFactory implements e<CreateDASBookingRepository> {
    private final j<CreateDASBookingRepositoryImpl> createDasBookingRepositoryImplProvider;
    private final DasReviewConfirmRepositoryModule module;

    private DasReviewConfirmRepositoryModule_ProvideCreateDasBookingRepositoryFactory(DasReviewConfirmRepositoryModule dasReviewConfirmRepositoryModule, j<CreateDASBookingRepositoryImpl> jVar) {
        this.module = dasReviewConfirmRepositoryModule;
        this.createDasBookingRepositoryImplProvider = jVar;
    }

    public static DasReviewConfirmRepositoryModule_ProvideCreateDasBookingRepositoryFactory create(DasReviewConfirmRepositoryModule dasReviewConfirmRepositoryModule, j<CreateDASBookingRepositoryImpl> jVar) {
        return new DasReviewConfirmRepositoryModule_ProvideCreateDasBookingRepositoryFactory(dasReviewConfirmRepositoryModule, jVar);
    }

    public static CreateDASBookingRepository provideCreateDasBookingRepository(DasReviewConfirmRepositoryModule dasReviewConfirmRepositoryModule, CreateDASBookingRepositoryImpl createDASBookingRepositoryImpl) {
        return (CreateDASBookingRepository) i.e(dasReviewConfirmRepositoryModule.provideCreateDasBookingRepository(createDASBookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreateDASBookingRepository m283get() {
        return provideCreateDasBookingRepository(this.module, (CreateDASBookingRepositoryImpl) this.createDasBookingRepositoryImplProvider.get());
    }
}
