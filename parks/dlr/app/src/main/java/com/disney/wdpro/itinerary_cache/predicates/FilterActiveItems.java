package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.predicates.FilterActiveItems;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.e0;
import com.google.common.collect.v0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/FilterActiveItems;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "withParticipantValidation", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/business/ItineraryType;", "itineraryTypes", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/f;ZLjava/util/List;)V", "itineraryType", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ownerId", "loggedInUserXid", "isNDREValidForDashboard", "(Lcom/disney/wdpro/service/business/ItineraryType;Ljava/lang/String;Ljava/lang/String;)Z", "itineraryItem", "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Z", "Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterActiveItems implements t<ItineraryItem> {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final List<ItineraryType> itineraryTypes;

    @NotNull
    private final x time;
    private final boolean withParticipantValidation;

    public FilterActiveItems(@NotNull x xVar, @NotNull f fVar, boolean z, @NotNull List<? extends ItineraryType> list) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(list, "itineraryTypes");
        this.time = xVar;
        this.authenticationManager = fVar;
        this.withParticipantValidation = z;
        this.itineraryTypes = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apply$lambda$0(Guest guest) {
        if (guest != null) {
            return guest.getXid();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apply$lambda$1(Function1 function1, Object obj) {
        return (String) function1.invoke(obj);
    }

    private final boolean isNDREValidForDashboard(ItineraryType itineraryType, String ownerId, String loggedInUserXid) {
        return loggedInUserXid != null && Intrinsics.areEqual(loggedInUserXid, ownerId) && ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE == itineraryType;
    }

    public boolean apply(@Nullable ItineraryItem itineraryItem) {
        boolean zBefore;
        Intrinsics.checkNotNull(itineraryItem);
        ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItem.getType());
        if (!this.itineraryTypes.contains(itineraryTypeFindType)) {
            return false;
        }
        if (itineraryTypeFindType == ItineraryType.RESORT_ITINERARY_TYPE) {
            zBefore = itineraryItem.getEndDateTime().before(this.time.w());
        } else if (itineraryItem.getEndDateTime() != null) {
            zBefore = itineraryItem.getEndDateTime().before(this.time.i().getTime());
        } else {
            zBefore = (itineraryTypeFindType == ItineraryType.DINING_ITINERARY_TYPE || itineraryTypeFindType == ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE || itineraryTypeFindType == ItineraryType.NON_BOOKABLE_ITINERARY_TYPE) ? itineraryItem.getStartDateTime().before(this.time.i().getTime()) : false;
        }
        if (zBefore) {
            return false;
        }
        if (this.withParticipantValidation) {
            e0 e0VarP = e0.p(itineraryItem.getGuests());
            final Function1 function1 = new Function1() { // from class: qy.a
                public final Object invoke(Object obj) {
                    return FilterActiveItems.apply$lambda$0((Guest) obj);
                }
            };
            v0 v0VarT = e0VarP.y(new k() { // from class: qy.b
                public final Object apply(Object obj) {
                    return FilterActiveItems.apply$lambda$1(function1, obj);
                }
            }).k(u.j()).t();
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.b();
            String xid = userMinimumProfile != null ? userMinimumProfile.getXid() : null;
            if (!v0VarT.contains(xid)) {
                Intrinsics.checkNotNull(itineraryTypeFindType);
                String ownerId = itineraryItem.getOwnerId();
                Intrinsics.checkNotNullExpressionValue(ownerId, "getOwnerId(...)");
                if (!isNDREValidForDashboard(itineraryTypeFindType, ownerId, xid)) {
                    return false;
                }
            }
        }
        return true;
    }
}
