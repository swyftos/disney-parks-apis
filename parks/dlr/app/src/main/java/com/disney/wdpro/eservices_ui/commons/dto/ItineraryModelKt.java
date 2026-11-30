package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodationKt;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyOlciEligibilityKt;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDisneyResortItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "Lcom/disney/wdpro/eservices_ui/commons/dto/Item;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryModel.kt\ncom/disney/wdpro/eservices_ui/commons/dto/ItineraryModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n1563#2:78\n1634#2,3:79\n*S KotlinDebug\n*F\n+ 1 ItineraryModel.kt\ncom/disney/wdpro/eservices_ui/commons/dto/ItineraryModelKt\n*L\n71#1:78\n71#1:79,3\n*E\n"})
public final class ItineraryModelKt {
    @Nullable
    public static final DisneyResortItem toDisneyResortItem(@NotNull Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        String reservationNumber = item.getReservationNumber();
        if (reservationNumber == null || reservationNumber.length() == 0) {
            return null;
        }
        ResortItem resortItemBuild = new ResortItem.Builder(item.getId(), item.getOwnerId(), item.getType(), item.getReservationNumber(), item.getStatus(), item.getTravelPlanId(), false).accommodations(item.getAccommodations()).startDateTime(item.getStartDateTime()).endDateTime(item.getEndDateTime()).ownerId(item.getOwnerId()).olciEligibility(item.getOlciEligibility()).build();
        String reservationNumber2 = item.getReservationNumber();
        String facilityId = ((Accommodation) CollectionsKt.first(item.getAccommodations())).getFacilityId();
        String name = item.getTravelAgency().getName();
        String confirmationNumber = item.getConfirmationNumber();
        Date endDateTime = item.getEndDateTime();
        Date startDateTime = item.getStartDateTime();
        List<Accommodation> accommodations = item.getAccommodations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(accommodations, 10));
        Iterator<T> it = accommodations.iterator();
        while (it.hasNext()) {
            arrayList.add(DisneyAccommodationKt.toDisneyAccommodation((Accommodation) it.next()));
        }
        return new DisneyResortItem(reservationNumber2, facilityId, name, confirmationNumber, endDateTime, startDateTime, arrayList, DisneyOlciEligibilityKt.toDisneyOlciEligibility(item.getOlciEligibility()), resortItemBuild, item.getStatus(), null, 1024, null);
    }
}
