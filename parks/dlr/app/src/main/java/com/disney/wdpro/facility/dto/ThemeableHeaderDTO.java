package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class ThemeableHeaderDTO {
    private String minAppVersion;
    List<ThemeableHeaderModuleDTO> modules;

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public List<ThemeableHeaderModuleDTO> getModules() {
        return this.modules;
    }
}
