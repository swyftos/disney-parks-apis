package com.disney.wdpro.ma.das.domain.repositories.party_selection.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/di/DasEligibilityRepositoryModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideDasGuestEligibilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepository;", "dasGuestEligibilityRepositoryImpl", "Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepositoryImpl;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasEligibilityRepositoryModule {
    @NotNull
    public final DasGuestEligibilityRepository provideDasGuestEligibilityRepository(@NotNull DasGuestEligibilityRepositoryImpl dasGuestEligibilityRepositoryImpl) {
        Intrinsics.checkNotNullParameter(dasGuestEligibilityRepositoryImpl, "dasGuestEligibilityRepositoryImpl");
        return dasGuestEligibilityRepositoryImpl;
    }
}
