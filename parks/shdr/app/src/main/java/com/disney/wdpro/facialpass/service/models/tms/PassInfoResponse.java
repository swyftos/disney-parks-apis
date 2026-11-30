package com.disney.wdpro.facialpass.service.models.tms;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassInfoResponse implements Serializable {
    private String confirmationNumber;
    private List<AnnualPassInfo> tickets;

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public List<AnnualPassInfo> getTickets() {
        return this.tickets;
    }
}
