package com.disney.wdpro.service.model.line_entitlement;

import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class ResortHotelBenefitItem extends LineEntitlementItem {
    private static final long serialVersionUID = -5675260227595366440L;

    public static class Builder extends LineEntitlementItem.Builder {
        public Builder(String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, ItineraryItemStatus itineraryItemStatus) {
            super(str, str2, str3, str4, lineEntitlementKind, itineraryItemStatus);
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map, map2, map3);
        }

        @Override // com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public ResortHotelBenefitItem build() {
            return new ResortHotelBenefitItem(this);
        }
    }

    protected ResortHotelBenefitItem(Builder builder) {
        super(builder);
        String str = this.type;
        ItineraryType itineraryType = ItineraryType.RESORT_HOTEL_BENEFIT;
        if (!str.equals(itineraryType.getItemType())) {
            this.type = itineraryType.getItemType();
        }
        this.kind = builder.kind;
        this.status = builder.status;
        this.allDay = builder.allDay;
        this.multipleExperiences = builder.multipleExperiences;
        this.multipleLocations = builder.multipleLocations;
        this.multiDay = builder.multiDay;
        this.multipleParks = builder.multipleParks;
        this.guestsWithRedemptionsRemaining = builder.guestsWithRedemptionsRemaining;
        this.reservationType = builder.reservationType;
        this.overrideTimes = builder.overrideTimes;
    }

    @Override // com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem, com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && this.status == ((ResortHotelBenefitItem) obj).status;
    }

    @Override // com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem, com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        ItineraryItemStatus itineraryItemStatus = this.status;
        return iHashCode + (itineraryItemStatus != null ? itineraryItemStatus.hashCode() : 0);
    }
}
