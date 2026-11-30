package com.disney.wdpro.reservations_linking_ui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes26.dex */
public class d implements Serializable {
    private final String confirmationNum;
    private final f diningReservationDetails;

    public d(f fVar, String str) {
        this.diningReservationDetails = fVar;
        this.confirmationNum = str;
    }

    public f a() {
        return this.diningReservationDetails;
    }
}
