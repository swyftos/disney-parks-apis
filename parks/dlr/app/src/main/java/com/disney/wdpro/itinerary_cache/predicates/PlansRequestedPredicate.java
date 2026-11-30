package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/PlansRequestedPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/business/ItineraryType;", "requestedPlanTypes", "<init>", "(Ljava/util/List;)V", "input", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlansRequestedPredicate implements t<ItineraryItem> {

    @Nullable
    private final List<ItineraryType> requestedPlanTypes;

    public PlansRequestedPredicate(@Nullable List<? extends ItineraryType> list) {
        this.requestedPlanTypes = list;
    }

    public boolean apply(@Nullable ItineraryItem input) {
        if (input == null) {
            return false;
        }
        List<ItineraryType> list = this.requestedPlanTypes;
        if (list == null || list.isEmpty()) {
            return true;
        }
        return this.requestedPlanTypes.contains(ItineraryType.findType(input.getType()));
    }
}
