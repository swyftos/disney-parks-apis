package com.disney.wdpro.service.dto;

import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PartyMixDTO {
    private int adult;
    private int adults;
    private int child;
    private int children;
    private int infant;
    private int infants;
    private int partySize;
    private p<Integer> junior = p.a();
    private p<Integer> senior = p.a();
    private p<List<GuestDTO>> guests = p.a();
    private p<GuestDTO> primaryGuest = p.a();

    public int getAdults() {
        return this.adults + this.adult;
    }

    public int getChildren() {
        return this.children + this.child;
    }

    public p<List<GuestDTO>> getGuests() {
        return this.guests;
    }

    public int getInfants() {
        return this.infants + this.infant;
    }

    public p<Integer> getJunior() {
        return this.junior;
    }

    public int getPartySize() {
        return this.partySize;
    }

    public p<GuestDTO> getPrimaryGuest() {
        return this.primaryGuest;
    }

    public p<Integer> getSenior() {
        return this.senior;
    }
}
