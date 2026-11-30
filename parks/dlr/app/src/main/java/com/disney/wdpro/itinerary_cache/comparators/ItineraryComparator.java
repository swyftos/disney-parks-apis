package com.disney.wdpro.itinerary_cache.comparators;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.model.util.PriorityOrderConstantsDashboard;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/comparators/ItineraryComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lkotlin/Comparator;", "<init>", "()V", "compare", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itineraryItem", "itineraryItem2", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryComparator implements Comparator<ItineraryItem> {
    @Override // java.util.Comparator
    public int compare(@NotNull ItineraryItem itineraryItem, @NotNull ItineraryItem itineraryItem2) {
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        Intrinsics.checkNotNullParameter(itineraryItem2, "itineraryItem2");
        return z.k().g(itineraryItem.getStartDateTime(), itineraryItem2.getStartDateTime(), d2.natural().nullsLast()).g(Integer.valueOf(PriorityOrderConstantsDashboard.getCommitmentLevel(itineraryItem)), Integer.valueOf(PriorityOrderConstantsDashboard.getCommitmentLevel(itineraryItem2)), d2.natural()).g(itineraryItem.getEndDateTime(), itineraryItem2.getEndDateTime(), d2.natural().nullsLast()).g(ItineraryItemUtils.getPlanName(itineraryItem), ItineraryItemUtils.getPlanName(itineraryItem2), d2.natural().nullsLast()).g(ItineraryItemUtils.getParkName(itineraryItem), ItineraryItemUtils.getParkName(itineraryItem2), d2.natural().nullsLast()).j();
    }
}
