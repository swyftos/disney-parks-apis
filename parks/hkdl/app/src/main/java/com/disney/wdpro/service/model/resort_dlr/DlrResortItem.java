package com.disney.wdpro.service.model.resort_dlr;

import com.disney.wdpro.service.dto.AccommodationDTO;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.OlciEligibilityDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DlrResortItem extends ItineraryItem implements Serializable {
    private static final long serialVersionUID = 1329458170760712615L;
    private final List<DlrAccommodation> accommodations;
    private final String confirmationNumber;
    private final boolean externalConfirmationNumber;
    private final DlrOlciEligibility olciEligibility;
    private final String reservationNumber;

    public static class Builder extends ItineraryItem.ItineraryBuilder {
        private List<DlrAccommodation> accommodations;
        private String confirmationNumber;
        private boolean externalConfirmationNumber;
        private DlrOlciEligibility olciEligibility;
        private String reservationNumber;

        public Builder(String str, String str2, String str3, String str4) {
            super(str, str2, str3);
            this.reservationNumber = str4;
        }

        public Builder accommodations(List<DlrAccommodation> list) {
            this.accommodations = list;
            return this;
        }

        public Builder confirmationNumber(String str) {
            this.confirmationNumber = str;
            return this;
        }

        public Builder olciEligibility(DlrOlciEligibility dlrOlciEligibility) {
            this.olciEligibility = dlrOlciEligibility;
            return this;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public DlrResortItem build() {
            return new DlrResortItem(this);
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public Builder endDateTime(Date date) {
            this.endDateTime = date;
            return this;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public Builder startDateTime(Date date) {
            this.startDateTime = date;
            return this;
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map2, map3);
            if (itemDTO.getConfirmationNumber().d()) {
                this.confirmationNumber = (String) itemDTO.getConfirmationNumber().c();
            }
            this.externalConfirmationNumber = itemDTO.isExternalConfirmationNumber();
            if (itemDTO.getReservationNumber().d()) {
                this.reservationNumber = (String) itemDTO.getReservationNumber().c();
            }
            if (itemDTO.getStartDateTime().d()) {
                this.startDateTime = (Date) itemDTO.getStartDateTime().c();
            }
            if (itemDTO.getEndDateTime().d()) {
                this.endDateTime = (Date) itemDTO.getEndDateTime().c();
            }
            if (itemDTO.getOlciEligibility().d()) {
                this.olciEligibility = new DlrOlciEligibility.Builder((OlciEligibilityDTO) itemDTO.getOlciEligibility().c()).build();
            }
            this.accommodations = new ArrayList();
            if (itemDTO.getAccommodations().d()) {
                Iterator it = ((List) itemDTO.getAccommodations().c()).iterator();
                while (it.hasNext()) {
                    this.accommodations.add(new DlrAccommodation.Builder((AccommodationDTO) it.next(), map).build());
                }
            }
        }
    }

    protected DlrResortItem(Builder builder) {
        super(builder);
        this.confirmationNumber = builder.confirmationNumber;
        this.externalConfirmationNumber = builder.externalConfirmationNumber;
        this.reservationNumber = builder.reservationNumber;
        this.olciEligibility = builder.olciEligibility;
        this.accommodations = builder.accommodations;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        DlrResortItem dlrResortItem = (DlrResortItem) obj;
        if (Objects.equals(this.confirmationNumber, dlrResortItem.confirmationNumber) && Objects.equals(this.olciEligibility, dlrResortItem.olciEligibility)) {
            return Objects.equals(this.reservationNumber, dlrResortItem.reservationNumber);
        }
        return false;
    }

    public List<DlrAccommodation> getAccommodations() {
        return this.accommodations;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public String getFacilityId() {
        List<DlrAccommodation> list = this.accommodations;
        if (list == null) {
            return null;
        }
        for (DlrAccommodation dlrAccommodation : list) {
            if (dlrAccommodation != null && dlrAccommodation.getFacilityId() != null) {
                return dlrAccommodation.getFacilityId();
            }
        }
        return null;
    }

    public String getName() {
        List<DlrAccommodation> list = this.accommodations;
        if (list == null) {
            return null;
        }
        for (DlrAccommodation dlrAccommodation : list) {
            if (dlrAccommodation != null) {
                return dlrAccommodation.getName();
            }
        }
        return null;
    }

    public DlrOlciEligibility getOlciEligibility() {
        return this.olciEligibility;
    }

    public String getReservationNumber() {
        return this.reservationNumber;
    }

    public String getResortArea() {
        List<DlrAccommodation> list = this.accommodations;
        if (list == null) {
            return null;
        }
        for (DlrAccommodation dlrAccommodation : list) {
            if (dlrAccommodation != null) {
                return dlrAccommodation.getResortArea();
            }
        }
        return null;
    }

    public boolean hasExternalConfirmationNumber() {
        return this.externalConfirmationNumber;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.confirmationNumber;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.reservationNumber;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        DlrOlciEligibility dlrOlciEligibility = this.olciEligibility;
        return iHashCode3 + (dlrOlciEligibility != null ? dlrOlciEligibility.hashCode() : 0);
    }
}
