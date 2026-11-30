package com.disney.wdpro.facilityui.fragments.finders;

import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finders/FacilityTypeSelector;", "Ljava/io/Serializable;", "onFacilityTypeSelectorSelected", "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacilityTypeSelector extends Serializable {
    void onFacilityTypeSelectorSelected(FacilityCategoryDTO item);
}
