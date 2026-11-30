package com.disney.wdpro.service.dto;

import com.google.common.base.m;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class PartyMixDTO {
    private int adult;
    private int adults;
    private int child;
    private int children;
    private int infant;
    private int infants;
    private int partySize;
    private m<Integer> junior = m.a();
    private m<Integer> senior = m.a();
    private m<List<GuestDTO>> guests = m.a();
    private m<GuestDTO> primaryGuest = m.a();

    public int getAdults() {
        return this.adults + this.adult;
    }

    public int getChildren() {
        return this.children + this.child;
    }

    public m<List<GuestDTO>> getGuests() {
        return this.guests;
    }

    public int getInfants() {
        return this.infants + this.infant;
    }

    public m<Integer> getJunior() {
        return this.junior;
    }

    public int getPartySize() {
        return this.partySize;
    }

    public m<GuestDTO> getPrimaryGuest() {
        return this.primaryGuest;
    }

    public m<Integer> getSenior() {
        return this.senior;
    }
}
