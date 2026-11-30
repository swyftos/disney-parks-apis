package com.disney.wdpro.reservations_linking_ui.model;

import com.disney.wdpro.friendsservices.model.Profile;
import java.io.Serializable;

/* JADX INFO: loaded from: classes26.dex */
public class m implements Serializable {
    private final Profile profile;
    private final String reservationLastName;
    private final i resortReservationDetails;

    public m(Profile profile, i iVar, String str) {
        this.profile = profile;
        this.resortReservationDetails = iVar;
        this.reservationLastName = str;
    }

    public Profile a() {
        return this.profile;
    }

    public String b() {
        return this.reservationLastName;
    }

    public i c() {
        return this.resortReservationDetails;
    }
}
