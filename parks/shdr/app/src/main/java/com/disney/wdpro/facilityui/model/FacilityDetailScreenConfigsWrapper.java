package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class FacilityDetailScreenConfigsWrapper {
    private final Map<FacilityType.FacilityTypes, DetailScreenConfig> defaults;
    private final Map<String, DelegateAdapter> sections;

    @Inject
    public FacilityDetailScreenConfigsWrapper(Map<String, DelegateAdapter> map, Map<FacilityType.FacilityTypes, DetailScreenConfig> map2) {
        this.sections = map;
        this.defaults = map2;
    }

    public DetailScreenConfig getDetailScreenConfig(FacilityType.FacilityTypes facilityTypes) {
        DetailScreenConfig detailScreenConfig = this.defaults.get(facilityTypes);
        return detailScreenConfig == null ? this.defaults.get(FacilityType.FacilityTypes.GUEST_SERVICES) : detailScreenConfig;
    }

    public DetailScreenConfig getDetailScreenConfig(FacilityType.FacilityTypes facilityTypes, FacilityDisplayInType facilityDisplayInType) {
        DetailScreenConfig detailScreenConfig;
        if (facilityDisplayInType == null || facilityDisplayInType != FacilityDisplayInType.HOT_PAGE) {
            detailScreenConfig = (facilityDisplayInType == null || facilityDisplayInType != FacilityDisplayInType.DSP_BOOKING) ? this.defaults.get(facilityTypes) : this.defaults.get(FacilityType.FacilityTypes.DSP_BOOKING);
        } else {
            detailScreenConfig = this.defaults.get(FacilityType.FacilityTypes.BEST_SELLER);
        }
        return detailScreenConfig == null ? this.defaults.get(FacilityType.FacilityTypes.GUEST_SERVICES) : detailScreenConfig;
    }

    public DelegateAdapter getSectionsValue(String str) {
        return this.sections.get(str);
    }
}
