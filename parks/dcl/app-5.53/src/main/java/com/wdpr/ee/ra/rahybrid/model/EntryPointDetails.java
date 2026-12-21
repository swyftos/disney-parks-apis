package com.wdpr.ee.ra.rahybrid.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EntryPointDetails implements Serializable {
    private String entryPointId;
    private Map<String, String> urlTokens;

    public String getEntryPointId() {
        return this.entryPointId;
    }

    public void setEntryPointId(String str) {
        this.entryPointId = str;
    }

    public Map<String, String> getUrlTokens() {
        return this.urlTokens;
    }

    public void setUrlTokens(Map<String, String> map) {
        this.urlTokens = map;
    }
}
