package com.disney.wdpro.hybrid_framework.model.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnalyticsLifeTimeValueIncreaseModel {
    private String amount;
    private Map<String, Object> increaseContext;

    public AnalyticsLifeTimeValueIncreaseModel(String str, Map<String, Object> map) {
        this.amount = str;
        this.increaseContext = map;
    }

    public String getAmount() {
        return this.amount;
    }

    public Map<String, Object> getIncreaseContext() {
        return this.increaseContext;
    }
}
