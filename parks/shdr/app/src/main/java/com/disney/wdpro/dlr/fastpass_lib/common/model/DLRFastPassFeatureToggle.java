package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.models.FastPassParks;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassFeatureToggle {
    private List<FastPassParks> parksList;
    private Time time;

    public DLRFastPassFeatureToggle(Time time, List<FastPassParks> list) {
        this.time = time;
        this.parksList = list;
        if (list.isEmpty()) {
            throw new IllegalStateException("App has no fastpass parks");
        }
    }

    public List<FastPassParks> getParksList() {
        return this.parksList;
    }
}
