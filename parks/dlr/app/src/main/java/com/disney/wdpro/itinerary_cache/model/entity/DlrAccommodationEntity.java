package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.security.SecurityDlrRoomWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.StayLength;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class DlrAccommodationEntity {
    private Date arrivalDateTime;
    private SecurityStringWrapper code;
    private Date departureDateTime;
    private SecurityStringWrapper facilityId;
    private final SecurityStringWrapper id;
    private final SecurityStringWrapper itineraryId;
    private String name;
    private String resortArea;
    private SecurityDlrRoomWrapper room;
    private AccommodationStatus status;
    private StayLength stayLength;

    public DlrAccommodationEntity(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2) {
        this.id = securityStringWrapper;
        this.itineraryId = securityStringWrapper2;
    }

    public Date getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    public SecurityStringWrapper getCode() {
        return this.code;
    }

    public Date getDepartureDateTime() {
        return this.departureDateTime;
    }

    public SecurityStringWrapper getFacilityId() {
        return this.facilityId;
    }

    public SecurityStringWrapper getId() {
        return this.id;
    }

    public SecurityStringWrapper getItineraryId() {
        return this.itineraryId;
    }

    public String getName() {
        return this.name;
    }

    public String getResortArea() {
        return this.resortArea;
    }

    public SecurityDlrRoomWrapper getRoom() {
        return this.room;
    }

    public AccommodationStatus getStatus() {
        return this.status;
    }

    public StayLength getStayLength() {
        return this.stayLength;
    }

    public void setArrivalDateTime(Date date) {
        this.arrivalDateTime = date;
    }

    public void setCode(SecurityStringWrapper securityStringWrapper) {
        this.code = securityStringWrapper;
    }

    public void setDepartureDateTime(Date date) {
        this.departureDateTime = date;
    }

    public void setFacilityId(SecurityStringWrapper securityStringWrapper) {
        this.facilityId = securityStringWrapper;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setResortArea(String str) {
        this.resortArea = str;
    }

    public void setRoom(SecurityDlrRoomWrapper securityDlrRoomWrapper) {
        this.room = securityDlrRoomWrapper;
    }

    public void setStatus(AccommodationStatus accommodationStatus) {
        this.status = accommodationStatus;
    }

    public void setStayLength(StayLength stayLength) {
        this.stayLength = stayLength;
    }
}
