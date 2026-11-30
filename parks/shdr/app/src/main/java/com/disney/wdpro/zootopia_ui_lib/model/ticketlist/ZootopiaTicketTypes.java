package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public enum ZootopiaTicketTypes {
    TICKET(MyPlanConstants.TICKET),
    PASS("PASS");

    private String ticketType;

    ZootopiaTicketTypes(String str) {
        this.ticketType = str;
    }

    public String getTicketType() {
        return this.ticketType;
    }
}
