package com.disney.wdpro.facilityui.model.finderfilter;

import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface LocationFilterItem {
    public static final int NO_GROUPING = R.string.location;

    String getFacilityId();

    int getSubCategory();

    boolean isDefault();
}
