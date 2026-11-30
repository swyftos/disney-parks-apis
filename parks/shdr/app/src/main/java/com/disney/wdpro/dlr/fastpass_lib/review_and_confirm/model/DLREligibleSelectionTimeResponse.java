package com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLREligibleSelectionTimeResponse {
    private final Date categoryEndTime;
    private final List<DLRFastPassSelectionTimeDetailsResponse> individualSelectionTimeDetails;
    private final Date partySelectionDateTime;

    public DLREligibleSelectionTimeResponse(Date date, Date date2, List<DLRFastPassSelectionTimeDetailsResponse> list) {
        this.partySelectionDateTime = date;
        this.categoryEndTime = date2;
        this.individualSelectionTimeDetails = list;
    }

    public Date getCategoryEndTime() {
        return this.categoryEndTime;
    }

    public List<DLRFastPassSelectionTimeDetailsResponse> getIndividualSelectionTimeDetails() {
        return this.individualSelectionTimeDetails;
    }

    public Date getPartySelectionDateTime() {
        return this.partySelectionDateTime;
    }
}
