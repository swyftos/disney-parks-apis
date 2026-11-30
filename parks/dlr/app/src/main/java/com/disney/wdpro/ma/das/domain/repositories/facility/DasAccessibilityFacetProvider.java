package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAccessibilityDescriptions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "facets", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityFacet;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasAccessibilityFacetProvider {
    @NotNull
    List<String> getAccessibilityDescriptions(@NotNull Map<String, ? extends List<DasFacilityFacet>> facets);
}
