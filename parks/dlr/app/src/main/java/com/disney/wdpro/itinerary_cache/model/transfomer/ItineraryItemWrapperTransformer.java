package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.entity.PlanGuestData;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryItemWrapper;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class ItineraryItemWrapperTransformer<E extends ItineraryItemWrapper, I extends ItineraryItem, B extends ItineraryItem.ItineraryBuilder> {
    private final GuestWrapperTransformer guestWrapperTransformer;

    ItineraryItemWrapperTransformer(GuestWrapperTransformer guestWrapperTransformer) {
        this.guestWrapperTransformer = guestWrapperTransformer;
    }

    public static /* synthetic */ boolean a(ItineraryGuestRoleEntity itineraryGuestRoleEntity) {
        return itineraryGuestRoleEntity.getRole().getValue() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Guest lambda$mapWrapperToItem$2(ItineraryGuestWrapper itineraryGuestWrapper) {
        PlanGuestData planGuestData;
        if (itineraryGuestWrapper.getItineraryGuestEntity() != null) {
            ItineraryGuestEntity itineraryGuestEntity = itineraryGuestWrapper.getItineraryGuestEntity();
            planGuestData = new PlanGuestData(itineraryGuestEntity.isRedeemable(), itineraryGuestEntity.getRedemptionsAllowed().getValue(), itineraryGuestEntity.getRedemptionsRemaining().getValue(), itineraryGuestEntity.getEntitlementId(), itineraryGuestEntity.getOrderId(), itineraryGuestEntity.getItemId(), itineraryGuestEntity.getMepSerialNumber(), itineraryGuestEntity.getBookingId(), itineraryGuestEntity.isModifiable(), itineraryGuestEntity.isCancellable());
        } else {
            planGuestData = null;
        }
        Guest.Builder builderFillInformationOnGuestBuilder = this.guestWrapperTransformer.fillInformationOnGuestBuilder(new Guest.Builder(), itineraryGuestWrapper.getGuests().iterator().next(), planGuestData);
        builderFillInformationOnGuestBuilder.roles(e0.p(itineraryGuestWrapper.getRoles()).k(new t() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.d
            public final boolean apply(Object obj) {
                return ItineraryItemWrapperTransformer.a((ItineraryGuestRoleEntity) obj);
            }
        }).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.e
            public final Object apply(Object obj) {
                return ((ItineraryGuestRoleEntity) obj).getRole().getValue();
            }
        }).t());
        return builderFillInformationOnGuestBuilder.build();
    }

    abstract B appendInformationToBuilder(E e, B b);

    abstract B createBuilder(E e);

    public I mapWrapperToItem(E e) {
        ItineraryItemEntity itineraryItem = e.getItineraryItem();
        DiningItem.Builder builderCreateBuilder = createBuilder(e);
        builderCreateBuilder.manageable(itineraryItem.isManageable()).startDateTime(itineraryItem.getStartDateTime()).endDateTime(itineraryItem.getEndDateTime()).partyMix(itineraryItem.getPartyMix()).guests(e0.p(e.getGuests()).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.f
            public final Object apply(Object obj) {
                return this.a.lambda$mapWrapperToItem$2((ItineraryGuestWrapper) obj);
            }
        }).t()).linkModels(itineraryItem.getLinks());
        if ((builderCreateBuilder instanceof DiningItem.Builder) && !y.b(itineraryItem.getAsset())) {
            builderCreateBuilder.setDiningAsset(itineraryItem.getAsset());
        }
        return (I) appendInformationToBuilder(e, builderCreateBuilder).build();
    }

    public List<I> mapWrappersToItems(List<E> list) {
        ArrayList arrayListI = n1.i();
        Iterator<E> it = list.iterator();
        while (it.hasNext()) {
            arrayListI.add(mapWrapperToItem(it.next()));
        }
        return arrayListI;
    }
}
