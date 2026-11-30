package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ReservationData implements Serializable {
    private boolean eligible;
    private int maxAllowed;
    private String nonEligibleReason;
    private p<List<Reservation>> reservations = p.a();

    public int getMaxAllowed() {
        return this.maxAllowed;
    }

    public String getNonEligibleReason() {
        return this.nonEligibleReason;
    }

    public p<List<Reservation>> getReservations() {
        return this.reservations;
    }

    public boolean isEligible() {
        return this.eligible;
    }
}
