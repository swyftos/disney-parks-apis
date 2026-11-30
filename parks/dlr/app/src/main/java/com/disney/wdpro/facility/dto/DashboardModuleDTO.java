package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class DashboardModuleDTO {
    private DashboardModuleId.DashboardConfigurations configurations;
    private String id;
    private List<DashboardModuleId> modules;

    public DashboardModuleId.DashboardConfigurations getConfigurations() {
        return this.configurations;
    }

    public String getId() {
        return this.id;
    }

    public List<DashboardModuleId> getModules() {
        return this.modules;
    }
}
