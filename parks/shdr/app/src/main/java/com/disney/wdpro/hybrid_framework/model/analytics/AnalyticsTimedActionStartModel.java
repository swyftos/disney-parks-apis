package com.disney.wdpro.hybrid_framework.model.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnalyticsTimedActionStartModel {
    private String action;
    private Map<String, Object> analyticsContext;

    public AnalyticsTimedActionStartModel(String str, Map<String, Object> map) {
        this.action = str;
        this.analyticsContext = map;
    }

    public String getAction() {
        return this.action;
    }

    public Map<String, Object> getAnalyticsContext() {
        return this.analyticsContext;
    }
}
