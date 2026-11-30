package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridDialogResponse extends HybridResponse {
    private HashMap<Integer, String> selectedButton;

    private HashMap<Integer, String> getSelectedButton() {
        return this.selectedButton;
    }

    public void setSelectedButton(HashMap<Integer, String> map) {
        this.selectedButton = map;
    }
}
