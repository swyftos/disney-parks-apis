package com.wdpr.ee.ra.rahybrid.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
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
