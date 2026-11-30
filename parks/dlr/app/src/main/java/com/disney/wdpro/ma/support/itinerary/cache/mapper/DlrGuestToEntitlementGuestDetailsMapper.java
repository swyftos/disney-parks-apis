package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.constant.MAItineraryConstants;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;", "", "<init>", "()V", "invoke", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "entitlementInfo", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;", "guests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDlrGuestToEntitlementGuestDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlrGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1563#2:38\n1634#2,3:39\n*S KotlinDebug\n*F\n+ 1 DlrGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper\n*L\n15#1:38\n15#1:39,3\n*E\n"})
public final class DlrGuestToEntitlementGuestDetailsMapper {
    @Inject
    public DlrGuestToEntitlementGuestDetailsMapper() {
    }

    @NotNull
    public final List<MAEntitlementGuestDetails> invoke(@NotNull MAAbbreviatedEntitlementInfo entitlementInfo, @NotNull List<? extends Guest> guests) {
        Intrinsics.checkNotNullParameter(entitlementInfo, "entitlementInfo");
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<? extends Guest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Guest guest : list) {
            MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = MAEntitlementGuestDetails.INSTANCE.getGuestTicketType(guest.getGuestType());
            String xid = guest.getXid();
            Intrinsics.checkNotNullExpressionValue(xid, "getXid(...)");
            String firstName = guest.getFirstName();
            String lastName = guest.getLastName();
            MAImageAssetType icon = guestTicketType.getIcon();
            String entitlementId = guest.getEntitlementId();
            String bookingId = guest.getBookingId();
            boolean zIsModifiable = guest.isModifiable();
            boolean cancelable = entitlementInfo.getCancelable();
            Integer numValueOf = Integer.valueOf(guest.getRedemptionsRemaining());
            String xid2 = guest.getXid();
            String ownerId = entitlementInfo.getOwnerId();
            arrayList.add(new MAEntitlementGuestDetails(xid, firstName, lastName, null, null, icon, entitlementId, bookingId, zIsModifiable, cancelable, numValueOf, Intrinsics.areEqual(xid2, ownerId != null ? StringsKt.removeSuffix(ownerId, MAItineraryConstants.GUEST_ID_TYPE_SUFFIX) : null), guestTicketType, guest.getOrderId(), guest.getItemId()));
        }
        return CollectionsKt.sortedWith(arrayList, MAEntitlementGuestDetails.INSTANCE.getDlrComparator());
    }
}
