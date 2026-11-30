package com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model;

import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassSelectionTimeDetailsResponse {
    private final String guestId;
    private final Date selectionDateTime;

    public DLRFastPassSelectionTimeDetailsResponse(String str, Date date) {
        this.guestId = str;
        this.selectionDateTime = date;
    }

    public String getGuestId() {
        return this.guestId;
    }

    public Date getSelectionDateTime() {
        return this.selectionDateTime;
    }
}
