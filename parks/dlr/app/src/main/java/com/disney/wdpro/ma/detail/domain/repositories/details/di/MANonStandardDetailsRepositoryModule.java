package com.disney.wdpro.ma.detail.domain.repositories.details.di;

import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementItineraryRepositoryImpl;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/di/MANonStandardDetailsRepositoryModule;", "", "<init>", "()V", "provideNonStandardEntitlementRepository", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "entitlementItineraryRepositoryImpl", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementItineraryRepositoryImpl;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MANonStandardDetailsRepositoryModule {
    @NotNull
    public final DetailsEntitlementRepository provideNonStandardEntitlementRepository(@NotNull DetailsEntitlementItineraryRepositoryImpl entitlementItineraryRepositoryImpl) {
        Intrinsics.checkNotNullParameter(entitlementItineraryRepositoryImpl, "entitlementItineraryRepositoryImpl");
        return entitlementItineraryRepositoryImpl;
    }
}
