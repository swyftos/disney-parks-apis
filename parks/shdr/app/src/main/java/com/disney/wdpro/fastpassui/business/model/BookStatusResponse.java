package com.disney.wdpro.fastpassui.business.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BookStatusResponse {
    private final List<RemainingSelectionResponse> remainingSelections;

    @SerializedName("entitlements")
    private final List<StandardPartyResponse> standardParties;

    public BookStatusResponse(List<StandardPartyResponse> list, List<RemainingSelectionResponse> list2) {
        this.standardParties = list;
        this.remainingSelections = list2;
    }

    public List<RemainingSelectionResponse> getRemainingSelections() {
        return this.remainingSelections;
    }

    public List<StandardPartyResponse> getStandardParties() {
        return this.standardParties;
    }
}
