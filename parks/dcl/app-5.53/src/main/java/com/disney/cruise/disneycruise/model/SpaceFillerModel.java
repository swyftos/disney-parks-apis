package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SpaceFillerModel implements RecyclerViewType {
    private int size;

    public SpaceFillerModel(int size) {
        this.size = size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getSize() {
        return this.size;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.SPACE_FILLER.ordinal();
    }
}
