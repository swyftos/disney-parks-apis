package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TimeAndExperienceOffers implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<String, Asset> assets;
    private final Map<String, List<ExperienceOfferSets>> offerExperienceByGroup;
    private final String requestId;

    public TimeAndExperienceOffers(String str, Map<String, List<ExperienceOfferSets>> map, Map<String, Asset> map2) {
        this.offerExperienceByGroup = map;
        this.requestId = str;
        this.assets = map2;
    }

    public Map<String, Asset> getAssets() {
        return this.assets;
    }

    public Map<String, List<ExperienceOfferSets>> getOfferExperienceByGroup() {
        return this.offerExperienceByGroup;
    }

    public String getRequestId() {
        return this.requestId;
    }
}
