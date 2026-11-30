package com.disney.wdpro.support.acp.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class WhitelistSetting implements Serializable {
    private boolean enableWhitelist;
    private List<String> facilities;
    private List<String> whitelist;

    public List<String> getFacilities() {
        return this.facilities;
    }

    public List<String> getWhitelist() {
        return this.whitelist;
    }

    public boolean isEnableWhitelist() {
        return this.enableWhitelist;
    }
}
