package com.disney.wdpro.service.model.resort_dlr;

import com.disney.wdpro.service.dto.AccommodationDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.RoomDTO;
import com.disney.wdpro.service.dto.StayLengthDTO;
import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DlrAccommodation implements Serializable {
    private static final long serialVersionUID = 602221252582524317L;
    private final Date arrivalDateTime;
    private final String code;
    private final Date departureDateTime;
    private final String facilityId;
    private final String id;
    private final String name;
    private final String resortArea;
    private final DlrRoom room;
    private final AccommodationStatus status;
    private final StayLength stayLength;

    public static class Builder {
        private Date arrivalDateTime;
        private String code;
        private Date departureDateTime;
        private String facilityId;
        private String id;
        private String name;
        private String resortArea;
        private DlrRoom room;
        private AccommodationStatus status;
        private StayLength stayLength;

        public Builder(String str, AccommodationStatus accommodationStatus, String str2) {
            this.id = str;
            this.status = accommodationStatus;
            this.facilityId = str2;
        }

        public Builder arrivalDateTime(Date date) {
            this.arrivalDateTime = date;
            return this;
        }

        public DlrAccommodation build() {
            return new DlrAccommodation(this);
        }

        public Builder code(String str) {
            this.code = str;
            return this;
        }

        public Builder departureDateTime(Date date) {
            this.departureDateTime = date;
            return this;
        }

        public Builder facilityId(String str) {
            this.facilityId = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder resortArea(String str) {
            this.resortArea = str;
            return this;
        }

        public Builder room(StayLength stayLength) {
            this.stayLength = stayLength;
            return this;
        }

        public Builder room(DlrRoom dlrRoom) {
            this.room = dlrRoom;
            return this;
        }

        public Builder(AccommodationDTO accommodationDTO, Map<String, ItineraryDTO.AssetDTO> map) {
            if (accommodationDTO != null) {
                if (accommodationDTO.getId().d()) {
                    this.id = (String) accommodationDTO.getId().c();
                }
                if (accommodationDTO.getStatus().d()) {
                    this.status = AccommodationStatus.findStatus((String) accommodationDTO.getStatus().c());
                }
                if (accommodationDTO.getArrivalDateTime().d()) {
                    this.arrivalDateTime = (Date) accommodationDTO.getArrivalDateTime().c();
                }
                if (accommodationDTO.getDepartureDateTime().d()) {
                    this.departureDateTime = (Date) accommodationDTO.getDepartureDateTime().c();
                }
                if (accommodationDTO.getRoom().d()) {
                    this.room = new DlrRoom.Builder((RoomDTO) accommodationDTO.getRoom().c()).build();
                }
                if (accommodationDTO.getStayLength().d()) {
                    this.stayLength = new StayLength.Builder((StayLengthDTO) accommodationDTO.getStayLength().c()).build();
                }
                if (accommodationDTO.getFacility().d()) {
                    String str = (String) accommodationDTO.getFacility().c();
                    this.facilityId = str;
                    ItineraryDTO.AssetDTO assetDTO = map.get(str);
                    if (assetDTO != null) {
                        this.name = assetDTO.getName();
                        if (assetDTO.getLocation().d()) {
                            this.resortArea = map.get(assetDTO.getLocation().c()).getName();
                        }
                        if (assetDTO.getResortAreaName().d()) {
                            this.resortArea = (String) assetDTO.getResortAreaName().c();
                        }
                        if (assetDTO.getCode().d()) {
                            this.code = (String) assetDTO.getCode().c();
                            return;
                        }
                        return;
                    }
                    this.facilityId = null;
                }
            }
        }
    }

    protected DlrAccommodation(Builder builder) {
        this.id = builder.id;
        this.status = builder.status;
        this.name = builder.name;
        this.arrivalDateTime = builder.arrivalDateTime;
        this.departureDateTime = builder.departureDateTime;
        this.code = builder.code;
        this.facilityId = builder.facilityId;
        this.resortArea = builder.resortArea;
        this.stayLength = builder.stayLength;
        this.room = builder.room;
    }

    public Date getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    public String getCode() {
        return this.code;
    }

    public Date getDepartureDateTime() {
        return this.departureDateTime;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getResortArea() {
        return this.resortArea;
    }

    public DlrRoom getRoom() {
        return this.room;
    }

    public AccommodationStatus getStatus() {
        return this.status;
    }

    public StayLength getStayLength() {
        return this.stayLength;
    }
}
