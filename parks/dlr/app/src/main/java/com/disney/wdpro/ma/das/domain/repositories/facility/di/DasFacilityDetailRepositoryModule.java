package com.disney.wdpro.ma.das.domain.repositories.facility.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl;
import com.disney.wdpro.ma.das.domain.repositories.facility.DefaultDasAccessibilityFacetProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/di/DasFacilityDetailRepositoryModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideDasFacilityDetailRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;", "dasFacilityDetailRepositoryImpl", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepositoryImpl;", "provideDasAccessibilityFacetProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;", "defaultDasAccessibilityFacetProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DefaultDasAccessibilityFacetProvider;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasFacilityDetailRepositoryModule {
    @NotNull
    public final DasAccessibilityFacetProvider provideDasAccessibilityFacetProvider(@NotNull DefaultDasAccessibilityFacetProvider defaultDasAccessibilityFacetProvider) {
        Intrinsics.checkNotNullParameter(defaultDasAccessibilityFacetProvider, "defaultDasAccessibilityFacetProvider");
        return defaultDasAccessibilityFacetProvider;
    }

    @NotNull
    public final DasFacilityDetailRepository provideDasFacilityDetailRepository(@NotNull DasFacilityDetailRepositoryImpl dasFacilityDetailRepositoryImpl) {
        Intrinsics.checkNotNullParameter(dasFacilityDetailRepositoryImpl, "dasFacilityDetailRepositoryImpl");
        return dasFacilityDetailRepositoryImpl;
    }
}
