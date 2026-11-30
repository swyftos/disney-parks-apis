package com.disney.wdpro.facilityui.maps.pins;

import com.disney.wdpro.facilityui.model.FinderItem;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FinderClusterItem extends Serializable {
    List<FinderItem> getFacilities();

    FinderItem getFacility();

    boolean isPinStack();

    boolean isSelect();
}
