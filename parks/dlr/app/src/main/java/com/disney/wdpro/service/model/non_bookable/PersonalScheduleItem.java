package com.disney.wdpro.service.model.non_bookable;

import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.y;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PersonalScheduleItem extends ItineraryItem {
    private String description;
    private String entitlementName;
    private String facilityName;

    public static class Builder extends ItineraryItem.ItineraryBuilder {
        private String description;
        private String entitlementName;
        private String facilityName;

        public Builder(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder entitlementName(String str) {
            this.entitlementName = str;
            return this;
        }

        public Builder facilityName(String str) {
            this.facilityName = str;
            return this;
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map2, map3);
            if (itemDTO.getFacility().d()) {
                this.facilityName = (String) itemDTO.getFacility().c();
            }
            if (itemDTO.getEntitlementName().d()) {
                this.entitlementName = (String) itemDTO.getEntitlementName().c();
            }
            if (itemDTO.getDescription().d()) {
                this.description = (String) itemDTO.getDescription().c();
            }
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public PersonalScheduleItem build() {
            return new PersonalScheduleItem(this);
        }
    }

    protected PersonalScheduleItem(Builder builder) {
        super(builder);
        this.facilityName = builder.facilityName;
        this.entitlementName = builder.entitlementName;
        this.description = builder.description;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEntitlementName() {
        return this.entitlementName;
    }

    public String getFacilityName() {
        return this.facilityName;
    }

    public boolean isValid() {
        return (y.b(this.entitlementName) || this.startDateTime == null) ? false : true;
    }
}
