package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/LocatorGroupsPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/business/GuestLocatorGroupsType;", "requestedLocatorGroups", "<init>", "(Ljava/util/Set;)V", "input", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Ljava/util/Set;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocatorGroupsPredicate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocatorGroupsPredicate.kt\ncom/disney/wdpro/itinerary_cache/predicates/LocatorGroupsPredicate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1869#2,2:42\n*S KotlinDebug\n*F\n+ 1 LocatorGroupsPredicate.kt\ncom/disney/wdpro/itinerary_cache/predicates/LocatorGroupsPredicate\n*L\n30#1:42,2\n*E\n"})
public final class LocatorGroupsPredicate implements t<ItineraryItem> {

    @NotNull
    private Set<GuestLocatorGroupsType> requestedLocatorGroups;

    public LocatorGroupsPredicate(@NotNull Set<GuestLocatorGroupsType> set) {
        Intrinsics.checkNotNullParameter(set, "requestedLocatorGroups");
        this.requestedLocatorGroups = set;
    }

    public boolean apply(@Nullable ItineraryItem input) {
        List guests;
        if (this.requestedLocatorGroups.isEmpty() || this.requestedLocatorGroups.contains(GuestLocatorGroupsType.MY_FAMILY) || this.requestedLocatorGroups.contains(GuestLocatorGroupsType.TRIPS_PARTY)) {
            return true;
        }
        if (!this.requestedLocatorGroups.contains(GuestLocatorGroupsType.GUEST_PASSES) || input == null || (guests = input.getGuests()) == null) {
            return false;
        }
        Iterator it = guests.iterator();
        while (it.hasNext()) {
            String mepSerialNumber = ((Guest) it.next()).getMepSerialNumber();
            if (mepSerialNumber != null && !StringsKt.isBlank(mepSerialNumber)) {
                return true;
            }
        }
        return false;
    }
}
