package com.disney.wdpro.hybrid_framework.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OrderPartyEligibilityResponse {
    private int partySize;
    private boolean partySizeModifiable;
    private String purchaseEndDate;
    private String purchaseStartDate;

    public int getPartySize() {
        return this.partySize;
    }

    public String getPurchaseEndDate() {
        return this.purchaseEndDate;
    }

    public String getPurchaseStartDate() {
        return this.purchaseStartDate;
    }

    public boolean isPartySizeModifiable() {
        return this.partySizeModifiable;
    }
}
