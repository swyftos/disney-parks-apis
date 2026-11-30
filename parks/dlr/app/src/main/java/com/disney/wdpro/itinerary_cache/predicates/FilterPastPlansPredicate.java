package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/FilterPastPlansPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "item", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Lcom/disney/wdpro/commons/x;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterPastPlansPredicate implements t<ItineraryItem> {

    @NotNull
    private final x time;

    public FilterPastPlansPredicate(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    public boolean apply(@Nullable ItineraryItem item) {
        if (item != null && ItineraryType.findType(item.getType()) != null) {
            Date dateW = ItineraryType.findType(item.getType()) == ItineraryType.RESORT_ITINERARY_TYPE ? this.time.w() : this.time.i().getTime();
            if (item.getEndDateTime() != null) {
                return item.getEndDateTime().compareTo(dateW) >= 0;
            }
            if (item.getStartDateTime() != null && item.getStartDateTime().compareTo(dateW) >= 0) {
                return true;
            }
        }
        return false;
    }
}
