package com.disney.wdpro.ma.das.domain.repositories.review_confirm.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepository;
import com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/di/DasReviewConfirmRepositoryModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideCreateDasBookingRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;", "createDasBookingRepositoryImpl", "Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepositoryImpl;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasReviewConfirmRepositoryModule {
    @NotNull
    public final CreateDASBookingRepository provideCreateDasBookingRepository(@NotNull CreateDASBookingRepositoryImpl createDasBookingRepositoryImpl) {
        Intrinsics.checkNotNullParameter(createDasBookingRepositoryImpl, "createDasBookingRepositoryImpl");
        return createDasBookingRepositoryImpl;
    }
}
