package com.disney.wdpro.itinerary_cache.model.transfomer;

import com.disney.wdpro.itinerary_cache.model.entity.GuestEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity;
import com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity;
import com.disney.wdpro.itinerary_cache.model.entity.PlanGuestData;
import com.disney.wdpro.itinerary_cache.model.util.ItineraryCacheUtils;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.service.model.GuestIdentifier;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.google.common.base.k;
import com.google.common.collect.e0;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class GuestWrapperTransformer {
    @Inject
    GuestWrapperTransformer() {
    }

    public static /* synthetic */ GuestIdentifier b(GuestIdentifierEntity guestIdentifierEntity) {
        return new GuestIdentifier(guestIdentifierEntity.getType(), guestIdentifierEntity.getValue());
    }

    private Guest.Builder fillData(Guest.Builder builder, GuestWrapper guestWrapper, PlanGuestData planGuestData) {
        GuestEntity guestEntity = guestWrapper.getGuestEntity();
        builder.xid(guestEntity.getXid().getValue()).ageGroup(guestEntity.getAgeGroup().getValue()).profileHref(guestEntity.getProfileHref()).firstName(ItineraryCacheUtils.getSecuredStringValue(guestEntity.getFirstName())).lastName(ItineraryCacheUtils.getSecuredStringValue(guestEntity.getLastName())).avatarId(guestEntity.getAvatarId()).guestId(guestEntity.getGuestId()).groupId(guestEntity.getGroupId()).swid(guestEntity.getSwid().getValue()).accessClassification(guestEntity.getAccessClassification()).groupClassification(guestEntity.getGroupClassification()).groupClassificationDescription(guestEntity.getGroupClassificationDescription()).age(guestEntity.getAge()).guestType(guestEntity.getGuestType()).avatar(guestEntity.getAvatar()).guestEmails(guestEntity.getEmails()).guestPhones(guestEntity.getPhones()).guestIdentifiers(e0.p(guestWrapper.getGuestIdentifierEntity()).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.b
            public final Object apply(Object obj) {
                return GuestWrapperTransformer.b((GuestIdentifierEntity) obj);
            }
        }).t()).relationships(e0.p(guestWrapper.getRelationships()).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.transfomer.c
            public final Object apply(Object obj) {
                return ((GuestRelationshipEntity) obj).getRelationship();
            }
        }).t());
        if (planGuestData != null) {
            builder.redeemable(planGuestData.isRedeemable).entitlementId(planGuestData.entitlementId).orderId(planGuestData.orderId).itemId(planGuestData.itemId).bookingId(planGuestData.bookingId).modifiable(planGuestData.modifiable).cancellable(planGuestData.cancellable).mepSerialNumber(planGuestData.mepSerialNumber).redemptionsAllowed(planGuestData.redemptionsAllowed.intValue()).redemptionsRemaining(planGuestData.redemptionsRemaining.intValue());
        }
        return builder;
    }

    Guest.Builder fillInformationOnGuestBuilder(Guest.Builder builder, GuestWrapper guestWrapper, PlanGuestData planGuestData) {
        return fillData(builder, guestWrapper, planGuestData);
    }

    Guest.Builder fillInformationOnGuestBuilder(Guest.Builder builder, GuestWrapper guestWrapper) {
        return fillData(builder, guestWrapper, null);
    }
}
