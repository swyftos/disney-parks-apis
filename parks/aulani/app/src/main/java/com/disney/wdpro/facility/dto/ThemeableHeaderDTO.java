package com.disney.wdpro.facility.dto;

import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ThemeableHeaderDTO {
    private String minAppVersion;
    List<ThemeableHeaderModuleDTO> modules;

    @Nullable
    public List<ThemeableHeaderModuleDTO> getModules() {
        return this.modules;
    }

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }
}
