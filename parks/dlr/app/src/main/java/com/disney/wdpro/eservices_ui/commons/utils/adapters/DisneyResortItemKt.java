package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0003\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"toDisneyResortItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Lcom/disney/wdpro/service/model/resort_dlr/DlrResortItem;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyResortItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyResortItem.kt\ncom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItemKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1563#2:75\n1634#2,3:76\n1563#2:79\n1634#2,3:80\n*S KotlinDebug\n*F\n+ 1 DisneyResortItem.kt\ncom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItemKt\n*L\n50#1:75\n50#1:76,3\n69#1:79\n69#1:80,3\n*E\n"})
public final class DisneyResortItemKt {
    @Nullable
    public static final DisneyResortItem toDisneyResortItem(@NotNull ItineraryItem itineraryItem) {
        Intrinsics.checkNotNullParameter(itineraryItem, "<this>");
        return itineraryItem instanceof ResortItem ? toDisneyResortItem((ResortItem) itineraryItem) : toDisneyResortItem((DlrResortItem) itineraryItem);
    }

    @Nullable
    public static final DisneyResortItem toDisneyResortItem(@NotNull ResortItem resortItem) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(resortItem, "<this>");
        String reservationNumber = resortItem.getReservationNumber();
        if (reservationNumber == null || reservationNumber.length() == 0) {
            return null;
        }
        String reservationNumber2 = resortItem.getReservationNumber();
        String facilityId = resortItem.getFacilityId();
        String name = resortItem.getName();
        String confirmationNumber = resortItem.getConfirmationNumber();
        Date endDateTime = resortItem.getEndDateTime();
        Date startDateTime = resortItem.getStartDateTime();
        List accommodations = resortItem.getAccommodations();
        if (accommodations != null) {
            List<Accommodation> list = accommodations;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Accommodation accommodation : list) {
                Intrinsics.checkNotNull(accommodation);
                arrayList2.add(DisneyAccommodationKt.toDisneyAccommodation(accommodation));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        OlciEligibility olciEligibility = resortItem.getOlciEligibility();
        return new DisneyResortItem(reservationNumber2, facilityId, name, confirmationNumber, endDateTime, startDateTime, arrayList, olciEligibility != null ? DisneyOlciEligibilityKt.toDisneyOlciEligibility(olciEligibility) : null, resortItem, resortItem.getStatus(), resortItem.getOwnerId());
    }

    @Nullable
    public static final DisneyResortItem toDisneyResortItem(@NotNull DlrResortItem dlrResortItem) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dlrResortItem, "<this>");
        String reservationNumber = dlrResortItem.getReservationNumber();
        if (reservationNumber == null || reservationNumber.length() == 0) {
            return null;
        }
        String reservationNumber2 = dlrResortItem.getReservationNumber();
        String facilityId = dlrResortItem.getFacilityId();
        String name = dlrResortItem.getName();
        String confirmationNumber = dlrResortItem.getConfirmationNumber();
        Date endDateTime = dlrResortItem.getEndDateTime();
        Date startDateTime = dlrResortItem.getStartDateTime();
        List accommodations = dlrResortItem.getAccommodations();
        if (accommodations != null) {
            List<DlrAccommodation> list = accommodations;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DlrAccommodation dlrAccommodation : list) {
                Intrinsics.checkNotNull(dlrAccommodation);
                arrayList2.add(DisneyAccommodationKt.toDisneyAccommodation(dlrAccommodation));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        DlrOlciEligibility olciEligibility = dlrResortItem.getOlciEligibility();
        return new DisneyResortItem(reservationNumber2, facilityId, name, confirmationNumber, endDateTime, startDateTime, arrayList, olciEligibility != null ? DisneyOlciEligibilityKt.toDisneyOlciEligibility(olciEligibility) : null, null, null, dlrResortItem.getOwnerId(), 768, null);
    }
}
