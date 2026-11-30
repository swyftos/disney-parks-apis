package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.model.AnnualPassCategory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface AnnualPassCategory<T extends AnnualPassCategory> extends Comparable<T> {
    int getDisplayName();

    String getKey();
}
