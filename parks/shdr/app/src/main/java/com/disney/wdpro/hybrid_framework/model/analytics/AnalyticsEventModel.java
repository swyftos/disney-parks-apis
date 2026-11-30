package com.disney.wdpro.hybrid_framework.model.analytics;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AnalyticsEventModel {
    private Map<String, String> content;
    private String event;

    public AnalyticsEventModel(String str, Map<String, String> map) {
        this.event = str;
        this.content = map;
    }

    public Map<String, String> getContent() {
        return this.content;
    }

    public String getEvent() {
        return this.event;
    }
}
