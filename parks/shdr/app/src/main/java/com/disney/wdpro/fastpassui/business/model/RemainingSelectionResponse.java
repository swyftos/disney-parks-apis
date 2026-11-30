package com.disney.wdpro.fastpassui.business.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RemainingSelectionResponse {
    private final String guestId;

    @SerializedName("selectionsByGroup")
    private final List<SelectionByGroupResponse> selectionByGroupList;

    public RemainingSelectionResponse(String str, List<SelectionByGroupResponse> list) {
        this.guestId = str;
        this.selectionByGroupList = list;
    }

    public String getGuestId() {
        return this.guestId;
    }

    public List<SelectionByGroupResponse> getSelectionByGroupList() {
        return this.selectionByGroupList;
    }
}
