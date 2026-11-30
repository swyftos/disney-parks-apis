package com.disney.wdpro.service.model.non_bookable;

import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class NonBookableItem extends ItineraryFacilityItem {
    private String entitlementName;
    private boolean mobileOrderAvailable;
    private String subType;

    protected NonBookableItem(Builder builder) {
        super(builder);
        this.subType = builder.subType;
        this.entitlementName = builder.entitlementName;
        this.mobileOrderAvailable = builder.mobileOrderAvailable;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        NonBookableItem nonBookableItem = (NonBookableItem) obj;
        String str = this.entitlementName;
        if (str != null) {
            return str.equals(nonBookableItem.entitlementName);
        }
        return nonBookableItem.entitlementName == null;
    }

    public String getEntitlementName() {
        return this.entitlementName;
    }

    public String getSubType() {
        return this.subType;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.entitlementName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public boolean isMobileOrderAvailable() {
        return this.mobileOrderAvailable;
    }

    public static class Builder extends ItineraryFacilityItem.Builder {
        private String entitlementName;
        private boolean mobileOrderAvailable;
        private String subType;

        public Builder(String str, String str2, String str3, String str4, String str5) {
            super(str, str2, str3, str4);
            this.entitlementName = str5;
        }

        public Builder entitlementName(String str) {
            this.entitlementName = str;
            return this;
        }

        public Builder mobileOrder(Boolean bool) {
            this.mobileOrderAvailable = bool.booleanValue();
            return this;
        }

        public Builder subType(String str) {
            this.subType = str;
            return this;
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map, map2, map3);
            if (itemDTO.getEntitlementName().d()) {
                this.entitlementName = (String) itemDTO.getEntitlementName().c();
            }
            if (itemDTO.getSubType().d()) {
                this.subType = (String) itemDTO.getSubType().c();
            }
            this.mobileOrderAvailable = itemDTO.isMobileOrderAvailable();
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public NonBookableItem build() {
            return new NonBookableItem(this);
        }
    }
}
