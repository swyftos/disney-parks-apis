package com.disney.wdpro.dlr.fastpass_lib.choose_party.model;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum DLRFastPassTicketTypes {
    TICKET(MyPlanConstants.TICKET),
    PASS("PASS");

    private String ticketType;

    DLRFastPassTicketTypes(String str) {
        this.ticketType = str;
    }

    public String getFirstUpperTicketType() {
        return this.ticketType.substring(0, 1).toUpperCase() + this.ticketType.substring(1).toLowerCase();
    }

    public String getTicketType() {
        return this.ticketType;
    }
}
