package com.disney.wdpro.service.model.dining;

import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.google.common.base.p;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DiningItem extends ItineraryFacilityItem {
    private DiningItemAddOns addOns;
    private List<Allergy> allergies;
    private String confirmationNumber;
    private int conflictingAddOnsQuantity;
    private boolean creditCardGuaranteed;
    private transient String diningAsset;
    private boolean hasAllergies;
    private boolean hasSpecialRequests;
    private String mealPeriod;
    private boolean preOrderEligible;
    private Prepaid prepaid;
    private List<com.disney.wdpro.service.model.itinerary.SpecialRequest> specialRequests;

    public static class Builder extends ItineraryFacilityItem.Builder {
        private DiningItemAddOns addOns;
        private List<Allergy> allergies;
        private String confirmationNumber;
        private int conflictingAddOnsQuantity;
        private boolean creditCardGuaranteed;
        private String diningAsset;
        private boolean hasAllergies;
        private boolean hasSpecialRequests;
        private String mealPeriod;
        private boolean preOrderEligible;
        private Prepaid prepaid;
        private List<com.disney.wdpro.service.model.itinerary.SpecialRequest> specialRequests;

        public Builder() {
            this.allergies = n1.i();
            this.specialRequests = n1.i();
        }

        public Builder addOns(DiningItemAddOns diningItemAddOns) {
            this.addOns = diningItemAddOns;
            return this;
        }

        public Builder allergies(List<Allergy> list) {
            this.allergies = list;
            return this;
        }

        public Builder confirmationNumber(String str) {
            this.confirmationNumber = str;
            return this;
        }

        public Builder creditCardGuaranteed(boolean z) {
            this.creditCardGuaranteed = z;
            return this;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder
        protected String getFacilityName(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map) {
            String str;
            if (itemDTO.getAssetId().d()) {
                str = (String) itemDTO.getAssetId().c();
            } else {
                str = itemDTO.getFacility().d() ? (String) itemDTO.getFacility().c() : null;
            }
            if (str != null) {
                return map.get(str).getName();
            }
            return null;
        }

        public Builder hasAllergies(boolean z) {
            this.hasAllergies = z;
            return this;
        }

        public Builder hasSpecialRequests(boolean z) {
            this.hasSpecialRequests = z;
            return this;
        }

        public Builder isPreOrderEligible(boolean z) {
            this.preOrderEligible = z;
            return this;
        }

        public Builder mealPeriod(String str) {
            this.mealPeriod = str;
            return this;
        }

        public Builder setConflictingAddOnsQuantity(int i) {
            this.conflictingAddOnsQuantity = i;
            return this;
        }

        public Builder setDiningAsset(String str) {
            this.diningAsset = str;
            return this;
        }

        public Builder setPrepaid(Prepaid prepaid) {
            this.prepaid = prepaid;
            return this;
        }

        public Builder specialRequests(List<com.disney.wdpro.service.model.itinerary.SpecialRequest> list) {
            this.specialRequests = list;
            return this;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder
        public Builder dineEvent(String str) {
            this.dineEvent = str;
            return this;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public DiningItem build() {
            return new DiningItem(this);
        }

        public Builder(String str, String str2, String str3, String str4, String str5, String str6) {
            super(str, str2, str3, str4);
            this.allergies = n1.i();
            this.specialRequests = n1.i();
            this.confirmationNumber = str5;
            this.mealPeriod = str6;
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map, map2, map3);
            this.allergies = n1.i();
            this.specialRequests = n1.i();
            if (itemDTO.getConfirmationNumber().d()) {
                this.confirmationNumber = (String) itemDTO.getConfirmationNumber().c();
            }
            if (itemDTO.getMealPeriod().d()) {
                this.mealPeriod = (String) itemDTO.getMealPeriod().c();
            }
            if (itemDTO.getAssetId().d()) {
                this.diningAsset = (String) itemDTO.getAssetId().c();
            }
            this.creditCardGuaranteed = itemDTO.isCreditCardGuaranteed();
            this.hasAllergies = itemDTO.getHasAllergies();
            this.hasSpecialRequests = itemDTO.getHasSpecialRequests();
            p<ItineraryDTO.PreOrderDTO> preOrderDTO = itemDTO.getPreOrderDTO();
            if (preOrderDTO.d() && ((ItineraryDTO.PreOrderDTO) preOrderDTO.c()).isEligible().d()) {
                this.preOrderEligible = ((Boolean) ((ItineraryDTO.PreOrderDTO) preOrderDTO.c()).isEligible().c()).booleanValue();
            }
            this.addOns = DiningItemAddOns.mapFromDTO(itemDTO.getAddOnsDTO(), map);
            if (itemDTO.getPrepaidDTO().d()) {
                this.prepaid = new Prepaid.Builder((ItineraryDTO.PrepaidDTO) itemDTO.getPrepaidDTO().c()).build();
            }
            if (itemDTO.getAllergiesDTO().d()) {
                this.allergies = new ArrayList();
                Iterator it = ((List) itemDTO.getAllergiesDTO().c()).iterator();
                while (it.hasNext()) {
                    this.allergies.add(new Allergy.Builder((ItineraryDTO.AllergyDTO) it.next()).build());
                }
            }
            if (itemDTO.getSpecialRequestsDTO().d()) {
                this.specialRequests = new ArrayList();
                Iterator it2 = ((List) itemDTO.getSpecialRequestsDTO().c()).iterator();
                while (it2.hasNext()) {
                    this.specialRequests.add(new com.disney.wdpro.service.model.itinerary.SpecialRequest.Builder((ItineraryDTO.SpecialRequestDTO) it2.next()).build());
                }
            }
        }
    }

    protected DiningItem(Builder builder) {
        super(builder);
        this.allergies = n1.i();
        this.specialRequests = n1.i();
        this.confirmationNumber = builder.confirmationNumber;
        this.mealPeriod = builder.mealPeriod;
        this.creditCardGuaranteed = builder.creditCardGuaranteed;
        this.hasAllergies = builder.hasAllergies;
        this.hasSpecialRequests = builder.hasSpecialRequests;
        this.preOrderEligible = builder.preOrderEligible;
        this.addOns = builder.addOns;
        this.conflictingAddOnsQuantity = builder.conflictingAddOnsQuantity;
        this.diningAsset = builder.diningAsset;
        this.prepaid = builder.prepaid;
        this.allergies = builder.allergies;
        this.specialRequests = builder.specialRequests;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            DiningItem diningItem = (DiningItem) obj;
            String str = this.confirmationNumber;
            if (str == null ? diningItem.confirmationNumber != null : !str.equals(diningItem.confirmationNumber)) {
                return false;
            }
            String str2 = this.mealPeriod;
            if (str2 != null) {
                return str2.equals(diningItem.mealPeriod);
            }
            if (diningItem.mealPeriod == null) {
                return true;
            }
        }
        return false;
    }

    public DiningItemAddOns getAddOns() {
        return this.addOns;
    }

    public List<Allergy> getAllergies() {
        return this.allergies;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public int getConflictingAddOnsQuantity() {
        return this.conflictingAddOnsQuantity;
    }

    public String getDiningAsset() {
        return this.diningAsset;
    }

    public String getMealPeriod() {
        return this.mealPeriod;
    }

    public Prepaid getPrepaid() {
        return this.prepaid;
    }

    public List<com.disney.wdpro.service.model.itinerary.SpecialRequest> getSpecialRequests() {
        return this.specialRequests;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.confirmationNumber;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.mealPeriod;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean isCreditCardGuaranteed() {
        return this.creditCardGuaranteed;
    }

    public boolean isHasAllergies() {
        return this.hasAllergies;
    }

    public boolean isHasSpecialRequests() {
        return this.hasSpecialRequests;
    }

    public boolean isPreOrderEligible() {
        return this.preOrderEligible;
    }
}
