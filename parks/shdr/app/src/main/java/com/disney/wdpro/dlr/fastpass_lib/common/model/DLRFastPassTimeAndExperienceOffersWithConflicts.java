package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.fastpassui.model.Asset;
import com.disney.wdpro.fastpassui.model.ExperienceOfferSets;
import com.disney.wdpro.fastpassui.model.TimeAndExperienceOffers;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassTimeAndExperienceOffersWithConflicts extends TimeAndExperienceOffers {
    private DLRFastPassTimeAndExperienceOffers originalData;

    public DLRFastPassTimeAndExperienceOffersWithConflicts(String str, Map<String, List<ExperienceOfferSets>> map, Map<String, Asset> map2) {
        super(str, map, map2);
    }

    public DLRFastPassTimeAndExperienceOffers getOriginalData() {
        return this.originalData;
    }

    public void setOriginalData(DLRFastPassTimeAndExperienceOffers dLRFastPassTimeAndExperienceOffers) {
        this.originalData = dLRFastPassTimeAndExperienceOffers;
    }
}
