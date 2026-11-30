package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HealthCheckModuleDTO {
    private ConfigurationsDTO configurations;
    private List<HealthCheckModuleId> modules;

    public List<HealthCheckModuleId> getModules() {
        return this.modules;
    }

    public ConfigurationsDTO getConfigurations() {
        return this.configurations;
    }
}
