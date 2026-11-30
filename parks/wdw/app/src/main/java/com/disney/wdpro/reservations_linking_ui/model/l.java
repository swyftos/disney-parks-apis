package com.disney.wdpro.reservations_linking_ui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes26.dex */
public class l implements Serializable {
    private static final long serialVersionUID = 4062369919095737082L;
    private f diningReservation;
    private i resortReservation;

    public l(i iVar, f fVar) {
        this.resortReservation = iVar;
        this.diningReservation = fVar;
    }

    public f a() {
        return this.diningReservation;
    }

    public i b() {
        return this.resortReservation;
    }
}
