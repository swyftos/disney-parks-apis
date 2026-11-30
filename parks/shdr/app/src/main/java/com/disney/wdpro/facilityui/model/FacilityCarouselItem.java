package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.model.finderfilter.CategorySelectItem;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityCarouselItem implements CategorySelectItem, Serializable {
    private FacilityType facilityType;

    public FacilityCarouselItem(FacilityType facilityType) {
        this.facilityType = facilityType;
    }

    public FacilityType getFacilityType() {
        return this.facilityType;
    }

    @Override // com.disney.wdpro.facilityui.model.finderfilter.CategorySelectItem
    public int getIcon() {
        return this.facilityType.getFinderIcon();
    }

    @Override // com.disney.wdpro.facilityui.model.finderfilter.CategorySelectItem
    public int getTitleResourceId() {
        return this.facilityType.getTitle();
    }
}
