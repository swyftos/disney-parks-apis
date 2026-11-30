package com.disney.wdpro.service.dto;

import com.google.common.base.p;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class AccommodationDTO {
    private boolean hasUnassignedGuests;
    private p<String> id = p.a();
    private p<String> status = p.a();
    private p<Date> arrivalDateTime = p.a();
    private p<Date> departureDateTime = p.a();
    private p<String> facility = p.a();
    private p<PackageEntitlementDTO> packageEntitlement = p.a();
    private p<RoomDTO> room = p.a();
    private p<PartyMixDTO> partyMix = p.a();
    private p<List<GuestDTO>> guests = p.a();
    private p<Date> sortableDateTime = p.a();
    private p<StayLengthDTO> stayLength = p.a();

    public static class DiningPlanDTO {
        private p<String> name = p.a();

        public p<String> getName() {
            return this.name;
        }
    }

    public static final class PackageEntitlementDTO {
        private boolean roomOnly;
        private boolean specialReservation;
        private boolean wholesaler;
        private p<String> name = p.a();
        private p<List<DiningPlanDTO>> diningPlans = p.a();

        public p<List<DiningPlanDTO>> getDiningPlans() {
            return this.diningPlans;
        }

        public p<String> getName() {
            return this.name;
        }

        public boolean isRoomOnly() {
            return this.roomOnly;
        }

        public boolean isSpecialReservation() {
            return this.specialReservation;
        }

        public boolean isWholesaler() {
            return this.wholesaler;
        }
    }

    public p<Date> getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    public p<Date> getDepartureDateTime() {
        return this.departureDateTime;
    }

    public p<String> getFacility() {
        return this.facility;
    }

    public p<List<GuestDTO>> getGuests() {
        return this.guests;
    }

    public p<String> getId() {
        return this.id;
    }

    public p<PackageEntitlementDTO> getPackageEntitlement() {
        return this.packageEntitlement;
    }

    public p<PartyMixDTO> getPartyMix() {
        return this.partyMix;
    }

    public p<RoomDTO> getRoom() {
        return this.room;
    }

    public p<Date> getSortableDateTime() {
        return this.sortableDateTime;
    }

    public p<String> getStatus() {
        return this.status;
    }

    public p<StayLengthDTO> getStayLength() {
        return this.stayLength;
    }

    public boolean isHasUnassignedGuests() {
        return this.hasUnassignedGuests;
    }
}
