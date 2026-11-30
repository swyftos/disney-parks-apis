package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/NoOpDasAccessibilityFacetProvider;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;", "<init>", "()V", "getAccessibilityDescriptions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "facets", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityFacet;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NoOpDasAccessibilityFacetProvider implements DasAccessibilityFacetProvider {
    @Inject
    public NoOpDasAccessibilityFacetProvider() {
    }

    @Override // com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider
    @NotNull
    public List<String> getAccessibilityDescriptions(@NotNull Map<String, ? extends List<DasFacilityFacet>> facets) {
        Intrinsics.checkNotNullParameter(facets, "facets");
        return CollectionsKt.emptyList();
    }
}
