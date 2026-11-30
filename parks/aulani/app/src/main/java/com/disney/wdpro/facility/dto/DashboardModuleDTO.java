package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class DashboardModuleDTO {
    private DashboardModuleId.DashboardConfigurations configurations;
    private String id;
    private List<DashboardModuleId> modules;

    public String getId() {
        return this.id;
    }

    public List<DashboardModuleId> getModules() {
        return this.modules;
    }

    public DashboardModuleId.DashboardConfigurations getConfigurations() {
        return this.configurations;
    }
}
