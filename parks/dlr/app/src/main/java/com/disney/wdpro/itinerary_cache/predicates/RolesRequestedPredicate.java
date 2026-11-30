package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/RolesRequestedPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/business/GuestRole;", "requestedRoles", "<init>", "(Ljava/util/List;)V", "input", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRolesRequestedPredicate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RolesRequestedPredicate.kt\ncom/disney/wdpro/itinerary_cache/predicates/RolesRequestedPredicate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1869#2:40\n1869#2:41\n1869#2,2:42\n1870#2:44\n1870#2:45\n*S KotlinDebug\n*F\n+ 1 RolesRequestedPredicate.kt\ncom/disney/wdpro/itinerary_cache/predicates/RolesRequestedPredicate\n*L\n25#1:40\n27#1:41\n28#1:42,2\n27#1:44\n25#1:45\n*E\n"})
public final class RolesRequestedPredicate implements t<ItineraryItem> {

    @Nullable
    private List<? extends GuestRole> requestedRoles;

    public RolesRequestedPredicate(@Nullable List<? extends GuestRole> list) {
        this.requestedRoles = list;
    }

    public boolean apply(@Nullable ItineraryItem input) {
        List<Guest> guests;
        List<? extends GuestRole> list = this.requestedRoles;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.getItemType().equals(input != null ? input.getType() : null)) {
            return true;
        }
        String ownerId = input != null ? input.getOwnerId() : null;
        if (input == null || (guests = input.getGuests()) == null) {
            return false;
        }
        for (Guest guest : guests) {
            if (guest.getXid() != null && guest.getXid().equals(ownerId)) {
                List<String> roles = guest.getRoles();
                Intrinsics.checkNotNullExpressionValue(roles, "getRoles(...)");
                for (String str : roles) {
                    List<? extends GuestRole> list2 = this.requestedRoles;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (str.equals(((GuestRole) it.next()).getGuestRole())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
