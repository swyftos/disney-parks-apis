package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class NextAnnualPass implements Serializable {
    private String productInstanceId;
    private String productTypeId;
    private p<String> validEndDate = p.a();
    private p<String> validStartDate = p.a();
    private p<ReservationData> reservationData = p.a();
    private p<Boolean> reservationAllowed = p.a();

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public boolean getReservationAllowed() {
        if (this.reservationAllowed.d()) {
            return ((Boolean) this.reservationAllowed.c()).booleanValue();
        }
        return false;
    }

    public p<ReservationData> getReservationData() {
        return this.reservationData;
    }

    public p<String> getValidEndDate() {
        return this.validEndDate;
    }

    public p<String> getValidStartDate() {
        return this.validStartDate;
    }
}
