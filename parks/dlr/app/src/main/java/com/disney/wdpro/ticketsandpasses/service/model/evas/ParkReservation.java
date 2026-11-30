package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ParkReservation implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> confirmationId = p.a();
    private p<String> arrivalDate = p.a();
    private p<String> expPark = p.a();
    private p<ReservationDetails> reservationDetails = p.a();

    public String getArrivalDate() {
        return (String) this.arrivalDate.h();
    }

    public String getConfirmationId() {
        return (String) this.confirmationId.h();
    }

    public String getExpPark() {
        return (String) this.expPark.h();
    }

    public ReservationDetails getReservationDetails() {
        return (ReservationDetails) this.reservationDetails.h();
    }
}
