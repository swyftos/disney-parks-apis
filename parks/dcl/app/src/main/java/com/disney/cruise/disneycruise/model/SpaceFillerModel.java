package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
