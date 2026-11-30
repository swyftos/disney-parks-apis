package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ReservationDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean cancellationEligible;
    private boolean modificationEligible;
    private p<String> resId = p.a();
    private p<String> ageGroup = p.a();
    private p<String> reservationStatus = p.a();
    private p<String> ticketVisualId = p.a();
    private p<String> productName = p.a();
    private p<String> productId = p.a();

    public String getAgeGroup() {
        return (String) this.ageGroup.h();
    }

    public String getProductId() {
        return (String) this.productId.h();
    }

    public String getProductName() {
        return (String) this.productName.h();
    }

    public String getResId() {
        return (String) this.resId.h();
    }

    public String getReservationStatus() {
        return (String) this.reservationStatus.h();
    }

    public String getTicketVisualId() {
        return (String) this.ticketVisualId.h();
    }

    public boolean isCancellationEligible() {
        return this.cancellationEligible;
    }

    public boolean isModificationEligible() {
        return this.modificationEligible;
    }
}
