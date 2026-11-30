package com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model;

import com.disney.wdpro.fastpassui.business.model.BookStatusResponse;
import com.disney.wdpro.fastpassui.business.model.RemainingSelectionResponse;
import com.disney.wdpro.fastpassui.business.model.StandardPartyResponse;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRBookStatusResponse extends BookStatusResponse {
    private final DLREligibleSelectionTimeResponse eligibleSelectionTime;

    public DLRBookStatusResponse(List<StandardPartyResponse> list, List<RemainingSelectionResponse> list2, DLREligibleSelectionTimeResponse dLREligibleSelectionTimeResponse) {
        super(list, list2);
        this.eligibleSelectionTime = dLREligibleSelectionTimeResponse;
    }

    public DLREligibleSelectionTimeResponse getEligibleSelectionTime() {
        return this.eligibleSelectionTime;
    }
}
