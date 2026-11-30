package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OnBoardingModuleDTO {
    private String analyticsListValue;
    private ContextDTO context;
    private String id;
    private String minAppVersion;
    private List<ModuleContentDTO> module_content;
    private String templateId;

    public String getId() {
        return this.id;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public ContextDTO getContext() {
        return this.context;
    }

    public List<ModuleContentDTO> getModule_content() {
        return this.module_content;
    }
}
